package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "Localization Test", group = "Pedro")
public class LocalizationTest extends LinearOpMode {
    @Override
    public void runOpMode() {
        Follower follower = Constants.create(hardwareMap);
        telemetry.addLine("Ready! Press Play and push the robot.");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            follower.update();
            telemetry.addData("Position (X, Y, Heading)", follower.pose());
            telemetry.update();
        }
    }
}
