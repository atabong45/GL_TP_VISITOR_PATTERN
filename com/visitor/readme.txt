================================================================
=        README : Projet Menu de Restaurant avec Visitor       =
================================================================

Ce document explique le fonctionnement du patron de conception (Design Pattern) "Visitor"
et son application dans ce projet de gestion de menus de restaurant.

-------------------------------------------------
1. Le Patron de Conception Visitor - Fonctionnement Général
-------------------------------------------------

Le patron Visitor est un patron de conception comportemental. Son objectif principal
est de permettre d'ajouter de nouvelles opérations à une structure d'objets existante
SANS modifier les classes de ces objets.

**Le Problème qu'il résout :**

Imaginez que vous avez une structure complexe d'objets, comme notre arbre de Menus et de
MenuItems (plats). Initialement, vous avez besoin de l'imprimer (`print()`). Plus tard,
vous voulez ajouter une fonction pour calculer le total des calories, puis une autre
pour vérifier les allergènes, puis une pour calculer le prix total.

Avec un patron Composite simple, chaque nouvelle fonctionnalité vous obligerait à
modifier l'interface de base (`MenuComponent`) et toutes les classes qui en héritent.
C'est fastidieux, risqué, et cela viole le Principe Ouvert/Fermé (une classe doit être
ouverte à l'extension, mais fermée à la modification).

**La Solution du Visitor :**

Le Visitor externalise les opérations. Au lieu de mettre les opérations DANS les objets,
on les met dans des classes séparées appelées "Visiteurs".

Les acteurs clés sont :

*   **Element (Élément) :** L'interface de base de notre structure (ex: `IMenuComponent`).
    Elle possède une méthode cruciale : `accept(visitor)`.

*   **ConcreteElement (Élément Concret) :** Les classes qui implémentent l'Élément
    (ex: `Menu` et `MenuItem`). Leur rôle dans `accept()` est de dire au visiteur
    quel type d'objet elles sont.

*   **Visitor (Visiteur) :** Une interface qui déclare une méthode `visit()` pour CHAQUE
    type de `ConcreteElement` (ex: `visit(Menu menu)`, `visit(MenuItem menuItem)`).

*   **ConcreteVisitor (Visiteur Concret) :** Une classe qui implémente l'interface Visitor.
    C'est ici que la logique d'une opération est réellement codée (ex: `PrintVisitor`,
    `PriceVisitor`).

**Le Mécanisme Magique : Le "Double Dispatch"**

Le fonctionnement repose sur une technique appelée "double dispatch" qui se déroule en deux temps :

1.  Le client lance l'opération : `element.accept(visitor)`. Le premier "dispatch"
    a lieu : le programme choisit la bonne méthode `accept()` en fonction du type
    réel de `element` (`Menu` ou `MenuItem`).

2.  À l'intérieur de `accept()`, l'élément appelle le visiteur en se passant lui-même
    en argument : `visitor.visit(this)`. Le deuxième "dispatch" a lieu : le programme
    choisit la bonne méthode `visit()` surchargée en fonction du type de `this`
    (maintenant connu comme étant `Menu` ou `MenuItem`).

Ce mécanisme permet d'exécuter la bonne opération sur le bon type d'objet, sans
jamais avoir à écrire des `if (element instanceof ...)` dans notre code.

-------------------------------------------------
2. Explication du Diagramme UML du Projet
-------------------------------------------------

Notre diagramme PlantUML est divisé en trois packages logiques qui correspondent aux
rôles du patron Visitor.

**Package `com.visitor.element` (La Structure)**

*   **`IMenuComponent` (Element) :** C'est l'interface commune à toute notre structure.
    Elle définit le contrat `accept(IMenuVisitor visitor)` que tous les composants
    doivent respecter.

*   **`MenuItem` (ConcreteElement) :** C'est une "feuille" de notre arbre. Sa méthode
    `accept()` appelle simplement `visitor.visit(this)`, informant le visiteur qu'il
    est en train de traiter un `MenuItem`.

*   **`Menu` (ConcreteElement / Composite) :** C'est un "nœud" qui peut contenir d'autres
    composants. Sa méthode `accept()` est récursive :
    1. Elle appelle d'abord `visitor.visit(this)` pour se faire traiter elle-même.
    2. Ensuite, elle parcourt tous ses enfants (`children`) et appelle `child.accept(visitor)`
       sur chacun d'eux. C'est ce qui permet au visiteur de parcourir tout l'arbre.

**Package `com.visitor.visitor` (Les Opérations)**

*   **`IMenuVisitor` (Visitor) :** Notre interface pour toutes les opérations. Elle déclare
    deux méthodes : `visit(Menu menu)` et `visit(MenuItem menuItem)`. Toute nouvelle
    opération devra implémenter cette interface.

*   **`PrintVisitor`, `VegetarianVisitor`, `PriceVisitor` (ConcreteVisitors) :**
    Chaque classe représente une opération distincte.
    - `PrintVisitor` implémente la logique d'affichage dans ses deux méthodes `visit`.
    - `VegetarianVisitor` ne s'intéresse qu'aux `MenuItem`. Sa méthode `visit(MenuItem)`
      contient un test pour voir si le plat est végétarien. Sa méthode `visit(Menu)`
      est vide car il n'y a rien à faire de spécial pour un `Menu`.
    - `PriceVisitor` fait de même, accumulant le prix uniquement lorsqu'il visite un
      `MenuItem`.

**Package `com.visitor.client` (L'Utilisateur)**

*   **`Waitress` (Client) :** La serveuse est le client de la structure. Elle ne connaît
    que l'interface `IMenuComponent`.
    - Pour exécuter une opération, elle instancie le visiteur concret correspondant
      (ex: `new PrintVisitor()`).
    - Puis, elle lance le processus de visite en appelant la méthode `accept()` sur
      la racine de la structure de menu (`allMenus.accept(printVisitor)`).
    - La structure et le visiteur s'occupent du reste.