// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGamelogicInfo;

public class azq {
    private int hhe = 0;
    private int hhf = 0;
    private int AttributeType = 0;
    private int EffectType = 0;
    private int ResourceType = 0;
    private int SkillType = 0;
    private float hhg = 0.0f;

    public int chn() {
        return this.hhe;
    }

    public void aom(int n) {
        this.hhe = n;
    }

    public int cho() {
        return this.hhf;
    }

    public void aon(int n) {
        this.hhf = n;
    }

    public int cdo() {
        return this.AttributeType;
    }

    public void ani(int n) {
        this.AttributeType = n;
    }

    public int cff() {
        return this.EffectType;
    }

    public void ans(int n) {
        this.EffectType = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    public float getEnchantmentMagnitude() {
        return this.hhg;
    }

    public void acj(float f) {
        this.hhg = f;
    }

    public azq chp() {
        azq azq2 = new azq();
        azq2.aom(this.hhe);
        azq2.aon(this.hhf);
        azq2.ani(this.AttributeType);
        azq2.ans(this.EffectType);
        azq2.aai(this.ResourceType);
        azq2.aep(this.SkillType);
        azq2.acj(this.hhg);
        return azq2;
    }

    public boolean equals(Object object) {
        if (object instanceof azq) {
            azq azq2 = (azq)object;
            if (this.hhe != azq2.chn()) {
                return false;
            }
            if (this.hhf != azq2.cho()) {
                return false;
            }
            if (this.AttributeType != azq2.cdo()) {
                return false;
            }
            if (this.EffectType != azq2.cff()) {
                return false;
            }
            if (this.ResourceType != azq2.getResourceType()) {
                return false;
            }
            return this.SkillType == azq2.aod();
        }
        return false;
    }

    public String chq() {
        assert (this.hhe > 0);
        return azs.aop(this.hhe);
    }

    public String chr() {
        assert (this.hhf > 0);
        return azs.aoq(this.hhf);
    }

    public String getAttributeName() {
        assert (this.AttributeType > 0);
        return SFAttributeTypes.adx(this.AttributeType);
    }

    public String getEffectName() {
        assert (this.EffectType > 0);
        return SFGamelogicInfo.sbv().dww(this.EffectType);
    }

    public String chs() {
        assert (this.AttributeType > 0);
        int n = SFAttributeTypes.aan(this.AttributeType, 0);
        return SFAttributeTypes.adx(n);
    }

    public String cht() {
        assert (this.AttributeType > 0);
        int n = SFAttributeTypes.aea(this.AttributeType);
        return SFAttributeTypes.aeb(n);
    }

    public String getResourceName() {
        assert (this.ResourceType > 0);
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String getSkillName() {
        assert (this.SkillType > 0);
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public void reset() {
        this.hhe = 0;
        this.hhf = 0;
        this.AttributeType = 0;
        this.EffectType = 0;
        this.ResourceType = 0;
        this.SkillType = 0;
        this.hhg = 0.0f;
    }

    public String toString() {
        assert (this.hhe > 0);
        assert (this.hhf > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEnchantmentConfiguration: EnchantmentClass='");
        stringBuilder.append(this.chq());
        stringBuilder.append("' ItemClass='");
        stringBuilder.append(this.chr());
        stringBuilder.append("' ");
        switch (this.hhe) {
            case 1: {
                assert (this.SkillType > 0);
                assert (this.EffectType > 0);
                stringBuilder.append("Skill='");
                stringBuilder.append(this.getSkillName());
                stringBuilder.append("' Effect='");
                stringBuilder.append(this.getEffectName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.hhg);
                break;
            }
            case 2: {
                assert (this.SkillType > 0);
                stringBuilder.append("Skill='");
                stringBuilder.append(this.getSkillName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.hhg);
                break;
            }
            case 3: {
                assert (this.ResourceType > 0);
                stringBuilder.append("Resource='");
                stringBuilder.append(this.getResourceName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.hhg);
                break;
            }
            case 4: {
                assert (this.AttributeType > 0);
                stringBuilder.append("Attribute='");
                stringBuilder.append(this.getAttributeName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.hhg);
                break;
            }
            case 5: {
                assert (this.AttributeType > 0);
                stringBuilder.append("Attribute='");
                stringBuilder.append(this.getAttributeName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.hhg);
                break;
            }
            case 6: {
                assert (this.SkillType > 0);
                stringBuilder.append("Skill='");
                stringBuilder.append(this.getSkillName());
                stringBuilder.append("'");
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return stringBuilder.toString();
    }
}

