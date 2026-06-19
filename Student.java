public class Student 
{
    private int id;
    private String name;
    private int age;
    private String email;
    private String password;

    public Student(int id, String name, int age, String email, String password) 
    {
        this.id = id;
        this.name = name;
        this.age = age;
        this.email = email;
        this.password = password;
    }

    public int getId() 
    {
        return id;
    }

    public String getName() 
    {
        return name;
    }

    public int getAge() 
    {
        return age;
    }

    public String getEmail() 
    {
        return email;
    }

    public String getPassword() 
    {
        return password;
    }

    
    public String toString() 
    {
        return "Id = " + id +
                "\nName = " + name +
                "\nAge = " + age +
                "\nEmail = " + email;
    }
}