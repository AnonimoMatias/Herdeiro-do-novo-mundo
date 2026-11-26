public class PocaoCura extends Item {
    private int cura = 25;

    public PocaoCura(String id, String name, int StackMax, boolean consumables, boolean crafitables, String efeito,
            int cura) {
        super(id, "Poção de cura", 10, true, true, "recupera vida");
        this.cura = cura;
    }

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
        IO.println("Cura: " + cura);
    }

    @Override
    public int usar() {
        return cura;
    }

}