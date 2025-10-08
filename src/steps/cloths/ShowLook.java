package steps.cloths;

import context.PlayerContext;
import pipeline.PipelineStep;

public class ShowLook implements PipelineStep<PlayerContext> {
    private static final ShowLook INSTANCE = new ShowLook();

    private ShowLook() {}

    public static ShowLook getInstance() {
        return INSTANCE;
    }

    @Override
    public void execute(PlayerContext context) {
        var player = context.player;

        System.out.println("Player look:");
        System.out.println("Head: " + player.head);
        System.out.println("Chestplate: " + player.chestplate);
        System.out.println("Leggings: " + player.leggings);
        System.out.println("Boots: " + player.boots);

        context.done();
    }
}
