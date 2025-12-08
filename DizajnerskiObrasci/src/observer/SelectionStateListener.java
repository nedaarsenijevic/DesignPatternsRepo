package observer;

public interface SelectionStateListener {

	//ovaj interfejs je zapravo ugovor tj svako ko zeli da reaguje kada se promeni stanje selekcije mora da implementira ovu metodu
    void onSelectionStateChanged(SelectionState state);

}
