package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Shooter {
    private DcMotorEx shooter;
    private PIDController pidController;
    private static Servo lockShooter;

    public void init(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        lockShooter = hardwareMap.get(Servo.class, "LockServo");

        pidController = new PIDController(0.05, 0.0, 0.0);
    }

    public static class PIDController {
        private double Kp, Ki, Kd;
        private double lastError = 0;
        private double integral = 0;

        public PIDController(double Kp, double Ki, double Kd) {
            this.Kp = Kp;
            this.Ki = Ki;
            this.Kd = Kd;
        }

        public double update(double target, double state) {
            double error = target - state;
            integral += error;
            integral = Math.max(-100, Math.min(100, integral));

            double derivative = error - lastError;
            lastError = error;

            return (Kp * error) + (Ki * integral) + (Kd * derivative);
        }
    }

    public void runAtVelocity(double targetVelocity) {
        double currentVelocity = shooter.getVelocity();
        double power = pidController.update(targetVelocity, currentVelocity);
        power = Math.max(-1.0, Math.min(1.0, power));
        shooter.setPower(power);
    }

    public static void LockServo(double position) {
        if (lockShooter != null) {
            lockShooter.setPosition(position);
        }
    }

    public void stop() {
        shooter.setPower(0);
    }
}