package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@TeleOp
public class MainTeleop extends LinearOpMode {
    MecanumDrive mecanumDrive = new MecanumDrive();
    Intake intake = new Intake();
    FlowerOutTake outtake = new FlowerOutTake();
    Shooter shooter = new Shooter();
    @Override
    public void runOpMode() {
        mecanumDrive.init(hardwareMap);
          intake.init(hardwareMap);
        shooter.init(hardwareMap);
        outtake.init(hardwareMap);

        waitForStart();

        while (opModeIsActive()) {
            mecanumDrive.drive(gamepad1);
            intake.operation(gamepad1);

            if (gamepad2.square) {
                shooter.runAtVelocity(-14);
            }
            if (gamepad2.triangle) {
                shooter.stop();
           }
            if (gamepad1.y ) {
                outtake.moveUp();
            } else if (gamepad1.x) {
                outtake.moveDown();
            }
        }
    }
}


