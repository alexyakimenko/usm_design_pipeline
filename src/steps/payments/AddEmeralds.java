package steps.payments;

import context.VillagerContext;
import pipeline.PipelineStep;

public class AddEmeralds implements PipelineStep<VillagerContext> {
    private final long emeralds;

    public AddEmeralds(long emeralds) {
        this.emeralds = emeralds;
    }

    @Override
    public void execute(VillagerContext villagerContext) {
        var villager =  villagerContext.villager;

        villager.emeralds += this.emeralds;
    }
}
