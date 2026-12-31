# project-check-your-cab

Application Java de suivi des entretiens de véhicules.

Pour configurer MySQL, exécutez le script `database/autosuivi.sql`. Copiez ensuite `src/main/resources/db.properties.example` vers `src/main/resources/db.properties` et renseignez vos paramètres de connexion.

## Interface de bureau

Avec un JDK 17 ou plus récent et Maven, lancez `mvn javafx:run` depuis la racine du projet. La vue JavaFX dans `src/main/resources/autosuivi.fxml` peut être ouverte dans Scene Builder.
Le raccourci Windows AutoSuivi.cmd utilise la compilation locale dans target/classes, les modules dans target/javafx et les pilotes h2.jar et mysql.jar dans target.

Sans db.properties, H2 enregistre les données dans autosuivi-local.mv.db dans le répertoire de lancement.
Avec db.properties, le programme utilise la base configurée. Les deux bases sont indépendantes.
Fermez la fenêtre avant de relancer le programme.

Ajoutez un véhicule et un type (par exemple Vidange tous les 10 000 km ou 12 mois).
Enregistrez ensuite une intervention dans Entretiens et consultez les échéances.
Pour modifier le kilométrage, sélectionnez le véhicule dans le tableau.

