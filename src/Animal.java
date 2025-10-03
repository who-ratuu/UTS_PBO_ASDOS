public class Animal {
    public String name;
    public String owner;
    public String type;
    public String age; 

    public Animal(String name, String owner, String type, String age) {
        this.name = name;
        this.owner = owner;
        this.type = type;
        this.age = age;
    }

    public void showInfo() {
        System.out.println("Nama: " + name + ", Pemilik: " + owner + ", Jenis: " + type + ", Umur: " + age);
    }
    }