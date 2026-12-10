package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@TeleOp(name = "Pinpoint Test", group = "Test")
public class PinpointTestOpMode extends LinearOpMode {

    @Override
    public void runOpMode() {
        PinpointOdometry odometry = new PinpointOdometry();

        telemetry.addLine("מאפס Pinpoint - אל תזיז את הרובוט");
        telemetry.update();
        odometry.init(hardwareMap, "pinpoint");
        sleep(500);

        telemetry.addLine("מוכן. A = איפוס");
        telemetry.addLine("בדיקה ב-heading 0: קדימה => X+ בלבד, שמאלה => Y+ בלבד");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            odometry.update();

            if (gamepad1.a) odometry.resetPose();

            telemetry.addData("Status", odometry.getDeviceStatus());
            telemetry.addData("X (mm) קדימה", "%.1f", odometry.getX(DistanceUnit.MM));
            telemetry.addData("Y (mm) שמאלה", "%.1f", odometry.getY(DistanceUnit.MM));
            telemetry.addData("Heading (deg)", "%.1f", odometry.getHeadingDeg());
            telemetry.addData("raw X pod ticks", odometry.getRawX());
            telemetry.addData("raw Y pod ticks", odometry.getRawY());
            telemetry.update();
        }
    }
}