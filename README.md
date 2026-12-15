# Application eBank en microservices

Ce projet présente une application bancaire construite avec Spring Boot, Spring Cloud et Angular. Les étapes ci-dessous suivent les trois vidéos et sont illustrées avec les captures du dossier `captures/`.

## Partie 1 - Création des microservices

[Voir la vidéo 1](https://www.youtube.com/watch?v=cdFz3VemT1Q)

1. **Créer le service client** : ajouter les classes nécessaires et exposer les opérations clients avec une API REST.

   ![Développement du contrôleur REST des clients](captures/Capture%20d%27%C3%A9cran%202026-11-04%20184214.png)

2. **Tester les routes** : vérifier les opérations de l'API depuis Swagger / OpenAPI.

   ![Documentation OpenAPI du service client](captures/Capture%20d%27%C3%A9cran%202026-11-04%20230838.png)

3. **Créer le service bancaire** : exposer les comptes et vérifier que l'API renvoie leurs informations.

   ![Documentation de l'API des comptes](captures/Capture%20d%27%C3%A9cran%202026-11-07%20005147.png)

   <details>
   <summary>Autres captures de cette partie</summary>

   ![Capture du 4 novembre 2026 à 22 h 56](captures/Capture%20d%27%C3%A9cran%202026-11-04%20225610.png)

   ![Capture du 4 novembre 2026 à 23 h 01](captures/Capture%20d%27%C3%A9cran%202026-11-04%20230103.png)

   ![Capture du 4 novembre 2026 à 23 h 02](captures/Capture%20d%27%C3%A9cran%202026-11-04%20230249.png)

   ![Capture du 4 novembre 2026 à 23 h 03](captures/Capture%20d%27%C3%A9cran%202026-11-04%20230317.png)

   ![Capture du 6 novembre 2026 à 23 h 44](captures/Capture%20d%27%C3%A9cran%202026-11-06%20234447.png)

   ![Capture du 6 novembre 2026 à 23 h 46](captures/Capture%20d%27%C3%A9cran%202026-11-06%20234615.png)

   ![Capture du 6 novembre 2026 à 23 h 46](captures/Capture%20d%27%C3%A9cran%202026-11-06%20234636.png)

   ![Capture du 6 novembre 2026 à 23 h 47](captures/Capture%20d%27%C3%A9cran%202026-11-06%20234731.png)

   ![Capture du 6 novembre 2026 à 23 h 50](captures/Capture%20d%27%C3%A9cran%202026-11-06%20235049.png)

   ![Capture du 7 novembre 2026 à 00 h 45](captures/Capture%20d%27%C3%A9cran%202026-11-07%20004511.png)

   ![Capture du 7 novembre 2026 à 00 h 45](captures/Capture%20d%27%C3%A9cran%202026-11-07%20004525.png)

   ![Capture du 7 novembre 2026 à 00 h 52](captures/Capture%20d%27%C3%A9cran%202026-11-07%20005206.png)

   ![Capture du 7 novembre 2026 à 00 h 54](captures/Capture%20d%27%C3%A9cran%202026-11-07%20005432.png)

   ![Capture du 7 novembre 2026 à 00 h 55](captures/Capture%20d%27%C3%A9cran%202026-11-07%20005519.png)

   </details>

## Partie 2 - Découverte et communication entre services

[Voir la vidéo 2](https://www.youtube.com/watch?v=JHvxSZTWSsY)

1. **Enregistrer les services dans Eureka** : le tableau de bord permet de vérifier que les services client, bancaire et Gateway sont démarrés.

   ![Services enregistrés dans Eureka](captures/Capture%20d%27%C3%A9cran%202026-11-08%20181711.png)

2. **Configurer le Gateway** : rediriger les routes `/customers/**` et `/accounts/**` vers les services correspondants.

   ![Configuration des routes du Gateway](captures/Capture%20d%27%C3%A9cran%202026-11-08%20165108.png)

3. **Vérifier l'accès aux comptes** avec l'API exposée par le service bancaire.

   ![Réponse des comptes à travers le Gateway](captures/Capture%20d%27%C3%A9cran%202026-11-08%20185756.png)

   <details>
   <summary>Autres captures de cette partie</summary>

   ![Capture du 8 novembre 2026 à 17 h 09](captures/Capture%20d%27%C3%A9cran%202026-11-08%20170959.png)

   ![Capture du 8 novembre 2026 à 17 h 10](captures/Capture%20d%27%C3%A9cran%202026-11-08%20171029.png)

   ![Capture du 8 novembre 2026 à 17 h 14](captures/Capture%20d%27%C3%A9cran%202026-11-08%20171457.png)

   ![Capture du 8 novembre 2026 à 18 h 38](captures/Capture%20d%27%C3%A9cran%202026-11-08%20183855.png)

   ![Capture du 8 novembre 2026 à 19 h 08](captures/Capture%20d%27%C3%A9cran%202026-11-08%20190858.png)

   ![Capture du 8 novembre 2026 à 19 h 35](captures/Capture%20d%27%C3%A9cran%202026-11-08%20193516.png)

   ![Capture du 9 novembre 2026 à 16 h 28](captures/Capture%20d%27%C3%A9cran%202026-11-09%20162825.png)

   ![Capture du 9 novembre 2026 à 16 h 41](captures/Capture%20d%27%C3%A9cran%202026-11-09%20164154.png)

   </details>

## Partie 3 - Chatbot et interface Angular

[Voir la vidéo 3](https://youtu.be/wDheR7_2jkQ)

1. **Ajouter le chatbot** : le service utilise Spring AI pour répondre à une question reçue sur la route `/chat`.

   ![Contrôleur du chatbot avec ChatClient](captures/Capture%20d%27%C3%A9cran%202026-11-25%20224144.png)

2. **Tester le chatbot** en envoyant une question depuis Swagger.

   ![Test de la route /chat dans Swagger](captures/Capture%20d%27%C3%A9cran%202026-11-25%20224216.png)

3. **Afficher les comptes dans l'application Angular** sous forme de tableau.

   ![Liste des comptes dans l'interface Angular](captures/Capture%20d%27%C3%A9cran%202026-12-10%20193623.png)

4. **Demander une action en langage naturel** : le chatbot peut, par exemple, ajouter un compte bancaire et afficher le résultat.

   ![Ajout d'un compte demandé au chatbot](captures/Capture%20d%27%C3%A9cran%202026-12-10%20193757.png)

   <details>
   <summary>Autres captures de cette partie</summary>

   ![Capture du 25 novembre 2026 à 22 h 41](captures/Capture%20d%27%C3%A9cran%202026-11-25%20224155.png)

   ![Capture du 25 novembre 2026 à 22 h 44](captures/Capture%20d%27%C3%A9cran%202026-11-25%20224453.png)

   ![Capture du 25 novembre 2026 à 23 h 30](captures/Capture%20d%27%C3%A9cran%202026-11-25%20233003.png)

   ![Capture du 25 novembre 2026 à 23 h 30](captures/Capture%20d%27%C3%A9cran%202026-11-25%20233012.png)

   ![Capture du 28 novembre 2026 à 22 h 52](captures/Capture%20d%27%C3%A9cran%202026-11-28%20225222.png)

   ![Capture du 28 novembre 2026 à 22 h 58](captures/Capture%20d%27%C3%A9cran%202026-11-28%20225833.png)

   ![Capture du 28 novembre 2026 à 23 h 08](captures/Capture%20d%27%C3%A9cran%202026-11-28%20230841.png)

   ![Capture du 28 novembre 2026 à 23 h 09](captures/Capture%20d%27%C3%A9cran%202026-11-28%20230933.png)

   ![Capture du 28 novembre 2026 à 23 h 10](captures/Capture%20d%27%C3%A9cran%202026-11-28%20231019.png)

   ![Capture du 28 novembre 2026 à 23 h 15](captures/Capture%20d%27%C3%A9cran%202026-11-28%20231532.png)

   ![Capture du 28 novembre 2026 à 23 h 18](captures/Capture%20d%27%C3%A9cran%202026-11-28%20231839.png)

   ![Capture du 28 novembre 2026 à 23 h 21](captures/Capture%20d%27%C3%A9cran%202026-11-28%20232132.png)

   ![Capture du 29 novembre 2026 à 00 h 31](captures/Capture%20d%27%C3%A9cran%202026-11-29%20003103.png)

   ![Capture du 29 novembre 2026 à 01 h 15](captures/Capture%20d%27%C3%A9cran%202026-11-29%20011515.png)

   ![Capture du 6 décembre 2026 à 17 h 21](captures/Capture%20d%27%C3%A9cran%202026-12-06%20172110.png)

   ![Capture du 6 décembre 2026 à 18 h 34](captures/Capture%20d%27%C3%A9cran%202026-12-06%20183421.png)

   ![Capture du 6 décembre 2026 à 18 h 49](captures/Capture%20d%27%C3%A9cran%202026-12-06%20184916.png)

   ![Capture du 6 décembre 2026 à 19 h 24](captures/Capture%20d%27%C3%A9cran%202026-12-06%20192415.png)

   ![Capture du 8 décembre 2026 à 23 h 04](captures/Capture%20d%27%C3%A9cran%202026-12-08%20230406.png)

   ![Capture du 9 décembre 2026 à 16 h 33](captures/Capture%20d%27%C3%A9cran%202026-12-09%20163349.png)

   ![Capture du 10 décembre 2026 à 19 h 34](captures/Capture%20d%27%C3%A9cran%202026-12-10%20193449.png)

   ![Capture du 10 décembre 2026 à 19 h 36](captures/Capture%20d%27%C3%A9cran%202026-12-10%20193645.png)

   ![Capture du 10 décembre 2026 à 19 h 40](captures/Capture%20d%27%C3%A9cran%202026-12-10%20194023.png)

   ![Capture du 10 décembre 2026 à 22 h 46](captures/Capture%20d%27%C3%A9cran%202026-12-10%20224659.png)

   </details>
