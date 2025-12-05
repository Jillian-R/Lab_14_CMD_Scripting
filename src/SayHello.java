public class SayHello
{
    public static void main(String[] args)
    {
        String usageMsg = "Usage: java SayHello <msg> <numReps>\nRun the program again!";
        String msg = "";
        int numReps = 0;
        if(args.length < 2) {
            System.out.println(usageMsg);
            System.exit(1);
        }
        else
        {
            msg = args[0];
            try {
                numReps = Integer.parseInt(args[1]);
            } catch (NumberFormatException e) {
                System.out.println("Illegal int argument: " + args[1] + "\nRun the program again!");
                System.exit(1);
            }
        }
        for(int reps = 0; reps < numReps; reps++)
            System.out.println(msg);


    }
}
