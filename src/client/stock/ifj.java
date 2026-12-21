// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ifj
extends laz {
    private final kvo apzb;
    private final SFComponentText apzc;
    private final SFComponentText apzd;
    private final ndk apze = new ifk(this);
    private final ndk apzf = new ifl(this);
    boolean Initialized;

    public ifj(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, laz.bbdj);
        this.apzb = new kvo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
        this.aal(this.apzb);
        this.apzc = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.awwn, "");
        this.aal(this.apzc);
        this.apzd = new SFComponentText(sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.awwz, "");
        this.aal(this.apzd);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    public SFCursor mpq() {
        assert (this.Initialized);
        return this.axfv.axla;
    }

    @Override
    public void lyq() {
        super.lyq();
        if (!this.axfv.paf()) {
            this.myj().anuw.aaa(this.myl(), this.axfv.ozi());
        }
    }

    @Override
    protected void lzv() {
        super.lzv();
        Object object = nkh.btxu;
        nlg nlg2 = nly.bube;
        nlg nlg3 = nly.bube;
        if (this.myk().aogf.onr()) {
            Object object2;
            hry hry2 = this.myk().aogf.onn();
            if (hry2 != null) {
                object2 = hry2.mjj();
                if (object2 != null) {
                    object = object2;
                }
                nlg2 = hry2.miq();
                nlg3 = hry2.mir();
            }
            if ((object2 = this.vxg()) != null && ((String)object2).length() > 0) {
                nlg2 = new nly((String)object2);
            }
        }
        this.apzb.aag((nkh)object);
        this.apzc.bdx(((nlg)nlg2).fjh());
        this.apzd.bdx(((nlg)nlg3).fjh());
        this.myi();
    }

    private final String vxg() {
        afm[] afmArray = this.myk().aogf.onm();
        if (afmArray == null) {
            return null;
        }
        String string = new ixv(afmArray).daa(1328);
        if (string == null) {
            return null;
        }
        for (String string2 : new String[]{"::hdr::", "::st::", "::rt::"}) {
            int n = string.indexOf(string2);
            if (n < 0) continue;
            string = string.substring(0, n);
        }
        return string.trim();
    }

    final void myi() {
        int n = 4;
        int n2 = 4;
        nkh nkh2 = this.apzb.pph();
        if (nkh2 != nkh.btxu) {
            this.apzb.ahl(n, n2);
            this.apzb.aak(nkh2.btxx);
            n += nkh2.btxx.W + 4;
        }
        this.apzc.ahl(n, n2);
        this.apzc.ahm(200, 16);
        int n3 = 20;
        if (nkh2 != nkh.btxu) {
            n3 = Math.max(n3, nkh2.btxx.H);
        }
        n = 0;
        String string = this.apzd.pqo();
        String string2 = string.replaceAll("     ", "");
        this.apzd.bdx(string2);
        this.apzd.ahl(n + string.length() - string2.length(), n2 += n3 + 4);
        int n4 = this.ovt();
        n3 = this.axfv.aaa(this.apzd.pqp().bapz, string2, true, n4, true);
        this.apzd.ahm(n4, n3);
        this.ahm(n4, n2 + n3);
    }

    final SFSize cyr(int n) {
        int n2 = 100;
        return new SFSize(n, n2);
    }

    protected final SFGuiDarkfall myj() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall myk() {
        return this.myj().mfz();
    }

    private kdw myl() {
        kay kay2 = this;
        while (!(kay2 instanceof kdw)) {
            kay2 = kay2.ovj();
        }
        return (kdw)kay2;
    }

    private void bal(boolean bl) {
        this.ovj().ouz().aaa(bl, this.apze);
        this.myk().aogf.onk().aaa(bl, this.apzf);
    }
}

