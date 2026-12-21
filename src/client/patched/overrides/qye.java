// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class qye
extends kay {
    protected static final int ckap = 40;
    protected static final int ckaq = 12;
    private static final int cksp = 10;
    private static final int cksq = 8;
    private static final int ctma = 120;
    private static final int ckar = 4;
    private static final int ckas = 20;
    protected final SFGuiDarkfall ckat;
    private final kvo ckau;
    private final kvo[] ckav = new kvo[4];
    private final kvo ckaw;
    protected boolean ckax = false;
    protected boolean ckay = false;
    private boolean aryk = false;
    private long ctmb = 0L;
    private boolean aovp = false;
    private int ckaz = 0;
    private int ckba = 0;
    private int ckbb = 0;
    private int ckbc = 0;
    private static final int ctmc = 6;
    List ctmd = null;
    private boolean ctme = false;
    private final ndk ctmf = new rzl(this);
    private final ndk ctmg = new rzn(this);

    protected qye(SFGuiDarkfall sFGuiDarkfall, String string) {
        super((kbr)((Object)sFGuiDarkfall), string, SFPoint.ZERO, new SFSize(40, 40));
        this.ckat = sFGuiDarkfall;
        this.ckau = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(40, 40), sFGuiDarkfall.annr.awhl);
        this.aal(this.ckau);
        int n = 2;
        int[][] nArrayArray = new int[][]{{0, 0, 40, 2}, {0, 40 - n, 40, n}, {0, 0, 2, 40}, {40 - n, 0, n, 40}};
        for (int i = 0; i < 4; ++i) {
            this.ckav[i] = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(nArrayArray[i][0], nArrayArray[i][1]), new SFSize(nArrayArray[i][2], nArrayArray[i][3]), sFGuiDarkfall.annr.awhl);
            this.ckav[i].abw(new SFColorRGBA(1.0f, 0.82f, 0.35f, 0.9f));
            this.ckav[i].bew(true);
            this.aal(this.ckav[i]);
        }
        this.ckaw = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(20, 0), new SFSize(20, 20), sFGuiDarkfall.annr.ckgv);
        this.ckaw.bew(true);
        this.aal(this.ckaw);
    }

    protected abstract qxr vxh();

    protected abstract qyi vxi();

    protected abstract nkh vxj();

    protected abstract int vxk();

    protected void vxl() {
    }

    protected void aaa(ljb ljb2) {
    }

    protected int wbx() {
        return 12;
    }

    protected final int yde() {
        return this.ckat.annr.amuf.W + 10;
    }

    protected final int foc(int n) {
        return 120 + n * 48;
    }

    public final void vxm() {
        int n;
        int n2;
        int n3 = SFDarkfallConfig.sab();
        int n4 = SFDarkfallConfig.sac();
        qxr qxr2 = this.vxh();
        if (qxr2.vwd()) {
            n2 = qxr2.vwe();
            n = qxr2.vwf();
        } else {
            n2 = n3 - 40 - this.wbx();
            n = this.vxk();
        }
        n2 = Math.max(0, Math.min(n2, n3 - 40));
        n = Math.max(0, Math.min(n, n4 - 40));
        this.ahl(n2, n);
        this.vxp();
    }

    public final void wfb() {
        if (this.vxh().wey()) {
            this.but(true);
        }
    }

    public final void vxn() {
        this.ckau.aag(this.vxj());
        this.ckaw.bew(!this.ckax);
        SFColorRGBA sFColorRGBA = this.vxh().adi(SFColorRGBA.BRIGHT_WHITE);
        this.ckau.abw(sFColorRGBA);
        this.ckaw.abw(sFColorRGBA);
    }

    protected final void adj(SFColorRGBA sFColorRGBA) {
        this.ckau.abw(this.vxh().adi(sFColorRGBA));
    }

    public final void vxo() {
        this.vxn();
        this.vxi().aaa(this.vxh());
    }

    protected final void vxp() {
        if (!this.ckax && !this.ckay) {
            return;
        }
        this.vxi().vxx();
        this.vxi().aaa(this.vxh());
        this.vxs();
        if (this.ovj() != null) {
            this.ovx();
        }
    }

    public SFCursor mpq() {
        return this.ckat.axla;
    }

    public void lyq() {
        if (this.ckau.ovz()) {
            this.aryk = true;
            this.aovp = false;
            this.ckaz = this.ckat.pah().X;
            this.ckba = this.ckat.pah().Y;
            this.ckbb = this.ckaz - this.ovn();
            this.ckbc = this.ckba - this.ovo();
            this.oxc();
            return;
        }
        super.lyq();
    }

    public void lxz() {
        if (this.aryk) {
            this.aryk = false;
            this.oxd();
            if (this.aovp) {
                this.aovp = false;
                this.buu(false);
                this.vxh().amb(this.ovn(), this.ovo());
            } else {
                this.but(!this.ckax);
            }
            return;
        }
        super.lxz();
    }

    public void lxy() {
        if (this.aryk) {
            if (!(this.aovp || Math.abs(this.ckat.pah().X - this.ckaz) <= 4 && Math.abs(this.ckat.pah().Y - this.ckba) <= 4)) {
                this.aovp = true;
                this.buu(true);
                this.ckay = false;
                this.but(false);
            }
            if (this.aovp) {
                int n = SFDarkfallConfig.sab();
                int n2 = SFDarkfallConfig.sac();
                this.ahl(Math.max(0, Math.min(this.ckat.pah().X - this.ckbb, n - 40)), Math.max(0, Math.min(this.ckat.pah().Y - this.ckbc, n2 - 40)));
            }
            return;
        }
        super.lxy();
    }

    public void mgl() {
        this.aovp = false;
        this.aryk = false;
        this.buu(false);
        super.mgl();
    }

    public void mug() {
        super.mug();
        if (this.aryk) {
            return;
        }
        if (!SFDarkfallConfig.bpii) {
            return;
        }
        this.vxl();
        if (!this.ckax) {
            this.ckay = true;
            this.vxq();
        }
    }

    public void muh() {
        super.muh();
        if (this.ckay && !this.ckax) {
            this.ckay = false;
            this.vxr();
        }
    }

    public void lyr() {
        if (!this.ckau.ovz()) {
            super.lyr();
            return;
        }
        qxr qxr2 = this.vxh();
        ljb ljb2 = new ljb((kbr)((Object)this.ckat));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SFHideBackgroundBinding.aaa((sev)new qyf(this, qxr2), arrayList, arrayList2);
        for (int i = 0; i < arrayList.size(); ++i) {
            ljb2.aaa((String)arrayList.get(i), (ndk)arrayList2.get(i));
        }
        ljb2.aaa((qxr2.xvz() ? nfb.cydm : nfb.cydl).fjh(), (ndk)new qyg(this, qxr2));
        this.aaa(ljb2);
        float[] fArray = new float[]{1.0f, 0.75f, 0.5f, 0.25f};
        for (int i = 0; i < fArray.length; ++i) {
            float f = fArray[i];
            ljb2.aaa(nfb.ckik.fjh() + " " + Math.round(f * 100.0f) + "%", (ndk)new qyh(this, qxr2, f));
        }
        ljb2.pzv();
    }

    protected final void but(boolean bl) {
        this.ckax = bl;
        this.vxh().bvf(bl);
        if (bl) {
            this.ckay = false;
            this.vxl();
            this.vxq();
        } else {
            this.vxr();
        }
        this.vxn();
    }

    private void vxq() {
        qyi qyi2 = this.vxi();
        if (qyi2.ovj() == null) {
            if (this.ovj() == null) {
                return;
            }
            this.ovj().aal((SFComponent)qyi2);
        }
        qyi2.vxw();
        qyi2.vxx();
        qyi2.aaa(this.vxh());
        this.vxs();
        qyi2.bew(false);
        qyi2.ovx();
        this.ovx();
    }

    private void vxr() {
        qyi qyi2 = this.vxi();
        qyi2.bew(true);
        qyi2.ahl(-10000, -10000);
    }

    protected final void vxs() {
        boolean bl;
        qyi qyi2 = this.vxi();
        int n = qyi2.vxv();
        int n2 = qyi2.ovu();
        int n3 = SFDarkfallConfig.sab();
        int n4 = SFDarkfallConfig.sac();
        int n5 = this.ovn();
        int n6 = this.ovo();
        int n7 = n5 + n > n3 ? n5 + 40 - n : n5;
        int n8 = n6 + 40 + n2 > n4 ? n6 - n2 - 4 : n6 + 40 + 4;
        n7 = Math.max(0, Math.min(n7, Math.max(0, n3 - n)));
        n8 = Math.max(0, Math.min(n8, Math.max(0, n4 - n2)));
        boolean bl2 = bl = n7 < n5 + 40 && n7 + n > n5 && n8 < n6 + 40 && n8 + n2 > n6;
        if (bl) {
            int n9 = n5 + 40 + 4;
            int n10 = n5 - n - 4;
            n7 = n9 + n <= n3 ? n9 : Math.max(0, n10);
        }
        qyi2.ahl(n7, n8);
    }

    protected final void vxt() {
        qyi qyi2 = this.vxi();
        if (qyi2 != null && qyi2.ovj() != null) {
            qyi2.ous();
        }
    }

    protected boolean cpt(String string) {
        return false;
    }

    protected final void ydf() {
        List list = qxs.cjxw.vwn();
        if (list.isEmpty()) {
            return;
        }
        qxt qxt2 = (qxt)list.get(0);
        if (qxt2.cruw <= this.ctmb) {
            return;
        }
        this.ctmb = qxt2.cruw;
        if (qxt2.cruv == null) {
            return;
        }
        if (!this.cpt(qxt2.cjyb)) {
            return;
        }
        this.aaa(qxt2.cjya, qjt.cpi(qxt2.cruv));
    }

    protected final void aaa(String string, rxg rxg2) {
        this.aaa(null, string, rxg2);
    }

    protected final void aaa(nkh nkh2, String string, rxg rxg2) {
        sdu sdu2;
        if (this.ovj() == null || string == null || string.length() == 0) {
            return;
        }
        if (this.ctmd == null) {
            this.ctmd = new ArrayList(6);
            for (int i = 0; i < 6; ++i) {
                sdu sdu3 = new sdu(this.ckat, null);
                sdu3.bew(true);
                this.ctmd.add(sdu3);
            }
        }
        if ((sdu2 = this.ydg()).ovj() == null) {
            this.ovj().aal((SFComponent)sdu2);
        }
        sdu2.setScale(this.vxh().xwa());
        sdu2.aaa(nkh2, string, rxg2, this.ovn(), this.ovo(), 40, this.ovj().ovl().W);
        this.ydh();
        this.ovx();
        this.bzc(true);
    }

    private sdu ydg() {
        sdu sdu2 = (sdu)this.ctmd.get(0);
        for (sdu sdu3 : this.ctmd) {
            if (!sdu3.yjg()) {
                return sdu3;
            }
            if (!sdu3.aaa(sdu2)) continue;
            sdu2 = sdu3;
        }
        return sdu2;
    }

    void ydh() {
        ArrayList<sdu> arrayList = new ArrayList<sdu>();
        for (Object object : this.ctmd) {
            if (!object.yjg()) continue;
            arrayList.add((sdu)object);
        }
        Collections.sort(arrayList, new rzm(this));
        int n = 0;
        for (sdu sdu2 : arrayList) {
            sdu2.fpk(n);
            n += sdu2.ovu() + 4;
        }
    }

    void bzc(boolean bl) {
        if (bl == this.ctme) {
            return;
        }
        this.ctme = bl;
        this.ckat.axkj.rym().aaa(bl, (ndm)this.ctmf);
    }

    void ydi() {
        long l = 900L;
        float f = (float)(System.currentTimeMillis() % 900L) / 900.0f;
        float f2 = 0.5f - 0.5f * (float)Math.cos((double)f * 2.0 * Math.PI);
        this.adj(new SFColorRGBA(1.0f, 0.86f + 0.14f * f2, 0.55f + 0.45f * f2, 1.0f));
    }

    protected final void ydj() {
        this.bzc(false);
        if (this.ctmd == null) {
            return;
        }
        for (sdu sdu2 : this.ctmd) {
            sdu2.xbf();
            if (sdu2.ovj() == null) continue;
            sdu2.ous();
        }
        this.ctmd = null;
    }

    void ydk() {
        this.bew(!this.vxh().aaq(this.ckat));
    }

    private void bzd(boolean bl) {
        this.ckat.mgb().aaa(bl, (ndm)this.ctmg);
        qxr.crqb.aaa(bl, (ndm)this.ctmg);
        this.ckat.anvb.vff().sqw().aaa(bl, (ndm)this.ctmg);
    }

    public void cnd() {
        super.cnd();
        this.bzd(true);
        this.ydk();
    }

    public void cne() {
        this.bzd(false);
        this.ydj();
        super.cne();
    }

    public boolean cww(int n) {
        if (super.cww(n)) {
            return true;
        }
        qyi qyi2 = this.vxi();
        if (qyi2 != null && qyi2.ovj() != null && !qyi2.ovr()) {
            return qyi2.ddz(n);
        }
        return false;
    }

    private void buu(boolean bl) {
        for (int i = 0; i < this.ckav.length; ++i) {
            this.ckav[i].bew(!bl);
        }
    }
}

