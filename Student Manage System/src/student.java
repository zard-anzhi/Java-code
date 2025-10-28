import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class student {
    //公共知识
    Scanner scan=new Scanner(System.in);
    Random r=new Random();

    private String name;
    private int id;
    private int age;
    private  String home;
    public student(){};
    public student(String name,int id,int age,String home){
        this.name=name;
        this.id=id;
        this.age=age;
        this.home=home;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getHome() {
        return home;
    }

    public void setHome(String home) {
        this.home = home;
    }
    public void delete(ArrayList<student> list,int id){
        boolean flag=false;
        int count=-1;//此处要赋值，否则i=0时循环不成立，无法后续操作
        for (int i = 0; i < list.size(); i++) {
            student stu=new student();
            stu=list.get(i);
            if (stu.getId()==id){
                flag=true;
                count=i;
                break;
            }
        }
        if (count!=-1){
            list.remove(count);
        }
        else
            System.out.println("列表中无数据");

    }
}
