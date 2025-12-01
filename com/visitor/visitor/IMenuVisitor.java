package TP3.com.visitor.visitor;

import TP3.com.visitor.element.Menu;
import TP3.com.visitor.element.MenuItem;

// L'interface "Visitor". Elle doit définir une méthode visit() pour chaque
// type de "ConcreteElement" qu'elle peut visiter.
public interface IMenuVisitor {
    void visit(Menu menu);
    void visit(MenuItem menuItem);
}