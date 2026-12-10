package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;

/**
 * מוסכמת goBILDA Pinpoint (לא משנים אותה):
 *  - פוד X  = הפוד שמודד תנועה קדימה/אחורה, מחובר לפורט X של הפינפוינט.
 *  - פוד Y  = הפוד שמודד תנועה לצדדים, מחובר לפורט Y של הפינפוינט.
 *  - קדימה = X חיובי, שמאלה = Y חיובי, heading חיובי נגד כיוון השעון.
 *  - הערכים הם ביחס לשדה (לפי כיוון הרובוט בזמן האיפוס), לא ביחס לרובוט.
 * כל ההגדרות של החומרה (offsets וכיווני הפודים) נמצאות בקובץ הזה בלבד,
 * כך שאפשר למחוק את PinpointTestOpMode אחרי הבדיקה.
 */
public class PinpointOdometry {
    private GoBildaPinpointDriver pinpoint;

    // כיווני הספירה: בהנחה שהחיבור נכון, שניהם צריכים לתת ערך חיובי
    // כשהרובוט נוסע קדימה (X) ושמאלה (Y). שנה כאן רק אחרי שהחיבור נבדק.
    private static final GoBildaPinpointDriver.EncoderDirection X_POD_DIRECTION =
            GoBildaPinpointDriver.EncoderDirection.REVERSED;
    private static final GoBildaPinpointDriver.EncoderDirection Y_POD_DIRECTION =
            GoBildaPinpointDriver.EncoderDirection.FORWARD;

    // ===== המידות ביחס למרכז הרובוט (במ"מ) - כאן משנים אותן =====
    // X: הפוד שמודד תנועה קדימה, מוזז הצידה (שמאל +, ימין -)
    // Y: הפוד שמודד תנועה לצדדים, מוזז קדימה (קדימה +, אחורה -)
    private static final double X_POD_OFFSET_MM = -132;
    private static final double Y_POD_OFFSET_MM = 145;

    /** הרובוט חייב לעמוד בלי לזוז בזמן הקריאה לפונקציה הזו (כיול IMU). */
    public void init(HardwareMap hardwareMap, String deviceName) {
        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, deviceName);

        pinpoint.setOffsets(X_POD_OFFSET_MM, Y_POD_OFFSET_MM, DistanceUnit.MM);
        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpoint.setEncoderDirections(X_POD_DIRECTION, Y_POD_DIRECTION);

        pinpoint.resetPosAndIMU();
    }

    public void update() {
        if (pinpoint != null) pinpoint.update();
    }

    /** איפוס מיקום, heading ו-IMU. הרובוט צריך לעמוד במקום. */
    public void resetPose() {
        if (pinpoint != null) pinpoint.resetPosAndIMU();
    }

    /** קובע מיקום התחלתי בלי כיול IMU (למשל התחלה בנקודה ידועה בשדה). */
    public void setPose(double xMm, double yMm, double headingDeg) {
        if (pinpoint != null) {
            pinpoint.setPosition(new Pose2D(DistanceUnit.MM, xMm, yMm, AngleUnit.DEGREES, headingDeg));
        }
    }

    public Pose2D getPose() {
        if (pinpoint == null) return new Pose2D(DistanceUnit.MM, 0.0, 0.0, AngleUnit.DEGREES, 0.0);
        return pinpoint.getPosition();
    }

    public double getX(DistanceUnit unit) { return getPose().getX(unit); }

    public double getY(DistanceUnit unit) { return getPose().getY(unit); }

    public double getHeadingDeg() { return getPose().getHeading(AngleUnit.DEGREES); }

    // ערכים גולמיים של הפודים (ticks), לבדיקת חיבור וכיוון
    public int getRawX() { return pinpoint != null ? pinpoint.getEncoderX() : 0; }

    public int getRawY() { return pinpoint != null ? pinpoint.getEncoderY() : 0; }

    public GoBildaPinpointDriver.DeviceStatus getDeviceStatus() {
        return pinpoint != null ? pinpoint.getDeviceStatus() : null;
    }
}