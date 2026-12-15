package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.ConstantFile;
import org.firstinspires.ftc.teamcode.subsystems.DriveConstants;
import org.firstinspires.ftc.teamcode.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.HaochenShooter;
import org.firstinspires.ftc.teamcode.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.subsystems.SavedPosition;

// The red-side TeleOp. BlueTeleOp is the same code with a different start position.
@TeleOp(name = "Cuttlefish Teleop RED", group = "Cuttlefish")
public class MainTeleOp extends LinearOpMode {

    // Where the robot starts on the field.
    double startX = ConstantFile.ShooterConstants.RedStartX;
    double startY = ConstantFile.ShooterConstants.RedStartY;
    double startHeading = ConstantFile.ShooterConstants.RedStartHeading;

    @Override
    public void runOpMode() throws InterruptedException {
        DriveSubsystem drive = new DriveSubsystem(hardwareMap);
        HaochenShooter shoot = new HaochenShooter(hardwareMap);
        IntakeSubsystem intake = new IntakeSubsystem(hardwareMap);

        if (SavedPosition.saved) {
            drive.setStart(SavedPosition.x, SavedPosition.y, SavedPosition.heading);
            telemetry.addLine("Starting from the last recorded position");
        } else {
            drive.setStart(startX, startY, startHeading);
            telemetry.addLine("Starting from the fixed start position");
        }
        telemetry.update();

        drive.setDriverForward(startHeading - 90);

        boolean shouldShoot = false;
        boolean shouldBlock = false;
        boolean wasBPressed = false;
        boolean wasBumperPressed = false;
        boolean wasDpadPressed = false;

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad2.b && !wasBPressed) {
                shouldShoot = !shouldShoot;
            }
            wasBPressed = gamepad2.b;

            if (gamepad2.right_bumper && !wasBumperPressed) {
                shouldBlock = !shouldBlock;
            }
            wasBumperPressed = gamepad2.right_bumper;

            if (gamepad2.dpad_up && !wasDpadPressed) {
                shoot.VelocityIncrease();
            }
            if (gamepad2.dpad_down && !wasDpadPressed) {
                shoot.VelocityDecrease();
            }
            wasDpadPressed = gamepad2.dpad_up || gamepad2.dpad_down;

            shoot.aimAtDistance(drive.distanceToHive());
            shoot.FlywheelVelocity(shouldShoot);

            if (shouldBlock) {
                shoot.Block();
            } else {
                shoot.Unblock();
            }

            double forward = deadband(-gamepad1.left_stick_y);
            double right = deadband(gamepad1.left_stick_x);
            double turn = deadband(gamepad1.right_stick_x);
            drive.drive(forward, right, turn, DriveConstants.DRIVE_POWER);

            intake.update(gamepad1.left_bumper, gamepad1.right_trigger_pressed);

            telemetry.addData("Blocker position", shoot.servoPosition());
            telemetry.addData("Distance to hive", drive.distanceToHive());
            telemetry.addData("Target speed", shoot.getTargetSpeed());
            telemetry.addData("Shooter velocity", shoot.shooterVelocity());
            telemetry.update();
            idle();
        }

        drive.stop();
        intake.update(false, false);
        shoot.FlywheelVelocity(false);
        shoot.Block();
    }

    private double deadband(double value) {
        double d = DriveConstants.STICK_DEADBAND;

        if (value > d) {
            return (value - d) / (1 - d);
        }
        if (value < -d) {
            return (value + d) / (1 - d);
        }
        return 0;
    }
}
