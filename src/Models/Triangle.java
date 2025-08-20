package Models;

public class Triangle {
	 private double base;
	    private double height;
	    private String description;

	    public Triangle(double base, double height, String description) {
	        validateBase(base);
	        validateHeight(height);
	        this.base = base;
	        this.height = height;
	        this.description = description;
	    }

	    public double calculateArea() {
	        return (base * height) / 2;
	    }

	    public double getBase() {
	        return base;
	    }

	    public double getHeight() {
	        return height;
	    }

	    public String getDescription() {
	        return description;
	    }

	    public void setBase(double base) {
	        validateBase(base);
	        this.base = base;
	    }

	    public void setHeight(double height) {
	        validateHeight(height);
	        this.height = height;
	    }

	    private void validateBase(double base) {
	        if (base <= 0)
	            throw new IllegalArgumentException("É necessário que a base seja maior que 0");
	    }

	    private void validateHeight(double height) {
	        if (height <= 0)
	            throw new IllegalArgumentException("É necessário que a altura seja maior que 0");
	    }

}
