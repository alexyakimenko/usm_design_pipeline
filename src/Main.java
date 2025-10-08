import armour.Boots;
import armour.Chestplate;
import armour.Head;
import armour.Leggings;
import context.Context;
import entities.Player;
import pipeline.ClothsPipeline;
import pipeline.Pipeline;
import steps.cloths.*;

public class Main {
    public static void main(String[] args) {
        Player player = new Player("Alex");
        Context context = new Context(player);

        Pipeline clothsPipeline = new ClothsPipeline();
        clothsPipeline
                .addStep(new ChangeBoots(Boots.DiamondBoots))
                .addStep(new ChangeChestplate(Chestplate.IronChestplate))
                .addStep(new ChangeLeggings(Leggings.GoldLeggings))
                .addStep(new ChangeHead(Head.TurtleHelmet))
                .addStep(new ShowLook())
                .execute(context);
    }
}