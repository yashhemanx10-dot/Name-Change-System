
import java.lang.classfile.instruction.SwitchCase;
import java.util.Scanner;
public class Task1_ChangeName {

    public static void main(String[] args) {

        Person person_1;
        Person person_2;
        Person person_3;
        String New_first_name;
        String New_last_name;
        int New_day,New_month,New_year;

        System.out.println("Good Day!");

        person_1 = new Person("kok","null",new Date(13,5,2019));
        person_2 = new Person("Max","Verstappen",new Date(12,9,2020));
        person_3 = new Person("null","null",new Date(9,9,2022));
        System.out.println("Which person's data would you like to edit?");

        Scanner scanner = new Scanner(System.in);
        int input = scanner.nextInt();

        do {
            switch (input) {
                case 0:
                    System.out.println("Program terminated");
                    break;
                case 4:
                    System.out.println("information of all persons:\n{first name, last name, name change date[DD/MM/YYYY]}");
                    System.out.println("Person 1: "+ person_1.first_name+" "+person_1.last_name+" ("+person_1.name_change_date.day+" "+person_1.name_change_date.month+" "+person_1.name_change_date.year+")" );
                    System.out.println("Person 2: "+ person_2.first_name+" "+person_2.last_name+" ("+person_2.name_change_date.day+" "+person_2.name_change_date.month+" "+person_2.name_change_date.year+")" );
                    System.out.println("Person 3: "+ person_3.first_name+" "+person_3.last_name+" ("+person_3.name_change_date.day+" "+person_3.name_change_date.month+" "+person_3.name_change_date.year+")" );
                    break;
                case 1:
                    System.out.println("Enter new first name: ");
                    New_first_name = scanner.next();
                    System.out.println("Enter new last name: ");
                    New_last_name = scanner.next();
                    System.out.println("Enter date from when change is valid: ");
                    System.out.println("new day: ");
                    New_day = scanner.nextInt();
                    System.out.println("new month: ");
                    New_month = scanner.nextInt();
                    System.out.println("new year: ");
                    New_year = scanner.nextInt();
                    if ((New_year - person_1.name_change_date.year) >= 3) {
                        person_1 = new Person(New_first_name,New_last_name,new Date(New_day,New_month,New_year));
                        System.out.println("Change successful!\nNew first name for person_1: " + person_1.first_name);
                        System.out.println("New last name for person_1: " + person_1.last_name);
                        System.out.println("Date as from when new name is valid: " + person_1.name_change_date.year+"\n");

                    } else {
                        System.out.println("Error. 3 year limit has not been reached");
                    }
                    break;
                case 2:

                    System.out.println("Enter new first name: ");
                    New_first_name = scanner.next();
                    System.out.println("Enter new last name: ");
                    New_last_name = scanner.next();
                    System.out.println("Enter date from when change is valid: ");
                    System.out.println("new day: ");
                    New_day = scanner.nextInt();
                    System.out.println("new month: ");
                    New_month = scanner.nextInt();
                    System.out.println("new year: ");
                    New_year = scanner.nextInt();
                    if ((New_year - person_2.name_change_date.year) >= 3) {
                        person_2 = new Person(New_first_name,New_last_name,new Date(New_day,New_month,New_year));
                        System.out.println("Change successful!\nNew first name for person_2: " + person_2.first_name);
                        System.out.println("New last name for person_2: " + person_2.last_name);
                        System.out.println("Date as from when new name is valid: " + person_2.name_change_date.day+" "+person_2.name_change_date.month+" "+person_2.name_change_date.year+"\n");
                    } else {
                        System.out.println("Error. 3 year limit has not been reached");
                    }
                    break;

                case 3:
                    System.out.println("Enter new first name: ");
                    New_first_name = scanner.next();
                    System.out.println("Enter new last name: ");
                    New_last_name = scanner.next();
                    System.out.println("Enter year from when change is valid: ");
                    New_year = scanner.nextInt();
                    if ((New_year - person_3.name_change_date.year) >= 3) {
                        person_3.name_change_date.year = New_year;
                        person_3.first_name = New_first_name;
                        person_3.last_name = New_last_name;
                        System.out.println("Change successful!\nNew first name for person_3: " + person_3.first_name+"\n");
                        System.out.println("New last name for person_3: " + person_3.last_name);
                        System.out.println("Date as from when new name is valid: " + person_3.name_change_date.day+" "+person_3.name_change_date.month+" "+person_3.name_change_date.year+"\n");
                    } else {
                        System.out.println("Error. 3 year limit has not been reached");
                    }
                    break;
                default:
                    System.out.println("Error. Invalid Input. Try again");
                    input = scanner.nextInt();
                    break;
            }   }while(input!=0 && input!=4);

    }
}

class Person{
    String first_name;
    String last_name;
    Date name_change_date;

    public Person(String first_name, String last_name, Date name_change_date) {
        this.first_name = first_name;
        this.last_name = last_name;
        this.name_change_date = name_change_date;
    }
}
class Date{
    int day;
    int month;
    int year;

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }
}