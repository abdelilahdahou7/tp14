package ma.enset.tp14

import android.util.Log
import ma.enset.tp14.model.Compte
import org.ksoap2.SoapEnvelope
import org.ksoap2.serialization.SoapObject
import org.ksoap2.serialization.SoapSerializationEnvelope
import org.ksoap2.transport.HttpTransportSE

object SoapClient {
    private const val NAMESPACE = "http://services.tp13.enset.ma/"
    private const val URL = "http://10.0.2.2:8083/services/banque"
    
    fun getComptes(): List<Compte> {
        val comptes = mutableListOf<Compte>()
        val methodName = "ListComptes"
        
        try {
            val request = SoapObject(NAMESPACE, methodName)
            val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11)
            envelope.setOutputSoapObject(request)
            
            val ht = HttpTransportSE(URL)
            ht.call("", envelope)
            
            val response = envelope.bodyIn as SoapObject
            
            for (i in 0 until response.propertyCount) {
                val soapChild = response.getProperty(i) as SoapObject
                val c = Compte()
                c.id = soapChild.getPropertySafely("id").toLongOrNull()
                c.solde = soapChild.getPropertySafely("solde").toDoubleOrNull() ?: 0.0
                c.type = soapChild.getPropertySafely("type").toString()
                comptes.add(c)
            }
            
        } catch (e: Exception) {
            Log.e("SoapClient", "Error fetching comptes", e)
            e.printStackTrace()
        }
        return comptes
    }
    
    fun saveCompte(solde: Double, type: String) {
        val methodName = "SaveCompte"
        try {
            val request = SoapObject(NAMESPACE, methodName)
            request.addProperty("solde", solde)
            request.addProperty("type", type)
            
            val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11)
            envelope.setOutputSoapObject(request)
            
            val ht = HttpTransportSE(URL)
            ht.call("", envelope)
            
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    fun deleteCompte(id: Long) {
         val methodName = "DeleteCompte"
        try {
            val request = SoapObject(NAMESPACE, methodName)
            request.addProperty("id", id)
            
            val envelope = SoapSerializationEnvelope(SoapEnvelope.VER11)
            envelope.setOutputSoapObject(request)
            
            val ht = HttpTransportSE(URL)
            ht.call("", envelope)
            
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    private fun SoapObject.getPropertySafely(name: String): String {
        return if (hasProperty(name)) {
            val obj = getProperty(name)
            if (obj != null && obj.toString() != "anyType{}") obj.toString() else ""
        } else {
            ""
        }
    }
    
    private fun String.toLongOrNull() = try { toLong() } catch(e:Exception) { null }
    private fun String.toDoubleOrNull() = try { toDouble() } catch(e:Exception) { null }
}
