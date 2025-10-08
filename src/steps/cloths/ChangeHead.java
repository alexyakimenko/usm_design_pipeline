package steps.cloths;

import armour.Head;
import context.PlayerContext;
import pipeline.PipelineStep;

public class ChangeHead implements PipelineStep<PlayerContext> {
    private final Head head;

    public ChangeHead(Head head) {
        this.head = head;
    }

    @Override
    public void execute(PlayerContext context) {
        var player = context.player;

        player.head = this.head;
    }
}
