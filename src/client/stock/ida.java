// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class ida
extends kpb {
    private static final SFPoint apqw = new SFPoint(16, 16);
    private static final SFSize apqx = new SFSize(64, 28);
    private static final SFSize apqy = new SFSize(10, 10);
    private static final SFSize apqz = new SFSize(256, 36);
    final ndk apra;
    final lfp aprb;
    private final iot aprc;
    private final SFComponentText aprd;
    private final SFComponentText apre;
    private double kxr = 0.0;
    private int kxq = 0;
    ngx aprf;
    private final ndn aprg = new idb(this);
    private final ndk aprh = new idc(this);
    private final ndk apri = new idd(this);
    private final nlg aprj = new nly("");
    private boolean Initialized;

    public ida(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, ndk ndk2, double d, int n) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axat);
        this.kxq = n;
        SFSize sFSize2 = new SFSize(64, 64);
        this.aprf = SFGamelogicInfo.sby().brf("r_maintenance deed_city");
        if (this.kxq == 2) {
            this.aprf = SFGamelogicInfo.sby().brf("r_maintenance deed_hamlet");
        }
        hry hry2 = hry.cxk(this.aprf.getType());
        this.kxr = d;
        this.aprc = new iot(sFGuiDarkfall, null, sFPoint, sFSize2, null, hry2, false, false, true);
        this.aal(this.aprc);
        this.aprd = new SFComponentText(sFGuiDarkfall, "Label Maintenance Text", new SFPoint(sFPoint.X + 10, sFPoint.Y + this.aprc.ovu()), apqz, sFGuiDarkfall.awtw, nfb.bsrn.fjh());
        this.aal(this.aprd);
        this.apre = new SFComponentText(sFGuiDarkfall, "Label Maintenance Timer", new SFPoint(sFPoint.X + 10, sFPoint.Y + this.aprc.ovu() + this.aprd.ovu()), apqz, sFGuiDarkfall.awtx, this.mxc());
        this.aal(this.apre);
        this.aprb = new lfp((kbr)sFGuiDarkfall, null, SFPoint.ZERO, apqx, SFControlButton$Mode.Click, sFGuiDarkfall.awyx, nfb.brdx.fjh());
        this.aprb.pti().aaa(true, this.aprh);
        this.aal(this.aprb);
        this.mxb();
        this.map();
        this.apra = ndk2;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lyq() {
        super.lyq();
    }

    @Override
    protected void lzv() {
        assert (this.Initialized);
        this.map();
        super.lzv();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mag();
    }

    void map() {
        this.kxr = this.mxf().aogm.ofy();
        this.kxq = this.mxf().aogm.dzz();
        boolean bl = this.mxb();
        if (bl) {
            this.aprd.bdx(nfb.bsrn.fjh());
        } else {
            this.aprd.bdx(nfb.bsro.fjh());
        }
        this.apre.bdx(this.mxc());
        this.mag();
    }

    private boolean mxb() {
        long l = System.currentTimeMillis();
        long l2 = (long)this.kxr / 1000L - l / 1000L;
        if ((double)l2 > 604800.0) {
            this.aprb.bew(true);
            return false;
        }
        this.aprb.bew(false);
        return true;
    }

    private String mxc() {
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        String string = "";
        long l = System.currentTimeMillis();
        long l2 = (long)this.kxr / 1000L - l / 1000L;
        if (this.kxr <= 0.0) {
            return "";
        }
        do {
            if (l2 >= 604800L) {
                ++n5;
                l2 -= 604800L;
                continue;
            }
            if (l2 >= 86400L) {
                ++n4;
                l2 -= 86400L;
                continue;
            }
            if (l2 >= 3600L) {
                ++n3;
                l2 -= 3600L;
                continue;
            }
            if (l2 >= 60L) {
                ++n2;
                l2 -= 60L;
                continue;
            }
            n = (int)l2;
            l2 = 0L;
        } while (l2 > 0L);
        nlg nlg2 = n5 > 0 ? nfb.bsrt.aad(new nls(n5)) : this.aprj;
        nlg nlg3 = n4 > 0 ? nfb.bsrs.aad(new nls(n4)) : this.aprj;
        nlg nlg4 = n3 > 0 ? nfb.bsrr.aad(new nls(n3)) : this.aprj;
        nlg nlg5 = n2 > 0 ? nfb.bsrq.aad(new nls(n2)) : this.aprj;
        nlg nlg6 = n > 0 ? nfb.bsrp.aad(new nls(n)) : this.aprj;
        string = nfb.bsru.aad(nlg2, nlg3, nlg4, nlg5, nlg6).fjh();
        return string;
    }

    protected final long mxd() {
        return System.currentTimeMillis() / 1000L;
    }

    private void mag() {
        SFSize sFSize = this.ovl();
        int n = Math.max(0, sFSize.H - ida.apqw.X * 2 - ida.apqy.H - ida.apqx.H);
        int n2 = Math.max(0, sFSize.W - ida.apqw.Y * 2);
        this.aprc.ahm(n2, n);
        int n3 = sFSize.W - ida.apqw.X - ida.apqx.W;
        int n4 = sFSize.H - ida.apqw.Y - ida.apqx.H;
        this.aprb.ahl(n3, n4);
    }

    protected final SFGuiDarkfall mxe() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall mxf() {
        return this.mxe().mfz();
    }

    void mxg() {
        this.mxf().aogm.oga();
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.aprg, 27, SFKeyModifier.SetOfNone);
        this.mxf().aogm.ofu().aaa(bl, this.apri);
    }
}

