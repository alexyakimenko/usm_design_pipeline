package steps.cloths;

import context.PlayerContext;
import pipeline.PipelineStep;

public class ShowLook implements PipelineStep<PlayerContext> {
    @Override
    public void execute(PlayerContext context) {
        var player = context.player;

        System.out.println("Player look:");
        System.out.println("Head: " + player.head.toString());
        System.out.println("Chestplate: " + player.chestplate.toString());
        System.out.println("Leggings: " + player.leggings.toString());
        System.out.println("Boots: " + player.boots.toString());

        context.done();
    }
}
