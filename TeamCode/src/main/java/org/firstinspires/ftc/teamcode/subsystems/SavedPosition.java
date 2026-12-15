package org.firstinspires.ftc.teamcode.subsystems;


public class SavedPosition {
    public static boolean saved = false;
    public static double x, y, heading; // inches, inches, degrees
//always gets the position of the robot
    public static void save(double newX, double newY, double newHeading) {
        x = newX;
        y = newY;
        heading = newHeading;
        saved = true;
    }
}
