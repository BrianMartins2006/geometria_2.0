package Models;

public class Square {
	private double side;
	private String description;
	
	public Square(double side, String description) {
		validateSide(side);
	    this.side = side;
	    this.description = description;
	}
	
	public double calculateArea() {
	    return side * side;
	}
	
	 public double getSide() {
		 return side;
	 }
	 
	 public String getDescription() {
		 return description;
	 }
	 
	 public void setSide(double side) {
		 validateSide(side);
		 this.side = side;
		 
	 }
	 
	 private void validateSide(double side) {
		 if(side <= 0)
				throw new IllegalArgumentException("É necessario que o lado seja maior que 0 ");
	 }

	}


