package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class UserService {
    public List<User> getTop5Oldest(List<User> users) {
        return users.stream()
                .distinct()
                .sorted(
                        Comparator.comparingInt(User::getAge)
                                .reversed()
                                .thenComparing(User::getName)
                )
                .limit(5)
                .collect(Collectors.toList());
    }
}
