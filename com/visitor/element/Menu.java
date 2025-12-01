package TP3.com.visitor.element;

import TP3.com.visitor.visitor.IMenuVisitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Le Composite : un menu qui contient d'autres composants.
public class Menu implements IMenuComponent {
    List<IMenuComponent> menuComponents = new ArrayList<>();
    String name;
    String description;

    public Menu(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public void accept(IMenuVisitor visitor) {
        // Le Menu dit au visiteur : "Visite-moi, je suis un Menu".
        visitor.visit(this);

        // Ensuite, le Menu demande à chacun de ses enfants d'accepter le même visiteur.
        // C'est ce qui permet de parcourir tout l'arbre.
        Iterator<IMenuComponent> iterator = menuComponents.iterator();
        while (iterator.hasNext()) {
            IMenuComponent component = iterator.next();
            component.accept(visitor);
        }
    }
    
    @Override public void add(IMenuComponent component) { menuComponents.add(component); }
    @Override public Iterator<IMenuComponent> createIterator() { return menuComponents.iterator(); }
    
    // --- Getters ---
    @Override public String getName() { return name; }
    @Override public String getDescription() { return description; }
    
    // --- Méthodes non pertinentes pour un Menu ---
    @Override public double getPrice() { throw new UnsupportedOperationException(); }
    @Override public boolean isVegetarian() { throw new UnsupportedOperationException(); }
}