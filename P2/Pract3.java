package P2;
class employee{
    String name="Krish";
    int id=35;
    private int salary;
    public void setData(int sal){
        salary=sal;
    }
    public int getData(){
        return salary;
    }
}
public class Pract3 {
    public static void main(String[] args) {
        employee e=new employee();
        System.out.println(e.id);
        System.out.println(e.name);

        e.setData(60000);
          System.out.println(e.getData());
    }
}
