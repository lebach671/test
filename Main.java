import java.util.Scanner;

interface IWorkable{
    public void work();

}
abstract class Employee implements IWorkable{
    protected double id;
    protected String name;
    protected double baseSalary;
    public Employee(double id,String name,double baseSalary){
        this.id= id;
        this.name= name;
        this.baseSalary = baseSalary;
    }
    public abstract double calulatePay();
    @Override
    public void work(){
        System.out.println("1234");
    }

}
class OfficeWorker extends Employee{
    public OfficeWorker(double id,String name,double baseSalary){
        super(id,name,baseSalary);
    }
    @Override
    public double calulatePay(){
        return baseSalary;
    }
    @Override
    public void work(){
        System.out.println("Soạn thảo văn bản");
    }
}
class Technician extends Employee{
    private double overtimeHours;
    public Technician(double id,String name, double baseSalary,double overtimeHours){
        super(id,name,baseSalary);
        this.overtimeHours = overtimeHours;
    }
    @Override
    public double calulatePay(){
        return baseSalary+overtimeHours*20000;
    }
    @Override
    public void work(){
        System.out.println("Lắp đặt thiết bị");
    }

}
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Employee[] arr = new Employee[n];
        for(int i = 0;i<n;i++){
            String type =sc.next();
            double id = sc.nextDouble();
            String name = sc.next();
            double baseSalary = sc.nextDouble();
            double overtimeHours = sc.nextDouble();
            if(type.equals("O"))
                arr[i] = new OfficeWorker(id,name,baseSalary);
            else
                arr[i]= new Technician(id,name,baseSalary,overtimeHours);
        }
        double total = 0;
        for (int i = 0;i<n;i++){
            double pay = arr[i].calulatePay();
            total += pay;
            System.out.println(arr[i].name+"- Pay"+pay);
            arr[i].work();
        }
        System.out.println("Total Pay = "+ total);
    }
}