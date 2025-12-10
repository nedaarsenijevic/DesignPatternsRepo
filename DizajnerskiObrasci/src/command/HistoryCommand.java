package command;

import java.util.Stack;

public class HistoryCommand {

	private Stack<Command> undoStack = new Stack<>();
    private Stack<Command> redoStack = new Stack<>();
    
	/*
	 * public void executeCmd(Command cmd) { //cmd.execute(); undoStack.push(cmd);
	 * redoStack.clear(); // posle nove komande više nema redo istorije }
	 */
    
    public void push(Command cmd) {
        undoStack.push(cmd);
        redoStack.clear();
    }
    
    public void pushUndo(Command cmd) {
        undoStack.push(cmd);
    }

    
    public Command popUndo() {
        return undoStack.isEmpty() ? null : undoStack.pop();
    }
    
    public void pushRedo(Command cmd) {
        redoStack.push(cmd);
    }

    public Command popRedo() {
        return redoStack.isEmpty() ? null : redoStack.pop();
    }
    
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }

    public boolean canRedo() {
        return !redoStack.isEmpty();
    }
    
	public Stack<Command> getUndoStack() {
		return undoStack;
	}
	
	public Stack<Command> getRedoStack() {
		return redoStack;
	}
    
    
}
