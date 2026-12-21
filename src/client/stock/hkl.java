// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFScrollMode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hkl
extends koc
implements lgu {
    private static final boolean alns = false;
    private static final SFSize alnt = new SFSize(4, 4);
    private static final SFSize alnu = new SFSize(90, 28);
    private static final int alnv = 400;
    private final hkv alnw;
    private final lev alnx;
    public final ian alny;
    private final lfp alnz;
    private final lfp aloa;
    private final lfp alob;
    private final lfp aloc;
    final lgt alod;
    private final kvo aloe;
    final String alof;
    private final ndk alog = new hkm(this);
    private final ndk aloh = new hkn(this);
    private final ndk aloi = new hko(this);
    private final ndk aloj = new hkp(this);
    private final jzt alok = new hkq(this);
    private final ndn alol = new hkr(this);
    private final ndn alom = new hks(this);
    private final ndn alon = new hkt(this);
    private final ndn aloo = new hku(this);
    private boolean Initialized;

    public hkl(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hkv hkv2, lgt lgt2, SFGUID sFGUID, String string2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, hkv2.alox);
        lgt2.aaa(this);
        this.alnw = hkv2;
        this.alod = lgt2;
        this.alof = string2;
        this.alod.ayn(this.alof);
        this.aloe = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, hkv2.aloy.bbdt);
        this.aloe.abw(hkv2.aloy.bbdu);
        this.aal(this.aloe);
        int n = hkl.alnt.W;
        int n2 = hkl.alnt.H;
        this.aloc = null;
        this.alob = null;
        this.aloa = null;
        this.alnz = null;
        this.alnx = new lev(this.axfv, null, new SFPoint(n, n2), SFSize.btwg, this.alnw.aloz);
        this.aal(this.alnx);
        n2 += this.alnx.ovu();
        n2 += hkl.alnt.H;
        this.alny = new ian(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(398, 398), hkv2.alpa, lgt2, sFGUID);
        this.alnx.pvk().ouf().aaa(this.alny);
    }

    public final void ayv(String string) {
        this.alod.ayn(string);
        for (SFDimension sFDimension : SFDimension.values()) {
            this.alnx.pvk().ouf().aaa(sFDimension, SFScrollMode.END, SFDirection1D.BACKWARD, 1);
        }
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.bal(true);
        this.lzz();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.lzz();
    }

    @Override
    public void lyq() {
        if (this.lzx()) {
            this.owt();
        }
        super.lyq();
    }

    protected boolean lzx() {
        return !this.owp();
    }

    @Override
    public boolean cww(int n) {
        return this.alnx.ddz(n);
    }

    @Override
    public boolean aaa(int n, boolean bl, Set set2) {
        if (super.aaa(n, bl, set2)) {
            return true;
        }
        return this.alny.aab(n, bl, set2);
    }

    @Override
    public boolean cwx(int n) {
        return this.alny.ddy(n);
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        boolean bl = this.owp();
        this.axfv.aaa(bl, this.alok);
        this.alny.bbv(bl);
    }

    private boolean lzz() {
        this.aloe.ahm(this.ovt(), this.ovu());
        int n = this.ovu() - hkl.alnt.H * 2;
        this.alnx.ahm(this.ovt() - hkl.alnt.W * 2, n);
        int n2 = this.alnx.pvk().ouf().otl().W;
        int n3 = this.alnx.pvk().ouf().otl().H;
        if (n2 < 400) {
            n2 = 400;
        }
        return true;
    }

    SFGuiDarkfall lyt() {
        return (SFGuiDarkfall)this.axfv;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.alol, 27, SFKeyModifier.SetOfNone);
    }

    @Override
    public void cwy(int n) {
        SFDirection1D sFDirection1D = n > 0 ? SFDirection1D.BACKWARD : SFDirection1D.FORWARD;
        int n2 = Math.abs(n) * this.axfv.pac();
        this.alnx.pvk().ouf().aaa(SFDimension.VERTICAL, SFScrollMode.LINE, sFDirection1D, n2);
    }
}

