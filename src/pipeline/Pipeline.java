package pipeline;

import context.Context;
import context.PlayerContext;

import java.util.ArrayList;

public interface Pipeline<C extends Context> {
    ArrayList<PipelineStep<C>> getSteps();

    default Pipeline<C> addStep(PipelineStep<C> step) {
        getSteps().add(step);
        return this;
    }

    default void execute(C context) {
        for (PipelineStep<C> step : getSteps()) {
            if(!context.getIsDone())
                step.execute(context);
        }
    }
}
