package backend;

public class MemberGym {
    private String name;
    private int age;
    private String gymPackage;

    public MemberGym(String name, int age, String gymPackage) {
        this.name = name;
        this.age = age;
        this.gymPackage = gymPackage;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGymPackage() {
        return gymPackage;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setGymPackage(String gymPackage) {
        this.gymPackage = gymPackage;
    }
}
