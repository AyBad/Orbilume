# Orbilume

[Télécharger le dernier APK Android](https://github.com/AyBad/Orbilume/releases/latest/download/Orbilume.apk)

Android 8 ou plus récent avec WebView à jour. Touche deux astres identiques voisins. Le deuxième double. Vise les cases dorées qui avancent après chaque fusion. Les chapitres de cinq étapes se succèdent sans limite prévue, avec trois types de missions, cinq décors nommés et une difficulté plafonnée.

<img src="apercu.png" width="300" alt="Plateau de jeu">

## Démo hors ligne

Les étoiles gagnées permettent d’acheter des vies, des brassages et la suppression des pauses publicitaires. Les pauses de trois secondes sont simulées, toutes les quatre parties ou sur demande quand les vies sont épuisées. Aucun paiement, aucune collecte publicitaire. Sauvegarde locale effacée à la désinstallation.

## Compilation

Avec JDK 17, Android SDK 35, Build Tools 35.0.0, zip et ANDROID_HOME configuré, lancer bash build.sh. Le résultat est build/Orbilume.apk. Pour jouer dans un navigateur local, lancer python3 -m http.server 8080 -d assets.

## Publication

Pousser une étiquette Git comme v0.2.0 ou publier une release sur GitHub. Actions compile et joint Orbilume.apk et SHA256SUMS. Pour conserver la même signature entre versions, configurer les secrets Actions ORBIT_KEY (keystore à une seule clé en base64) et ORBIT_PASS (mot de passe commun). Sans ces secrets, une clé de test temporaire est générée à chaque exécution. Il faut alors désinstaller la version précédente avant installation.
