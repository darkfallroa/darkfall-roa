// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.trigger;

import java.util.List;
import spenefett.gamelogic.framework.object.trigger.SFTriggerVolumeDefinition$Shapes;
import spenefett.util.SFVector3;

public class SFTriggerVolumeDefinition {
    public String Name = "";
    public SFTriggerVolumeDefinition$Shapes cqlc = SFTriggerVolumeDefinition$Shapes.SPHERE;
    public SFVector3 Position = new SFVector3();
    public float Radius = 0.0f;
    public float cqfx = 0.0f;
    public float cqld = 0.0f;
    public float cqle = 0.0f;
    public SFVector3 Rotation = new SFVector3();
    public float cqlf = 0.0f;
    public boolean Enabled = true;
    public String cqlg = null;
    public String cqlh = null;
    public SFVector3 cqli = null;
    public List cqlj = ner.rzj();
    public List cqlk = ner.rzj();

    public float xqm() {
        switch (this.cqlc.ordinal()) {
            case 0: {
                return this.Radius;
            }
            case 2: {
                return (float)Math.sqrt(this.Radius * this.Radius + this.cqld * this.cqld);
            }
            case 1: {
                return (float)Math.sqrt(this.cqfx * this.cqfx + this.cqld * this.cqld + this.cqle * this.cqle);
            }
        }
        return this.Radius;
    }

    public boolean anm(SFVector3 sFVector3) {
        if (sFVector3 == null) {
            return false;
        }
        SFVector3 sFVector32 = new SFVector3(sFVector3.x - this.Position.x, sFVector3.y - this.Position.y, sFVector3.z - this.Position.z);
        if (this.cqlc != SFTriggerVolumeDefinition$Shapes.SPHERE && this.xqn()) {
            nir nir2 = new nir();
            nir2.akb(this.Rotation);
            nir2.shp();
            sFVector32 = nir2.akc(sFVector32);
        }
        switch (this.cqlc.ordinal()) {
            case 0: {
                return sFVector32.x * sFVector32.x + sFVector32.y * sFVector32.y + sFVector32.z * sFVector32.z <= this.Radius * this.Radius;
            }
            case 2: {
                if (Math.abs(sFVector32.y) > this.cqld) {
                    return false;
                }
                return sFVector32.x * sFVector32.x + sFVector32.z * sFVector32.z <= this.Radius * this.Radius;
            }
            case 1: {
                return Math.abs(sFVector32.x) <= this.cqfx && Math.abs(sFVector32.y) <= this.cqld && Math.abs(sFVector32.z) <= this.cqle;
            }
        }
        return false;
    }

    public boolean xqn() {
        if (this.Rotation == null) {
            return false;
        }
        return Math.abs(this.Rotation.x) > 1.0E-4f || Math.abs(this.Rotation.y) > 1.0E-4f || Math.abs(this.Rotation.z) > 1.0E-4f;
    }

    public boolean xqo() {
        if (this.Name == null || this.Name.trim().isEmpty()) {
            return false;
        }
        if (this.cqlc == null || this.Position == null) {
            return false;
        }
        if (this.xqm() <= 0.0f) {
            return false;
        }
        return !this.cqlk.isEmpty();
    }

    public String toString() {
        return "TriggerVolume[" + this.Name + "] " + String.valueOf((Object)this.cqlc) + (this.xqn() ? " rotated" : "") + " at " + String.valueOf(this.Position) + " boundingRadius=" + this.xqm() + " conditions=" + this.cqlj.size() + " actions=" + this.cqlk.size() + (String)(this.cqlg != null ? " beacon=" + this.cqlg + " at " + String.valueOf(this.cqli) : "");
    }
}

