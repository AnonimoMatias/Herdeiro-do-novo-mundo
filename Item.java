public abstract class Item {
    private final String id;
    private final String name;
    protected final int StackMax;
    protected String efeito;
    protected boolean consumables;
    protected boolean crafitables;

    public Item(String id, String name, int StackMax, boolean consumables, boolean crafitables, String efeito) {
        if (StackMax <= 0) {
            throw new IllegalArgumentException("stackMax deve ser maior que 0");
        }
        this.id = id;
        this.name = name;
        this.StackMax = StackMax;
        this.consumables = consumables;
        this.crafitables = crafitables;
        this.efeito = efeito;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public int getStackMax() {
        return StackMax;
    }

    public String getEfeito() {
        return efeito;
    }

    public boolean isConsumables() {
        return consumables;
    }

    public boolean isCrafitables() {
        return crafitables;
    }

    public abstract int usar();

    public abstract void getinformencion();
}