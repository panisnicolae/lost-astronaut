package PaooGame.Items;

import PaooGame.RefLinks;

public class EnemyFactory {
    public static Enemy createEnemy(String type, RefLinks refLinks, float x, float y)
    {
        switch (type.toLowerCase())
        {
            case "crab":
                return new Crab(refLinks,x,y);
            case "gnome":
                return new Gnome(refLinks,x,y);
            case "golem":
                return new Golem(refLinks,x,y);
            case "boss":
                return new Boss(refLinks,x,y);
            default:
                throw new IllegalArgumentException("Tip de inamic necunoscut: " + type);
        }
    }
}
