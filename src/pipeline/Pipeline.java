package pipeline;

import context.Context;
import context.PlayerContext;

import java.util.ArrayList;
import java.util.function.Function;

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

    default Pipeline<C> replaceFirstInstance(Class<? extends PipelineStep<C>> typeToReplace, PipelineStep<C> newStep) {
        for (int i = 0; i < getSteps().size(); i++) {
            var step = getSteps().get(i);

            if (typeToReplace.isInstance(step)) {
                getSteps().set(i, newStep);
                break;
            }
        }
        return this;
    }

    default Pipeline<C> wrapAll(Class<? extends PipelineStep<C>> typeToWrap, Function<PipelineStep<C>, PipelineStep<C>> wrapFunc) {
        for (int i = 0; i < getSteps().size(); i++) {
            var step = getSteps().get(i);

            if (typeToWrap.isInstance(step)) {
                getSteps().set(i, wrapFunc.apply(step));
            }
        }
        return this;
    }

    default Pipeline<C> insertAfter(Class<? extends PipelineStep<C>> targetType, PipelineStep<C> newStep) {
        var steps = getSteps();

        for (int i = 0; i < steps.size(); i++) {
            var step = steps.get(i);

            if (targetType.isInstance(step)) {
                steps.add(i + 1, newStep);
                return this;
            }
        }

        steps.add(newStep);
        return this;
    }
}
