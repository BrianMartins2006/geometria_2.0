package view.console;

import Models.Circle;

public class CircleConsoleDrawer {
    private Circle circle;

    public CircleConsoleDrawer(Circle circle) {
        if (circle == null)
            throw new IllegalArgumentException("É necessário uma instância válida de Circle");
        this.circle = circle;
    }

    public void draw() {
        int radius = (int) circle.getRadius();

        for (int i = -radius; i <= radius; i++) {
            for (int j = -radius; j <= radius; j++) {
                if (j * j + i * i <= radius * radius) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
