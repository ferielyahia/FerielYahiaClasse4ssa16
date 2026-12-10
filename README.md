Réponses aux questions 
Question 1
VehiculeResponseDTO contient l'id et le statut, alors que
VehiculeRequestDTO ne les contient pas. Pourquoi ?

VehiculeRequestDTO représente les données saisies par le client lors
de la création d'un véhicule. L'identifiant ne doit pas être fourni par
le client, car il est généré automatiquement par la base de données. Le
statut n'est pas non plus fourni : il est défini par l'application selon
la règle métier, ici DISPONIBLE.

VehiculeResponseDTO représente le véhicule enregistré et renvoyé au
client. Il contient donc son identifiant généré et son statut actuel.
Question 2
Pourquoi la conversion toDto doit-elle s'exécuter dans la méthode
@Transactional du service et pas dans le contrôleur ?

La conversion toDto accède aussi aux associations du véhicule,
notamment l'agence et les équipements. Ces associations peuvent être
chargées de manière différée (lazy loading). La conversion doit donc
être réalisée pendant que la transaction et le contexte de persistance
sont encore actifs, afin que Hibernate puisse charger ces données
correctement et éviter une LazyInitializationException.

La conversion dans le service respecte également la séparation des
responsabilités : le service gère l'accès aux données et la logique
métier, tandis que le contrôleur se limite à recevoir la requête et à
retourner la réponse.
Question 3
Pourquoi place-t-on les contraintes de validation sur le DTO de
requête plutôt que sur l'entité Vehicule ?

Le DTO de requête représente précisément les données reçues de l'API.
Les contraintes de validation portent donc sur les informations que le
client est autorisé à envoyer, avant leur traitement par le service.

L'entité Vehicule représente le modèle de persistance et peut être
utilisée dans plusieurs traitements différents. Placer les contraintes
directement sur elle couplerait les règles de validation de l'API au
modèle métier et à la base de données. Le DTO permet de définir un
contrat d'entrée adapté à la création, sans exposer ni laisser le client
renseigner des champs gérés par l'application, comme l'identifiant ou le
statut.

L'annotation @Valid sur le paramètre @RequestBody du contrôleur
déclenche la validation du DTO avant l'appel au service.