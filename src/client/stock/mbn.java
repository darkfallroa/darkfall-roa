// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mbn
extends mbb {
    private SFGUID kwn;
    private String kwp = null;
    private int kwr = -1;
    private int kwu = -1;
    private boolean kwv = false;
    private String kww = null;
    private float kwy = 0.0f;
    private long kxb = 0L;
    private int kwz = -1;
    private boolean kxa = false;
    private mbm bjbq = null;
    private int[] kxc;
    private int[] kxd;
    private String[] kxe;
    private int[] kxf;
    private int kxg;
    private int[] kxh;
    private SFVector3 Position;
    private nir Rotation;
    private float kxm = 0.0f;

    private mbn() {
    }

    public mbn(bmk bmk2) {
        this.aad(bmk2);
    }

    public bmk qsj() {
        bmk bmk2 = new bmk();
        bmk2.aka(this.kwn);
        bmk2.ajl(this.kwp);
        bmk2.aub(this.kwr);
        bmk2.auc(this.kwu);
        bmk2.ahv(this.kwv);
        bmk2.ajm(this.kww);
        bmk2.afq(this.kwy);
        bmk2.aue(this.kwz);
        bmk2.aau(this.kxb);
        bmk2.afr(this.kxm);
        bmk2.setEnabled(this.kxa);
        bmk2.aan(this.kxc);
        bmk2.aao(this.kxd);
        bmk2.aaf(this.kxe);
        bmk2.aap(this.kxf);
        bmk2.auf(this.kxg);
        bmk2.aaq(this.kxh);
        bmk2.aaa(this.bjbq == null ? null : this.bjbq.qsi());
        bmk2.setPosition(this.Position);
        bmk2.setRotation(this.Rotation);
        return bmk2;
    }

    private void aad(bmk bmk2) {
        this.kwn = bmk2.dzm();
        this.kwp = bmk2.dyy();
        this.kwr = bmk2.dyx();
        this.kwu = bmk2.dya();
        this.kwv = bmk2.dza();
        this.kww = bmk2.dyz();
        this.kwy = bmk2.dyj();
        this.kxb = bmk2.dxy();
        this.kxm = bmk2.dxz();
        this.kwz = bmk2.dxx();
        this.kxa = bmk2.isEnabled();
        this.kxc = bmk2.dzn();
        this.kxd = bmk2.dzo();
        this.kxe = bmk2.dzp();
        this.kxf = bmk2.dzq();
        this.kxg = bmk2.dzr();
        this.kxh = bmk2.dzs();
        if (bmk2.dzg() != null) {
            this.bjbq = new mbm(bmk2.dzg());
        }
        this.Position = bmk2.getPosition();
        this.Rotation = bmk2.getRotation();
    }
}

