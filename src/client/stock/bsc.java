// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;

public class bsc
extends bse {
    public int AttributeType = 0;
    public int hjm = 0;
    public int EffectType = 0;
    public float Magnitude = 0.0f;

    public String getAttributeName() {
        assert (this.AttributeType > 0);
        return SFAttributeTypes.adx(this.AttributeType);
    }

    public String ext() {
        assert (this.hjm > 0);
        return SFGamelogicInfo.sbz().dww(this.hjm);
    }

    public String getEffectName() {
        assert (this.EffectType > 0);
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" CauseSkill='");
        stringBuilder.append(this.ext());
        stringBuilder.append("' Effect='");
        stringBuilder.append(this.getEffectName());
        stringBuilder.append("' Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' Magnitude=");
        stringBuilder.append(this.Magnitude);
        return stringBuilder.toString();
    }

    @Override
    protected void aac(bse bse2) {
        assert (this.AttributeType > 0);
        assert (this.hjm > 0);
        assert (this.EffectType > 0);
        super.aac(bse2);
        bsc bsc2 = (bsc)bse2;
        bsc2.AttributeType = this.AttributeType;
        bsc2.hjm = this.hjm;
        bsc2.EffectType = this.EffectType;
        bsc2.Magnitude = this.Magnitude;
    }
}

