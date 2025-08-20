package view;

import Models.Square;
import Models.Rectangle;
import Models.Triangle;
import Models.Circle;

import view.console.SquareConsoleDrawer;
import view.console.RectangleConsoleDrawer;
import view.console.TriangleConsoleDrawer;
import view.console.CircleConsoleDrawer;

public class Main {

    public static void main(String[] args) {
        // Quadrado
        Square mySquare = new Square(5, "Quadrado");
        System.out.printf("%s, área: %.2f\n", mySquare.getDescription(), mySquare.calculateArea());
        System.out.println("Desenho: ");
        SquareConsoleDrawer squareDrawer = new SquareConsoleDrawer(mySquare);
        squareDrawer.draw();

        mySquare.setSide(8);
        System.out.printf("%s (lado alterado), área: %.2f\n", mySquare.getDescription(), mySquare.calculateArea());
        System.out.println("Desenho: ");
        squareDrawer.draw();

        System.out.println("\n====================");

        //Retângulo
        Rectangle myRectangle = new Rectangle("Retangulo", 10, 4);
        System.out.printf("%s, área: %.2f\n", myRectangle.getDescription(), myRectangle.calculateArea());
        System.out.println("Desenho: ");
        RectangleConsoleDrawer rectangleDrawer = new RectangleConsoleDrawer(myRectangle);
        rectangleDrawer.draw();

        System.out.println("\n====================");

        // Triângulo
        Triangle myTriangle = new Triangle(6, 6, "Triangulo");
        System.out.printf("%s, área: %.2f\n", myTriangle.getDescription(), myTriangle.calculateArea());
        System.out.println("Desenho: ");
        TriangleConsoleDrawer triangleDrawer = new TriangleConsoleDrawer(myTriangle);
        triangleDrawer.draw();

        System.out.println("\n====================");

        //Círculo
        Circle myCircle = new Circle(50, "Circulo");
        System.out.printf("%s, área: %.2f\n", myCircle.getDescription(), myCircle.calculateArea());
        System.out.println("Desenho: ");
        CircleConsoleDrawer circleDrawer = new CircleConsoleDrawer(myCircle);
        circleDrawer.draw();
    }
}
