// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFVector3;

public class imb {
    public boolean[] aYJ = new boolean[6];
    public SFVector3 Rotation = new SFVector3();
    public int iVV = 1;
    public int iVW = 0;
    public int iVX = 1;
    public int iVY = 0;
    public boolean iVZ = false;
    public boolean iWa = false;
    public boolean iWb = false;
    public boolean iWc = false;
    public boolean iWd = false;
    public boolean iWe = false;
    public boolean csn = false;
    public boolean iWf = false;
    private jhk aaM = null;
    public gyw iWg = null;
    public zu iWh = null;

    public imb(jhk jhk2) {
        this.aaM = jhk2;
        this.iWg = new gyw(this.aaM);
        this.iWh = new zu(this.aaM);
    }

    public boolean bGb() {
        int n2 = 0;
        n2 = this.iWc ? 6 : 4;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!this.aYJ[i2]) continue;
            return true;
        }
        return false;
    }

    public boolean bGc() {
        return this.iWd != this.iWe;
    }

    public void c(int n2, double d2) {
        if (n2 == 4) {
            if (this.aaM.bPW().dy().atA().d(SFSkillExtension$ExtensionType.DOUBLE_JUMP)) {
                this.iWg.S(d2);
            }
        } else if (arc.a(this.aYJ, n2) && this.aaM.bPW().dy().atA().d(SFSkillExtension$ExtensionType.SIDE_STEP)) {
            this.iWh.c(n2, d2);
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFMovementStateInfo:");
        stringBuilder.append(" [");
        if (this.aYJ[0]) {
            stringBuilder.append(" Forward");
        }
        if (this.aYJ[1]) {
            stringBuilder.append(" Backward");
        }
        if (this.aYJ[2]) {
            stringBuilder.append(" Left");
        }
        if (this.aYJ[3]) {
            stringBuilder.append(" Right");
        }
        stringBuilder.append(" ]");
        stringBuilder.append(" NewMovementSkill='");
        stringBuilder.append(hsj.bvK().getName(this.iVW));
        stringBuilder.append("' OldMovementSkill='");
        stringBuilder.append(hsj.bvK().getName(this.iVY));
        stringBuilder.append("'");
        stringBuilder.append(" PlayerWasMoving=");
        stringBuilder.append(this.iWf);
        return stringBuilder.toString();
    }

    private String Dc(int n2) {
        switch (this.iVV) {
            case 1: {
                return "Idle";
            }
            case 2: {
                return "Slow";
            }
            case 3: {
                return "Normal";
            }
            case 4: {
                return "Fast";
            }
        }
        dkh.c(5, "SFMovementStateInfo", "getMovementStateName() MovementState is invalid: " + n2);
        return "Unknown";
    }
}

