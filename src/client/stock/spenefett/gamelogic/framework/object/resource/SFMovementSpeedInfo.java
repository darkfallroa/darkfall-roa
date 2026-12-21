// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.resource;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import spenefett.util.SFGamelogicInfo;

@XStreamAlias(value="MovementSpeedInfo")
public class SFMovementSpeedInfo {
    public String ResourceName = null;
    public int ResourceType = 0;
    public float ContactVelocityClimbing = 0.0f;
    public float ContactVelocityCrouchWalk = 0.0f;
    public float ContactVelocityWalk = 0.0f;
    public float ContactVelocityRun = 0.0f;
    public float ContactVelocityRunStrafe = 0.0f;
    public float ContactVelocitySprint = 0.0f;
    public float ContactVelocitySwim = 0.0f;
    public float ContactVelocitySwimFast = 0.0f;

    public SFMovementSpeedInfo clone() {
        SFMovementSpeedInfo sFMovementSpeedInfo = new SFMovementSpeedInfo();
        sFMovementSpeedInfo.ResourceName = this.ResourceName;
        sFMovementSpeedInfo.ResourceType = this.ResourceType;
        sFMovementSpeedInfo.ContactVelocityClimbing = this.ContactVelocityClimbing;
        sFMovementSpeedInfo.ContactVelocityCrouchWalk = this.ContactVelocityCrouchWalk;
        sFMovementSpeedInfo.ContactVelocityRun = this.ContactVelocityRun;
        sFMovementSpeedInfo.ContactVelocityRunStrafe = this.ContactVelocityRunStrafe;
        sFMovementSpeedInfo.ContactVelocitySprint = this.ContactVelocitySprint;
        sFMovementSpeedInfo.ContactVelocitySwim = this.ContactVelocitySwim;
        sFMovementSpeedInfo.ContactVelocitySwimFast = this.ContactVelocitySwimFast;
        sFMovementSpeedInfo.ContactVelocityWalk = this.ContactVelocityWalk;
        return sFMovementSpeedInfo;
    }

    public void copy(SFMovementSpeedInfo sFMovementSpeedInfo) {
        this.ContactVelocityClimbing = sFMovementSpeedInfo.ContactVelocityClimbing;
        this.ContactVelocityCrouchWalk = sFMovementSpeedInfo.ContactVelocityCrouchWalk;
        this.ContactVelocityRun = sFMovementSpeedInfo.ContactVelocityRun;
        this.ContactVelocityRunStrafe = sFMovementSpeedInfo.ContactVelocityRunStrafe;
        this.ContactVelocitySprint = sFMovementSpeedInfo.ContactVelocitySprint;
        this.ContactVelocitySwim = sFMovementSpeedInfo.ContactVelocitySwim;
        this.ContactVelocitySwimFast = sFMovementSpeedInfo.ContactVelocitySwimFast;
        this.ContactVelocityWalk = sFMovementSpeedInfo.ContactVelocityWalk;
    }

    public void scale(SFMovementSpeedInfo sFMovementSpeedInfo, float f) {
        this.ContactVelocityClimbing = sFMovementSpeedInfo.ContactVelocityClimbing * f;
        this.ContactVelocityCrouchWalk = sFMovementSpeedInfo.ContactVelocityCrouchWalk * f;
        this.ContactVelocityRun = sFMovementSpeedInfo.ContactVelocityRun * f;
        this.ContactVelocityRunStrafe = sFMovementSpeedInfo.ContactVelocityRunStrafe * f;
        this.ContactVelocitySprint = sFMovementSpeedInfo.ContactVelocitySprint * f;
        this.ContactVelocitySwim = sFMovementSpeedInfo.ContactVelocitySwim * f;
        this.ContactVelocitySwimFast = sFMovementSpeedInfo.ContactVelocitySwimFast * f;
        this.ContactVelocityWalk = sFMovementSpeedInfo.ContactVelocityWalk * f;
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public int hashCode() {
        int n = 31;
        int n2 = 1;
        n2 = 31 * n2 + (this.ResourceName == null ? 0 : this.ResourceName.hashCode());
        n2 = 31 * n2 + this.ResourceType;
        return n2;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        SFMovementSpeedInfo sFMovementSpeedInfo = (SFMovementSpeedInfo)object;
        if (this.ResourceName == null ? sFMovementSpeedInfo.ResourceName != null : !this.ResourceName.equals(sFMovementSpeedInfo.ResourceName)) {
            return false;
        }
        return this.ResourceType == sFMovementSpeedInfo.ResourceType;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMovementSpeedInfo: ResourceName='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public boolean hasSameSpeedValues(SFMovementSpeedInfo sFMovementSpeedInfo) {
        if (this.ContactVelocityClimbing != sFMovementSpeedInfo.ContactVelocityClimbing) {
            return false;
        }
        if (this.ContactVelocityCrouchWalk != sFMovementSpeedInfo.ContactVelocityCrouchWalk) {
            return false;
        }
        if (this.ContactVelocityRun != sFMovementSpeedInfo.ContactVelocityRun) {
            return false;
        }
        if (this.ContactVelocityRunStrafe != sFMovementSpeedInfo.ContactVelocityRunStrafe) {
            return false;
        }
        if (this.ContactVelocitySprint != sFMovementSpeedInfo.ContactVelocitySprint) {
            return false;
        }
        if (this.ContactVelocitySwim != sFMovementSpeedInfo.ContactVelocitySwim) {
            return false;
        }
        if (this.ContactVelocitySwimFast != sFMovementSpeedInfo.ContactVelocitySwimFast) {
            return false;
        }
        return this.ContactVelocityWalk == sFMovementSpeedInfo.ContactVelocityWalk;
    }
}

