import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<student> ji = new ArrayList<>();
        loop:while (true) {
            System.out.println("--------------------欢迎来到学生管理系统--------------------");
            System.out.println("添加人物请按： 1");
            System.out.println("删除人物请按： 2");
            System.out.println("修改人物请按： 3");
            System.out.println("查询人物请按： 4");
            System.out.println("退出请按： 5");
            System.out.println("请输入你的选择:");
            Scanner sc = new Scanner(System.in);
            String x = sc.next();
            switch (x) {
                case "1":
                    ji=add(ji);
                    break;
                case "2":
                    re(ji);
                    break;
                case "3":
                    xiugai(ji);
                    break;
                case "4":
                    prin(ji);
                    break;
                case "5":
                    System.out.println("已退出");
                    break loop;//System.exit(0);这个可以直接让程序停止
                default:
                    System.out.println("请输入正确的选项");
                    break;
            }
        }
    }
    public static boolean eq(ArrayList<student> arr, String id) {
       if(arr.size()==0){
           return false;
       }else{
           if(inde(arr,id)>=0){
               return true;
           }else {
               return false;
           }
       }
    }//判断id是否与已有id重复，有返回true
    public static int inde(ArrayList<student> arr, String id){
        int flag=-1;
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i).getId().equals(id)) {
                flag=i;
            }
        }
        return flag;
    }
    public static ArrayList<student> add(ArrayList<student> arr){
        student st = new student();
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入用户的id");
        String idn = sc.next();
        if (eq(arr, idn)) {
            System.out.println("有重复的id，请另取id名");
        } else {
            st.setId(idn);
            System.out.println("请输入学生姓名");
            String name1 = sc.next();
            st.setName(name1);
            System.out.println("请输入学生年龄");
            int age = sc.nextInt();
            st.setAge(age);
            System.out.println("请输入学生家庭住址");
            String place1 = sc.next();
            st.setPlace(place1);
            arr.add(st);
            System.out.println("添加成功！");
        }
        return arr;
    }//添加对象得到新数组
    public static void prin(ArrayList<student> arr){
        if(arr.size()==0){
            System.out.println("目前数据库是空的，请先输入数据！");
        }else{
            for (int i = 0; i < arr.size(); i++) {
                System.out.println("学生id："+arr.get(i).getId()+"\t学生姓名："+arr.get(i).getName()+" \t学生年龄："+arr.get(i).getAge()+"\t学生住址："+arr.get(i).getPlace());
            }
        }
    }
    public static ArrayList<student> re(ArrayList<student> arr){
        System.out.println("请输入你要删除的id");
        Scanner sc=new Scanner(System.in);
        String x=sc.next();
        if(eq(arr,x)){
           arr.remove(inde(arr,x));
            System.out.println("删除成功！");
        }else{
            System.out.println("您要删除的id不存在，删除失败");
        }
        return arr;
    }
    public static ArrayList<student> xiugai(ArrayList<student> arr){
        System.out.println("请输入你要修改的id");
        Scanner sc=new Scanner(System.in);
        String x=sc.next();
        if(eq(arr,x)){
            int truind=inde(arr,x);
            System.out.println("请输入你修改后的名字");
            String x1=sc.next();
            arr.get(truind).setName(x1);
            System.out.println("请输入你修改后的年龄");
            int x2=sc.nextInt();
            arr.get(truind).setAge(x2);
            System.out.println("请输入你修改后的家庭住址");
            String x3=sc.next();
            arr.get(truind).setPlace(x3);
            System.out.println("修改成功！");
        }else{
            System.out.println("您要修改的id不存在，修改失败");
        }
        return arr;
    }
}

