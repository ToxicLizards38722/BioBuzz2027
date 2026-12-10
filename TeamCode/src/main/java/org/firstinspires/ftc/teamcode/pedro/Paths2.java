package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

public class Paths2 {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(57.9375, 11.2696, 90);
    private final Pose path1 = poseFactory.of(23.1203, 47.4818, 90);
    private final Pose point2 = poseFactory.of(23.22, 117.9167, 89.9189);
    private final Pose point3 = poseFactory.of(118.7643, 118.7038, 0.472);
    private final Pose point4 = poseFactory.of(118.401, 46.7731, -90.2894);
    private final Pose point5 = poseFactory.of(88.6721, 21.0403, -139.1212);

    public Path path1() {
        return line(start, path1).constant(path1);
    }

    public Path path2() {
        return line(path1, point2).tangent();
    }

    public Path path3() {
        return line(point2, point3).tangent();
    }

    public Path path4() {
        return line(point3, point4).tangent();
    }

    public Path path5() {
        return line(point4, point5).tangent();
    }
}
