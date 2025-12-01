package TP3.com.visitor.visitor;

import TP3.com.visitor.element.Menu;
import TP3.com.visitor.element.MenuItem;

// Visiteur pour calculer le prix total.
public class PriceVisitor implements IMenuVisitor {

    private double totalPrice = 0.0;

    @Override
    public void visit(Menu menu) {
        // Un menu n'a pas de prix propre, on ne fait rien.
    }

    @Override
    public void visit(MenuItem menuItem) {
        // On ajoute le prix de chaque plat au total.
        totalPrice += menuItem.getPrice();
    }
    
    public double getTotalPrice() {
        return totalPrice;
    }
}