public class Dragon {
    int hitpoints;
    int damage;
    int heal;
    private int critChance; //int representation of percentage chance to crit

    public Dragon() {
        hitpoints = 50;
        damage = 5;
        critChance = 2; //2%
    }

    public int getCritChance() {
        return critChance;
    }

    public void setCritChance(int critChance) {
        this.critChance = critChance;
    }

    public Dragon(int hitpoints, int damage, int critChance) {
        this.hitpoints = hitpoints;
        this.damage = damage;
        this.critChance = critChance;
    }


    public int getHitpoints() {
        return hitpoints;
    }

    public void setHitpoints(int hitpoints) {
        this.hitpoints = hitpoints;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
}
