# Notes — Atelier 3 : couche Repository (Spring Data JPA)

## 1. Choix des interfaces

Les neuf repositories sont dans `tn.esprit.autoloc.repository`, préfixés par `I`, et étendent tous `JpaRepository<Entité, Long>`.

| Interface | Étend | Justification |
| :--- | :--- | :--- |
| `IContratRepository` | `JpaRepository<Contrat, Long>` | CRUD complet, `findAll` renvoie une `List`, tri/pagination et `saveAndFlush` disponibles. |
| `IPaiementRepository` | `JpaRepository<Paiement, Long>` | Créé pour **lire** les paiements. Création et suppression passent par le `Contrat` (cascade ALL + orphanRemoval). |
| `IAgenceRepository` | `JpaRepository<Agence, Long>` | Même choix que les autres : un seul modèle pour tout le projet. |
| `IEmployeRepository` | `JpaRepository<Employe, Long>` | Idem. |
| `IVehiculeRepository` | `JpaRepository<Vehicule, Long>` | Idem. |
| `IEquipementRepository` | `JpaRepository<Equipement, Long>` | Idem. |
| `IClientRepository` | `JpaRepository<Client, Long>` | Idem. |
| `IReservationRepository` | `JpaRepository<Reservation, Long>` | Idem. |
| `IMaintenanceRepository` | `JpaRepository<Maintenance, Long>` | Idem. |

Pourquoi `JpaRepository` plutôt que `CrudRepository` : les méthodes qui renvoient plusieurs entités retournent une `List` (et non un `Iterable`), et on dispose du tri, de la pagination et de `flush`/`saveAndFlush`.

Précaution : les suppressions en lot (`deleteAllInBatch`, `deleteAllByIdInBatch`) contournent le contexte de persistance. La cascade et l'`orphanRemoval` ne s'appliquent pas : à ne pas utiliser sur `Contrat` (paiements orphelins ou erreur de clé étrangère).

## 2. Anomalies relevées et corrigées

> Anomalies repérées lors d'une relecture du code. À confirmer / compléter avec le panneau SonarQube for IDE (règle exacte affichée par le plugin).

| Anomalie | Explication | Correction apportée |
| :--- | :--- | :--- |
| `@Repository` sur les interfaces repository | Annotation redondante : Spring Data crée le proxy sans elle. | Annotation et import supprimés dans les 8 interfaces. |
| Implémentations de services dans le mauvais package | Les classes de `service/impl/` déclaraient `package tn.esprit.autoloc.service` (et `PaiementServiceImpl` n'avait aucun package). | Package `tn.esprit.autoloc.service.impl` partout, imports des interfaces ajoutés. |
| Nommage incohérent dans `Employe` | Champ `post` avec accesseurs écrits à la main `getPoste`/`setPoste`. | Champ renommé `poste`, accesseurs manuels supprimés (générés par Lombok). |
| Commentaires parasites et lignes vides inutiles | Commentaires de travail (« Ajouté pour correspondre au service », « Ajout du champ manquant »…). | Supprimés dans `Vehicule`, `Maintenance`, `Equipement`. |
| `pom.xml` : balise `<n>` | Balise inconnue, à la place de `<name>`. | Remplacée par `<name>`. |
