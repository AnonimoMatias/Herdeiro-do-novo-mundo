import java.util.Random;

public abstract class Weapon extends Item {
    private int damageBase;
    private int hitChance;
    private int criticalChance;
    protected int upgrade;
    private static final Random random = new Random();
    private static final double MIN_MULT = 0.75; // 25% a menos
    private static final double MAX_MULT = 2.25; // 225%
    private static final double criticalMulti = 2.5; // 15 -> 37

    public Weapon(String id, String name, int StackMax, boolean consumables, boolean crafitables, String efeito, int damageBase, int hitChance, int criticalChance, int upgrade) {
        super(id, name, 1, consumables, crafitables, efeito);
        this.damageBase = damageBase;
        this.hitChance = hitChance;
        this.criticalChance = criticalChance;
        this.upgrade = upgrade;
    }

    public int getcriticalChanceTotal(int bonusitem) {
        int total = criticalChance + bonusitem;
        return Math.max(0, Math.min(100, total));
    }

    public int ataque() {
    if (random.nextInt(100) >= hitChance) {
        return 0; // errou
    }

    double mult = MIN_MULT + random.nextDouble() * (MAX_MULT - MIN_MULT);
    int dano = (int) (damageBase * mult);

    if (random.nextInt(100) < getcriticalChanceTotal(0)) {
        dano = (int) (dano * criticalMulti); // crítico
    }
    return dano;
}

    public abstract boolean Haveskill();

    public abstract boolean IsConsumables();

    public abstract boolean IsCrafitables();

    public abstract boolean HavesEffect();

    @Override
    public void getinformencion() {
        IO.println(getName());
        if (StackMax > 1) {
            IO.println("Pilha máxima: " + getStackMax());
        }
        if (consumables) {
            IO.println("Consumível");
        }
        if (crafitables) {
            IO.println("Craftável");
        }
        if (efeito != null && !efeito.isBlank()) {
            IO.println("Efeito: " + getEfeito());
        }
    }
}