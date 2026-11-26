public class MeleeEnemy extends Enemy {

    public MeleeEnemy(String type, int x, int y, Collidable collider, int damage, int health) {
        super(type, x, y, collider, damage, health);
    }

    @Override
    public String toString() {
        return "MeleeEnemy[" + getType() + "] @ (" + getX() + "," + getY() + ") DMG="
                + getDamage() + " HP=" + getHealth();
    }
}
