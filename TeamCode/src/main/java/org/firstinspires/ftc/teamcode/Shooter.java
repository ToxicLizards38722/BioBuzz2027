package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Shooter {
    private DcMotorEx shooter;
    private PIDController pidController;
    private static Servo lockShooter;
    private double lastTargetVelocity = 0.0;

    public void init(HardwareMap hardwareMap) {
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        // אם הגלגל זורק לכיוון ההפוך, שנה את השורה הבאה ל-REVERSE
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        shooter.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        lockShooter = hardwareMap.get(Servo.class, "LockServo");

        // ערכי PIDF התחלתיים — מכוונים בזמן אמת דרך MainTeleop וה-Telemetry
        pidController = new PIDController(0.002, 0.0, 0.0, 0.0005);
    }

    public static class PIDController {
        private double Kp, Ki, Kd, Kf;
        private double lastError = 0.0;
        private double integral = 0.0;

        public PIDController(double Kp, double Ki, double Kd, double Kf) {
            this.Kp = Kp;
            this.Ki = Ki;
            this.Kd = Kd;
            this.Kf = Kf;
        }

        public void setPIDF(double Kp, double Ki, double Kd, double Kf) {
            this.Kp = Kp;
            this.Ki = Ki;
            this.Kd = Kd;
            this.Kf = Kf;
        }

        public void reset() {
            lastError = 0.0;
            integral = 0.0;
        }

        public double update(double target, double state) {
            double error = target - state;
            integral += error;
            integral = Math.max(-1000.0, Math.min(1000.0, integral));

            double derivative = error - lastError;
            lastError = error;

            return (Kf * target) + (Kp * error) + (Ki * integral) + (Kd * derivative);
        }
    }

    public void setPIDF(double Kp, double Ki, double Kd, double Kf) {
        pidController.setPIDF(Kp, Ki, Kd, Kf);
    }

    public void runAtVelocity(double targetVelocity) {
        lastTargetVelocity = targetVelocity;
        double currentVelocity = shooter.getVelocity();
        double power = pidController.update(targetVelocity, currentVelocity);
        power = Math.max(-1.0, Math.min(1.0, power));
        shooter.setPower(power);
    }

    public double getCurrentVelocity() {
        return shooter.getVelocity();
    }

    public double getTargetVelocity() {
        return lastTargetVelocity;
    }

    public double getVelocityError() {
        return lastTargetVelocity - getCurrentVelocity();
    }

    public static void LockServo(double position) {
        if (lockShooter != null) {
            lockShooter.setPosition(position);
        }
    }

    public void stop() {
        lastTargetVelocity = 0.0;
        pidController.reset();
        shooter.setPower(0.0);
    }
}