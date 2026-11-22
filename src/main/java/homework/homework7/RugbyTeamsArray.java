package homework.homework7;

public class RugbyTeamsArray {

    public static void main(String[] args) {

        int minAge =  18;
        int maxAge = 45;
        int totalAge1 = 0;
        int totalAge2 = 0;
        int[] agesTeam1 = new int[25];
        int[] agesTeam2 = new int[25];


        for (int i = 0; i < 25; i++) {
            int age = (int) (Math.random() * (maxAge - minAge + 1)) + minAge;
            agesTeam1[i] = age;
            totalAge1 = totalAge1 + age; }
        int team1 = totalAge1 / 25;

        for (int i = 0; i < 25; i++) {
            int age = (int) (Math.random() * (maxAge - minAge + 1)) + minAge;
            agesTeam2[i] = age;
            totalAge2 = totalAge2 + age; }
        int team2 = totalAge2 / 25;

        if ( totalAge1 > totalAge2)
            System.out.println("Average age of Team 1: " + team1 + "\nThe average age of Team 1 is higher than that of Team 2.");
        if (totalAge2 > totalAge1)
            System.out.println("Average age of Team 2: " + team2 + "\nThe average age of Team 2 is higher than that of Team 1.");
        if (totalAge1 == totalAge2)
            System.out.println("Team 1: " + team1 + "\nTeam 2: " + team2 + "\nThe average age of both teams is the same.");
    }
}

