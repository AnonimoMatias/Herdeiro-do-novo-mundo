public class PocaoCura extends Item {
    private int cura = 25;

    public PocaoCura(String id, String name, int StackMax, boolean consumables, boolean crafitables, String efeito,
            int cura) {
        super(id, name, StackMax, consumables, crafitables, efeito);
        this.cura = cura;
    }

    public void getinformencion() {
        IO.println(getName());
        if (StackMax > 1) {
            IO.println(getStackMax());
        }
        if (consumables) {
            IO.println(isConsumables());
        }
        if (crafitables) {
            IO.println(isCrafitables());
        }
        if (efeito != null && !efeito.isBlank()) {
            IO.println(getEfeito());
        }
    }

    @Override
    public int usar() {
        return cura;
    }

}