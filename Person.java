 class Person_details {
    String name;
    int phone;

   
    class Address {
        int houseNo;
        String street;
        String city;
        String state;

        void displayAddr() {
            System.out.println("Address: " + houseNo + ", " + street + ", " + city + ", " + state);
        }
    }

    
    class DateOfBirth {
        int day;
        String month;
        int year;

        void displayDOB() {
            System.out.println("Date of Birth: " + day + " " + month + " " + year);
        }
    }

   
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Phone: " + phone);

        
        Address addr = new Address();
        addr.houseNo = 12;
        addr.street = "Main Street";
        addr.city = "Delhi";
        addr.state = "Delhi";

        DateOfBirth dob = new DateOfBirth();
        dob.day = 19;
        dob.month = "May";
        dob.year = 2006;

        addr.displayAddr();
        dob.displayDOB();
    }
 }
    public class Person{
    public static void main(String[] args) {
        Person_details p = new Person_details();
        p.name = "Priyanshi Varshney";
        p.phone = 123456789;
        p.display();
    }
}
 