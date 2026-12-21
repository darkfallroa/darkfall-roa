// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class atq {
    private int bhl = 0;
    private int bhm = 0;
    private int AttributeType = 0;
    private int EffectType = 0;
    private int ResourceType = 0;
    private int SkillType = 0;
    private float bhn = 0.0f;

    public int DW() {
        return this.bhl;
    }

    public void fS(int n2) {
        this.bhl = n2;
    }

    public int DX() {
        return this.bhm;
    }

    public void fT(int n2) {
        this.bhm = n2;
    }

    public int DY() {
        return this.AttributeType;
    }

    public void fU(int n2) {
        this.AttributeType = n2;
    }

    public int es() {
        return this.EffectType;
    }

    public void ab(int n2) {
        this.EffectType = n2;
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public int gQ() {
        return this.SkillType;
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    public float getEnchantmentMagnitude() {
        return this.bhn;
    }

    public void bC(float f2) {
        this.bhn = f2;
    }

    public atq DZ() {
        atq atq2 = new atq();
        atq2.fS(this.bhl);
        atq2.fT(this.bhm);
        atq2.fU(this.AttributeType);
        atq2.ab(this.EffectType);
        atq2.S(this.ResourceType);
        atq2.au(this.SkillType);
        atq2.bC(this.bhn);
        return atq2;
    }

    public boolean equals(Object object) {
        if (object instanceof atq) {
            atq atq2 = (atq)object;
            if (this.bhl != atq2.DW()) {
                return false;
            }
            if (this.bhm != atq2.DX()) {
                return false;
            }
            if (this.AttributeType != atq2.DY()) {
                return false;
            }
            if (this.EffectType != atq2.es()) {
                return false;
            }
            if (this.ResourceType != atq2.br()) {
                return false;
            }
            return this.SkillType == atq2.gQ();
        }
        return false;
    }

    public String Ea() {
        assert (this.bhl > 0);
        return huz.AV(this.bhl);
    }

    public String Eb() {
        assert (this.bhm > 0);
        return huz.AW(this.bhm);
    }

    public String getAttributeName() {
        assert (this.AttributeType > 0);
        return nc.bg(this.AttributeType);
    }

    public String getEffectName() {
        assert (this.EffectType > 0);
        return hsj.bvG().getName(this.EffectType);
    }

    public String Ec() {
        assert (this.AttributeType > 0);
        int n2 = nc.k(this.AttributeType, 0);
        return nc.bg(n2);
    }

    public String Ed() {
        assert (this.AttributeType > 0);
        int n2 = nc.bj(this.AttributeType);
        return nc.bk(n2);
    }

    public String getResourceName() {
        assert (this.ResourceType > 0);
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String getSkillName() {
        assert (this.SkillType > 0);
        return hsj.bvK().getName(this.SkillType);
    }

    public void reset() {
        this.bhl = 0;
        this.bhm = 0;
        this.AttributeType = 0;
        this.EffectType = 0;
        this.ResourceType = 0;
        this.SkillType = 0;
        this.bhn = 0.0f;
    }

    public String toString() {
        assert (this.bhl > 0);
        assert (this.bhm > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFEnchantmentConfiguration: EnchantmentClass='");
        stringBuilder.append(this.Ea());
        stringBuilder.append("' ItemClass='");
        stringBuilder.append(this.Eb());
        stringBuilder.append("' ");
        switch (this.bhl) {
            case 1: {
                assert (this.SkillType > 0);
                assert (this.EffectType > 0);
                stringBuilder.append("Skill='");
                stringBuilder.append(this.getSkillName());
                stringBuilder.append("' Effect='");
                stringBuilder.append(this.getEffectName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.bhn);
                break;
            }
            case 2: {
                assert (this.SkillType > 0);
                stringBuilder.append("Skill='");
                stringBuilder.append(this.getSkillName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.bhn);
                break;
            }
            case 3: {
                assert (this.ResourceType > 0);
                stringBuilder.append("Resource='");
                stringBuilder.append(this.getResourceName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.bhn);
                break;
            }
            case 4: {
                assert (this.AttributeType > 0);
                stringBuilder.append("Attribute='");
                stringBuilder.append(this.getAttributeName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.bhn);
                break;
            }
            case 5: {
                assert (this.AttributeType > 0);
                stringBuilder.append("Attribute='");
                stringBuilder.append(this.getAttributeName());
                stringBuilder.append("' EnchantmentMagnitude=");
                stringBuilder.append(this.bhn);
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

