package pipeline;

import context.Context;

public interface PipelineStep {
    void execute(Context context);
}
