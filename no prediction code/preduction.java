import java.util.Scanner;

public class preduction {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String playAgain;

        do {
            int myNumber = (int) (Math.random() * 100) + 1;
            int userNumber;
            int attempts = 0;
            int chances = 5;
            boolean guessed = false;

            System.out.println("\n🎮 sawagat hai apka no socho game mein!");
            System.out.println("ajmao 5 luck apne.");

            while (chances > 0) {

                System.out.print("\n daabo : ");
                userNumber = sc.nextInt();

                // Secret Cheat Code
                if (userNumber == -1) {
                    System.out.println("😎 malik app!");
                    System.out.println("Secret Number = " + myNumber);
                    continue;
                }

                attempts++;

                if (userNumber == myNumber) {
                    guessed = true;

                    System.out.println("\n🎉 7 CRORES !!!");
                    System.out.println("Attempts: " + attempts);

                    break; // Win hote hi game band
                }
                else if (userNumber > myNumber) {
                    System.out.println("ale ale so sorry chota no socho.");
                }
                else {
                    System.out.println("aree baap re itna bhi chhota nahi soch na tha.");
                }

                chances--;

                System.out.println("❤️ Chances Left: " + chances);
            }

            if (!guessed) {
                System.out.println("\n💀 Game Over!");
                System.out.println("The correct number was: " + myNumber);
            }

            System.out.print("\n🔄 Do you want to play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("\n👋 Thanks for playing!");
        sc.close();
    }
}