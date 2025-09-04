// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package cheesy.lib.subsystems.vision;

import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Pose3d;

/** Add your docs here. */
public class VisionMeasurement {
    public enum measurementType {
        MultiTag,
        SingleTag,
        MegaTag
    }

    public int[] seenTags;
    public double[] distance;
    public Pose3d[] tagPoses;
    public Pose2d estimatedPose;
    public measurementType type;
}