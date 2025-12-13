package mvc;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Iterator;

import javax.swing.JPanel;

import geometry.Shape;

public class DrawingView extends JPanel {

	//DrawingModel model = new DrawingModel();
	private DrawingModel model;

	public DrawingView() {
		setBackground(Color.WHITE);

	}

	public void setModel(DrawingModel model) {
		this.model = model;
	}

	/*
	 * public void paint(Graphics g) {
	 * 
	 * System.out.println("VIEW SHAPES: " + model.getShapes().size());
	 * 
	 * g.setColor(Color.WHITE); g.fillRect(0, 0, getWidth(), getHeight()); //
	 * super.paint(g); Iterator<Shape> it = model.getShapes().iterator(); while
	 * (it.hasNext()) { it.next().draw(g); } }
	 */
	@Override
	protected void paintComponent(Graphics g) {
	    super.paintComponent(g);

	    Iterator<Shape> it = model.getShapes().iterator();
	    while (it.hasNext()) {
	        it.next().draw(g);
	    }
	}


	public int getSelected() 
	{
		for (int i = model.getShapes().size() - 1; i >= 0; i--) 
		{
	            if (model.getShapes().get(i).isSelected()) 
	            {
	                return i;
	            }
	    }
	        return -1;
	 }
	
	public Shape getShape(int index) 
	{
		return model.getShapes().get(index);
	}

}
