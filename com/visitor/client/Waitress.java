package TP3.com.visitor.client;

import TP3.com.visitor.element.IMenuComponent;
import TP3.com.visitor.visitor.PriceVisitor;
import TP3.com.visitor.visitor.PrintVisitor;
import TP3.com.visitor.visitor.VegetarianVisitor;

public class Waitress {
    IMenuComponent allMenus;

    public Waitress(IMenuComponent allMenus) {
        this.allMenus = allMenus;
    }

    public void printMenu() {
        System.out.println("--- IMPRESSION COMPLÈTE DU MENU ---");
        // 1. Créer le visiteur approprié
        PrintVisitor printVisitor = new PrintVisitor();
        // 2. Lancer la visite depuis la racine de la structure
        allMenus.accept(printVisitor);
    }

    public void printVegetarianMenu() {
        VegetarianVisitor vegVisitor = new VegetarianVisitor();
        allMenus.accept(vegVisitor);
        // 3. Demander au visiteur de présenter ses résultats
        vegVisitor.printResult();
    }

    public void printTotalPrice() {
        PriceVisitor priceVisitor = new PriceVisitor();
        allMenus.accept(priceVisitor);
        System.out.println("--- PRIX TOTAL DE TOUS LES PLATS ---");
        System.out.println("Total : " + priceVisitor.getTotalPrice() + "€");
        System.out.println("------------------------------------");
    }

}
