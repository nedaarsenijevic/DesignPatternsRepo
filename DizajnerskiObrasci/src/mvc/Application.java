package mvc;

import javax.swing.JFrame;

import strategy.CommandLogTxtLoadStrategy;

public class Application {

	public static void main(String[] args) {

		DrawingModel model = new DrawingModel();
		DrawingFrame frame = new DrawingFrame();
		frame.getView().setModel(model);
		DrawingController controller = new DrawingController(model, frame);
		controller.setLogLoadStrategy(new CommandLogTxtLoadStrategy());
		frame.setController(controller);
		//frame.setExtendedState(JFramae.MAXIMIZED_BOTH);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

	}

}
