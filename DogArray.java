public class DogArray
{
  public static void main(String[] args)
  {

    Dog[] myDogs = { new Dog("Buddy"), new Dog("Bella"), new Dog("Charlie") };

    
    Dog[] neighborsDogs = new Dog[2];

    System.out.println("My dogs:");
    for (int i = 0; i < myDogs.length; i++) {
      System.out.println("Dog " + (i + 1) + ": " + myDogs[i].getName());
    }

    
    neighborsDogs[0] = new Dog("Max");
    neighborsDogs[1] = new Dog("Luna");

    System.out.println("\nNeighbor’s dogs:");
    for (int i = 0; i < neighborsDogs.length; i++) {
      System.out.println("Dog " + (i + 1) + ": " + neighborsDogs[i].getName());
    }

    
    Dog[] friendsDogs = { new Dog("Lady"), new Dog("Tramp") };
    System.out.println("\nFriend’s dogs:");
    System.out.println(friendsDogs[0].getName() + " and " + friendsDogs[1].getName());

    // neighborsDogs[2] = new Dog("Cocoa"); 
    // This would crash the program (index out of bounds). The array only has 2 spots: [0] and [1].

    // Reassigning a new array for the neighbors (3 slots this time)
    neighborsDogs = new Dog[3];

    // System.out.println(neighborsDogs[0].getName());
    // System.out.println(neighborsDogs[1].getName());
    // These lines would cause an error since the new array is empty until we add Dog objects.

    //fill in the new dogs correctly
    neighborsDogs[0] = new Dog("Cinnamon");
    neighborsDogs[1] = new Dog("Mocha");
    neighborsDogs[2] = new Dog("Cocoa");

    System.out.println("\nUpdated Neighbor’s dogs:");
    for (Dog d : neighborsDogs) {
      System.out.println(d.getName());
    }
  }
}