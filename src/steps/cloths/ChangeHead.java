package steps.cloths;

import armour.Head;
import context.Context;
import pipeline.PipelineStep;

public class ChangeHead implements PipelineStep {
    private final Head head;

    public ChangeHead(Head head) {
        this.head = head;
    }

    @Override
    public void execute(Context context) {
        var player = context.player;

        player.head = this.head;
    }
}
