package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "Pedro Route 2", group = "Pedro")
public class AutoRoute2 extends LinearOpMode {
    @Override
    public void runOpMode() {
        Follower follower = Constants.create(hardwareMap);
        Paths2 paths = new Paths2();
        PoseFactory poseFactory = PoseFactory.degrees();

        follower.setPose(poseFactory.of(57.9375, 11.2696, 90));

        telemetry.addLine("Ready! Pedro Route 2 loaded.");
        telemetry.update();

        waitForStart();
        if (isStopRequested()) return;

        Path[] route = {
                paths.path1(),
                paths.path2(),
                paths.path3(),
                paths.path4(),
                paths.path5()
        };

        for (int i = 0; i < route.length; i++) {
            follower.follow(route[i]);
            while (opModeIsActive() && follower.isBusy()) {
                follower.update();
                telemetry.addData("Running Path", (i + 1) + " / " + route.length);
                telemetry.addData("Pose", follower.pose());
                telemetry.update();
            }
        }
    }
}
