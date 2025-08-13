public class student {
    private String id;
    private String name;
    private int age;
    private String place;
    public student(){}
    public student(String id,String name,int age,String place){
        this.age=age;
        this.name=name;
        this.id=id;
        this.place=place;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPlace() {
        return place;
    }

    public void setPlace(String place) {
        this.place = place;
    }
}
