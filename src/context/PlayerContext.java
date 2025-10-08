package context;

import entities.Player;

public class PlayerContext implements Context {
    public Player player;
    public boolean isDone;

    public PlayerContext(Player player){
        this.player = player;
        this.isDone = false;
    }

    @Override
    public boolean getIsDone() {
        return isDone;
    }

    @Override
    public void done() {
        isDone = true;
    }
}
