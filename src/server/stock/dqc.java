// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class dqc
implements Cloneable,
Comparable {
    public static final int ezI = 0;
    public static final int ezJ = 1;
    private int TV = 0;
    private String Name;
    private String li;
    private SFVector3 Hg;
    private SFVector3 Rotation;

    public void a(SFVector3 sFVector3, jei jei2, SFVector3 sFVector32, jei jei3) {
        if (sFVector3 == null || jei2 == null || sFVector32 == null || jei3 == null) {
            assert (false);
            return;
        }
        SFVector3 sFVector33 = this.kD();
        jei jei4 = new jei(this.getRotation());
        SFVector3 sFVector34 = new SFVector3(sFVector3);
        jei jei5 = new jei(jei2);
        sFVector34.add(jei5.cx(sFVector33));
        jei5.P(jei4);
        sFVector32.copyFrom(sFVector34);
        jei3.O(jei5);
    }

    public int ou() {
        return this.TV;
    }

    public void cj(int n2) {
        this.TV = n2;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public String oo() {
        return this.li;
    }

    public void bd(String string) {
        this.li = string;
    }

    public SFVector3 kD() {
        return this.Hg;
    }

    public void s(SFVector3 sFVector3) {
        this.Hg = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public jei asF() {
        return new jei(this.Rotation);
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public final Object clone() {
        dqc dqc2 = (dqc)super.clone();
        dqc2.setRotation(this.Rotation.createCopy());
        dqc2.s(this.Hg.createCopy());
        return dqc2;
    }

    public int compareTo(Object object) {
        if (!(object instanceof dqc)) {
            throw new ClassCastException();
        }
        return this.Name.compareTo(((dqc)object).getName());
    }

    public dqc asG() {
        dqc dqc2 = new dqc();
        dqc2.setName(this.Name);
        dqc2.bd(this.li);
        dqc2.s(new SFVector3(this.Hg));
        dqc2.setRotation(new SFVector3(this.Rotation));
        return dqc2;
    }

    public String toString() {
        return "SFAttachPoint: Name='" + this.Name + "' FrameName='" + this.li + "' Translation=" + this.Hg + " Rotation=" + this.Rotation;
    }
}

