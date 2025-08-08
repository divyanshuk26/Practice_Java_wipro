package projects;

import java.util.Scanner;

class Voter {
    private String name;
    private boolean hasVoted;
    
    public Voter(String name) {
        this.name = name;
        this.hasVoted = false;
    }
    public String getName() {
        return name;
    }

    public void castVote() {
        if (!hasVoted) {
            hasVoted = true;
            System.out.println(name + " voted successfully.");
        } else {
            System.out.println(name + " have already voted.");
        }
    }
}

public class Voting {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String voterName = scanner.nextLine();

        Voter user1 = new Voter(voterName);

        System.out.println("Welcome " + user1.getName());
        user1.castVote();
        user1.castVote(); 

        scanner.close();
    }
}
