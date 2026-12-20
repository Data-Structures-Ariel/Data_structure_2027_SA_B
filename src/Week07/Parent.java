package Week07;

public class Parent {
    protected static int year;

    public static void setYear(int year) {
        Parent.year = year;
    }

    private String fName;
    private String lName;
    private String city;
    protected char gender;

    public void printCity() {
        System.out.println(" lives in " + city);
    }

    public String getName() {
        return fName + " " + lName;
    }

    public void updateCity(String city) {
        this.city = city;
    }

    private Parent() {
        this.gender = 'f';
        this.city = "Beer-Sheva";

    }

    public Parent(String fName, String lName, char gender) {
        this.fName = fName;
        this.lName = lName;
        this();
        this.gender = gender;
    }

    public Parent(String fName, String lName) {
        this.fName = fName;
        this.lName = lName;
        this();
    }

    public void printDetails() {
        if (this.gender == 'f') System.out.print("Mother ");
            //Mother Anna Blum lives in Beer-Sheva
            //Father Moshe Coehn lives in Beer-Sheva

        else System.out.print("Father ");
        System.out.print(getName());
    }
}

class Child extends Parent {

    private int age;


    public Child(String fName, String lName, char gender, int age) {
        super(fName, lName, gender);
        this.age = age;
    }

    public Child() {
        super("David", "Cohen");
        this.age = 13;
        this.gender = 'm';
    }

    public int getBirthYear() {
        return Parent.year - this.age;
    }

    public void printDetails() {

//        Son David Cohen was born at 2007 lives in Beer-Sheva
//        Daughter Dorit Levi was born at 1996 lives in Tel-Aviv
//        Son Eli Coehn was born at 1990 lives in Jerusalem
        if (this.gender == 'f') System.out.print("Daughter ");
        else System.out.print("Son ");
        System.out.print(getName() + " was born at " + getBirthYear());
    }
}// end of class Child

class Driver {
    public static void main(String[] args) {
        Parent.setYear(2020);
        Parent[] family = new Parent[5];
        family[0] = new Parent("Anna", "Blum");
        family[1] = new Parent("Moshe", "Coehn", 'm');
        family[2] = new Child();
        family[3] = new Child("Dorit", "Levi", 'f', 24);
        family[4] = new Child("Eli", "Coehn", 'm', 30);
        family[3].updateCity("Tel-Aviv");
        family[4].updateCity("Jerusalem");
        for (int i = 0; i < family.length; i++) {
            family[i].printDetails();
            family[i].printCity();
        }
    }
}// end of class Driver