public class Espadao extends Weapon {
    private String skillName = "Ábobora Voadora";

    public Espadao(String id, String name, int StackMax, boolean consumables, boolean crafitables, String efeito,
            int damageBase, int damageVariance, int hitChance, int criticalChance, boolean hasSkill, int upgrade,
            String skillName) {
        super(id, name, StackMax, consumables, crafitables, efeito, damageBase, damageVariance, hitChance,
                criticalChance, upgrade);
        this.skillName = skillName;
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
        if (Haveskill()) {
            IO.println(getskillName());
        }
    }

    @Override
    public int usar() {
        return ataque();
    }

    @Override
    public boolean Haveskill() {
        return skillName != null && !skillName.isBlank();
    }

    public String getskillName() {
        return skillName;
    }

    @Override
    public void IsConsumables() {
        throw new UnsupportedOperationException("Unimplemented method 'IsConsumables'");
    }

    @Override
    public void IsCrafitables() {
        throw new UnsupportedOperationException("Unimplemented method 'IsCrafitables'");
    }

    @Override
    public void HavesEffect() {
        throw new UnsupportedOperationException("Unimplemented method 'HavesEffect'");
    }

}