// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.constraint.SFConstraintConstants$ConstraintTypes;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class eyi
extends bty {
    private int EffectType = 0;
    private int au = 0;
    private float Magnitude = 0.0f;

    public eyi() {
        this.kXG = SFConstraintConstants$ConstraintTypes.EFFECT_EVENT_CONSTRAINT;
    }

    public int es() {
        return this.EffectType;
    }

    public void ab(int n2) {
        this.EffectType = n2;
    }

    public int m() {
        return this.au;
    }

    public void f(int n2) {
        this.au = n2;
    }

    public float OQ() {
        return this.Magnitude;
    }

    public void cJ(float f2) {
        this.Magnitude = f2;
    }

    @Override
    public boolean equals(Object object) {
        assert (this.ezX != null);
        if (object instanceof eyi) {
            eyi eyi2 = (eyi)object;
            if (super.equals(object) && this.EffectType == eyi2.es() && this.Magnitude == eyi2.OQ()) {
                return true;
            }
        }
        return false;
    }

    public String getEffectName() {
        return hsj.bvG().getName(this.EffectType);
    }

    @Override
    public void b(kcj kcj2) {
        this.bG = null;
        this.bH = null;
        if (kcj2 == null) {
            return;
        }
        if (this.aGI != kcj2.Type) {
            return;
        }
        if (kcj2 instanceof fsm) {
            fsm fsm2 = (fsm)kcj2;
            if (this.EffectType == fsm2.EffectType) {
                this.cQP = this.fR(fsm2.Magnitude);
                if (this.cQP) {
                    this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_CONSTRAINT_EVENT_OCCURED;
                }
            }
        }
    }

    @Override
    protected void a(lfn lfn2) {
        super.a(lfn2);
        eyi eyi2 = (eyi)lfn2;
        eyi2.ab(this.EffectType);
        eyi2.f(this.au);
        eyi2.cJ(this.Magnitude);
    }

    private boolean fR(float f2) {
        switch (this.au) {
            case 1: {
                return f2 >= this.Magnitude;
            }
            case 2: {
                return f2 > this.Magnitude;
            }
            case 3: {
                return f2 <= this.Magnitude;
            }
            case 4: {
                return f2 < this.Magnitude;
            }
        }
        return false;
    }
}

