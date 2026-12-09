package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

    public class PinpointOdometry {
        private GoBildaPinpointDriver pinpoint;

        // מרחקי הפודים ממרכז הרובוט במילימטרים (עדכן לפי המדידות שלך!)
        private double forwardPodOffsetMm = -132;
        private double strafePodOffsetMm = 145;
    GoBildaPinpointDriver.EncoderDirection strafeDir = GoBildaPinpointDriver.EncoderDirection.FORWARD;
        GoBildaPinpointDriver.EncoderDirection forwardDir = GoBildaPinpointDriver.EncoderDirection.REVERSED;


        public void init(
                HardwareMap hardwareMap,
                String deviceName,
                double forwardPodOffsetMm,
                double strafePodOffsetMm
        ) {
            this.forwardPodOffsetMm = forwardPodOffsetMm;
            this.strafePodOffsetMm = strafePodOffsetMm;

            pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, deviceName);
            pinpoint.setOffsets(this.forwardPodOffsetMm, this.strafePodOffsetMm, DistanceUnit.MM);
            pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
            pinpoint.setEncoderDirections(forwardDir, strafeDir);
            pinpoint.resetPosAndIMU();
        }

        public void update() {
            if (pinpoint != null) {
                pinpoint.update();
            }
        }

        public void resetPose() {
            if (pinpoint != null) {
                pinpoint.resetPosAndIMU();
            }
        }

        public Pose2D getPose() {
            if (pinpoint == null) {
                return new Pose2D(DistanceUnit.MM, 0.0, 0.0, AngleUnit.DEGREES, 0.0);
            }
            return pinpoint.getPosition();
        }

        public double getX(DistanceUnit unit) {
            return getPose().getX(unit);
        }

        public double getY(DistanceUnit unit) {
            return getPose().getY(unit);
        }

        public double getHeadingDeg() {
            return getPose().getHeading(AngleUnit.DEGREES);
        }

        public GoBildaPinpointDriver.DeviceStatus getDeviceStatus() {
            return pinpoint != null ? pinpoint.getDeviceStatus() : null;
        }
    }
