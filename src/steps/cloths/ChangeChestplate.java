package steps.cloths;

import armour.Chestplate;
import context.Context;
import pipeline.PipelineStep;

public class ChangeChestplate implements PipelineStep {
    private final Chestplate chestplate;

    public ChangeChestplate(Chestplate chestplate) {
        this.chestplate = chestplate;
    }

    @Override
    public void execute(Context context) {
        var player = context.player;

        player.chestplate =  this.chestplate;
    }
}
