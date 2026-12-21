// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aax
extends sb {
    private int ResourceType = 0;
    private int jW = 0;
    private float acB = 0.0f;
    private float acC = 0.0f;
    private int sc = 0;
    private jhw[] acD = null;

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public int eo() {
        return this.jW;
    }

    public void aa(int n2) {
        this.jW = n2;
    }

    public float rm() {
        return this.acB;
    }

    public void aA(float f2) {
        this.acB = f2;
    }

    public float rn() {
        return this.acC;
    }

    public void aB(float f2) {
        this.acC = f2;
    }

    public int ro() {
        return this.sc;
    }

    public void cO(int n2) {
        this.sc = n2;
    }

    public jhw[] rp() {
        return this.acD;
    }

    public void a(jhw[] jhwArray) {
        this.acD = jhwArray;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public final String hQ() {
        return hsj.bvJ().getName(this.sc);
    }

    public final boolean a(jhw jhw2) {
        if (jhw2 == null) {
            return false;
        }
        if (this.acD == null) {
            this.acD = new jhw[]{jhw2};
            return true;
        }
        if (this.cP(jhw2.SkillType) >= 0) {
            return false;
        }
        jhw[] jhwArray = new jhw[this.acD.length + 1];
        for (int i2 = 0; i2 < this.acD.length; ++i2) {
            jhwArray[i2] = this.acD[i2];
        }
        jhwArray[jhwArray.length - 1] = jhw2;
        this.acD = jhwArray;
        return true;
    }

    public final boolean b(jhw jhw2) {
        if (jhw2 == null) {
            return false;
        }
        int n2 = this.cP(jhw2.SkillType);
        if (n2 < 0) {
            return false;
        }
        if (this.acD.length == 1) {
            this.acD = null;
            return true;
        }
        jhw[] jhwArray = new jhw[this.acD.length - 1];
        int n3 = 0;
        for (int i2 = 0; i2 < this.acD.length; ++i2) {
            if (i2 == n2) continue;
            jhwArray[n3] = this.acD[i2];
            ++n3;
        }
        this.acD = jhwArray;
        return true;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRecipeCrafting: ResourceName='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        stringBuilder.append(" Difficulty=");
        stringBuilder.append(this.acB);
        stringBuilder.append(" DurationMultiplier=");
        stringBuilder.append(this.acC);
        stringBuilder.append(" RequiredResourceName='");
        stringBuilder.append(this.hQ());
        stringBuilder.append("' ");
        stringBuilder.append(super.toString());
        stringBuilder.append(" ");
        if (this.acD != null) {
            for (int i2 = 0; i2 < this.acD.length; ++i2) {
                if (i2 > 0) {
                    stringBuilder.append(",");
                }
                stringBuilder.append(this.acD[i2].toString());
            }
        }
        return stringBuilder.toString();
    }

    @Override
    protected void copyValues(sb sb2) {
        super.copyValues(sb2);
        aax aax2 = (aax)sb2;
        aax2.S(this.ResourceType);
        aax2.aa(this.jW);
        aax2.aA(this.acB);
        aax2.aB(this.acC);
        aax2.cO(this.sc);
        if (this.acD != null) {
            jhw[] jhwArray = new jhw[this.acD.length];
            for (int i2 = 0; i2 < this.acD.length; ++i2) {
                jhwArray[i2] = this.acD[i2].bQg();
            }
            aax2.a(jhwArray);
        }
    }

    private int cP(int n2) {
        assert (this.acD != null);
        assert (this.acD.length > 0);
        for (int i2 = 0; i2 < this.acD.length; ++i2) {
            if (this.acD[i2].SkillType != n2) continue;
            return i2;
        }
        return -1;
    }
}

