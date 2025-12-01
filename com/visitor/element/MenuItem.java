package TP3.com.visitor.element;

import TP3.com.visitor.visitor.IMenuVisitor;
import java.util.Iterator;
import java.util.NoSuchElementException;

// La Feuille : un plat unique. Ne peut pas avoir d'enfants.
public class MenuItem implements IMenuComponent {
    String name;
    String description;
    boolean vegetarian;
    double price;

    public MenuItem(String name, String description, boolean vegetarian, double price) {
        this.name = name;
        this.description = description;
        this.vegetarian = vegetarian;
        this.price = price;
    }

    @Override
    public void accept(IMenuVisitor visitor) {
        // C'est la première partie du "double dispatch".
        // Le MenuItem dit au visiteur : "Visite-moi, je suis un MenuItem".
        visitor.visit(this);
    }

    // --- Getters ---
    @Override public String getName() { return name; }
    @Override public String getDescription() { return description; }
    @Override public double getPrice() { return price; }
    @Override public boolean isVegetarian() { return vegetarian; }
    
    // --- Méthodes non supportées par la Feuille ---
    @Override public void add(IMenuComponent component) { throw new UnsupportedOperationException(); }
    @Override public Iterator<IMenuComponent> createIterator() {
        return new Iterator<IMenuComponent>() {
            @Override public boolean hasNext() { return false; }
            @Override public IMenuComponent next() { throw new NoSuchElementException(); }
        };
    }
}