public class MainClass 
{

    public static void main(String[] args) 
    {

        Student s = new Student
        (
                101,
                "Bhushan",
                20,
                "bhushan@gmail.com",
                "Bhushan@123"
        );

        School school = new School();

        try {
            school.registration(s);
        }
        catch (InvalidNameException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidEmailException e) {
            System.out.println(e.getMessage());
        }
        catch (InvalidPasswordException e) {
            System.out.println(e.getMessage());
        }
    }
}