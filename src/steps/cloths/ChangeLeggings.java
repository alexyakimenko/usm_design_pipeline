package steps.cloths;

import armour.Leggings;
import context.Context;
import pipeline.PipelineStep;

public class ChangeLeggings implements PipelineStep {
    private final Leggings leggings;

    public ChangeLeggings(Leggings leggings) {
        this.leggings = leggings;
    }

    @Override
    public void execute(Context context) {
        var player = context.player;

        player.leggings = this.leggings;
    }
}
