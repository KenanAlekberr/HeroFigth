package java1.main.services;

import java1.main.exceptions.RobotDestroyedException;

public interface Fighter {
    void attack(Fighter enemy);

    void getHealth();

    void takeDamage(int damage) throws RobotDestroyedException;
}