// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.missile.SFNaturalMissileInfo;
import spenefett.util.SFGamelogicInfo;

public class cku {
    private String Name = null;
    private int Type = 0;
    private int SkillType = 0;
    private int ResourceType = 0;
    private boolean pvv = false;
    private boolean pvw = false;
    private float etu = 0.0f;
    private float pvx = 0.0f;
    private float pvy = 0.0f;
    private float gsn = 0.0f;
    private float MaxVelocity = 0.0f;
    private float gso = 0.0f;
    private List pvz = ner.rzj();
    private SFNaturalMissileInfo pwa = null;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public int aod() {
        return this.SkillType;
    }

    public void aep(int n) {
        this.SkillType = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public boolean ghh() {
        return this.pvv;
    }

    public void ani(boolean bl) {
        this.pvv = bl;
    }

    public boolean ghi() {
        return this.pvw;
    }

    public void anj(boolean bl) {
        this.pvw = bl;
    }

    public float ggz() {
        return this.etu;
    }

    public void aik(float f) {
        this.etu = f;
    }

    public float ghj() {
        return this.pvx;
    }

    public void aio(float f) {
        this.pvx = f;
    }

    public float ghk() {
        return this.pvy;
    }

    public void aip(float f) {
        this.pvy = f;
    }

    public float ghl() {
        return this.gsn;
    }

    public void abt(float f) {
        this.gsn = f;
    }

    public float getMaxVelocity() {
        return this.MaxVelocity;
    }

    public void setMaxVelocity(float f) {
        this.MaxVelocity = f;
    }

    public float ghm() {
        return this.gso;
    }

    public void abv(float f) {
        this.gso = f;
    }

    public ckz[] ghn() {
        ckz[] ckzArray = new ckz[this.pvz.size()];
        int n = this.pvz.size();
        for (int i = 0; i < n; ++i) {
            ckzArray[i] = (ckz)this.pvz.get(i);
        }
        return ckzArray;
    }

    public void aaa(ckz[] ckzArray) {
        this.pvz.clear();
        int n = ckzArray.length;
        for (int i = 0; i < n; ++i) {
            this.pvz.add(ckzArray[i]);
        }
    }

    public SFNaturalMissileInfo gho() {
        return this.pwa;
    }

    public void aaa(SFNaturalMissileInfo sFNaturalMissileInfo) {
        this.pwa = sFNaturalMissileInfo;
    }

    public boolean bet(int n) {
        if (this.pvz == null) {
            return false;
        }
        return this.beu(n) >= 0;
    }

    public cku ghp() {
        cku cku2 = new cku();
        cku2.setName(this.Name);
        cku2.setType(this.Type);
        cku2.aep(this.SkillType);
        cku2.aai(this.ResourceType);
        cku2.ani(this.pvv);
        cku2.anj(this.pvw);
        cku2.aik(this.etu);
        cku2.aio(this.pvx);
        cku2.aip(this.pvy);
        cku2.abt(this.gsn);
        cku2.setMaxVelocity(this.MaxVelocity);
        cku2.abv(this.gso);
        if (this.pvz != null) {
            ckz[] ckzArray = new ckz[this.pvz.size()];
            for (int i = 0; i < this.pvz.size(); ++i) {
                ckzArray[i] = ((ckz)this.pvz.get(i)).gif();
            }
            cku2.aaa(ckzArray);
        }
        return cku2;
    }

    public int beu(int n) {
        if (this.pvz == null) {
            return -1;
        }
        for (int i = 0; i < this.pvz.size(); ++i) {
            if (((ckz)this.pvz.get((int)i)).pwt != n) continue;
            return i;
        }
        return -1;
    }

    public int ghq() {
        assert (this.pvz != null);
        int n = this.beu(3);
        ckz ckz2 = (ckz)this.pvz.get(n);
        if (ckz2 == null) {
            return -1;
        }
        return ckz2.pwu;
    }

    public final String ghr() {
        assert (this.SkillType >= 0);
        return SFGamelogicInfo.sbz().dww(this.SkillType);
    }

    public final String ghs() {
        assert (this.ResourceType >= 0);
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        return "SFMissileInfo: Name='" + this.Name + "' Type=" + this.Type + " " + this.ght();
    }

    public String ght() {
        return "Skill='" + this.ghr() + "' Resource='" + this.ghs() + "'";
    }
}

