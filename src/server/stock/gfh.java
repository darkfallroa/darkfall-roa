// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityElementCategory;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gfh {
    private SFGUID dvi;
    private SFCityElementCategory hhW = SFCityElementCategory.CATEGORY_CANNONS;
    private String dvj = null;
    private String hhX = null;
    private int dvk = -1;
    private List hhY = null;
    private List hhZ = null;
    private int dvl = -1;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private boolean dvm = false;
    private String aDH = null;
    private float dvn = 0.0f;
    private int dvo = -1;
    private boolean dvp = false;
    private int[] dvq;
    private int[] dvr;
    private String[] dvs;
    private int[] dvt;
    private int dvu;
    private int[] dvv;
    private boolean hia = false;
    private int hib = -1;
    private List hic = null;
    private boolean hid = false;

    public void bcH() {
        this.dvq = new int[this.hhY.size()];
        this.dvr = new int[this.hhY.size()];
        int n2 = 0;
        for (Comparable comparable : this.hhY) {
            this.dvq[n2] = (Integer)((gms)comparable).fGI;
            this.dvr[n2] = (Integer)((gms)comparable).fGJ;
            ++n2;
        }
        this.dvs = new String[this.hhZ.size()];
        this.dvt = new int[this.hhZ.size()];
        n2 = 0;
        for (Comparable comparable : this.hhZ) {
            this.dvs[n2] = (String)((gms)comparable).fGI;
            this.dvt[n2] = (Integer)((gms)comparable).fGJ;
            ++n2;
        }
        this.dvu = this.hhW.ordinal();
        if (this.hic != null) {
            this.dvv = new int[this.hic.size()];
            n2 = 0;
            for (Comparable comparable : this.hic) {
                this.dvv[n2] = (Integer)comparable;
                ++n2;
            }
        }
    }

    public void bcI() {
        gms gms2;
        int n2;
        int n3;
        if (this.dvq != null) {
            assert (this.dvq.length == this.dvr.length);
            this.hhY = kvs.Il(this.dvq.length);
            n3 = this.dvq.length;
            for (n2 = 0; n2 < n3; ++n2) {
                gms2 = new gms();
                gms2.fGI = this.dvq[n2];
                gms2.fGJ = this.dvr[n2];
                this.hhY.add(gms2);
            }
        }
        if (this.dvs != null) {
            assert (this.dvs.length == this.dvt.length);
            this.hhZ = kvs.Il(this.dvs.length);
            n3 = this.dvs.length;
            for (n2 = 0; n2 < n3; ++n2) {
                gms2 = new gms();
                gms2.fGI = this.dvs[n2];
                gms2.fGJ = this.dvt[n2];
                this.hhZ.add(gms2);
            }
        }
        if (this.dvv != null && this.hic == null) {
            this.hic = kvs.Il(this.dvv.length);
            n3 = this.dvv.length;
            for (n2 = 0; n2 < n3; ++n2) {
                this.hic.add(this.dvv[n2]);
            }
        }
        this.hhW = SFCityElementCategory.getCategoryByOrdinal(this.dvu);
    }

    public String vO(int n2) {
        assert (n2 >= 0);
        if (n2 == 0) {
            return this.dvj;
        }
        return this.dvj + " u" + n2;
    }

    public int vP(int n2) {
        assert (n2 >= 0);
        if (n2 == 0) {
            return this.dvk;
        }
        String string = this.vO(n2);
        return hsj.bvJ().getType(string);
    }

    public int vQ(int n2) {
        assert (n2 < this.hic.size());
        return (Integer)this.hic.get(n2);
    }

    public int bh(int n2, int n3) {
        assert (n2 < (Integer)this.hic.get(n3) + 1);
        if (n2 == 0) {
            return this.vP(n3);
        }
        String string = this.vO(n3);
        String string2 = string + " D" + n2;
        return hsj.bvJ().getType(string2);
    }

    public boolean bcJ() {
        return hsj.bvJ().isDescendant(this.dvk, lft.lcA);
    }

    public SFCityElementCategory bcK() {
        return this.hhW;
    }

    public void a(SFCityElementCategory sFCityElementCategory) {
        this.hhW = sFCityElementCategory;
    }

    public int bcL() {
        return this.dvk;
    }

    public void vR(int n2) {
        this.dvk = n2;
    }

    public String bcM() {
        return this.dvj;
    }

    public void kq(String string) {
        this.dvj = string;
        this.hhX = string + "_rubble";
    }

    public int bcN() {
        return this.dvl;
    }

    public void vS(int n2) {
        this.dvl = n2;
    }

    public String mN() {
        return this.aDH;
    }

    public void kr(String string) {
        this.aDH = string;
    }

    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public boolean bcO() {
        return this.dvm;
    }

    public void ka(boolean bl2) {
        this.dvm = bl2;
    }

    public jei getRotation() {
        return new jei(this.Rotation);
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public void akg() {
        this.bcQ();
        this.bcP();
    }

    public void bcP() {
        assert (this.dvl >= 0);
        String string = this.dvj + " Rubble";
        this.hib = hsj.bvJ().getType(string);
        this.hic = kvs.Il(this.dvl);
        for (int i2 = 0; i2 <= this.dvl; ++i2) {
            String string2 = this.vO(i2);
            int n2 = 0;
            while (true) {
                String string3 = string2 + " d" + (n2 + 1);
                int n3 = hsj.bvJ().getType(string3);
                if (n3 < 0) break;
                ++n2;
            }
            if (n2 > 0) {
                this.hid = true;
            }
            this.hic.add(new Integer(n2));
        }
    }

    private void bcQ() {
        this.dvl = 0;
        String string = this.dvj + " u" + (this.dvl + 1);
        int n2 = hsj.bvJ().getType(string);
        while (n2 > 0) {
            ++this.dvl;
            string = this.dvj + " u" + (this.dvl + 1);
            n2 = hsj.bvJ().getType(string);
        }
    }

    public boolean bcR() {
        return this.hib > 0;
    }

    public int bcS() {
        return this.hib;
    }

    public String bcT() {
        return hsj.bvJ().getName(this.hib);
    }

    public void vT(int n2) {
        this.hib = n2;
    }

    public void c(gfh gfh2) {
        this.dvi = gfh2.dvi;
        this.hhW = gfh2.hhW;
        this.dvj = gfh2.dvj;
        this.hhX = gfh2.hhX;
        this.dvk = gfh2.dvk;
        this.dvl = gfh2.dvl;
        if (gfh2.Position != null) {
            this.Position = gfh2.Position;
        }
        if (gfh2.Rotation != null) {
            this.Rotation = gfh2.Rotation;
        }
        this.dvm = gfh2.dvm;
        this.aDH = gfh2.aDH;
        this.hib = gfh2.hib;
        List list = gfh2.hhZ;
        this.hhZ = kvs.cgy();
        for (gms gms2 : list) {
            gms gms3 = new gms(gms2);
            this.hhZ.add(gms3);
        }
        this.aF(this.hhZ);
    }

    public List bcU() {
        return this.hhY;
    }

    public List bcV() {
        return this.hhZ;
    }

    public void aF(List list) {
        this.hhZ = list;
        this.hhY = kvs.Il(this.hhZ.size());
        for (gms gms2 : this.hhZ) {
            int n2 = hsj.bvJ().getType((String)gms2.fGI);
            assert (n2 > 0);
            this.hhY.add(new gms(new Integer(n2), gms2.fGJ));
        }
    }

    public boolean bcW() {
        return this.hid;
    }

    public void kb(boolean bl2) {
        this.hid = bl2;
    }

    public boolean bcX() {
        return this.hia;
    }

    public void kc(boolean bl2) {
        this.hia = bl2;
    }

    public boolean bcY() {
        if (this.aDH == null) {
            return false;
        }
        return !this.aDH.equals("");
    }

    public float bcZ() {
        return this.dvn;
    }

    public void gu(float f2) {
        this.dvn = f2;
    }

    public int bda() {
        return this.dvo;
    }

    public void vU(int n2) {
        this.dvo = n2;
    }

    public boolean isEnabled() {
        return this.dvp;
    }

    public void setEnabled(boolean bl2) {
        this.dvp = bl2;
    }

    public String toString() {
        return "Element = " + this.dvj;
    }

    public SFGUID bdb() {
        return this.dvi;
    }

    public void hP(SFGUID sFGUID) {
        this.dvi = sFGUID;
    }

    public int[] bdc() {
        return this.dvq;
    }

    public void D(int[] nArray) {
        this.dvq = nArray;
    }

    public int[] bdd() {
        return this.dvr;
    }

    public void E(int[] nArray) {
        this.dvr = nArray;
    }

    public String[] bde() {
        return this.dvs;
    }

    public void r(String[] stringArray) {
        this.dvs = stringArray;
    }

    public int[] bdf() {
        return this.dvt;
    }

    public void F(int[] nArray) {
        this.dvt = nArray;
    }

    public int bdg() {
        return this.dvu;
    }

    public void vV(int n2) {
        this.dvu = n2;
    }

    public int[] bdh() {
        return this.dvv;
    }

    public void G(int[] nArray) {
        this.dvv = nArray;
    }
}

