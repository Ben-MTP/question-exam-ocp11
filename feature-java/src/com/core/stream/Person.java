package com.core.stream;

/**
 * @author manhkm
 * @created 10/3/2024
 * @project java-feature
 * @description:
 */
public class Person {
    private String name;
    private String address;
    private String fullName;

    public Person() {
    }

    public Person(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    @Override
    public String toString() {
        return "Person{" + "name='" + name + '\'' + ", address='" + address + '\'' + ", fullName='" + fullName + '\'' + '}';
    }
}
