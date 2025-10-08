package pipeline;

import context.VillagerContext;

import java.util.ArrayList;

public class EmeraldsPipeline implements Pipeline<VillagerContext> {
    private final ArrayList<PipelineStep<VillagerContext>> steps;

    public EmeraldsPipeline() {
        this.steps = new ArrayList<>();
    }

    public EmeraldsPipeline(ArrayList<PipelineStep<VillagerContext>> steps) {
        this.steps = steps;
    }

    @Override
    public ArrayList<PipelineStep<VillagerContext>> getSteps() {
        return this.steps;
    }
}
