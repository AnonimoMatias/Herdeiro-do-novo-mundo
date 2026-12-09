import java.util.Random;

public abstract class Monster {

    private static final Random RANDOM = new Random();

    // Identificação
    protected final int id;
    protected final String name;

    // Vida
    protected int maxHealthPoints;
    protected int healthPoints;

    // Dano variável (sorteado entre min e max)
    protected int damageMin;
    protected int damageMax;

    // Chances em porcentagem (0 a 100)
    protected double criticalChance;
    protected double dodgeChance;
    protected double criticalMultiplier = 2.0;

    // Posição e velocidade
    protected int posX;
    protected int posY;
    protected int speed;

    protected Monster(int id, String name, int maxHealthPoints,
                      int damageMin, int damageMax,
                      double criticalChance, double dodgeChance,
                      int speed, int posX, int posY) {
        this.id = id;
        this.name = name;
        this.maxHealthPoints = maxHealthPoints;
        this.healthPoints = maxHealthPoints;
        this.damageMin = damageMin;
        this.damageMax = Math.max(damageMin, damageMax);
        this.criticalChance = criticalChance;
        this.dodgeChance = dodgeChance;
        this.speed = speed;
        this.posX = posX;
        this.posY = posY;
    }

    // ---------- Vida ----------

    public boolean isAlive() {
        return healthPoints > 0;
    }

    /**
     * Recebe dano. Primeiro tenta esquivar.
     * @return o dano realmente sofrido (0 se esquivou)
     */
    public int takeDamage(int damage) {
        if (!isAlive() || dodge()) {
            return 0;
        }
        int applied = Math.max(0, damage);
        healthPoints = Math.max(0, healthPoints - applied);
        return applied;
    }

    public void heal(int amount) {
        if (!isAlive()) return;
        healthPoints = Math.min(maxHealthPoints, healthPoints + Math.max(0, amount));
    }

    // ---------- Ataque ----------

    /** Calcula o dano do ataque (variável e com chance de crítico). */
    public int attack() {
        int damage = damageMin + RANDOM.nextInt(damageMax - damageMin + 1);
        if (rollChance(criticalChance)) {
            damage = (int) Math.round(damage * criticalMultiplier);
        }
        return damage;
    }

    // ---------- Esquiva ----------

    /** @return true se o monstro esquivou do ataque. */
    public boolean dodge() {
        return rollChance(dodgeChance);
    }

    // ---------- Movimento ----------

    /** Anda de acordo com a direção (dx, dy: -1, 0 ou 1) multiplicada pela velocidade. */
    public void move(int dx, int dy) {
        posX += Integer.signum(dx) * speed;
        posY += Integer.signum(dy) * speed;
    }

    /** Anda em direção a um ponto (ex.: a posição do sobrevivente). */
    public void moveTowards(int targetX, int targetY) {
        move(targetX - posX, targetY - posY);
    }

    // ---------- Comportamento específico de cada monstro ----------

    /** Cada tipo de monstro decide como age a cada "tick" do jogo. */
    public abstract void update(int targetX, int targetY);

    // ---------- Auxiliar ----------

    private static boolean rollChance(double percent) {
        return RANDOM.nextDouble() * 100 < percent;
    }

    // ---------- Getters ----------

    public int getId() { return id; }
    public String getName() { return name; }
    public int getHealthPoints() { return healthPoints; }
    public int getMaxHealthPoints() { return maxHealthPoints; }
    public int getPosX() { return posX; }
    public int getPosY() { return posY; }
}
