package view.console;

import Models.Rectangle;


public class RectangleConsoleDrawer {
	private Rectangle rectangle;
	
	public RectangleConsoleDrawer(Rectangle rectangle) {
		if(rectangle == null)
			throw new IllegalArgumentException("É necessario uma instacia valida da rectangle");
		this.rectangle = rectangle;
	}
	
	 public void draw() {
		 for(int i=0; i < rectangle.getHeight(); i++) {
			 for(int j=0; j< rectangle.getWidth(); j++ ) {
				 System.out.print("* ");
			 }
			 System.out.println();
		 }
	 }

}
