class VotingApp:
    def __init__(self):
        self.name = ""
        self.modelNumber = 0
        self.age = 0
        self.citizenship = ""
        self.education = ""

def eligibilityStatus(isVoterNigerian, voterAge, residesInArea):
    eligible = True

    if isVoterNigerian.lower() != "yes":
        print("You must be Nigerian to vote.")
        eligible = False

    if voterAge < 18:
        print("You must be at least 18 years old to vote.")
        eligible = False

    if not residesInArea:
        print("You must reside or originate from the registration area.")
        eligible = False

    if eligible:
        print("You are eligible to vote.")
    else:
        print("You are not eligible to vote.")

    return eligible

def candidateRegistration(IscandidateNominated, isInElectroalActCompliance, candidateAge, candidateFee):
    if IscandidateNominated and isInElectroalActCompliance:
        print("Register candidate")

    if candidateAge < 18 or candidateAge > 60:
        print("Not eligible to register")

    if candidateFee == 1000000:
        print("Qualified to be registered for Presidential")
    elif candidateFee < 500000:
        print("Not qualified to be registered for presidential")

    if candidateFee == 100000:
        print("Qualified to be registered for Governorship")
    else:
        print("Not qualified to be registered for Governorship")

    documents = ["State of origin", "FLSC", "SSCE", "Bsc", "HND"]
    for document in documents:
        print(document + ", ", end="")

    return "Registration process completed"

def votingProcess():
    print("Enter your polling unit")
    pollingUnits = input()

    print("Is your name on the register? (Yes/No)")
    name = input()
    
    print("Cast your vote by choosing a political party")
    politicalParty = input()

    print("Use the ink to mark your choice the ballot paper carefully to avoid rumpling")
    print("Submit Your Ballot")
    print("Drop your folded ballot paper into the ballot box provided.")
    print("You may leave the Polling Unit or stay at a respectful distance.")


print("Welcome to Inec Registration Portal.")
print("Enter your name: ")
name = input()

print("Are you Nigerian? (Yes/No): ")
isVoterNigerian = input()

print("Enter your age: ")
voterAge = int(input())

print("Do you reside in the registration area? (Yes/No): ")
residesInAreaInput = input()
residesInArea = residesInAreaInput.lower() == "yes"

eligible = eligibilityStatus(isVoterNigerian, voterAge, residesInArea)
print("Eligibility result: " + str(eligible))

print("Is the candidate nominated? (Yes/No): ")
IscandidateNominatedInput = input()
IscandidateNominated = IscandidateNominatedInput.lower() == "yes"

print("Is the candidate in compliance with the Electoral Act? (true/false): ")
isInElectroalActCompliance = input().lower() == "true"

print("Enter candidate's age: ")
candidateAge = int(input())

print("Enter candidate's registration fee: ")
candidateFee = int(input())

registrationResult = candidateRegistration(IscandidateNominated, isInElectroalActCompliance, candidateAge, candidateFee)
print(registrationResult)


votingProcess()