package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp(name = "MainTeleop", group = "TeleOp")
public class MainTeleop extends LinearOpMode {

    private final MecanumDrive mecanumDrive = new MecanumDrive();
    private final Intake intake = new Intake();
    private final FlowerOutTake outtake = new FlowerOutTake();
    private final Shooter shooter = new Shooter();

    // מהירות יעד התחלתית ב-ticks/sec (כיוון חיובי — שנה למינוס אם הכיוון אצלכם הפוך)
    private double shooterTargetVelocity = 1500.0;
    private boolean shooterRunning = false;

    // ערכי PIDF לקיול דרך ה-Telemetry
    private double kf = 0.0005;
    private double kp = 0.002;
    private final double ki = 0.0;
    private final double kd = 0.0;

    // מניעת לחיצה כפולה
    private boolean lastUp = false;
    private boolean lastDown = false;
    private boolean lastSquare = false;
    private boolean lastTriangle = false;
    private boolean lastP2Up = false;
    private boolean lastP2Down = false;
    private boolean lastP2Right = false;
    private boolean lastP2Left = false;
    private boolean lastP2Rb = false;
    private boolean lastP2Lb = false;

    @Override
    public void runOpMode() {
        mecanumDrive.init(hardwareMap);
        intake.init(hardwareMap);
        shooter.init(hardwareMap);
        outtake.init(hardwareMap);

        telemetry.addLine("מוכן | P2 Square/Triangle=הפעל/עצור | Up/Down=kF | Left/Right=kP | LB/RB=מהירות");
        telemetry.update();

        waitForStart();

        while (opModeIsActive()) {
            // נהיגה ואיסוף
            mecanumDrive.drive(gamepad1);
            intake.operation(gamepad1);

            // כיוון kF, kP ומהירות יעד משלט 2
            boolean p2Up = gamepad2.dpad_up;
            boolean p2Down = gamepad2.dpad_down;
            boolean p2Right = gamepad2.dpad_right;
            boolean p2Left = gamepad2.dpad_left;
            boolean p2Rb = gamepad2.right_bumper;
            boolean p2Lb = gamepad2.left_bumper;

            if (p2Up && !lastP2Up) kf += 0.0001;
            if (p2Down && !lastP2Down) kf = Math.max(0.0, kf - 0.0001);
            if (p2Right && !lastP2Right) kp += 0.0005;
            if (p2Left && !lastP2Left) kp = Math.max(0.0, kp - 0.0005);

            if (p2Rb && !lastP2Rb) shooterTargetVelocity += 100.0;
            if (p2Lb && !lastP2Lb) shooterTargetVelocity -= 100.0;

            lastP2Up = p2Up;
            lastP2Down = p2Down;
            lastP2Right = p2Right;
            lastP2Left = p2Left;
            lastP2Rb = p2Rb;
            lastP2Lb = p2Lb;

            shooter.setPIDF(kp, ki, kd, kf);

            // שליטה ב-Shooter משלט 2
            boolean currentSquare = gamepad2.square;
            boolean currentTriangle = gamepad2.triangle;

            if (currentSquare && !lastSquare) {
                shooterRunning = true;
            }
            if (currentTriangle && !lastTriangle) {
                shooterRunning = false;
                shooter.stop();
            }

            lastSquare = currentSquare;
            lastTriangle = currentTriangle;

            if (shooterRunning) {
                shooter.runAtVelocity(shooterTargetVelocity);
            }

            // שליטה ב-Outtake משלט 1
            if (gamepad1.y) {
                outtake.moveUp();
            } else if (gamepad1.x) {
                outtake.moveDown();
            }

            boolean currentUp = gamepad1.dpad_up;
            boolean currentDown = gamepad1.dpad_down;

            if (currentUp && !lastUp) {
                outtake.increasePosition();
            }
            if (currentDown && !lastDown) {
                outtake.decreasePosition();
            }

            lastUp = currentUp;
            lastDown = currentDown;

            // Telemetry לקיול
            telemetry.addData("Shooter Active", shooterRunning);
            telemetry.addData("Target Vel", "%.1f", shooter.getTargetVelocity());
            telemetry.addData("Current Vel", "%.1f", shooter.getCurrentVelocity());
            telemetry.addData("Error", "%.1f", shooter.getVelocityError());
            telemetry.addData("kF", "%.5f", kf);
            telemetry.addData("kP", "%.5f", kp);
            telemetry.addData("Outtake Servo Pos", "%.1f", outtake.getPosition());
            telemetry.update();
        }

        shooter.stop();
    }
}