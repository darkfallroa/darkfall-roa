// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class skp
extends kgd {
    private static final int cwna = 16;
    private static final int cwnb = 10;
    private static final int cwnc = 38;
    private static final int cwnd = 68;
    private static final int cwne = 100;
    private static final int cwnf = 8;
    private static final int cwng = 40;
    private static final int cwnh = 80;
    private static final int cwni = 110;
    private static final int cwnj = 24;
    private static final int cwnk = 120;
    private static final int cwnl = 3;
    private static final String cwnm = "slayer_board.dds";
    private static final int cwnn = 62;
    private static final int cwno = 570;
    private static final int cwnp = 52;
    private static final int cwnq = 52;
    private static final SFColorRGBA cwnr = new SFColorRGBA(0.46f, 0.41f, 0.33f, 1.0f);
    private static final SFColorRGBA cwns = new SFColorRGBA(0.58f, 0.51f, 0.4f, 1.0f);
    private static final SFColorRGBA cwnt = new SFColorRGBA(0.3f, 0.27f, 0.23f, 1.0f);
    private static final nkh cwnu = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    private static String cwnv;
    private static int cwnw;
    final SFGuiDarkfall cwnx;
    private final SFComponentText cwny;
    private final List cwnz = new ArrayList();
    private final List cwoa = new ArrayList();
    private int cwob;
    private int cwoc;
    private boolean cwod;
    private boolean ctlp;
    private final ndk cwoe = new skq(this);

    public static void crk(String string) {
        cwnv = string;
        ++cwnw;
    }

    public skp(SFGuiDarkfall sFGuiDarkfall, String string, SFSize sFSize) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, sFSize);
        this.cwnx = sFGuiDarkfall;
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 10), new SFSize(sFSize.W - 32, 26), sFGuiDarkfall.aaa(SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false), nfb.cygi.fjh());
        this.aal(sFComponentText);
        SFComponentText sFComponentText2 = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 38), new SFSize(sFSize.W - 32, 20), sFGuiDarkfall.awvu, nfb.cygj.fjh());
        this.aal(sFComponentText2);
        this.cwny = new SFComponentText(sFGuiDarkfall, null, new SFPoint(16, 74), new SFSize(sFSize.W - 32, 20), sFGuiDarkfall.awvu, nfb.cygk.fjh());
        this.aal(this.cwny);
    }

    @Override
    public void cnd() {
        super.cnd();
        if (!this.ctlp) {
            this.cwnx.axkj.rym().aaa(true, this.cwoe);
            this.ctlp = true;
        }
        this.wgb();
    }

    @Override
    public void cne() {
        if (this.ctlp) {
            this.cwnx.axkj.rym().aaa(false, this.cwoe);
            this.ctlp = false;
        }
        for (skr skr2 : this.cwoa) {
            skr2.bdb(false);
        }
        this.cwoa.clear();
        cwnv = null;
        super.cne();
    }

    void ypm() {
        int n;
        if (!this.ouu()) {
            return;
        }
        rva rva2 = this.cwnx.crie;
        int n2 = n = rva2 == null ? 0 : rva2.xwg();
        if (this.cwod && n == this.cwob && cwnw == this.cwoc) {
            return;
        }
        this.wgb();
    }

    private void wgb() {
        rva rva2 = this.cwnx.crie;
        this.cwob = rva2 == null ? 0 : rva2.xwg();
        this.cwoc = cwnw;
        this.cwod = true;
        for (Object object : this.cwoa) {
            ((skr)object).bdb(false);
        }
        this.cwoa.clear();
        for (Object object : this.cwnz) {
            if (((SFComponent)object).ovj() != this) continue;
            ((SFComponent)object).ous();
        }
        this.cwnz.clear();
        int n = 0;
        if (rva2 != null) {
            Object object;
            object = cwnv;
            for (int i = 1; i <= rva2.xwq(); ++i) {
                if (!rva2.fmn(i)) continue;
                String string = rva2.fmb(i);
                String string2 = rva2.fmc(i);
                if (string == null || string2 == null) continue;
                this.aaa(rva2, i, string, string2, 68 + n * 108, object != null && ((String)object).equals(rva2.fmo(i)));
                ++n;
            }
        }
        this.cwny.bew(n > 0);
    }

    private void aaa(rva rva2, int n, String string, String string2, int n2, boolean bl) {
        int n3;
        Object object;
        SFSize sFSize = this.ovl();
        boolean bl2 = rva2.fmq(n);
        int n4 = sFSize.W - 32;
        kvo kvo2 = (kvo)this.abp(new kvo((kbr)this.cwnx, null, new SFPoint(16, n2), new SFSize(n4, 100), new nkh(62, 570, 52, 52, cwnm, true, true)));
        kvo2.abw(!bl2 ? cwnt : (bl ? cwns : cwnr));
        if (bl) {
            object = (kvo)this.abp(new kvo((kbr)this.cwnx, null, new SFPoint(16, n2 + 6), new SFSize(3, 88), cwnu));
            ((kvo)object).abi(0.09375f, 2.75f);
            ((kuo)object).abw(sjj.cwby);
        }
        if ((object = rva2.fme(n)) != null) {
            n3 = Math.max(1, rva2.fmf(n));
            kvo kvo3 = (kvo)this.abp(new kvo((kbr)this.cwnx, null, new SFPoint(26, n2 + 12), new SFSize(40, 40), new nkh(n3, n3, (String)object, true, true)));
            if (!bl2) {
                kvo3.abw(sjj.cwcf);
            }
        }
        n3 = sFSize.W - 16 - 10 - 110;
        int n5 = n3 - 12 - 80;
        this.abp(new SFComponentText(this.cwnx, null, new SFPoint(80, n2 + 8), new SFSize(n5, 16), new kxa(this.cwnx.awtk.awim, sjj.cwbz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), string));
        String string3 = rva2.fmd(n);
        if (string3 != null && string3.length() > 0) {
            this.abp(new SFComponentText(this.cwnx, null, new SFPoint(80 + n5 - 120, n2 + 8), new SFSize(120, 16), new kxa(this.cwnx.awtk.awim, sjj.cwby, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE), string3));
        }
        this.abp(new SFComponentText(this.cwnx, null, new SFPoint(80, n2 + 26), new SFSize(n5, 22), new kxa(this.cwnx.awtk.awiu, bl2 ? sjj.cwby : sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), string2));
        String string4 = rva2.fmp(n);
        if (string4 != null && string4.length() > 0) {
            this.abp(new SFComponentText(this.cwnx, null, new SFPoint(80, n2 + 50), new SFSize(n5, 44), new kwz(this.cwnx.awtk.awim, bl2 ? sjj.cwcc : sjj.cwcf, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true), string4));
        }
        lfp lfp2 = (lfp)this.abp(new lfp((kbr)this.cwnx, "Guide track " + n, new SFPoint(n3, n2 + 38), new SFSize(110, 24), SFControlButton$Mode.Click, this.cwnx.awyx, bl2 ? nfb.ckir.fjh() : nfb.ckiq.fjh()));
        skr skr2 = new skr(this, lfp2, n);
        skr2.bdb(true);
        this.cwoa.add(skr2);
    }

    private SFComponent abp(SFComponent sFComponent) {
        this.aal(sFComponent);
        this.cwnz.add(sFComponent);
        return sFComponent;
    }
}

