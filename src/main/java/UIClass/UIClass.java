package UIClass;

import Simulation.Simulation;

import java.util.Scanner;

public class UIClass {


    public void start(){
        Simulation simulation = new Simulation(25, 25);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        System.out.println();
        System.out.println("Добро пожаловать!");
        while (running) {

            System.out.println();
            System.out.println("Выберите режим:");
            System.out.println("1. Симуляция n раз.");
            System.out.println("2. Симуляция до истребления травоядных.");
            System.out.println("0. Выход.");
            System.out.println("\n\nВведите цифру:");


            switch (scanner.nextInt()) {
                case 1:
                    System.out.println("Введите количество симуляций:");
                    simulation.playNSteps(scanner.nextInt());
                    break;
                case 2:
                    simulation.playWhileHerbivoreIsAlive();
                    break;
                case 0:
                    System.out.println("Выход.");
                    running = false;
            }
        }
    }
}
