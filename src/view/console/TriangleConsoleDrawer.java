package view.console;

import Models.Triangle;

public class TriangleConsoleDrawer {
    private Triangle triangle;

    public TriangleConsoleDrawer(Triangle triangle) {
        if (triangle == null)
            throw new IllegalArgumentException("É necessário uma instância válida de Triangle");
        this.triangle = triangle;
    }

    public void draw() {
        int h = (int) triangle.getHeight();

        for (int i = 1; i <= h; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
