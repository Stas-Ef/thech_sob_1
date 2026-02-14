package org.example;

/*
Дан класс User, который содержит поля с именем и возрастом.
Необходимо реализовать следующий метод:

На входе коллекция пользователей.

Необходимо удалить все дубли (одинаковое имя и возраст).

Отсортировать по возрасту и имени.

Вернуть 5 самых возрастных пользователей.
*/


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("Алексей", 35),
                new User("Женя", 25),
                new User("Маша", 35),
                new User("Аня", 31),
                new User("Николай", 25),
                new User("Вова", 35),
                new User("Вова", 35),
                new User("Антон", 28),
                new User("Катя", 35),
                new User("Тимофей", 35)

        );
        UserService userService = new UserService();
        List<User> top5Oldest = userService.getTop5Oldest(users);
        top5Oldest.forEach(System.out::println);
    }
}