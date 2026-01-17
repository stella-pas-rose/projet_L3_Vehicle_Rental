# Projet COO - Location de véhicules 
### Binôme:  Mille Stella-Rose, Frattini Jules

## Présentation du projet

Le projet simule un système de location de différents vehicules (ici nous avons décidé d'implémenter des vélos, mais il est possible d'ajouter des trotinnettes par exemple), 
mais s'occupe aussi de la gestion d'événemment tel que des redistributions, des opérations de maintenance, des mises hors services et la gestion d'utilisateurs. 

## HowTo

### Récupérer les sources depuis le dépot :

**SSH:**
    
    `git clone git@gitlab-etu.fil.univ-lille.fr:jules.frattini.etu/mille_frattini_coo.git`

**HTTPS:**
    
    `git clone https://gitlab-etu.fil.univ-lille.fr/jules.frattini.etu/mille_frattini_coo.git`

### Générer la documentation : 
    `make doc`
Cette commande permet de générer la java doc, elle seras alors trouvable dans le dossiers `docs/index.html`.

### Compiler et éxécuter les sources :
    `make cls`
compile et éxécute les sources localisés dans le dossier `src`, les .class sont ensuite trouvable dans le dossier `classes/src`.

### Compiler et éxécuter les test :
    `make tests` (Générer les test)
Permet de générer les tests du dossier `test`, les .class sont trouvable dans le dossiers `classes/test`.
    
    `make runtest` (Run les test)
Lance tout les tests compiler et affiche leurs résulatas.

### Générer et éxécuter l'archive .jar :
    
    `make simulation`
Crée l'archive 'Simulation.jar' à la racine.
    
    `java -jar Simulation.jar [nombre de station] [nombre de véhicule] [nombre de customer] [nombre de thief] [nombre de maintener]`
Lance l'archive, il est possible d'arrêter la simulation en cours en entrant **"Stop"**, ou de continuer à itêrer dessus en appuyant sur **Entrée**. 

## Présentation du code

Pour le code, nous avons essayé de prendre une approche avec le plus de design pattern possible, afin de permettre une gestion facile et pratique pour le rajout de fonctionalités.
Tout d'abord, 

* **ControlCenter** : Il est représenté comme un **singleton**, permettant d'y accéder plus facilement, et d'en créer une seule instance.
Ce ControlCenter a plusieurs attributs, dont un qui est la **strategy** donnée pour le redistribute. Nous avons donc mis en place une strategy afin de pouvoir la changer si on le souhaite.

* **Station** : Nous avons mis en place une approche objet , en donnant le plus de taches aux autres objets et de ne pas avoir de dépendance. 
Ainsi, toutes les stations prennent en attribut une liste de Vehicule, ceux ci pouvant être des vélos comme d'autres véhicules qu'on pourra rajouter.

* **Vehicle** : Comme dit précédemment, nous avons utilisé une sous classe de Vehicle afin de faire nos vélos, et la création de nouveaux véhicules se fait aisaiment. 
Nous avons également mis des **décorateurs**, afin de pouvoir décorer les vélos, et changer leur prix en même temps. Ceux ci restent de la classe Vehicle, et permet donc une utilisation facile.
De plus, les véhicules disposent d'un **State** qui peut varier de Available, HS, ou Rented, et change a chaque fois qu'on utilise un vélo. Ainsi on évite un code rempli de if, et la distinction entre les différents state se fait facilement. Ces state peuvent être implémentés par d'autres véhicules afin d'avoir le moins de changement possible.

* **Action** : Pour les actions, nous avons créé des customer ayant chacun leur attributs, ainsi qu'une strategy étant leurs actions. Tous font leur action sur les mêmes objets, permettant de facilement implémenter de nouvelles fonctionalités / types de clients.

Dans la simulation nous avons créé des éléments de type SimulationElement, qui permettent de facilement installer des nouveaux fonctionnement pour la simulation (Vélos volable après 2 tour, réparation qui prends un certain nombre de tours, etc...).

La simulation créée un nombre de stations donnés, un nombre de vélos donnés, et de même pour les customer, thief, maintener.
A Chaque itération, tout les customers ont une chance sur deux de faire une action, et les voleurs volent à la première occasion. Les Maintener, réparent le premier vélo qu'ils trouvent si il est cassé.
Des fonctionnements pourraient facilement être rajoutés, notament grace au SimulationElement mis en place.

Récapitulatif des Design Patterns utilisés:
* **Singleton** : Ce design patern nous as permit la création d'un einstance unique pour le ControlCenter. 
* **Strategy** : Il nous permet de choisir la méthode de reditribution (par exemple si on voudrait une aléatoire ou selon la popularité d'une station), et permet ausii de définir différent comportements selon le type d'utilisateur.
* **State** : Permet de gérer les différents étas du véhicules (Available, HS, Rent).
* **Decorator** : Ajoute la possibilité d'ajouter des attributs au véhicule et d'en modifier le prix en conséquence. 

![UML](./UML/uml.svg)
*UML du projet de location de vélo (il est possible de le voir en grand en cliquant dessus)*
