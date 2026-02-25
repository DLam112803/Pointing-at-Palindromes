import java.util.ArrayList;

public class FlightSchedule
{
    //variables of FlightSchedule
    protected ArrayList<String> flightsArray = new ArrayList<>();
    protected String flightBooked = "";

    //constructor without parameters
    public FlightSchedule()
    {
        flightsArray.add("Tallahassee to New York, DELTA, at 11:00 AM");
        flightsArray.add("Juno to Milwaukee, UNITED, at 11:00 AM");
        flightsArray.add("Tuscon to Nashville, SOUTHWEST, at 12:00 PM");
        flightsArray.add("Branson to Arlen, UNITED, at 2:00 PM");
        flightsArray.add("Atlanta to Chicago, DELTA, at 2:00 PM");
        flightsArray.add("Atlanta to San Francisco, NORTHWEST, at 2:15 PM");
    }

    //iterates through the arraylist flightArrays to print out each flight
    public void displayFlightSchedule()
    {
        System.out.println("Flight Schedule for today:");
        for(int i = 0; i < flightsArray.size(); i++)
        {
            System.out.println(i + ") " + flightsArray.get(i));
        }
    }

    //checks to see whether the input/choice corresponds to an existing flight to be booked
    //if not then the user will have to try again and also if the user has already booked that flight
    public void bookFlight(int userFlight)
    {
        if (userFlight >= 0 && userFlight < flightsArray.size())
        {
            if (!flightBooked.equals(flightsArray.get(userFlight)))
            {
                flightBooked = flightsArray.get(userFlight);
                System.out.println("You have booked the flight from: " + flightBooked);
            } else
            {
                System.out.println("You cannot book the same flight again.");
            }
        }
        else
        {
            System.out.println("Invalid flight #. Please select a valid flight.");
        }
    }

    //displays what the booked flight of the user or if the user has yet to book a flight
    public void displayBookedFlight()
    {
        if (flightBooked.equals(""))
        {
            System.out.println("You currently do not have a flight booked.");
        }
        else
        {
            System.out.println("Your booked flight is from " + flightBooked);
        }
    }
}
