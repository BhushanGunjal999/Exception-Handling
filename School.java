public class School 
{

    public void registration(Student s) 
    {

        RuntimeException r = verify(s);

        if (r == null) {
            home(s);
        } else {
            throw r;
        }
    }

    private RuntimeException verify(Student s) 
    {

        String name = s.getName();

        if (!name.matches("[A-Za-z]{3,15}")) 
        {
            return new InvalidNameException(
                    "Name should contain only alphabets and length must be 3 to 15");
        }


        if (s.getAge() < 5) 
        {
            return new InvalidAgeException(
                    "Age should be greater than or equal to 5");
        }

        
        String email = s.getEmail();

        if (!(email.endsWith("@gmail.com")
                || email.endsWith("@hotmail.com")
                || email.endsWith("@outlook.com"))) 
        {

            return new InvalidEmailException(
                    "Email should belong to gmail, hotmail or outlook");
        }

        
        String password = s.getPassword();

        if (password.length() < 8 || password.length() > 15) 
        {
            return new InvalidPasswordException(
                    "Password length should be between 8 and 15");
        }

        if (!(password.matches(".*[A-Z].*")
                && password.matches(".*[a-z].*")
                && password.matches(".*\\d.*")
                && password.matches(".*[@#$%^&+=!].*"))) 
        {

            return new InvalidPasswordException(
                    "Password must contain uppercase, lowercase, digit and special character");
        }

        return null;
    }

    private void home(Student s) 
    {
        System.out.println(s);
    }
}