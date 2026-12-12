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

## Variante Google Play (tests)

Ouvrir le dossier play dans Android Studio ou lancer gradle -p play assembleDebug avec Gradle 8.11.1 et JDK 17. Le workflow Android avec services Google fournit un APK de débogage. Les deux variantes utilisent le même identifiant et des clés différentes. Les tester sur deux appareils distincts ou désinstaller l’une avant d’installer l’autre.

Cette variante utilise les identifiants de démonstration AdMob. La vidéo récompensée rend une vie et cinq coups une fois la récompense accordée. Le produit permanent no_ads retire aussi les vidéos de secours. Les brassages et les vies restent payables en étoiles.

Avant toute diffusion commerciale, créer le produit intégré non consommable no_ads avec une offre d’achat dans Play Console, définir le tarif et tester sur la piste interne avec des comptes de test. Vérifier les achats côté serveur, les remboursements et l’acquittement. Prévoir une clé de signature stable, le consentement publicitaire applicable, la déclaration de sécurité des données et la politique de confidentialité. Configurer ensuite les propriétés Gradle adsApp, interstitial et rewarded avec les identifiants AdMob du projet. Ne jamais utiliser des annonces réelles pendant les tests.

## Tests

Depuis la racine, installer Playwright pour Python et Chromium dans /usr/bin/chromium. Servir assets sur le port 8124 avec python3 -m http.server 8124 -d assets puis exécuter python3 test.py dans un autre terminal.
