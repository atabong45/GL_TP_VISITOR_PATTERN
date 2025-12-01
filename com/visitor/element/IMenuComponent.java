package TP3.com.visitor.element;

import TP3.com.visitor.visitor.IMenuVisitor;
import java.util.Iterator;

// Interface "Element" : L'élément visitable.
public interface IMenuComponent {
    // La méthode clé du patron Visitor. Chaque élément doit pouvoir accepter un visiteur.
    void accept(IMenuVisitor visitor);

    // Méthodes pour accéder aux données (utilisées par les visiteurs)
    String getName();
    String getDescription();
    double getPrice();
    boolean isVegetarian();

    // Méthodes de gestion pour le Composite
    void add(IMenuComponent component);
    Iterator<IMenuComponent> createIterator();
}