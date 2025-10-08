package entities;

import armour.Boots;
import armour.Chestplate;
import armour.Head;
import armour.Leggings;

public class Player {
    public String name;

    public Head head;
    public Chestplate chestplate;
    public Leggings leggings;
    public Boots boots;

    public Player(String name) {
        this.name = name;
    }
}
