package steps.cloths;

import armour.Chestplate;
import context.PlayerContext;
import pipeline.PipelineStep;

public class ChangeChestplate implements PipelineStep<PlayerContext> {
    private final Chestplate chestplate;

    public ChangeChestplate(Chestplate chestplate) {
        this.chestplate = chestplate;
    }

    @Override
    public void execute(PlayerContext context) {
        var player = context.player;

        player.chestplate =  this.chestplate;
    }
}
