package pipeline;

import context.PlayerContext;

import java.util.ArrayList;

public class ClothsPipeline implements Pipeline<PlayerContext> {
    private final ArrayList<PipelineStep<PlayerContext>> steps;

    public ClothsPipeline() {
        this.steps = new ArrayList<>();
    }

    public ClothsPipeline(ArrayList<PipelineStep<PlayerContext>> steps) {
        this.steps = steps;
    }

    @Override
    public ArrayList<PipelineStep<PlayerContext>> getSteps() {
        return this.steps;
    }
}
