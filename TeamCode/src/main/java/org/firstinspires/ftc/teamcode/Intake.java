package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {
    private DcMotor intake;

    public void init(HardwareMap hardwareMap) {
        intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void pumping() {
        intake.setPower(1);
    }

    public void emission() {
        intake.setPower(-1);
    }

    public void stop() {
        intake.setPower(0);
    }

    public void operation(Gamepad gamepad) {
        if (gamepad.cross) {
            pumping();
        } else if (gamepad.circle) {
            emission();
        } else {
            stop();
        }
    }
}
