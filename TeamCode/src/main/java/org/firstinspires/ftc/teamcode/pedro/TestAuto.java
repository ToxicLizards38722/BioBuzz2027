package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.line;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

@Autonomous(name = "Pedro Test Auto", group = "Pedro")
public class TestAuto extends LinearOpMode {
    @Override
    public void runOpMode() {
        Follower follower = Constants.create(hardwareMap);
        follower.setPose(Pose.zero());

        // שלב 1: 60 ס"מ (23.62 אינץ') קדימה
        Path forward = line(Pose.zero(), new Pose(23.62, 0, 0))
                .constant(Pose.zero());

        // שלב 2: 60 ס"מ (23.62 אינץ') שמאלה
        Path strafeLeft = line(new Pose(23.62, 0, 0), new Pose(23.62, 23.62, 0))
                .constant(Pose.zero());

        telemetry.addLine("Ready! Forward 60cm, then Strafe Left 60cm.");
        telemetry.update();

        waitForStart();
        if (isStopRequested()) return;

        // הרצת שלב 1
        follower.follow(forward);
        while (opModeIsActive() && follower.isBusy()) {
            follower.update();
            telemetry.addData("Step", "1 - Forward");
            telemetry.addData("Pose", follower.pose());
            telemetry.update();
        }

        // הרצת שלב 2
        follower.follow(strafeLeft);
        while (opModeIsActive() && follower.isBusy()) {
            follower.update();
            telemetry.addData("Step", "2 - Strafe Left");
            telemetry.addData("Pose", follower.pose());
            telemetry.update();
        }
    }
}
