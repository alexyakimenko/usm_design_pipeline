package steps.payments;

import context.VillagerContext;
import pipeline.PipelineStep;

public class ShowWealth implements PipelineStep<VillagerContext> {
    @Override
    public void execute(VillagerContext villagerContext) {
        var villager = villagerContext.villager;

        System.out.println("Emeralds:");
        System.out.println(villager.emeralds + " Emeralds");
    }
}
