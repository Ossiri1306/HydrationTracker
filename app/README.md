# Hydration Tracker

Application Android dédiée au suivi de l'hydratation quotidienne.

## Journal de bord technique
Ce projet a été stabilisé suite à plusieurs défis de configuration Gradle et Android Studio.

| Étape | Problème rencontré | Action corrective |
| :--- | :--- | :--- |
| 1-4 | Erreurs de build (Gradle/AGP) | Alignement des versions Gradle (9.3.1) et AGP (8.10.1) |
| 6 | Erreur de syntaxe Compose | Correction de graphicsLayer dans MainActivity.kt |
| 7-10 | Conflits de dépendances | Activation d'AndroidX/Jetifier et nettoyage des configurations Keystore |
| 14 | Validation | Test fonctionnel complet sur simulateur |

## Installation
1. Cloner le dépôt : git clone
2. Ouvrir avec Android Studio (version recommandée : Jellyfish ou supérieure).
3. Synchroniser les dépendances Gradle (l'assistant AGP vous guidera).
4. Compiler le projet.

## Technologies utilisées
*   Langage : Kotlin
*   UI : Jetpack Compose
*   Gestion des versions : Gradle 9.3.1 / AGP 8.10.1
*   Base de données : Room