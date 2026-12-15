package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class HaochenShooter {
    public DcMotor shooterMotor1;
    public DcMotorEx shooterMotor2;
    public Servo ServoBlocker;

    double targetSpeed = ConstantFile.ShooterConstants.AutoSpeed;
    double offset = 0;

    public HaochenShooter(HardwareMap hardwareMap) {
        shooterMotor1 = hardwareMap.get(DcMotor.class, "shooter1");
        shooterMotor2 = hardwareMap.get(DcMotorEx.class, "shooter2");
        ServoBlocker = hardwareMap.get(Servo.class, "servoblocker");

        shooterMotor1.setDirection(DcMotor.Direction.FORWARD);
        shooterMotor2.setDirection(DcMotor.Direction.FORWARD);

        shooterMotor1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooterMotor2.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void aimAtDistance(double distance) {
        targetSpeed = ConnorRegression.speedFor(distance);
    }

    public double getTargetSpeed() {
        return targetSpeed + offset;
    }

    public double shooterVelocity() {
        return Math.abs(shooterMotor2.getVelocity());
    }

    public void FlywheelVelocity(boolean on) {
        if (on && shooterVelocity() < getTargetSpeed()) {
            shooterMotor1.setPower(1);
            shooterMotor2.setPower(1);
        } else {
            shooterMotor1.setPower(0);
            shooterMotor2.setPower(0);
        }
    }

    public void VelocityIncrease() {
        offset = offset + ConstantFile.ShooterConstants.Increase;
    }

    public void VelocityDecrease() {
        offset = offset + ConstantFile.ShooterConstants.Decrease;
    }

    public void Unblock() {
        ServoBlocker.setPosition(ConstantFile.ShooterConstants.Unblocked);
    }

    public void Block() {
        ServoBlocker.setPosition(ConstantFile.ShooterConstants.Blocked);
    }

    public double servoPosition() {
        return ServoBlocker.getPosition();
    }
}
