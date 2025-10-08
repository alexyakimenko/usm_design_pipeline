package steps.cloths;

import context.Context;
import pipeline.PipelineStep;

public class ShowLook implements PipelineStep {
    @Override
    public void execute(Context context) {
        var player = context.player;

        System.out.println("Player look:");
        System.out.println("Head: " + player.head.toString());
        System.out.println("Chestplate: " + player.chestplate.toString());
        System.out.println("Leggings: " + player.leggings.toString());
        System.out.println("Boots: " + player.boots.toString());
    }
}
