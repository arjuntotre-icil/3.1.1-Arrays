public class Partners
{
  public static void main(String[] args)
  {    
    
    String[] days = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

    
    String[] partners = new String[7];

    // Assign partners
    partners[1] = "Alex";      // Monday
    partners[3] = "Jordan";    // Wednesday
    partners[5] = "Taylor";    // Friday

    // Friend shares
    String[] friendPartners = partners;

    // Show both practice schedules before change
    System.out.println("Before the change:");
    System.out.println("My partner on Monday: " + partners[1]);
    System.out.println("Friend's partner on Monday: " + friendPartners[1]);

    // Change the partner for Monday
    partners[1] = "Sam";

    // Show both practice schedules after change
    System.out.println("\nAfter the change:");
    System.out.println("My partner on Monday: " + partners[1]);
    System.out.println("Friend's partner on Monday: " + friendPartners[1]);
  }
}