# Travaux pratiques Android — Kotlin et XML

Cette application regroupe les exercices Android dans un seul projet. Au démarrage, le menu **Travaux pratiques** donne accès à la carte étudiante, au tableau de bord et au formulaire d’inscription. Le bouton Retour d’Android ramène au menu.

## Écrans

| TP | Écran | Fonctionnement |
| --- | --- | --- |
| 04 | [Carte étudiante](app/src/main/java/com/example/tp04/MainActivity.kt) | Affiche le nom complet et la classe de l’étudiant. |
| 05 | [Tableau de bord](app/src/main/res/layout/activity_tp05.xml) | Combine LinearLayout, FrameLayout et GridLayout. Les quatre boutons de la grille sont statiques. |
| 06 | [Accueil](app/src/main/java/com/example/tp04/AccueilActivity.kt) | Ouvre chaque activité avec un Intent explicite. |
| 08 | [Inscription](app/src/main/java/com/example/tp04/Tp08Activity.kt) | Vérifie les saisies et affiche un récapitulatif dans une boîte de dialogue. |

Les TP01 à TP03 sont des exercices Kotlin en console. Leurs boutons restent désactivés.

## Lancer l’application

1. Ouvrir la racine du projet dans Android Studio.
2. Installer la plateforme Android SDK 37 depuis le SDK Manager si nécessaire, puis attendre la synchronisation Gradle.
3. Choisir un émulateur ou un téléphone sous Android 7.0 (API 24) ou version ultérieure.
4. Sélectionner la configuration **app** et cliquer sur **Run**.

Pour compiler la version de débogage et exécuter les tests unitaires depuis la racine du projet sous Windows, utiliser PowerShell.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```

Sous macOS ou Linux, utiliser `./gradlew` à la place de `.\gradlew.bat`.

## Essayer le formulaire du TP08

1. Appuyer sur **Valider** avec un nom vide pour afficher l’erreur « Nom obligatoire ».
2. Saisir un nom et entrer `abc` dans le champ e-mail pour vérifier le contrôle du format.
3. Corriger l’adresse, par exemple avec `salma@example.org`, puis sélectionner une filière parmi CI 1, CI 2 et CI 3.
4. Choisir **Présentiel** ou **À distance**, accepter les conditions et appuyer sur **Valider**.

Le dialogue récapitule le nom, l’adresse e-mail, la filière et la modalité. La validation est locale. L’application n’enregistre ni ne transmet l’inscription.
