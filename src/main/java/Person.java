public class Person {
    String firstName;
    String lastName;
    int age;

    public void introduce() {
        System.out.println(
                "Привет, меня зовут " + firstName + " " + lastName + ". Мне " + age + " лет."
        );
    }

    public static void main(String[] args) {
        Person person = new Person();

        person.firstName = "Андрей";
        person.lastName = "Иванов";
        person.age = 45;

        person.introduce();
    }
}