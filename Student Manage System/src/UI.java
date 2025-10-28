import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class UI {
    Scanner scan=new Scanner(System.in);
    public static void main(){
        hua();
        //公共知识
        Scanner scan=new Scanner(System.in);
        Random r=new Random();

        ArrayList<student> list=new ArrayList<>();
        int choose=scan.nextInt();
        while(choose<1||choose>5){
            System.out.println("输入错误，重新输入");
            choose=scan.nextInt();
        }
        while(choose!=5){
            switch (choose) {
                case 1: {
                    System.out.println("目前执行添加操作");
                    System.out.println("请输入学生姓名,id,年龄,住址");
                    add(list);
                    break;
                }
                case 2:{
                    System.out.println("目前执行删除操作");
                    System.out.println("请输入学生id:");
                    int id=scan.nextInt();
                    delete(list,id);
                    break;
                }
                case 3:{
                    System.out.println("目前执行修改操作");
                    System.out.println("请输入学生id:");
                    int id=scan.nextInt();
                    modify(list,id);
                    break;
                }
                case 4:{
                    System.out.println("目前执行查询操作");
                    System.out.println("请输入学生id:");
                    int id=scan.nextInt();
                    fine(list,id);
                    break;
                }
            }
            System.out.println("请选择操作:");
            choose=scan.nextInt();
        }
        for (int i = 0; i < list.size(); i++) {
            student s=new student();
            s=list.get(i);
            System.out.println(s.getName());
        }
        System.out.println("您已退出操作");







    }
    //初始界面
    public static void hua(){
        System.out.println("---------------------欢迎来到泗联学校学生管理系统----------------------");
        System.out.println("1.添加学生");
        System.out.println("2.删除学生");
        System.out.println("3.修改学生");
        System.out.println("4.查询学生");
        System.out.println("5.退出");
    }
    //添加操作(id唯一)
    public static void add(ArrayList<student> list){
        student stu=new student();
        Scanner scan=new Scanner(System.in);
        String name=scan.nextLine();
        int id= scan.nextInt();
        int age= scan.nextInt();
        boolean flag=true;
        scan.nextLine();
        String home=scan.nextLine();
        stu.setName(name);
        stu.setId(id);
        stu.setAge(age);
        stu.setHome(home);
        for (int i = 0; i < list.size(); i++) {
            student stun=new student();
            stun=list.get(i);
            if(stun.getId()==stu.getId()){//这里如果用if eles语句，在第一次==成立就会添加学生
                flag=false;
                break;
            }
        }
        if (flag){
            list.add(stu);
            System.out.println("操作成功");
        }
        else
            System.out.println("id重复,无法添加");

    }

    //删除操作
    public static void delete(ArrayList<student> list,int id){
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
            System.out.println("操作成功");
        }
        else
            System.out.println("列表中无数据");

    }
    //修改操作
    public static void modify(ArrayList<student> list,int id){
        Scanner scan=new Scanner(System.in);
        boolean flag=false;
        for (int i = 0; i < list.size(); i++) {
            student stu = new student();
            stu = list.get(i);
            if (stu.getId()==id){
                System.out.println("id正确，请重新输入该学生姓名,id,年龄,住址");
                String name=scan.nextLine();
                int ida=scan.nextInt();
                int age= scan.nextInt();
                scan.nextLine();
                String home=scan.nextLine();
                stu.setName(name);
                stu.setId(ida);
                stu.setAge(age);
                stu.setHome(home);
                list.set(i,stu);//此处如果用add()的话会创建两个相同的student类
                flag=true;
                break;
            }
        }
        if (flag)
            System.out.println("操作成功");
        else
            System.out.println("列表中无此id");
    }
    public static void fine(ArrayList<student> list,int id){
        Scanner scan=new Scanner(System.in);
        boolean flag=false;
        for (int i = 0; i < list.size(); i++) {
            student stu = new student();
            stu = list.get(i);
            if (stu.getId() == id) {
                System.out.println("id正确");
                System.out.println(stu.getName()+" "+stu.getId()+" "+stu.getAge()+" "+stu.getHome());
                flag=true;
                break;
            }
        }
        if (flag)
            System.out.println("查询成功");
        else
            System.out.println("列表中无此id");
    }
}
