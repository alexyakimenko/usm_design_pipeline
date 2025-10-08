package pipeline;

import context.Context;

public interface Pipeline {
    void execute(Context context);
    Pipeline addStep(PipelineStep step);
}
