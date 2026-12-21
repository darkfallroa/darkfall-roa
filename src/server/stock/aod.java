// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class aod {
    private String Name = null;
    private int Type = 0;
    private int SkillType = 0;
    private int ResourceType = 0;
    private boolean eZ = false;
    private boolean aLQ = false;
    private float eS = 0.0f;
    private float aLR = 0.0f;
    private float eU = 0.0f;
    private float eR = 0.0f;
    private float MaxVelocity = 0.0f;
    private float eV = 0.0f;
    private List aLS = kvs.cgy();
    private idn aLT = null;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n2) {
        this.Type = n2;
    }

    public int gQ() {
        return this.SkillType;
    }

    public void au(int n2) {
        this.SkillType = n2;
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public boolean bO() {
        return this.eZ;
    }

    public void h(boolean bl2) {
        this.eZ = bl2;
    }

    public boolean At() {
        return this.aLQ;
    }

    public void bp(boolean bl2) {
        this.aLQ = bl2;
    }

    public float bH() {
        return this.eS;
    }

    public void q(float f2) {
        this.eS = f2;
    }

    public float Au() {
        return this.aLR;
    }

    public void bt(float f2) {
        this.aLR = f2;
    }

    public float bJ() {
        return this.eU;
    }

    public void s(float f2) {
        this.eU = f2;
    }

    public float bG() {
        return this.eR;
    }

    public void p(float f2) {
        this.eR = f2;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f2) {
        this.MaxVelocity = f2;
    }

    public float bK() {
        return this.eV;
    }

    public void t(float f2) {
        this.eV = f2;
    }

    public md[] Av() {
        md[] mdArray = new md[this.aLS.size()];
        int n2 = this.aLS.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            mdArray[i2] = (md)this.aLS.get(i2);
        }
        return mdArray;
    }

    public void a(md[] mdArray) {
        this.aLS.clear();
        int n2 = mdArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            this.aLS.add(mdArray[i2]);
        }
    }

    public idn Aw() {
        return this.aLT;
    }

    public void a(idn idn2) {
        this.aLT = idn2;
    }

    public boolean eB(int n2) {
        if (this.aLS == null) {
            return false;
        }
        return this.eC(n2) >= 0;
    }

    public aod Ax() {
        aod aod2 = new aod();
        aod2.setName(this.Name);
        aod2.setType(this.Type);
        aod2.au(this.SkillType);
        aod2.S(this.ResourceType);
        aod2.h(this.eZ);
        aod2.bp(this.aLQ);
        aod2.q(this.eS);
        aod2.bt(this.aLR);
        aod2.s(this.eU);
        aod2.p(this.eR);
        aod2.setMaxVelocity(this.MaxVelocity);
        aod2.t(this.eV);
        if (this.aLS != null) {
            md[] mdArray = new md[this.aLS.size()];
            for (int i2 = 0; i2 < this.aLS.size(); ++i2) {
                mdArray[i2] = ((md)this.aLS.get(i2)).ip();
            }
            aod2.a(mdArray);
        }
        return aod2;
    }

    public int eC(int n2) {
        if (this.aLS == null) {
            return -1;
        }
        for (int i2 = 0; i2 < this.aLS.size(); ++i2) {
            if (((md)this.aLS.get((int)i2)).tC != n2) continue;
            return i2;
        }
        return -1;
    }

    public int Ay() {
        assert (this.aLS != null);
        int n2 = this.eC(3);
        md md2 = (md)this.aLS.get(n2);
        if (md2 == null) {
            return -1;
        }
        return md2.SpecialEffectType;
    }

    public final String getSkillName() {
        assert (this.SkillType >= 0);
        return hsj.bvK().getName(this.SkillType);
    }

    public final String getResourceName() {
        assert (this.ResourceType >= 0);
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        return "SFMissileInfo: Name='" + this.Name + "' Type=" + this.Type + " " + this.Az();
    }

    public String Az() {
        return "Skill='" + this.getSkillName() + "' Resource='" + this.getResourceName() + "'";
    }
}

