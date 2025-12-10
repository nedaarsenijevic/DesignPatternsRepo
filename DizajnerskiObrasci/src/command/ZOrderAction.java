package command;

public enum ZOrderAction {
	
	TO_FRONT("TO_FRONT"),
    TO_BACK("TO_BACK"),
    BRING_TO_FRONT("BRING_TO_FRONT"),
    BRING_TO_BACK("BRING_TO_BACK");

    private String actionName;

    ZOrderAction(String actionName) {
        this.actionName = actionName;
    }

    public String getActionName() {
        return actionName;
    }

}
