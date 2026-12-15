package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.subsystems.ConstantFile;

// The blue-side TeleOp. Same as MainTeleOp, but starts at the blue start position.
@TeleOp(name = "Cuttlefish Teleop BLUE", group = "Cuttlefish")
public class BlueTeleOp extends MainTeleOp {
    public BlueTeleOp() {
        startX = ConstantFile.ShooterConstants.BlueStartX;
        startY = ConstantFile.ShooterConstants.BlueStartY;
        startHeading = ConstantFile.ShooterConstants.BlueStartHeading;
    }
}
