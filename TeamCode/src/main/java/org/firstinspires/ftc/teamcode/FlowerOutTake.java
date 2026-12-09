package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

public class FlowerOutTake {
    private Servo leftServo;
    private Servo rightServo;

    // פוזיציות קבועות עבור כפתורים Y ו-X
    public static final double UP_POSITION = 0.6;
    public static final double DOWN_POSITION = 0.2;

    // משתנה ששומר את הפוזיציה הנוכחית (מתחיל למטה)
    private double currentPosition = DOWN_POSITION;

    // גודל הקפיצה בחצים (0.1)
    private static final double STEP = 0.05;

    public void init(HardwareMap hardwareMap) {
        leftServo = hardwareMap.get(Servo.class, "leftOuttake");
        rightServo = hardwareMap.get(Servo.class, "rightOuttake");

        // היפוך כיוון לסרוו הימני
        rightServo.setDirection(Servo.Direction.REVERSE);

        // הזזה לפוזיציית ההתחלה
        updateServos();
    }

    // פונקציה להעלאה מלאה (עבור כפתור Y)
    public void moveUp() {
        currentPosition = UP_POSITION;
        updateServos();
    }

    // פונקציה להורדה מלאה (עבור כפתור X)
    public void moveDown() {
        currentPosition = DOWN_POSITION;
        updateServos();
    }

    // פונקציה שמעלה ב-0.1 (עבור חץ למעלה)
    public void increasePosition() {
        currentPosition = Range.clip(currentPosition + STEP, 0.0, 1.0);
        updateServos();
    }

    // פונקציה שמורידה ב-0.1 (עבור חץ למטה)
    public void decreasePosition() {
        currentPosition = Range.clip(currentPosition - STEP, 0.0, 1.0);
        updateServos();
    }

    // שליחת הפוזיציה לשני הסרוואים
    private void updateServos() {
        leftServo.setPosition(currentPosition);
        rightServo.setPosition(currentPosition);
    }

    // החזרת המיקום הנוכחי להצגה על מסך השלט
    public double getPosition() {
        return currentPosition;
    }
}
