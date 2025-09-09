package java1.main.controllers;

import java1.main.enums.Weapon;
import java1.main.services.impl.Robot;

public class RobotController {
    public static void fight() {
        Robot optimus = new Robot("Optimus", 100, Weapon.ROCKET);
        Robot megatron = new Robot("Megatron", 120, Weapon.LASER);

        System.out.println("Battle Start!");
        optimus.getHealth();
        megatron.getHealth();
        System.out.println();

        boolean turn = true;

        while (optimus.isAlive() && megatron.isAlive()) {
            if (turn) optimus.attack(megatron);
            else megatron.attack(optimus);
            turn = !turn;
            System.out.println();
        }

        if (optimus.isAlive()) System.out.println("Winner is " + optimus.getName());
        else if (megatron.isAlive()) System.out.println("Winner is " + megatron.getName());
        else System.out.println("It's a draw!");
    }
}