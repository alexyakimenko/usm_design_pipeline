package context;

import entities.Villager;

public class VillagerContext implements Context {

    public Villager villager;
    public boolean isDone = false;

    @Override
    public boolean getIsDone() {
        return isDone;
    }

    @Override
    public void done() {
        isDone = true;
    }

    public VillagerContext(Villager villager) {
        this.villager = villager;
    }
}
