package java1.main.services.impl;

import java1.main.enums.Weapon;
import java1.main.exceptions.RobotDestroyedException;
import java1.main.services.Fighter;

public class Robot implements Fighter {
    private String name;
    private int robotHealth;
    private Weapon weapon;

    public Robot(String name, int robotHealth, Weapon weapon) {
        this.name = name;
        this.robotHealth = robotHealth;
        this.weapon = weapon;
    }

    @Override
    public void attack(Fighter enemy) {
        System.out.println(name + " attacks with " + weapon + " (" + weapon.getpower() + " dmg)");
        try {
            enemy.takeDamage(weapon.getpower());
        } catch (RobotDestroyedException e) {
            System.err.println(e.getMessage());
        }
    }

    @Override
    public void getHealth() {
        System.out.println(name + " health: " + robotHealth);
    }

    @Override
    public void takeDamage(int damage) throws RobotDestroyedException {
        robotHealth -= damage;
        if (robotHealth <= 0) throw new RobotDestroyedException(this.name + " has been destroyed!!");
        else System.out.println(this.name + " health: " + robotHealth);
    }

    public boolean isAlive() {
        return robotHealth > 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRobotHealth() {
        return robotHealth;
    }

    public void setRobotHealth(int robotHealth) {
        this.robotHealth = robotHealth;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }
}