/*
There is one running race between Diffrent Participants.
So in that race two partners need to finish the race.
There are four rounds  of race in the each lane length is 100m.
So in that one participant will cover 30% of the lane length and another 
will cover remaining length.So print the each participant length int the race. 
*/

public class Problem{
    public static void main(String args[]){
        int rounds = 4;
        int lane = 100;
        int firstParticipantPercent = 30;

        int firstParticipant = rounds * lane *  firstParticipantPercent / 100;
        int secondParticipant = rounds * lane - firstParticipant;

        System.out.println("The Distance Covered By First participant is : "+firstParticipant);
        System.out.println("The Distance Covered By Second participant is : "+secondParticipant);
    }
}