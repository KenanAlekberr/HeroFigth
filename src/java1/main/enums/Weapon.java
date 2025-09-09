package java1.main.enums;

public enum Weapon {
    SWORD(20),
    LASER(30),
    ROCKET(40);

    private int power;

    Weapon(int power) {
        this.power = power;
    }

    public int getpower() {
        return power;
    }

    public void setpower(int power) {
        this.power = power;
    }
}