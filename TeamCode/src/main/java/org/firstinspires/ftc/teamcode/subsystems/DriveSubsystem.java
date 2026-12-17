package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


public class DriveSubsystem {
    private DcMotor fl, fr, bl, br;
    private GoBildaPinpointDriver pinpoint;

    private double startX, startY, startHeading;

    private double driverForward;

    public DriveSubsystem(HardwareMap hardwareMap) {
        fl = hardwareMap.get(DcMotor.class, DriveConstants.FRONT_LEFT_NAME);
        fr = hardwareMap.get(DcMotor.class, DriveConstants.FRONT_RIGHT_NAME);
        bl = hardwareMap.get(DcMotor.class, DriveConstants.BACK_LEFT_NAME);
        br = hardwareMap.get(DcMotor.class, DriveConstants.BACK_RIGHT_NAME);

        fl.setPower(0);
        fr.setPower(0);
        bl.setPower(0);
        br.setPower(0);

        fl.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        fr.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        bl.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        br.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        fl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        fr.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        bl.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        br.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        fl.setDirection(DriveConstants.FRONT_LEFT_DIRECTION);
        fr.setDirection(DriveConstants.FRONT_RIGHT_DIRECTION);
        bl.setDirection(DriveConstants.BACK_LEFT_DIRECTION);
        br.setDirection(DriveConstants.BACK_RIGHT_DIRECTION);

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, DriveConstants.PINPOINT_NAME);
        pinpoint.setOffsets(2.5, -62.5, DistanceUnit.MM);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.REVERSED,
                                      GoBildaPinpointDriver.EncoderDirection.FORWARD);
        pinpoint.resetPosAndIMU();
    }

    public void setStart(double x, double y, double heading) {
        startX = x;
        startY = y;
        startHeading = heading;
        SavedPosition.save(x, y, heading);
    }

    public void setDriverForward(double heading) {
        driverForward = heading;
    }

    private void recordPosition() {
        double pinpointX = pinpoint.getPosition().getX(DistanceUnit.INCH);
        double pinpointY = pinpoint.getPosition().getY(DistanceUnit.INCH);
        double turned = pinpoint.getPosition().getHeading(AngleUnit.DEGREES);

        double angle = Math.toRadians(startHeading);
        double fieldX = startX + pinpointX * Math.cos(angle) - pinpointY * Math.sin(angle);
        double fieldY = startY + pinpointX * Math.sin(angle) + pinpointY * Math.cos(angle);
        double fieldHeading = startHeading + turned;

        SavedPosition.save(fieldX, fieldY, fieldHeading);
    }

    public double distanceToHive() {
        double nearest = 0;

        for (int i = 0; i < ConstantFile.ShooterConstants.HiveX.length; i++) {
            double dx = ConstantFile.ShooterConstants.HiveX[i] - SavedPosition.x;
            double dy = ConstantFile.ShooterConstants.HiveY[i] - SavedPosition.y;
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (i == 0 || distance < nearest) {
                nearest = distance;
            }
        }

        return nearest;
    }

    public void drive(double forward, double right, double clockwise, double scale) {
        pinpoint.update();

        if (pinpoint.getDeviceStatus() != GoBildaPinpointDriver.DeviceStatus.READY) {
            stop();
            return;
        }

        double turned = pinpoint.getPosition().getHeading(AngleUnit.DEGREES);
        double heading = Math.toRadians(turned + startHeading - driverForward);

        if (!Double.isFinite(heading)) {
            stop();
            return;
        }

        recordPosition();

        double robotForward = forward * Math.cos(heading) - right * Math.sin(heading);
        double robotRight = forward * Math.sin(heading) + right * Math.cos(heading);

        double power = scale;
        if (power > 1) {
            power = 1;
        }
        if (power < 0) {
            power = 0;
        }

        double total = Math.abs(robotForward) + Math.abs(robotRight) + Math.abs(clockwise);
        if (total < 1) {
            total = 1;
        }

        double gain = power / total;

        fl.setPower((robotForward + robotRight + clockwise) * gain);
        fr.setPower((robotForward - robotRight - clockwise) * gain);
        bl.setPower((robotForward - robotRight + clockwise) * gain);
        br.setPower((robotForward + robotRight - clockwise) * gain);
    }

    public void stop() {
        fl.setPower(0);
        fr.setPower(0);
        bl.setPower(0);
        br.setPower(0);
    }
}
