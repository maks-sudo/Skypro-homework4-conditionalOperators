//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Задание 1
        int age = 30;
        int ageOfMajority = 18;

        if (age >= ageOfMajority)
        {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        }

        age = 15;

        if (age < ageOfMajority)
        {
            System.out.println("Если возраст человека равен " + age + ", он не достиг совершеннолетия, нужно немного подождать");
        }


        //Задание 2

        int temperature = -20;
        int temperatureLimit = 5;

        if (temperature <= temperatureLimit)
        {
            System.out.println("На улице " + temperature + " градусов, нужно надеть шапку");
        }

        temperature = 10;

        if (temperature > temperatureLimit)
        {
            System.out.println("На улице " + temperature + " градусов, можно идти без шапки");
        }


        // Задание 3

        int speed = 80;
        int speedLimit = 60;

        if (speed > speedLimit)
        {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        }

        speed = 45;

        if (speed <= speedLimit)
        {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }


        // Задание 4

        age = 3;

        if (age > 2 && age <= 6)
        {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в детский сад");
        }

        age = 8;

        if (age >= 7 && age <= 17)
        {
            System.out.println("Если возраст человека равен " + age + ", то ему нужно ходить в школу.");
        }

        age = 22;

        if (age >= 18 && age <= 24)
        {
            System.out.println("Если возраст человека равен " + age + ", то его место в университете.");
        }

        age = 29;

        if (age > 24)
        {
            System.out.println("Если возраст человека равен " + age + ", то ему пора ходить на работу.");
        }


        // Задание 5

        age = 3;

        if (age < 5)
        {
            System.out.println("Если возраст ребенка равен " + age + ", то ему нельзя кататься на аттракционе.");
        }

        age = 11;

        if (age >= 5 && age <= 14)
        {
            System.out.println("Если возраст ребенка равен " + age + ", то ему можно кататься на аттракционе в сопровождении взрослого.");
        }

        age = 16;

        if (age > 14)
        {
            System.out.println("Если возраст ребенка равен " + age + ", то ему можно кататься на аттракционе без сопровождения взрослого.");
        }


        // Задача 6

        int wagonCapacity = 102;
        int seatingPlaces = 60;
        int standingPlaces = wagonCapacity - seatingPlaces;

        int occupiedSeats = 90;

        if(occupiedSeats < seatingPlaces)
        {
            System.out.println("В вагоне есть свободные сидячие места.");
        }
        else if ( occupiedSeats > seatingPlaces && occupiedSeats <= wagonCapacity)
        {
            System.out.println("Все сидячие места в вагоне заняты, но есть свободные стоячие.");
        }
        else if (occupiedSeats > wagonCapacity)
        {
            System.out.println("Все места в вагоне заняты.");
        }


        // Задача 7

        int one = 1;
        int two = 2;
        int three = 3;

        int biggestNumber;

        if(one > two && one > three)
        {
            biggestNumber = one;
        } else if (two > one && two > three) {
            biggestNumber = two;
        } else {
            biggestNumber = three;
        }

        System.out.println("Самое большое число: " + biggestNumber);
    }
}