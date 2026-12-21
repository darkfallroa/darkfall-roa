// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.skill.util.SFTimeStep$CheckTypes;

public class jbk {
    public final float erV;
    public final float akd;
    public final float jtW;
    public final SFTimeStep$CheckTypes jtX;

    public jbk(float f2, float f3, float f4, SFTimeStep$CheckTypes sFTimeStep$CheckTypes) {
        this.erV = f2;
        this.akd = f3;
        this.jtW = f4;
        this.jtX = sFTimeStep$CheckTypes;
    }

    public boolean iD(float f2) {
        switch (this.jtX) {
            case NI_NI: {
                return this.erV < f2 && f2 < this.akd;
            }
            case NI_I: {
                return this.erV < f2 && f2 <= this.akd;
            }
            case I_NI: {
                return this.erV <= f2 && f2 < this.akd;
            }
            case I_I: {
                return this.erV <= f2 && f2 <= this.akd;
            }
        }
        return false;
    }
}

