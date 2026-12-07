package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class LockShooter {
    private CRServo lockServo1;
    private CRServo lockServo2;

    public void init(HardwareMap hardwareMap) {
        lockServo1 = hardwareMap.get(CRServo.class, "lock_servo_1");
        lockServo2 = hardwareMap.get(CRServo.class, "lock_servo_2");
    }

    public void setLockPower(double power) {
        lockServo1.setPower(power);
        lockServo2.setPower(power);
    }

    public void runAtVelocity(double velocity) {
    }

    public void stop() {
    }
}