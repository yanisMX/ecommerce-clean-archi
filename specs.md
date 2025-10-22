# CRUD Produit

## Règles métier globales

--> prix > 0
--> prix < 30000
--> prix promo > prix
--> titre et description > 2
--> titre < 100
--> description < 500
--> stock > 0


## US-1: Créer un produit

En tant qu'admin,
Je veux pouvoir créer un produit,
Afin de le mettre en vente

### Scénario 1 : création réussie

Étant donné qu'il n'y a pas de produit enregistré
Quand je créé un produit avec un prix de 500, un titre de "Lampe",
une description de "Lampe de chevet" et un stock de 20
Alors le produit doit être créé avec succès.

### Scénario 2 : création échouée - prix invalide

Étant donné qu'il n'y a pas de produit enregistré
Quand je créé un produit avec un prix de 0, un titre de "Lampe",
une description de "Lampe de chevet" et un stock de 20
Alors une erreur doit être levée : "Le prix doit être supérieur à 0"

### Scénario 3 : création échouée - titre trop court

Étant donné qu'il n'y a pas de produit enregistré
Quand je créé un produit avec un prix de 500, un titre de "L",
une description de "Lampe de chevet" et un stock de 20
Alors une erreur doit être levée : "Le titre doit faire au minimum 3 caractères"

### Scénario 4 : création échouée - stock invalide

Étant donné qu'il n'y a pas de produit enregistré
Quand je créé un produit avec un prix de 500, un titre de "Lampe",
une description de "Lampe de chevet" et un stock de 0
Alors une erreur doit être levée : "Le stock doit être supérieur à 0"

---

## US-3: Lister tous les produits

En tant qu'utilisateur,
Je veux pouvoir consulter tous les produits disponibles,
Afin de parcourir le catalogue

### Scénario 1 : liste vide

Étant donné qu'il n'y a aucun produit enregistré
Quand je demande la liste de tous les produits
Alors je dois recevoir une liste vide

### Scénario 2 : liste avec produits

Étant donné qu'il y a 3 produits enregistrés
Quand je demande la liste de tous les produits
Alors je dois recevoir une liste contenant les 3 produits avec tous leurs détails

---

## US-4: Récupérer les détails d'un produit

En tant qu'utilisateur,
Je veux pouvoir consulter les détails d'un produit spécifique,
Afin d'en connaître toutes les caractéristiques

### Scénario 1 : produit trouvé

Étant donné qu'un produit avec l'id "1" existe
Quand je demande les détails du produit avec l'id "1"
Alors je dois recevoir le produit avec tous ses détails

### Scénario 2 : produit non trouvé

Étant donné qu'aucun produit avec l'id "999" n'existe
Quand je demande les détails du produit avec l'id "999"
Alors une erreur doit être levée : "Produit non trouvé"

---

## US-5: Modifier un produit

En tant qu'admin,
Je veux pouvoir modifier les détails d'un produit,
Afin de maintenir le catalogue à jour

### Scénario 1 : modification réussie

Étant donné qu'un produit avec l'id "1" existe avec un prix de 500
Quand je modifie ce produit avec un nouveau prix de 600
Alors le produit doit être modifié avec le nouveau prix

### Scénario 2 : modification échouée - produit inexistant

Étant donné qu'aucun produit avec l'id "999" n'existe
Quand je tente de modifier le produit avec l'id "999"
Alors une erreur doit être levée : "Produit non trouvé"

### Scénario 3 : modification échouée - données invalides

Étant donné qu'un produit avec l'id "1" existe
Quand je tente de modifier ce produit avec un prix de 35000
Alors une erreur doit être levée : "Le prix doit être inférieur à 30000"

### Scénario 4 : modification partielle

Étant donné qu'un produit avec l'id "1" existe
Quand je modifie uniquement le titre du produit à "Lampe LED"
Alors le produit doit être modifié avec le nouveau titre, les autres champs restant inchangés

---

## US-6: Supprimer un produit

En tant qu'admin,
Je veux pouvoir supprimer un produit du catalogue,
Afin de retirer les articles non disponibles

### Scénario 1 : suppression réussie

Étant donné qu'un produit avec l'id "1" existe
Quand je supprime le produit avec l'id "1"
Alors le produit doit être supprimé de la base de données

### Scénario 2 : suppression échouée - produit inexistant

Étant donné qu'aucun produit avec l'id "999" n'existe
Quand je tente de supprimer le produit avec l'id "999"
Alors une erreur doit être levée : "Produit non trouvé"

### Scénario 3 : vérification de la suppression

Étant donné qu'un produit avec l'id "1" a été supprimé
Quand je demande les détails du produit avec l'id "1"
Alors une erreur doit être levée : "Produit non trouvé"