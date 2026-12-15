package org.firstinspires.ftc.teamcode.subsystems;

public class ConstantFile {
    public static class ShooterConstants{
        // Where the robot starts TeleOp on the field, in inches.
        // Heading is which way it faces, in degrees: 90 = up the field (+Y), towards the hives.
        public static final double RedStartX = 56;
        public static final double RedStartY = 8;
        public static final double RedStartHeading = 90;

        // Blue starts at the top of the field. -90 = facing down the field (-Y), towards the hives.
        public static final double BlueStartX = 85;
        public static final double BlueStartY = 133;
        public static final double BlueStartHeading = -90;

        // The four hives on the field, in inches: Red bottom left, Red top left, Blue bottom right, Blue top right.
        // The shooter aims at whichever one is nearest.
        public static final double[] HiveX = {57.77, 57.77, 84.43, 84.44};
        public static final double[] HiveY = {56.66, 84.24, 54.48, 81.93};

        public static final double AutoSpeed = 1460;

        public static final double Increase = 50;
        public static final double Decrease = -50;

        public static final double Blocked = 0.7;
        public static final double Unblocked = 0.2;
    }
}
