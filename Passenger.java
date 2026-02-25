import java.util.ArrayList;

public class Passenger
{
    //variables of the passenger class
    protected String accountName;
    protected String birthday;
    protected String accountPassword;
    protected int pin;

    //sets the accountName variable to an input
    public void setAccountName(String name)
    {
        accountName = name;
    }

    //sets the accountName variable to an input
    public void setBirthday(String bday)
    {
        birthday = bday;
    }

    //sets the accountPassword variable to an input
    public void setAccountPassword(String password)
    {
        accountPassword = password;
    }

    //returns the value of accountPassword
    public String getAccountPassword()
    {
        return accountPassword;
    }

    //sets the pin to an input and checks for whether it's 4 digits
    public boolean setPin(int pin)
    {
        if (String.valueOf(pin).length() == 4)
        {
            this.pin = pin;
            return true;
        }
        else
        {
            System.out.println("Error: The PIN must be exactly 4 digits.");
            return false;
        }
    }

    /*
    Checks the password if it's a palindrome by storing it a copy of itself in an arraylist
    and a reverse version of itself in another arraylist. Then each letter is pulled one by one
    from the arraylist and is compared with one another. If one of the letters are different then
    the method will return false, if nothing then it will return true.
     */
    public boolean palindromeCheck()
    {
        ArrayList<Character> password = new ArrayList<>();
        ArrayList<Character> reversePassword = new ArrayList<>();

        for(int i = 0; i < accountPassword.length(); i++)
        {
            password.add(accountPassword.charAt(i));
        }

        for(int i = accountPassword.length() - 1; i >= 0; i--)
        {
            reversePassword.add(accountPassword.charAt(i));
        }

        for(int i = 0; i < password.size(); i++)
        {
            Character pletter = password.get(i);
            Character rPletter = reversePassword.get(i);

            if(!(pletter.equals(rPletter)))
            {
                return false;
            }
        }
        return true;
    }

    //displays the variables of the method and uses the results of palindromeCheck to determine
    //whether to print if the password was a palindrome or not
    public void display()
    {
        System.out.println(accountName + "'s Account details: \n Birthday: " + birthday + "\n Password: "
        + accountPassword + "\n PIN: " + pin);

        if (palindromeCheck() == true)
        {
            System.out.println("Your password " + accountPassword + " is a palindrome.");
        }
        else
        {
            System.out.println("Your password " + accountPassword + " is not a palindrome.");
        }

    }

    //constructor with parameters
    public Passenger(String accountName, String bDay, String password, int pin)
    {
        setAccountName(accountName);
        setBirthday(bDay);
        setAccountPassword(password);
        setPin(pin);
    }

    //constructor without parameters
    public Passenger()
    {
        accountName = "";
        birthday = "";
        accountPassword = "";
        pin = 0;
    }
}
