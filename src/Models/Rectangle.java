package Models;

public class Rectangle {
    private double height;
    private double width;
    private String description;

    public Rectangle(String description, double width, double height) {
        validateWidth(width);
        validateHeight(height);

        this.description = description;
        this.height = height;
        this.width = width;
    }

    public double calculateArea() {
        return height * width;
    }

    public String getDescription() {
        return description;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public void setHeight(double height) {
        validateHeight(height);
        this.height = height;
    }

    public void setWidth(double width) {
        validateWidth(width);
        this.width = width;
    }

    private void validateWidth(double width) {
        if (width <= 0)
            throw new IllegalArgumentException("É necessario que a base e altura sejam maiores que 0 ");
    }

    private void validateHeight(double height) {
        if (height <= 0)
            throw new IllegalArgumentException("É necessario que a base e altura sejam maiores que 0 ");
    }
}
