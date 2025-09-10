

public class ObjectClass {
    //property class
    String Subject;
    String Name;
    double Salary;
    int Age;

    //constuction
    public ObjectClass() {
        Subject= "Programer";
        Name = "Fidha";
        Salary = 30000000;
        Age = 19;
    }
    public ObjectClass(String Subject, String Name, double Salary, int Age) {
        this.Subject= Subject;
        this.Name = Name;
        this.Salary = Salary;
        this.Age = Age;
    }
    //getter --> mengambil nilai
    public String getSubject(){
        return Subject;
    }
    public String getName(){
        return Name;
    }
    public double getSalary(){
        return Salary;
    }
    public int getAge(){
        return Age;
    }

    //setter -->mengubah nilai
    public void setSubject(String Subject) {
        this.Subject= Subject;
    }
    public  void setName(String Name) {
        this.Name = Name;
    }
    public void setSalary(double Salary){
        this.Salary = Salary;
    }
    public void setAge (int Age){
        this.Age = Age;
    }
    //method
    public void print(){
        System.out.println("Subject: " + Subject);
        System.out.println("Name: " + Name);
        System.out.println("Salary: "+ Salary);
        System.out.println("Age: "+ Age);
    }    
    
}
