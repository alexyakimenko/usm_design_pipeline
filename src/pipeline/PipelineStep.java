package pipeline;

public interface PipelineStep<Context> {
    void execute(Context context);
}
