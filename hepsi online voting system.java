import java.util.Scanner;

public class onlineVoting {

    public static void main(String[]args) {
        Scanner scanner=new Scanner(System.in);
        String username="hepsi";
        String password="cnd";
        System.out.print("Enter username:");
        String enteredusername=scanner.nextLine();
        System.out.print("Enter password:");
        String enteredPassword=scanner.nextLine();
        int numCandidates=3;
        int[] voteCounts =new int[numCandidates];
        if(enteredUsername.equals(username)&& enteredPassword.equals(password)) {
            System.out.println("Login successfull");
            Scanner sc= new scanner(system.in);
            int age=0;
            System.out.println("enter your age:");
            age=sc.nextInt();
            if(age>=18) {
                System.out.println("Enter the candidate number to vote (0 to exit):");
                int candidateNumber=sc.nextInt();
                while(candidateNumber !=0) {
                    if(candidateNumber>=1 && candidateNumber<=numCandidates && age>= 18) {
                        voteCounts[candidateNumber -1]++;
                        System.out.println("Vote recorded for candidate"+candidateNumber);
                    } else {
                        System.out.println("Invaild candidate number. Try again.");

                    }
                    System.out.println("*************************************************");
                    System.out.println("NEXT:enter your age:");
                    age=sc.nextInt();
                    if(age>=18) {
                        System.out.println("Enter the candidate number to vote(0 to exit):");
                        candidateNumber=sc.nextInt();
                    }else {
                        System.out.println("your age is not up to the mark!!!!!!get out1");
                    }
                }
               }
            } else{
                System.out.println("your age is not up to the mark!!!!!!get out2");
            }           
            System.out.println("Final Vote Counts:");
            for(int i=0;i<numCandidates;i++) {
                System.out.println("candidate"+ (i+1)+":"+voteCounts[i]);

            
        } else{
            System.out.println("who are you? intruder alert!!!!!!!");
            
        }

    }
}