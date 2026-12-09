package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@TeleOp(name = "Pinpoint Test", group = "Test")
public class PinpointTestOpMode extends LinearOpMode {

    @Override
    public void runOpMode() {
        PinpointOdometry odometry = new PinpointOdometry();

        // שנה את "pinpoint" לשם שמוגדר ב-Configuration, ואת המידות (במ"מ) למדידות שלך
        odometry.init(
                hardwareMap,
                "pinpoint",
                -132, // forwardPodOffsetMm
               145
        );

        telemetry.addLine("Pinpoint מוכן. לחץ PLAY ואז הזז/סובב את הרובוט ובדוק ערכים");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            odometry.update();

            if (gamepad1.a) {
                odometry.resetPose();
            }

            telemetry.addData("Status", odometry.getDeviceStatus());
            telemetry.addData("X (mm)", "%.1f", odometry.getX(DistanceUnit.MM));
            telemetry.addData("Y (mm)", "%.1f", odometry.getY(DistanceUnit.MM));
            telemetry.addData("Heading (deg)", "%.1f", odometry.getHeadingDeg());
            telemetry.addLine("לחץ A לאיפוס מיקום ו-IMU");
            telemetry.update();
        }
    }
}