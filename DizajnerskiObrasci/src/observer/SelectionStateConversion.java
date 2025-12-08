package observer;

import java.util.ArrayList;
import java.util.List;

public class SelectionStateConversion {

	//ovde cuvam trenutno stanje selekcije, po defaultu nista nije selektovano
	private SelectionState currentState = SelectionState.selected_zero;
	
	//Lista svih objekata (GUI ili drugi delovi) koji žele da budu obavešteni o promenama stanja
    private List<SelectionStateListener> listeners = new ArrayList<>();
    
    //omogucava pomenutim objektima da budu slusaoci promene stanja
    public void addListener(SelectionStateListener listener) {
        listeners.add(listener);
    }

    // Controller poziva ovaj metod svaki put kada se promeni broj selektovanih oblika
    public void updateSelectionCount(int count) {

        SelectionState newState;

        if (count == 0) {
            newState = SelectionState.selected_zero;
        } else if (count == 1) {
            newState = SelectionState.selected_one;
        } else {
            newState = SelectionState.selected_multi;
        }
        
        // Ako se stanje promenilo → obaveštavamo slušaoce
        if (newState != currentState) {
            currentState = newState;
            notifyListeners(newState);
        }
    }

    // Obaveštava sve slušaoce da se stanje selekcije promenilo
    private void notifyListeners(SelectionState state) {
        for (SelectionStateListener listener : listeners) {
            listener.onSelectionStateChanged(state);
        }
    }
    
    

}
