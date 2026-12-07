package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerOutTake {
    // הגדרת 2 הסרוואים
    private Servo leftServo;
    private Servo rightServo;

    // הגדרת ערכי הפוזיציות (מספרים בין 0.0 ל-1.0 - יש לכייל לפי הרובוט שלכם!)
    public static final double UP_POSITION = 0.8;   // פוזיציה למעלה
    public static final double DOWN_POSITION = 0.2; // פוזיציה למטה

    public void init(HardwareMap hardwareMap) {
        // חיבור הסרוואים לפי השמות שהגדרתם ב-Configuration בשלט
        leftServo = hardwareMap.get(Servo.class, "leftOuttake");
        rightServo = hardwareMap.get(Servo.class, "rightOuttake");

        // אם הסרוואים מורכבים אחד מול השני (מראה), חובה להפוך את כיוון אחד מהם!
        rightServo.setDirection(Servo.Direction.REVERSE);

        // קביעת פוזיציית התחלה בטוחה (למשל למטה)
        moveDown();
    }

    // פונקציה להעלאה למעלה
    public void moveUp() {
        leftServo.setPosition(UP_POSITION);
        rightServo.setPosition(UP_POSITION);
    }

    // פונקציה להורדה למטה
    public void moveDown() {
        leftServo.setPosition(DOWN_POSITION);
        rightServo.setPosition(DOWN_POSITION);
    }

}

