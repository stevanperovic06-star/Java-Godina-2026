public class Player extends GameObject {
    private String name;
    private int health;

    public Player(String name, int x, int y, Collidable collider, int health) {
        super(x, y, collider);
        setName(name);
        setHealth(health);
    }

    public String getName() {
        return name;
    }

   
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime igrača ne smije biti prazno");
        }
        String[] rijeci = name.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String r : rijeci) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(Character.toUpperCase(r.charAt(0)));
            sb.append(r.substring(1).toLowerCase());
        }
        this.name = sb.toString();
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        if (health < 0 || health > 100) {
            throw new IllegalArgumentException("Health igrača mora biti između 0 i 100");
        }
        this.health = health;
    }

    public boolean isDefeated() {
        return health == 0;
    }

    @Override
    public String getDisplayName() {
        return name;
    }

    @Override
    public String toString() {
        return "Player[" + name + "] @ (" + getX() + "," + getY() + ") HP=" + health;
    }
}
