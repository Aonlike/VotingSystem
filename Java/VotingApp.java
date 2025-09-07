import java.util.Scanner;

public class VotingApp {
    String name;
    int modelNumber;
    int age;
    String citizenship;
    String education;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to Inec Registration Portal.");
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Are you Nigerian? (Yes/No): ");
        String isVoterNigerian = input.nextLine();

        System.out.print("Enter your age: ");
        int voterAge = input.nextInt();
        input.nextLine();

        System.out.print("Do you reside in the registration area? (Yes/No): ");
        String residesInAreaInput = input.nextLine();
        boolean residesInArea = residesInAreaInput.equalsIgnoreCase("Yes");

        boolean eligible = eligibilityStatus(isVoterNigerian, voterAge, residesInArea);
        System.out.println("Eligibility result: " + eligible);

        System.out.print("Is the candidate nominated? (Yes/No): ");
        String IscandidateNominatedInput = input.nextLine();
        boolean IscandidateNominated = IscandidateNominatedInput.equalsIgnoreCase("Yes");

        System.out.print("Is the candidate in compliance with the Electoral Act? (true/false): ");
        boolean isInElectroalActCompliance = input.nextBoolean();

        System.out.print("Enter candidate's age: ");
        int candidateAge = input.nextInt();

        System.out.print("Enter candidate's registration fee: ");
        int candidateFee = input.nextInt();
        input.nextLine();

        String registrationResult = candidateRegistration(IscandidateNominated, isInElectroalActCompliance, candidateAge, candidateFee);
        System.out.println(registrationResult);

        votingProcess(input);
    }

    public static String candidateRegistration(boolean IscandidateNominated, boolean isInElectroalActCompliance, int candidateAge, int candidateFee) {
        if (IscandidateNominated && isInElectroalActCompliance) {
            System.out.println("Register candidate");
        }

        if (candidateAge < 18 || candidateAge > 60) {
            System.out.println("Not eligible to register");
        }

        if (candidateFee == 1000000) {
            System.out.println("Qualified to be registered for Presidential");
        } else if (candidateFee < 1000000) {
            System.out.println("Not qualified to be registered for presidential");
        }

        if (candidateFee == 500000) {
            System.out.println("Qualified to be registered for Governorship");
        } else {
            System.out.println("Not qualified to be registered for Governorship");
        }

        String[] documents = {"State of origin", "FLSC", "SSCE", "Bsc", "HND"};
        System.out.print("Required documents: ");
        for (String document : documents) {
            System.out.print(document + ", ");
        }
        System.out.println();

        return "Registration process completed";
    }

    public static boolean eligibilityStatus(String isVoterNigerian, int voterAge, boolean residesInArea) {
        boolean eligible = true;

        if (!isVoterNigerian.equalsIgnoreCase("Yes")) {
            System.out.println("You must be Nigerian to vote.");
            eligible = false;
        }

        if (voterAge < 18) {
            System.out.println("You must be at least 18 years old to vote.");
            eligible = false;
        }

        if (!residesInArea) {
            System.out.println("You must reside or originate from the registration area.");
            eligible = false;
        }

        if (eligible) {
            System.out.println("You are eligible to vote.");
        } else {
            System.out.println("You are not eligible to vote.");
        }

        return eligible;
    }

    public static void votingProcess(Scanner input) {
        System.out.println("Enter your polling unit:");
        String pollingUnit = input.nextLine();

        System.out.println("Is your name on the register? (Yes/No):");
        String nameCheck = input.nextLine();
	if(nameCheck.equalsIgnoreCase("Yes")){
	  System.out.println("Cast your vote by choosing a political party:");
        String politicalParty = input.nextLine();
	  }
	if(nameCheck.equalsIgnoreCase("No")){
	  System.out.println("You are not allowed to vote!");
	  }

        System.out.println("Use the ink to mark your choice on the ballot paper carefully to avoid rumpling.");
        System.out.println("Submit Your Ballot.");
        System.out.println("Drop your folded ballot paper into the ballot box provided.");
        System.out.println("You may leave the Polling Unit or stay at a respectful distance.");
    }
}
