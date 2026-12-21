// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFComponentVitalstats;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class qqf
extends SFComponentVitalstats {
    private static final int chbr = 32;
    private static final int chbs = 4;
    private static final int chbt = 5;
    private final hue chbu;
    private final kvo chbv;
    private final kvo ckqx;
    private static final int cuxr = 8;
    private static final SFColorRGBA cuxs = sjj.cwch;
    private static final SFColorRGBA cuxt = sjj.cwcj;
    private static final SFColorRGBA cuxu = sjj.cwcf;
    private final kvo cuxv;
    private final ndk cuxw = new qqg(this);
    private static final int cuxx = 3;
    private static final float cuxy = 0.45f;
    private static final int cuxz = 16;
    private boolean cuya = false;
    private SFColorRGBA cuyb = null;
    private SFColorRGBA[] cuyc = null;
    private int cuyd = -1;
    private static final int cuye = 18;
    public static final int cuyf = 24;
    private final kvo cuyg;
    private final kvo cuyh;
    private static final SFColorRGBA cuyi = new SFColorRGBA(1.0f, 1.0f, 1.0f, 1.0f);
    private int cuyj = 0;
    private final kvo cuyk;
    private static final SFColorRGBA cuyl = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.55f);
    boolean chbw;
    private final ndk chbx = new sec(this);

    public qqf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, hue hue2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.chbu = hue2;
        this.chbv = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(5, 0), new SFSize(32, 32), nkh.btxu);
        this.aal(this.chbv);
        this.ckqx = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(21, 16), new SFSize(16, 16), nkh.btxu);
        this.aal(this.ckqx);
        this.cuxv = new kvo((kbr)((Object)sFGuiDarkfall), null, new SFPoint(5, 0), new SFSize(8, 8), sFGuiDarkfall.annr.awhl);
        this.cuxv.bew(true);
        this.aal(this.cuxv);
        this.cuyk = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(1, 1), sFGuiDarkfall.annr.awhl);
        this.cuyk.abw(cuyl);
        this.cuyk.bew(true);
        this.aal(this.cuyk);
        this.cuyh = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(18, 18), sFGuiDarkfall.annr.awhl);
        this.cuyh.abi(18.0f / (float)sFGuiDarkfall.annr.awhl.btxx.W, 18.0f / (float)sFGuiDarkfall.annr.awhl.btxx.H);
        this.cuyh.bew(true);
        this.aal(this.cuyh);
        this.cuyg = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, new SFSize(14, 14), huc.crqf);
        this.cuyg.abi(14.0f / (float)huc.crqf.btxx.W, 14.0f / (float)huc.crqf.btxx.H);
        this.cuyg.bew(true);
        this.aal(this.cuyg);
    }

    @Override
    public hop nry() {
        return this.nrp().anvb.vfe();
    }

    public hue yjo() {
        return this.chbu;
    }

    public nlg nmt() {
        return this.chbu.aooe;
    }

    @Override
    public void cnd() {
        this.chbu.mnz().aaa(true, (ndm)this.chbx);
        this.nrp().axkj.rym().aaa(true, (ndm)this.cuxw);
        this.chbw = true;
        super.cnd();
    }

    @Override
    public SFCursor mpq() {
        return this.axfv.axla;
    }

    @Override
    public void cne() {
        assert (this.chbw);
        this.chbw = false;
        this.chbu.mnz().aaa(false, (ndm)this.chbx);
        this.nrp().axkj.rym().aaa(false, (ndm)this.cuxw);
        this.yjq();
        super.cne();
    }

    void yjp() {
        int n;
        int n2;
        hop hop2 = this.nry();
        boolean bl = false;
        float f = this.chbu.moh();
        float f2 = this.chbu.mog();
        if (hop2.xtm().sse() && !this.atcj.ovr() && f > 0.0f && f2 > 0.0f && !Float.isNaN(f2)) {
            float f3 = f2 / f * 100.0f;
            n2 = hop2.xtn().sti();
            boolean bl2 = this.cuya ? f3 < (float)(n2 + 3) : (bl = f3 < (float)n2);
        }
        if (!bl) {
            this.yjq();
            return;
        }
        if (!this.cuya) {
            this.cuyb = this.atcj.nmx().pof();
            SFColorRGBA sFColorRGBA = this.cuyb == null ? SFColorRGBA.COLORSHIFT_NEUTRAL : this.cuyb;
            this.cuyc = new SFColorRGBA[16];
            for (n2 = 0; n2 < 16; ++n2) {
                float f4 = 0.45f + 0.55f * (float)n2 / 15.0f;
                this.cuyc[n2] = new SFColorRGBA(sFColorRGBA.r * f4, sFColorRGBA.g * f4, sFColorRGBA.b * f4, sFColorRGBA.a);
            }
            this.cuya = true;
            this.cuyd = -1;
        }
        if ((n = Math.round(sfh.aad((nde)this.nrp().axkj) * 15.0f)) != this.cuyd) {
            this.cuyd = n;
            this.atcj.nmx().abw(this.cuyc[n]);
        }
    }

    private void yjq() {
        if (!this.cuya) {
            return;
        }
        this.cuya = false;
        this.cuyd = -1;
        this.cuyc = null;
        if (this.cuyb != null) {
            this.atcj.nmx().abw(this.cuyb);
        }
        this.cuyb = null;
    }

    void bzv(boolean bl) {
        int n;
        hop hop2 = this.nry();
        jpo jpo2 = this.nrp().mfz().aogl;
        int n2 = n = hop2.xtl().sse() && jpo2 != null ? jpo2.aae(this.chbu) : 0;
        if (n == this.cuyj && !bl) {
            return;
        }
        this.cuyj = n;
        if (!smv.ehp((int)n)) {
            this.cuyg.bew(true);
            this.cuyh.bew(true);
            return;
        }
        this.cuyh.abw(smv.ase((int)n, (int)255));
        this.cuyg.abw(cuyi);
        int n3 = 18;
        iuk iuk2 = !this.atcj.ovr() ? this.atcj : (!this.atck.ovr() ? this.atck : this.atcl);
        SFRectangle sFRectangle = iuk2.ovv();
        int n4 = sFRectangle.X + sFRectangle.W + (24 - n3) / 2;
        int n5 = sFRectangle.Y + (sFRectangle.H - n3) / 2;
        this.cuyh.aaj(n4, n5, n3, n3);
        this.cuyh.bew(false);
        this.cuyg.aaj(n4 + 2, n5 + 2, n3 - 4, n3 - 4);
        this.cuyg.bew(false);
    }

    private void yjr() {
        hop hop2 = this.nry();
        int n = hop2.xtn().sti();
        boolean bl = hop2.xto().sse() && !this.atcj.ovr();
        this.cuyk.bew(!bl);
        if (!bl) {
            return;
        }
        SFRectangle sFRectangle = this.atcj.ovv();
        int n2 = sFRectangle.X + Math.round((float)(sFRectangle.W * n) / 100.0f);
        this.cuyk.aaj(n2, sFRectangle.Y, 1, Math.max(1, sFRectangle.H));
    }

    public boolean cww(int n) {
        if (n == 0 || this.chbu.moa() == null) {
            return super.cww(n);
        }
        jpo jpo2 = this.nrp().mfz().aogl;
        SFGUID sFGUID = jpo2.vgs();
        int n2 = this.chbu.moa().getObjectSpaceGUID();
        if (sFGUID != null && sFGUID.getObjectSpaceGUID() == n2) {
            return super.cww(n);
        }
        aku aku2 = aku.bgw();
        aku2.ade(aku2.eup(n2), n > 0 ? 1 : -1);
        return true;
    }

    void yjs() {
        float f;
        boolean bl;
        jpo jpo2 = this.nrp().mfz().aogl;
        if (!jpo2.ymo() || this.chbu.moa() == null || !this.nry().vwa().sse()) {
            this.cuxv.bew(true);
            return;
        }
        if (!jpo2.aaf(this.chbu)) {
            this.cuxv.abw(cuxu);
            this.cuxv.bew(false);
            return;
        }
        aku aku2 = aku.bgw();
        int n = this.chbu.moa().getObjectSpaceGUID();
        SFGUID sFGUID = jpo2.vgs();
        boolean bl2 = bl = sFGUID != null && sFGUID.getObjectSpaceGUID() == n;
        if (bl) {
            f = aku2.wlc() ? 1.0f : 0.0f;
        } else {
            SFGUID sFGUID2 = aku2.eup(n);
            if (aku2.bsx(sFGUID2)) {
                this.cuxv.abw(cuxt);
                this.cuxv.bew(false);
                return;
            }
            f = alb.bib().aah(sFGUID2, System.currentTimeMillis());
        }
        if (f <= 0.0f) {
            this.cuxv.bew(true);
            return;
        }
        float f2 = 0.5f + 0.5f * f;
        this.cuxv.abw(new SFColorRGBA(qqf.cuxs.r * f2, qqf.cuxs.g * f2, qqf.cuxs.b * f2, 1.0f));
        this.cuxv.bew(false);
    }

    @Override
    public void nrt() {
        hop hop2 = this.nry();
        this.atce.bew(!hop2.mel().sse());
        this.atci.bew(true);
        this.atcj.bew(!hop2.mem().sse());
        this.atck.bew(!hop2.men().sse());
        this.atcl.bew(!hop2.meo().sse());
        this.atcm.bew(true);
        hwu.aad((SFGuiDarkfall)this.nrp(), (boolean)hop2.xtl().sse());
        this.vgn();
        this.nrr();
    }

    public void vgn() {
        this.nrs();
        this.atci.bew(true);
        this.vgo();
    }

    private void vgo() {
        boolean bl = this.nry().vwa().sse();
        this.chbv.bew(!bl);
        this.ckqx.bew(!bl);
        if (!bl) {
            this.cuxv.bew(true);
        }
        if (bl) {
            int n = 36;
            int n2 = this.yjm() ? this.nrp().annr.amyc.H : 0;
            this.chbv.aaj(5, n2, 32, 32);
            this.ckqx.aaj(21, n2 + 32 - 16, 16, 16);
            this.cuxv.aaj(5, n2, 8, 8);
            iuk[] iukArray = new iuk[]{this.atcj, this.atck, this.atcl};
            for (int i = 0; i < iukArray.length; ++i) {
                if (iukArray[i].ovr()) continue;
                iuk iuk2 = iukArray[i].ovv();
                iukArray[i].agu(Math.max(1, iuk2.W - n), iuk2.H);
                iukArray[i].ahl(iuk2.X + n, iuk2.Y);
            }
        }
        if (this.nry().xtl().sse()) {
            iuk[] iukArray;
            for (iuk iuk2 : iukArray = new iuk[]{this.atcj, this.atck, this.atcl}) {
                if (iuk2.ovr()) continue;
                SFRectangle sFRectangle = iuk2.ovv();
                iuk2.agu(Math.max(1, sFRectangle.W - 24), sFRectangle.H);
            }
        }
        this.nrv();
        this.yjr();
        this.bzv(true);
    }

    @Override
    public void aab(SFManagerForCharacter sFManagerForCharacter) {
        this.atcj.abh(0.0f, this.chbu.moh());
        this.atcj.ahn((double)this.chbu.mog());
        this.atck.abh(0.0f, this.chbu.vfw());
        this.atck.ahn((double)this.chbu.vfv());
        this.atcl.abh(0.0f, this.chbu.vfy());
        this.atcl.ahn((double)this.chbu.vfx());
    }

    @Override
    public void aaa(SFManagerForCharacter sFManagerForCharacter) {
        hop hop2 = this.nry();
        this.atce.bdx(this.chbu.aooe == null ? "" : this.chbu.aooe.fjh());
        this.chbv.aag(this.chbu.mod());
        this.ckqx.aag(this.chbu.wbc() ? hue.ckps : nkh.btxu);
        if (this.ovj() instanceof hus) {
            hus hus2 = (hus)this.ovj();
            if (hus2.axtl != null && !hus2.xyf()) {
                hus2.axtl.adf(this.chbu.wbc() ? hue.ckpu : SFColorRGBA.COLORSHIFT_NEUTRAL);
            }
        }
        this.atcf.bdx(this.aaa(this.chbu.mog(), this.chbu.moh(), (SFComponentVitalstats.TextType)hop2.meq().sss()));
        this.atcg.bdx(this.aaa(this.chbu.vfv(), this.chbu.vfw(), (SFComponentVitalstats.TextType)hop2.mer().sss()));
        this.atch.bdx(this.aaa(this.chbu.vfx(), this.chbu.vfy(), (SFComponentVitalstats.TextType)hop2.mes().sss()));
    }
}

