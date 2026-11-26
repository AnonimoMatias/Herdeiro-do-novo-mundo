public class Espadao extends Weapon {
    private String skillName = "Ábobora Voadora";
    private String effect = "Causa dano em área e atordoa inimigos por 2 turnos";

    public Espadao(String id, String name, int StackMax, boolean consumables, boolean crafitables, String efeito,
            int damageBase, int hitChance, int criticalChance, boolean hasSkill, int upgrade,
            String skillName, String effect) {
        super(id, name, 1, false, crafitables, efeito, damageBase, hitChance,
                criticalChance, upgrade);
        this.skillName = skillName;
        this.effect = effect;
    }

    @Override
    public int usar() {
        int dano = ataque();
        if (dano == 0) {
            IO.println("Você errou!");
        } else {
            IO.println("Você causou " + dano + " de dano!");
        }

        return dano;   
    }

    @Override
    public boolean Haveskill() {
        if (skillName != null && !skillName.isBlank()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean HavesEffect() {
        if (effect != null && !effect.isBlank()) {
            return true;
        }
        return false;
    }

    public String getskillName() {
        return skillName;
    }

    public String geteffect() {
        return effect;
    }

    @Override
    public void getinformencion() {
        super.getinformencion();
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
        if (Haveskill()) {
            IO.println("Habilidade: " + getskillName());
        }
        IO.println("Dano base: " + super.ataque());
    }

    @Override
    public boolean IsConsumables() {
        return consumables;
    }

    @Override
    public boolean IsCrafitables() {
        if (crafitables) {
            crafitables = true;
        } else {
            crafitables = false;
        }
        return crafitables;
    }

    
}
