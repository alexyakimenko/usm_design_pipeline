package steps.cloths;

import armour.Leggings;
import context.PlayerContext;
import pipeline.PipelineStep;

public class ChangeLeggings implements PipelineStep<PlayerContext> {
    private final Leggings leggings;

    public ChangeLeggings(Leggings leggings) {
        this.leggings = leggings;
    }

    @Override
    public void execute(PlayerContext context) {
        var player = context.player;

        player.leggings = this.leggings;
    }
}
