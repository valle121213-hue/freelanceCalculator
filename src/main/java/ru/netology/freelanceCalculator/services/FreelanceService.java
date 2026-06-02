package ru.netology.freelanceCalculator.services;

public class FreelanceService {

    public int calculate(int income, int expenses, int threshold) {
        int money = 0;
        int freeMonths = 0;

        for (int month = 0; month < 12; month++) {

            if (money >= threshold) {
                // можно отдыхать
                money = (money - expenses) / 3;
                //увеличиваем счетчик месяцев
                freeMonths++;
            } else {
                // работа
                money = money + income - expenses;
            }
        }

        return freeMonths;
    }
}