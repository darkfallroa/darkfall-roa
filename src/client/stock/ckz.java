// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;

public class ckz {
    public final int pwt;
    public final int pwu;

    public ckz(int n, int n2) {
        this.pwt = n;
        this.pwu = n2;
    }

    public String gie() {
        return ckt.bes(this.pwt);
    }

    public String cja() {
        return SFSpecialEffectConstants.cch(this.pwu);
    }

    public ckz gif() {
        return new ckz(this.pwt, this.pwu);
    }

    public String toString() {
        return "SFMissileSpecialEffect: MissileState='" + this.gie() + "' SpecialEffect='" + this.cja() + "'";
    }
}

