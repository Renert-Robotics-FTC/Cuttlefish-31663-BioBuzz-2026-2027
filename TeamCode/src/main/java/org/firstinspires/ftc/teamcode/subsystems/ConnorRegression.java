package org.firstinspires.ftc.teamcode.subsystems;

public class ConnorRegression {

    static double[] distances = {24, 48, 72, 96};
    static double[] speeds = {1220, 1340, 1460, 1580};

    public static double speedFor(double distance) {
        int n = distances.length;
        double sumX = 0;
        double sumY = 0;
        double sumXY = 0;
        double sumXX = 0;

        for (int i = 0; i < n; i++) {
            double x = distances[i];
            double y = speeds[i];
            sumX = sumX + x;
            sumY = sumY + y;
            sumXY = sumXY + x * y;
            sumXX = sumXX + x * x;
        }

        double slope = (n * sumXY - sumX * sumY) / (n * sumXX - sumX * sumX);
        double startSpeed = (sumY - slope * sumX) / n;

        return slope * distance + startSpeed;
    }
}
