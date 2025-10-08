package pipeline;

import context.Context;

import java.util.ArrayList;

public class ClothsPipeline implements Pipeline {
    private final ArrayList<PipelineStep> steps;

    public ClothsPipeline() {
        this.steps = new ArrayList<>();
    }

    public ClothsPipeline(ArrayList<PipelineStep> steps) {
        this.steps = steps;
    }

    @Override
    public Pipeline addStep(PipelineStep step) {
        steps.add(step);
        return this;
    }

    @Override
    public void execute(Context context) {
        for (PipelineStep step : steps) {
            step.execute(context);
        }
    }
}
