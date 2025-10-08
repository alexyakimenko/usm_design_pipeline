package steps.cloths;

import armour.Boots;
import context.Context;
import pipeline.PipelineStep;

public class ChangeBoots implements PipelineStep {
    private final Boots boots;

    public ChangeBoots(Boots boots) {
        this.boots = boots;
    }

    @Override
    public void execute(Context context) {
        var player = context.player;

        player.boots = this.boots;
    }
}
