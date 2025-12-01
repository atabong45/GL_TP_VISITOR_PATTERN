package TP3.com.visitor.visitor;

import TP3.com.visitor.element.Menu;
import TP3.com.visitor.element.MenuItem;
import java.util.ArrayList;
import java.util.List;

// Visiteur pour trouver et imprimer uniquement les plats végétariens.
public class VegetarianVisitor implements IMenuVisitor {
    
    private List<MenuItem> vegetarianItems = new ArrayList<>();

    @Override
    public void visit(Menu menu) {
        // On ne fait rien de spécial pour un Menu, on le traverse juste.
    }

    @Override
    public void visit(MenuItem menuItem) {
        // Si le MenuItem est végétarien, on l'ajoute à notre liste.
        if (menuItem.isVegetarian()) {
            vegetarianItems.add(menuItem);
        }
    }

    // Méthode pour que le client récupère les résultats
    public void printResult() {
        System.out.println("\nMENU VÉGÉTARIEN\n--------------------");
        for (MenuItem item : vegetarianItems) {
            System.out.print("  " + item.getName());
            System.out.println(", " + item.getPrice() + "€ -- " + item.getDescription());
        }
        System.out.println("--------------------\n");
    }
}