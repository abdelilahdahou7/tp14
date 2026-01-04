package ma.enset.tp14.model

data class Compte(
    var id: Long? = null,
    var solde: Double = 0.0,
    var dateCreation: String? = null,
    var type: String? = null
)
