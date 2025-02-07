package action;

import util.Board;

public abstract class Action {

    private final String name;

    public Action(String name) {
        this.name = name;
    }
    public String getName() {
        return this.name;
    }

    public abstract void execute(Board board);

}
