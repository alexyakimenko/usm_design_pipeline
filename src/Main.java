import armour.Boots;
import armour.Chestplate;
import armour.Head;
import armour.Leggings;
import context.PlayerContext;
import context.VillagerContext;
import entities.Player;
import entities.Villager;
import pipeline.ClothsPipeline;
import pipeline.EmeraldsPipeline;
import pipeline.Pipeline;
import steps.cloths.*;
import steps.logging.Logging;
import steps.payments.AddEmeralds;
import steps.payments.ShowWealth;

public class Main {
    public static void main(String[] args) {
        Player player = new Player("Alex");
        PlayerContext playerContext = new PlayerContext(player);

        Pipeline<PlayerContext> clothsPipeline = new ClothsPipeline();
        clothsPipeline
                .addStep(new ChangeBoots(Boots.DiamondBoots))
                .addStep(new ChangeChestplate(Chestplate.IronChestplate))
                .addStep(new ChangeLeggings(Leggings.GoldLeggings))
                .addStep(new ChangeHead(Head.TurtleHelmet))
                .replaceFirstInstance(ChangeBoots.class, new ChangeHead(Head.DiamondHelmet))
                .addStep(ShowLook.getInstance())
                .addStep(ShowLook.getInstance())
                .addStep(ShowLook.getInstance())
                .wrapAll(ChangeChestplate.class, Logging::new)
                .insertAfter(ChangeHead.class, new ChangeBoots(Boots.DiamondBoots))
                .execute(playerContext);

        System.out.println("----------------");

        Villager villager = new Villager();
        VillagerContext villagerContext = new VillagerContext(villager);

        Pipeline<VillagerContext> emeraldsPipeline = new EmeraldsPipeline();
        emeraldsPipeline
                .addStep(new AddEmeralds(300))
                .addStep(new AddEmeralds(400))
                .addStep(new ShowWealth())
                .execute(villagerContext);
    }
}