package TP3.com.visitor.visitor;

import TP3.com.visitor.element.Menu;
import TP3.com.visitor.element.MenuItem;

// Visiteur pour imprimer la structure complète.
public class PrintVisitor implements IMenuVisitor {
    @Override
    public void visit(Menu menu) {
        // Opération spécifique pour un Menu : imprimer son titre.
        System.out.print("\n" + menu.getName());
        System.out.println(", " + menu.getDescription());
        System.out.println("------------------------------------");
    }

    @Override
    public void visit(MenuItem menuItem) {
        // Opération spécifique pour un MenuItem : imprimer ses détails.
        System.out.print("  " + menuItem.getName());
        if (menuItem.isVegetarian()) {
            System.out.print(" (v)");
        }
        System.out.println(", " + menuItem.getPrice() + "€");
        System.out.println("     -- " + menuItem.getDescription());
    }
}