public class GoalKeeper2
{
  public static void main(String[] args)
  {    
    int[] ourGoals = new int[28];
    int[] theirGoals = new int[28];  // initialized using new

    // Assign scores for game 1
    ourGoals[0] = 3;
    theirGoals[0] = 1;

    // Print results of the first game
    System.out.println("Game 1 results:");
    System.out.println("Our goals: " + ourGoals[0]);
    System.out.println("Their goals: " + theirGoals[0]);
  }
}