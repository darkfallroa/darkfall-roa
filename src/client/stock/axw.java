// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGamelogicInfo;

public class axw
extends axy {
    private int EffectType = 0;
    private int hbd = 0;
    private float Magnitude = 0.0f;

    public axw() {
        this.hcb = SFConstraintConstants$ConstraintTypes.EFFECT_EVENT_CONSTRAINT;
    }

    public int cff() {
        return this.EffectType;
    }

    public void ans(int n) {
        this.EffectType = n;
    }

    public int cdl() {
        return this.hbd;
    }

    public void anh(int n) {
        this.hbd = n;
    }

    public float cfg() {
        return this.Magnitude;
    }

    public void acc(float f) {
        this.Magnitude = f;
    }

    @Override
    public boolean equals(Object object) {
        assert (this.hce != null);
        if (object instanceof axw) {
            axw axw2 = (axw)object;
            if (super.equals(object) && this.EffectType == axw2.cff() && this.Magnitude == axw2.cfg()) {
                return true;
            }
        }
        return false;
    }

    public String getEffectName() {
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    @Override
    public void aab(bse bse2) {
        this.hcf = null;
        this.hcg = null;
        if (bse2 == null) {
            return;
        }
        if (this.goz != bse2.Type) {
            return;
        }
        if (bse2 instanceof bsc) {
            bsc bsc2 = (bsc)bse2;
            if (this.EffectType == bsc2.EffectType) {
                this.hdm = this.acd(bsc2.Magnitude);
                if (this.hdm) {
                    this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_EVENT_OCCURED;
                }
            }
        }
    }

    @Override
    protected void aaa(axn axn2) {
        super.aaa(axn2);
        axw axw2 = (axw)axn2;
        axw2.ans(this.EffectType);
        axw2.anh(this.hbd);
        axw2.acc(this.Magnitude);
    }

    private boolean acd(float f) {
        switch (this.hbd) {
            case 1: {
                return f >= this.Magnitude;
            }
            case 2: {
                return f > this.Magnitude;
            }
            case 3: {
                return f <= this.Magnitude;
            }
            case 4: {
                return f < this.Magnitude;
            }
        }
        return false;
    }
}

