package steps.logging;

import context.Context;
import pipeline.PipelineStep;

public class Logging<C extends Context> implements PipelineStep<C> {
    private final PipelineStep<C> innerStep;

    public Logging(PipelineStep<C> innerStep) {
        this.innerStep = innerStep;
    }

    @Override
    public void execute(C context) {
        String stepName = innerStep.getClass().getSimpleName();
        System.out.println("[LOG] Starting step: " + stepName);

        try {
            innerStep.execute(context);
            System.out.println("[LOG] Finished step: " + stepName);
        } catch (Exception e) {
            System.err.println("[ERROR] Exception in step: " + stepName);
            e.printStackTrace();
        }
    }

    @Override
    public String toString() {
        return "LoggingStep(" + innerStep.getClass().getSimpleName() + ")";
    }
}
