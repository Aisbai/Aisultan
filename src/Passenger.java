/// напоминалка: Можно по идеи сделать возраст людей, но мне просто честно лень.
public class Passenger {
    private String name;
    private int age;
    public Passenger(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public void displayInfo() {
        System.out.println("Passenger name: " + name + ", Age: " + age);
    }
}
