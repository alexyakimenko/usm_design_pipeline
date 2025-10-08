package pipeline;

import context.PlayerContext;

import java.util.ArrayList;

public interface Pipeline<Context> {
    ArrayList<PipelineStep<Context>> getSteps();

    default Pipeline<Context> addStep(PipelineStep<Context> step) {
        getSteps().add(step);
        return this;
    }

    default void execute(Context context) {
        for (PipelineStep<Context> step : getSteps()) {
            step.execute(context);
        }
    }
}
