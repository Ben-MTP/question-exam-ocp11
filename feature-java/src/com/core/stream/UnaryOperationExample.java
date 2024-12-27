package com.core.stream;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.UnaryOperator;
import java.util.stream.Collectors;

/**
 * @author manhkm
 * @created 10/3/2024
 * @project java-feature
 * @description:
 */
public class UnaryOperationExample {
    public static void main(String[] args) {
        // Init data:
        List<Person> persons = initDataPerson();

        // Print list data:
        printListData(persons);

        // Convert to Map:
        Map<String, Person> personMap = persons.stream()
                .collect(
                        Collectors.toMap(Person::getName, Function.identity(), (r1, r2) -> r1)
                );

        // Print map data:
        printMapData(personMap);

        // Định nghĩa toán tử chuyển đổi:
        final UnaryOperator<Person> setFullName =
                o -> {
                    final Person person = personMap.getOrDefault(o.getName(), new Person());
                    o.setFullName(person.getName() + "_fullName");
                    return o;
                };

        persons.stream()
                .filter(o -> Objects.nonNull(personMap.containsKey(o.getName())))
                .map(setFullName)
                .collect(Collectors.toList());

        // Print list data:
        printListData(persons);

    }

    private static void printMapData(Map<String, Person> personMap) {
        personMap.forEach((s, person) -> {
            System.out.println(s);
            System.out.println(person);
        });
    }

    private static void printListData(List<Person> persons) {
        persons.stream().forEach(
                System.out::println
        );
    }

    private static List<Person> initDataPerson() {
        List<Person> list = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            Person person = new Person("name_" + i, "address_" + i);
            list.add(person);
        }

        return list;
    }
}
