// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class afk
implements Cloneable,
Comparable {
    public static final int bgw = 0;
    public static final int bgx = 1;
    private int bgy = 0;
    private String Name;
    private String bgz;
    private SFVector3 bha;
    private SFVector3 Rotation;
    private SFVector3 zrn;

    public void aaa(SFVector3 sFVector3, nir nir2, SFVector3 sFVector32, nir nir3) {
        if (sFVector3 == null || nir2 == null || sFVector32 == null || nir3 == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector33 = this.amy();
        nir nir4 = new nir(this.getRotation());
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        nir nir5 = new nir(nir2);
        sFVector34.add(nir5.akc(sFVector33));
        nir5.aco(nir4);
        sFVector32.copyFrom(sFVector34);
        nir3.acm(nir5);
    }

    public int amw() {
        return this.bgy;
    }

    public void acp(int n) {
        this.bgy = n;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String amx() {
        return this.bgz;
    }

    public void aby(String string) {
        this.bgz = string;
    }

    public SFVector3 amy() {
        return this.bha;
    }

    public void aas(SFVector3 sFVector3) {
        this.bha = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public nir amz() {
        return new nir(this.Rotation);
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public SFVector3 getScale() {
        return this.zrn;
    }

    public void setScale(SFVector3 sFVector3) {
        this.zrn = sFVector3;
    }

    public final Object clone() {
        afk afk2 = (afk)super.clone();
        afk2.setRotation(this.Rotation.createCopy());
        afk2.aas(this.bha.createCopy());
        afk2.setScale(this.zrn != null ? this.zrn.createCopy() : null);
        return afk2;
    }

    public int compareTo(Object object) {
        if (!(object instanceof afk)) {
            throw new ClassCastException();
        }
        return this.Name.compareTo(((afk)object).getName());
    }

    public afk ana() {
        afk afk2 = new afk();
        afk2.setName(this.Name);
        afk2.aby(this.bgz);
        afk2.aas(new SFVector3(this.bha));
        afk2.setRotation(new SFVector3(this.Rotation));
        afk2.setScale(this.zrn != null ? new SFVector3(this.zrn) : null);
        return afk2;
    }

    public String toString() {
        return "SFAttachPoint: Name='" + this.Name + "' FrameName='" + this.bgz + "' Translation=" + String.valueOf(this.bha) + " Rotation=" + String.valueOf(this.Rotation) + " Scale=" + String.valueOf(this.zrn);
    }
}

