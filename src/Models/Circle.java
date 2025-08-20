package Models;

public class Circle {
	private double radius;
    private String description;

    public Circle(double radius, String description) {
        validateRadius(radius);
        this.radius = radius;
        this.description = description;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public double getRadius() {
        return radius;
    }

    public String getDescription() {
        return description;
    }

    public void setRadius(double radius) {
        validateRadius(radius);
        this.radius = radius;
    }

    private void validateRadius(double radius) {
        if (radius <= 0)
            throw new IllegalArgumentException("É necessário que o raio seja maior que 0");
    }
}


