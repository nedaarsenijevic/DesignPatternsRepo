package observer;

import javax.swing.JButton;

import mvc.DrawingFrame;

public class SelectionButtonsObserver implements SelectionStateListener {

	//private DrawingFrame frame;
	private JButton dltBtn;
	private JButton mdfBtn;
	
	 public SelectionButtonsObserver(DrawingFrame frame) {
	        this.dltBtn = frame.getBtnDelete();
	        this.mdfBtn = frame.getBtnModify();
    }
	 
	 private void applyState(boolean deleteEnabled, boolean modifyEnabled) {
	        dltBtn.setEnabled(deleteEnabled);
	        mdfBtn.setEnabled(modifyEnabled);
	    }

	@Override
	public void onSelectionStateChanged(SelectionState state) {
		// TODO Auto-generated method stub
		
		switch(state)
		{
		case selected_zero:
			applyState(false, false);
			break;
			
		case selected_one:
            applyState(true, true);
			break;
			
		case selected_multi:
            applyState(true, false);
			break;
		}
		
	}
	


	
}
