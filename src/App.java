import models.Person;

public class App {
    public static void main(String[] args) throws Exception {
        Person[] personas = {
            new Person("Juan", 20, new int[]{10, 15, 20}),
            new Person("Maria", 18, new int[]{12, 18, 22}),
            new Person("Pedro", 25, new int[]{8, 14, 19}),
            new Person("Ana", 22, new int[]{15, 17, 20}),
            new Person("Jorge", 15, new int[]{5, 10, 15}),
        };

        System.out.println("--- Sin ordenar:");
        for (Person person : personas) System.out.println(person);

        controllers.PersonController pc = new controllers.PersonController();

        pc.sortPeopleByAge(personas);
        System.out.println("\n--- Orden por edad:");
        for (Person person : personas) System.out.println(person);

        pc.sortPeopleByAverage(personas);
        System.out.println("\n--- Orden por promedio:");
        for (Person person : personas) System.out.println(person);

        pc.sortPeopleByName(personas);
        System.out.println("\n--- Orden por nombre:");
        for (Person person : personas) System.out.println(person);
    }
}