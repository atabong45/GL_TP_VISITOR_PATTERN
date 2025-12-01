package TP3.com.visitor;

import TP3.com.visitor.client.Waitress;
import TP3.com.visitor.element.*;

public class Main {
    public static void main(String[] args) {
        // Création de la même structure de menu que dans l'exemple Composite
        IMenuComponent pancakeHouseMenu = new Menu("Menu Pancake House", "Petits-déjeuners");
        IMenuComponent dinerMenu = new Menu("Menu du Diner", "Déjeuner et Diner");
        IMenuComponent dessertMenu = new Menu("Menu Desserts", "Desserts succulents");

        IMenuComponent allMenus = new Menu("MENU GÉNÉRAL", "Tous les menus combinés");

        allMenus.add(pancakeHouseMenu);
        allMenus.add(dinerMenu);
        
        pancakeHouseMenu.add(new MenuItem("Petit-déjeuner Pancake", "...", false, 2.99));
        pancakeHouseMenu.add(new MenuItem("Gaufres régulières", "...", true, 3.59));

        dinerMenu.add(new MenuItem("Burger Végétarien", "...", true, 3.99));
        dinerMenu.add(new MenuItem("Soupe du Jour", "...", false, 3.29)); // Pour le test
        
        dinerMenu.add(dessertMenu); // Ajout du sous-menu
        dessertMenu.add(new MenuItem("Tarte aux pommes", "...", true, 1.59));
        
        // La serveuse reçoit la structure complète
        Waitress waitress = new Waitress(allMenus);
        
        // Elle exécute les opérations en utilisant différents visiteurs
        waitress.printMenu();
        waitress.printVegetarianMenu();
        waitress.printTotalPrice();
    }
}