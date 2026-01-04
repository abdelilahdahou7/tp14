# TP 14 : Client Android SOAP avec KSOAP2

Ce projet est une application Android native (Kotlin) qui consomme un service web SOAP (créé dans le TP 13) en utilisant la librairie **KSOAP2-Android**.

## 📱 Fonctionnalités

L'application permet de gérer des comptes bancaires via une interface mobile :
*   **Lister les comptes** : Récupère la liste des comptes depuis le serveur SOAP.
*   **Créer un compte** : Envoie une requête SOAP `SaveCompte` pour ajouter un nouveau compte.
*   **Supprimer un compte** : Permet de supprimer un compte de la liste via une requête SOAP.
*   **Interface Réactive** : Utilise `RecyclerView` pour l'affichage et `Coroutines` pour les appels réseau asynchrones.

## 🛠️ Architecture Technique

*   **Langage** : Kotlin
*   **Minimum SDK** : 24 (Android 7.0)
*   **Target SDK** : 34 (Android 14)
*   **Librairie SOAP** : `ksoap2-android:3.6.4`
*   **Build System** : Gradle 8.5 (Groovy DSL)
*   **Compatibilité Java** : Java 17 / 21

## 🔧 Configuration SOAP

La communication avec le backend est gérée dans `SoapClient.kt`.

| Paramètre | Valeur | Description |
| :--- | :--- | :--- |
| **NAMESPACE** | `http://services.tp13.enset.ma/` | Espace de noms du service (défini dans le WSDL du TP13) |
| **URL** | `http://10.0.2.2:8083/services/banque` | URL du service (`10.0.2.2` pointe vers `localhost` depuis l'émulateur) |

> **Note pour appareil physique** : Si vous testez sur un vrai téléphone, remplacez `10.0.2.2` par l'adresse IP locale de votre PC (ex: `192.168.1.15`).

## 🚀 Comment Lancer le Projet

1.  **Pré-requis** :
    *   Le serveur SOAP (TP 13) doit être lancé sur le port `8083`.
2.  **Android Studio** :
    *   Ouvrez ce dossier `tp14` dans Android Studio.
    *   Laissez Gradle se synchroniser (nécessite Internet).
    *   Lancez l'application sur un émulateur.

## 📦 Structure du Code

*   `ma.enset.tp14`
    *   `model/Compte.kt` : Data class représentant un compte.
    *   `adapter/CompteAdapter.kt` : Gestion de l'affichage dans le RecyclerView.
    *   `SoapClient.kt` : Singleton gérant toute la logique SOAP (Enveloppes, Transport, Parsing).
    *   `MainActivity.kt` : Actvité principale, gestion des événements UI et Coroutines.

## 📸 Aperçu

L'interface présente une liste déroulante des comptes avec un bouton flottant pour ajouter et des icônes pour supprimer.

---
*Projet réalisé dans le cadre des TP Architectures Micro-services.*
