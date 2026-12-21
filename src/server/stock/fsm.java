// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fsm
extends kcj {
    public int AttributeType = 0;
    public int IY = 0;
    public int EffectType = 0;
    public float Magnitude = 0.0f;

    public String getAttributeName() {
        assert (this.AttributeType > 0);
        return nc.bg(this.AttributeType);
    }

    public String aWf() {
        assert (this.IY > 0);
        return hsj.bvK().getName(this.IY);
    }

    public String getEffectName() {
        assert (this.EffectType > 0);
        return hsj.bvG().getName(this.EffectType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" CauseSkill='");
        stringBuilder.append(this.aWf());
        stringBuilder.append("' Effect='");
        stringBuilder.append(this.getEffectName());
        stringBuilder.append("' Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' Magnitude=");
        stringBuilder.append(this.Magnitude);
        return stringBuilder.toString();
    }

    @Override
    protected void d(kcj kcj2) {
        assert (this.AttributeType > 0);
        assert (this.IY > 0);
        assert (this.EffectType > 0);
        super.d(kcj2);
        fsm fsm2 = (fsm)kcj2;
        fsm2.AttributeType = this.AttributeType;
        fsm2.IY = this.IY;
        fsm2.EffectType = this.EffectType;
        fsm2.Magnitude = this.Magnitude;
    }
}

