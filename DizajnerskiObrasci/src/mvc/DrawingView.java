package mvc;

import javax.swing.JPanel;

public class DrawingView extends JPanel {

	DrawingModel model = new DrawingModel();

	public DrawingView() {
	}

	public void setModel() {
		this.model = model;
	}

}
