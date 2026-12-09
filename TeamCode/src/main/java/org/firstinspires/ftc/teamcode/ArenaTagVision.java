package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;

import java.util.List;

    class ArenaTagVision {
        private VisionPortal visionPortal;
        private AprilTagProcessor aprilTagProcessor;

        public void init(HardwareMap hardwareMap, String webcamName) {
            aprilTagProcessor = new AprilTagProcessor.Builder().build();

            visionPortal = new VisionPortal.Builder()
                    .setCamera(hardwareMap.get(WebcamName.class, webcamName))
                    .addProcessor(aprilTagProcessor)
                    .build();
        }

        public List<AprilTagDetection> getDetections() {
            if (aprilTagProcessor == null) {
                return List.of();
            }
            return aprilTagProcessor.getDetections();
        }

        public AprilTagDetection getFirstDetection() {
            List<AprilTagDetection> detections = getDetections();
            return detections.isEmpty() ? null : detections.get(0);
        }

        public void close() {
            if (visionPortal != null) {
                visionPortal.close();
            }
        }
    }

