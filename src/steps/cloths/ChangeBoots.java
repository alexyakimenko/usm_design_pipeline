package steps.cloths;

import armour.Boots;
import context.PlayerContext;
import pipeline.PipelineStep;

public class ChangeBoots implements PipelineStep<PlayerContext> {
    private final Boots boots;

    public ChangeBoots(Boots boots) {
        this.boots = boots;
    }

    @Override
    public void execute(PlayerContext context) {
        var player = context.player;

        player.boots = this.boots;
    }
}
