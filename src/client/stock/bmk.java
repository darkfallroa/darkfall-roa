// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.object.city.SFCityElementCategory;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bmk {
    private SFGUID kwn;
    private SFCityElementCategory kwo = SFCityElementCategory.CATEGORY_CANNONS;
    private String kwp = null;
    private String kwq = null;
    private int kwr = -1;
    private List kws = null;
    private List kwt = null;
    private int kwu = -1;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private boolean kwv = false;
    private String kww = null;
    private bmj kwx = null;
    private float kwy = 0.0f;
    private int kwz = -1;
    private boolean kxa = false;
    private long kxb = 0L;
    private int[] kxc;
    private int[] kxd;
    private String[] kxe;
    private int[] kxf;
    private int kxg;
    private int[] kxh;
    private boolean kxi = false;
    private int kxj = -1;
    private List kxk = null;
    private boolean kxl = false;
    private float kxm = 0.0f;

    public void dyt() {
        this.kxc = new int[this.kws.size()];
        this.kxd = new int[this.kws.size()];
        int n = 0;
        for (Comparable comparable : this.kws) {
            this.kxc[n] = (Integer)((nhz)comparable).bszv;
            this.kxd[n] = (Integer)((nhz)comparable).bszw;
            ++n;
        }
        this.kxe = new String[this.kwt.size()];
        this.kxf = new int[this.kwt.size()];
        n = 0;
        for (Comparable comparable : this.kwt) {
            this.kxe[n] = (String)((nhz)comparable).bszv;
            this.kxf[n] = (Integer)((nhz)comparable).bszw;
            ++n;
        }
        this.kxg = this.kwo.ordinal();
        if (this.kxk != null) {
            this.kxh = new int[this.kxk.size()];
            n = 0;
            for (Comparable comparable : this.kxk) {
                this.kxh[n] = (Integer)comparable;
                ++n;
            }
        }
    }

    public void dyu() {
        nhz nhz2;
        int n;
        int n2;
        if (this.kxc != null) {
            assert (this.kxc.length == this.kxd.length);
            this.kws = ner.dwb(this.kxc.length);
            n2 = this.kxc.length;
            for (n = 0; n < n2; ++n) {
                nhz2 = new nhz();
                nhz2.bszv = this.kxc[n];
                nhz2.bszw = this.kxd[n];
                this.kws.add(nhz2);
            }
        }
        if (this.kxe != null) {
            assert (this.kxe.length == this.kxf.length);
            this.kwt = ner.dwb(this.kxe.length);
            n2 = this.kxe.length;
            for (n = 0; n < n2; ++n) {
                nhz2 = new nhz();
                nhz2.bszv = this.kxe[n];
                nhz2.bszw = this.kxf[n];
                this.kwt.add(nhz2);
            }
        }
        if (this.kxh != null && this.kxk == null) {
            this.kxk = ner.dwb(this.kxh.length);
            n2 = this.kxh.length;
            for (n = 0; n < n2; ++n) {
                this.kxk.add(this.kxh[n]);
            }
        }
        this.kwo = SFCityElementCategory.getCategoryByOrdinal(this.kxg);
    }

    public String aty(int n) {
        assert (n >= 0);
        if (n == 0) {
            return this.kwp;
        }
        return this.kwp + " u" + n;
    }

    public int atz(int n) {
        assert (n >= 0);
        if (n == 0) {
            return this.kwr;
        }
        String string = this.aty(n);
        return SFGamelogicInfo.sby().arm(string);
    }

    public int aua(int n) {
        assert (n < this.kxk.size());
        return (Integer)this.kxk.get(n);
    }

    public int abw(int n, int n2) {
        assert (n < (Integer)this.kxk.get(n2) + 1);
        if (n == 0) {
            return this.atz(n2);
        }
        String string = this.aty(n2);
        String string2 = string + " D" + n;
        return SFGamelogicInfo.sby().arm(string2);
    }

    public boolean dyv() {
        return SFGamelogicInfo.sby().adz(this.kwr, SFResourceConstants.urw);
    }

    public SFCityElementCategory dyw() {
        return this.kwo;
    }

    public void aaa(SFCityElementCategory sFCityElementCategory) {
        this.kwo = sFCityElementCategory;
    }

    public int dyx() {
        return this.kwr;
    }

    public void aub(int n) {
        this.kwr = n;
    }

    public String dyy() {
        return this.kwp;
    }

    public void ajl(String string) {
        this.kwp = string;
        this.kwq = string + "_rubble";
    }

    public int dya() {
        return this.kwu;
    }

    public void auc(int n) {
        this.kwu = n;
    }

    public String dyz() {
        return this.kww;
    }

    public void ajm(String string) {
        this.kww = string;
    }

    public SFVector3 getPosition() {
        return new SFVector3(this.Position);
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public boolean dza() {
        return this.kwv;
    }

    public void ahv(boolean bl) {
        this.kwv = bl;
    }

    public nir getRotation() {
        return new nir(this.Rotation);
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public void clj() {
        this.dzc();
        this.dzb();
    }

    public void dzb() {
        assert (this.kwu >= 0);
        String string = this.kwp + " Rubble";
        this.kxj = SFGamelogicInfo.sby().arm(string);
        this.kxk = ner.dwb(this.kwu);
        for (int i = 0; i <= this.kwu; ++i) {
            String string2 = this.aty(i);
            int n = 0;
            while (true) {
                String string3 = string2 + " d" + (n + 1);
                int n2 = SFGamelogicInfo.sby().arm(string3);
                if (n2 < 0) break;
                ++n;
            }
            if (n > 0) {
                this.kxl = true;
            }
            this.kxk.add(new Integer(n));
        }
    }

    private void dzc() {
        this.kwu = 0;
        String string = this.kwp + " u" + (this.kwu + 1);
        int n = SFGamelogicInfo.sby().arm(string);
        while (n > 0) {
            ++this.kwu;
            string = this.kwp + " u" + (this.kwu + 1);
            n = SFGamelogicInfo.sby().arm(string);
        }
    }

    public boolean dzd() {
        return this.kxj > 0;
    }

    public int dze() {
        return this.kxj;
    }

    public String dzf() {
        return SFGamelogicInfo.sby().dww(this.kxj);
    }

    public void aud(int n) {
        this.kxj = n;
    }

    public void aac(bmk bmk2) {
        this.kwn = bmk2.kwn;
        this.kwo = bmk2.kwo;
        this.kwp = bmk2.kwp;
        this.kwq = bmk2.kwq;
        this.kwr = bmk2.kwr;
        this.kwu = bmk2.kwu;
        if (bmk2.Position != null) {
            this.Position = bmk2.Position;
        }
        if (bmk2.Rotation != null) {
            this.Rotation = bmk2.Rotation;
        }
        this.kwv = bmk2.kwv;
        this.kww = bmk2.kww;
        this.kwx = bmk2.kwx;
        this.kxj = bmk2.kxj;
        List list = bmk2.kwt;
        this.kwt = ner.rzj();
        for (nhz nhz2 : list) {
            nhz nhz3 = new nhz(nhz2);
            this.kwt.add(nhz3);
        }
        this.abj(this.kwt);
    }

    public bmj dzg() {
        return this.kwx;
    }

    public List dzh() {
        if (this.kwx == null || this.kwx.dyr() == -1) {
            return ner.rzj();
        }
        return this.kwx.dyp();
    }

    public void aaa(bmj bmj2) {
        this.kwx = bmj2;
    }

    public List dzi() {
        return this.kws;
    }

    public List dzj() {
        return this.kwt;
    }

    public void abj(List list) {
        this.kwt = list;
        this.kws = ner.dwb(this.kwt.size());
        for (nhz nhz2 : this.kwt) {
            int n = SFGamelogicInfo.sby().arm((String)nhz2.bszv);
            assert (n > 0);
            this.kws.add(new nhz(new Integer(n), (Integer)nhz2.bszw));
        }
    }

    public boolean dzk() {
        return this.kxl;
    }

    public void ahw(boolean bl) {
        this.kxl = bl;
    }

    public boolean dyb() {
        return this.kxi;
    }

    public void ahu(boolean bl) {
        this.kxi = bl;
    }

    public boolean dzl() {
        if (this.kww == null) {
            return false;
        }
        return !this.kww.equals("");
    }

    public float dyj() {
        return this.kwy;
    }

    public void afq(float f) {
        this.kwy = f;
    }

    public int dxx() {
        return this.kwz;
    }

    public void aue(int n) {
        this.kwz = n;
    }

    public boolean isEnabled() {
        return this.kxa;
    }

    public void setEnabled(boolean bl) {
        this.kxa = bl;
    }

    public long dxy() {
        return this.kxb;
    }

    public void aau(long l) {
        this.kxb = l;
    }

    public String toString() {
        return "Element = " + this.kwp;
    }

    public SFGUID dzm() {
        return this.kwn;
    }

    public void aka(SFGUID sFGUID) {
        this.kwn = sFGUID;
    }

    public int[] dzn() {
        return this.kxc;
    }

    public void aan(int[] nArray) {
        this.kxc = nArray;
    }

    public int[] dzo() {
        return this.kxd;
    }

    public void aao(int[] nArray) {
        this.kxd = nArray;
    }

    public String[] dzp() {
        return this.kxe;
    }

    public void aaf(String[] stringArray) {
        this.kxe = stringArray;
    }

    public int[] dzq() {
        return this.kxf;
    }

    public void aap(int[] nArray) {
        this.kxf = nArray;
    }

    public int dzr() {
        return this.kxg;
    }

    public void auf(int n) {
        this.kxg = n;
    }

    public int[] dzs() {
        return this.kxh;
    }

    public void aaq(int[] nArray) {
        this.kxh = nArray;
    }

    public boolean dzt() {
        return SFResourceConstants.adz(this.dyx(), SFResourceConstants.uxq) || SFResourceConstants.adz(this.dyx(), SFResourceConstants.uyz);
    }

    public float dxz() {
        return this.kxm;
    }

    public void afr(float f) {
        this.kxm = f;
    }
}

