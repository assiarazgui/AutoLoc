# Notes — Atelier 5 : API REST, Postman et Swagger

## A. Endpoints

Le préfixe `/api` vient de `server.servlet.context-path`. Port local : 8081.

Les entités sont validées par `@Valid` (Bean Validation) : une donnée invalide renvoie 400 avec le détail par champ (`erreurs`). Les DTO et mappers MapStruct (`web/dto`, `mapper`) sont utilisés par l'endpoint d'affectation véhicule → agence. La configuration Swagger (`OpenApiConfig`, un groupe par contrôleur) se trouve dans le package `config`.

| Contrôleur | Verbe et route | Service appelé | Succès | Erreurs |
| :--- | :--- | :--- | :--- | :--- |
| AgenceController | GET /api/agences | findAll() | 200 | — |
| AgenceController | GET /api/agences/{id} | findById(id) | 200 | 404 |
| AgenceController | POST /api/agences | create(x) | 201 | 400 |
| AgenceController | PUT /api/agences/{id} | update(id, x) | 200 | 404, 400 |
| AgenceController | DELETE /api/agences/{id} | deleteById(id) | 204 | 404 |
| EmployeController | GET /api/employes | findAll() | 200 | — |
| EmployeController | GET /api/employes/{id} | findById(id) | 200 | 404 |
| EmployeController | POST /api/employes | create(x) | 201 | 400 |
| EmployeController | PUT /api/employes/{id} | update(id, x) | 200 | 404, 400 |
| EmployeController | DELETE /api/employes/{id} | deleteById(id) | 204 | 404 |
| VehiculeController | GET /api/vehicules | findAll() | 200 | — |
| VehiculeController | GET /api/vehicules/{id} | findById(id) | 200 | 404 |
| VehiculeController | POST /api/vehicules | create(x) | 201 | 400 |
| VehiculeController | PUT /api/vehicules/{id} | update(id, x) | 200 | 404, 400 |
| VehiculeController | DELETE /api/vehicules/{id} | deleteById(id) | 204 | 404 |
| VehiculeController | PUT /api/vehicules/{idAgence}/affecterVehicule/{idVehicule} | affecterVehiculeAgence(idVehicule, idAgence) | 200 (VehiculeDTO) | 404, 400 |
| EquipementController | GET /api/equipements | findAll() | 200 | — |
| EquipementController | GET /api/equipements/{id} | findById(id) | 200 | 404 |
| EquipementController | POST /api/equipements | create(x) | 201 | 400 |
| EquipementController | PUT /api/equipements/{id} | update(id, x) | 200 | 404, 400 |
| EquipementController | DELETE /api/equipements/{id} | deleteById(id) | 204 | 404 |
| ClientController | GET /api/clients | findAll() | 200 | — |
| ClientController | GET /api/clients/{id} | findById(id) | 200 | 404 |
| ClientController | POST /api/clients | create(x) | 201 | 400 |
| ClientController | PUT /api/clients/{id} | update(id, x) | 200 | 404, 400 |
| ClientController | DELETE /api/clients/{id} | deleteById(id) | 204 | 404 |
| ReservationController | GET /api/reservations | findAll() | 200 | — |
| ReservationController | GET /api/reservations/{id} | findById(id) | 200 | 404 |
| ReservationController | POST /api/reservations | create(x) | 201 | 400 |
| ReservationController | PUT /api/reservations/{id} | update(id, x) | 200 | 404, 400 |
| ReservationController | DELETE /api/reservations/{id} | deleteById(id) | 204 | 404 |
| ContratController | GET /api/contrats | findAll() | 200 | — |
| ContratController | GET /api/contrats/{id} | findById(id) | 200 | 404 |
| ContratController | POST /api/contrats | create(x) | 201 | 400 |
| ContratController | PUT /api/contrats/{id} | update(id, x) | 200 | 404, 400 |
| ContratController | DELETE /api/contrats/{id} | deleteById(id) | 204 | 404 |
| MaintenanceController | GET /api/maintenances | findAll() | 200 | — |
| MaintenanceController | GET /api/maintenances/{id} | findById(id) | 200 | 404 |
| MaintenanceController | POST /api/maintenances | create(x) | 201 | 400 |
| MaintenanceController | PUT /api/maintenances/{id} | update(id, x) | 200 | 404, 400 |
| MaintenanceController | DELETE /api/maintenances/{id} | deleteById(id) | 204 | 404 |
| PaiementController | GET /api/paiements | findAll() | 200 | — |
| PaiementController | GET /api/paiements/{id} | findById(id) | 200 | 404 |
| PaiementController | POST /api/paiements | (aucun) | — | 405 |

## B. Annotations Jackson

| Association | Annotation | Justification |
| :--- | :--- | :--- |
| `Contrat.paiements` / `Paiement.contrat` | `@JsonManagedReference("contrat-paiements")` / `@JsonBackReference("contrat-paiements")` | Composition : les paiements se créent dans le JSON de leur contrat (cascade ALL). |
| `Agence.vehicules`, `Agence.employes` | `@JsonIgnore` | Côté inverse ; le véhicule ou l'employé désigne son agence par `{"agence": {"idAgence": 1}}`. |
| `Client.reservations` | `@JsonIgnore` | Côté inverse de `Reservation.client`. |
| `Vehicule.maintenances` | `@JsonIgnore` | Côté inverse de `Maintenance.vehicule`. |
| `Equipement.vehicules` | `@JsonIgnore` | Côté inverse du `ManyToMany`. |
| `Reservation.contrat` | `@JsonIgnore` | Côté inverse du `OneToOne`. |

Différence entre `@JsonBackReference` et `@JsonIgnore` : *(à compléter avec vos mots)*.

## C. Postman et Swagger

*(Ce que chacun apporte, avec un exemple concret rencontré dans l'atelier. Insérez vos captures ici.)*

```
![GET contrats](img/get-contrats.png)
![404 contrat inexistant](img/get-contrat-404.png)
![POST contrat avec paiements](img/post-contrat-paiements.png)
![Tests PASS](img/tests-pass.png)
![Swagger UI](img/swagger-ui.png)
```

Collection importable : `docs/postman/AutoLoc.postman_collection.json` (environnement : `local.postman_environment.json`).

## D. Anomalies SonarQube

| Règle | Explication | Correction |
| :--- | :--- | :--- |
| *(à compléter)* | | |
| *(à compléter)* | | |

## E. Questions

1. *(DispatcherServlet, HandlerMapping)*
2. *(couplage par interface)*
3. *(201, 204, 404)*
4. *(Paiement en lecture seule, 405)*
5. *(risques d'exposer les entités ; Managed/Back reference vs JsonIgnore)*
