public class Main {
    public static void main(String[] args) {

        String[] months = {"JAN", "FEB", "MAR"};
        String[] cities = {"JHB", "DBN", "CTN", "PE"};

        String[][] speed = {
                {"128km", "138km", "139km"},
                {"155km", "129km", "175km"},
                {"129km", "130km", "185km"},
                {"195km", "155km", "221km"}
        };

        System.out.println("*********************************************************");
        System.out.println("SPEEDING FINES REPORT");
        System.out.println("*********************************************************");
        System.out.printf("%10s%10s%10s\n" + "JAN", "FEB", "MAR");

        for (int i = 0; i <= speed.length; i++) {
            System.out.printf("%10s%10s10%\n" + cities[i] + speed[i][0] + speed[i][1] + speed[i][2]);
        }

        System.out.println("*********************************************************");
        System.out.println("SPEEDING FINES STATISTICS");
        System.out.println("*********************************************************");

        String max = speed[0][0];
        String min = speed[0][0];

        for (int i = 0; i < cities.length; i++) {
            for (int x = 0; x < speed[i].length; x++) {
                if (speed[i][x] > max) {
                    max = speed[i][x];
                }
                if (speed[i][x] < min) {

                }
                    min = speed[i][x];

        System.out.println("Maximum speed captured:" + max);
        System.out.println("Minimum speed captured: " + min);

    }

}}}