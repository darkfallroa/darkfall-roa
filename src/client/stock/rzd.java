// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.pvemastery.SFPveMasteryConfig;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.components.SFHideBackgroundBinding;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class rzd
extends kay {
    public static final nkh ctjm = new nkh(64, 64, "gui/resources/mastery_essence.dds", true, true);
    public static final String ctjn = "hud_souls_tooltip_count";
    public static final String ctjo = "hud_souls_tooltip_count_uncapped";
    public static final String ctjp = "hud_souls_tooltip_use";
    public static final int ctjq = 124;
    public static final int ctjr = 34;
    private static final int ctjs = 4;
    private static final int ctjt = 28;
    private static final int ctju = 36;
    private static final int ctjv = 84;
    private static final int ctjw = 2;
    public static final int ctjx = 6;
    private static final int ctjy = 4;
    private static final int ctjz = 84;
    private static final int ctka = 16;
    private static final int ctkb = 14;
    private static final double ctkc = 1.4;
    private static final double ctkd = 0.6;
    private static final double ctke = 0.5;
    private static final double ctkf = 3.0;
    private static final int ctkg = 16;
    public static final int ctkh = 32;
    private static final int ctki = -10000;
    private static final SFColorRGBA ctkj = new SFColorRGBA(0.8f, 0.96f, 0.93f, 1.0f);
    private static final SFColorRGBA ctkk = new SFColorRGBA(0.55f, 1.0f, 0.82f, 1.0f);
    private static final SFColorRGBA ctkl = new SFColorRGBA(0.04f, 0.04f, 0.04f, 1.0f);
    final SFGuiDarkfall ctkm;
    private final kvo ctkn;
    private final SFComponentBorder ctko;
    private final kvo[] ctkp = new kvo[4];
    private final kvo ctkq;
    private final kyo ctkr;
    private final kyp ctks;
    private final kyp ctkt;
    private final SFColorRGBA[] ctku = new SFColorRGBA[16];
    private final SFColorRGBA[] ctkv = new SFColorRGBA[16];
    private final SFColorRGBA[] ctkw = new SFColorRGBA[16];
    private final SFColorRGBA[] ctkx = new SFColorRGBA[16];
    private kyo ctky;
    private now crsp;
    private now[] crst;
    boolean Shown = false;
    private int ctkz = -1;
    private double ctla = 0.0;
    private boolean ctlb = false;
    private double ctlc = 0.0;
    private int ctld = 0;
    private int ctle = 0;
    private int ctlf = 0;
    private int ctlg = -1;
    private int ctlh = -1;
    private int ctli = -1;
    private int ctlj = -1;
    private boolean aryk = false;
    private boolean aovp = false;
    private int ckaz = 0;
    private int ckba = 0;
    private int ckbb = 0;
    private int ckbc = 0;
    private final ndk ctlk = new rze(this);
    private final ndk ctll = new rzf(this);
    private SFComponent ctlm;
    private final ndk ctln = new rzg(this);
    private final ndk ctlo = new rzh(this);
    private boolean ctlp = false;

    public rzd(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string, SFPoint.ZERO, new SFSize(124, 34));
        this.ctkm = sFGuiDarkfall;
        this.ctks = new kyp(sFGuiDarkfall.awtk.awip, ctkj, ctkl, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false, sFGuiDarkfall.awtk.awni);
        this.ctkt = new kyp(sFGuiDarkfall.awtk.awin, ctkk, ctkl, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE, false, sFGuiDarkfall.awtk.awni);
        this.ctkn = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(124, 34), sFGuiDarkfall.awtk.awmg);
        this.aal(this.ctkn);
        int[][] nArrayArray = new int[][]{{0, 0, 124, 2}, {0, 32, 124, 2}, {0, 0, 2, 34}, {122, 0, 2, 34}};
        this.ctko = new SFComponentBorder(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(124, 34), sFGuiDarkfall.axcr);
        this.aal(this.ctko);
        qyi.aaa(this.ctkn, 124, 34);
        this.ctkq = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(4, 3), new SFSize(28, 28), ctjm);
        this.aal(this.ctkq);
        this.ctkr = new kyo(sFGuiDarkfall, null, new SFPoint(36, 0), new SFSize(84, 34), this.ctks, "0");
        this.aal(this.ctkr);
        for (int i = 0; i < 4; ++i) {
            this.ctkp[i] = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(nArrayArray[i][0], nArrayArray[i][1]), new SFSize(nArrayArray[i][2], nArrayArray[i][3]), sFGuiDarkfall.annr.awhl);
            this.ctkp[i].abw(new SFColorRGBA(1.0f, 0.82f, 0.35f, 0.9f));
            this.ctkp[i].bew(true);
            this.aal(this.ctkp[i]);
        }
        this.bew(true);
        this.ycx();
    }

    public final qxr vxh() {
        return this.ctkm.crig;
    }

    public final void ycx() {
        int n = SFDarkfallConfig.sab();
        int n2 = SFDarkfallConfig.sac();
        qxr qxr2 = this.vxh();
        SFPoint sFPoint = qxr2.vwd() ? new SFPoint(qxr2.vwe(), qxr2.vwf()) : rzd.aau(this.ydc());
        int n3 = Math.max(0, Math.min(sFPoint.X, n - 124));
        int n4 = Math.max(0, Math.min(sFPoint.Y, n2 - 34));
        this.ahl(n3, n4);
    }

    public static SFPoint aau(SFRectangle sFRectangle) {
        int n = sFRectangle.X - 6 - 124;
        if (n < 0) {
            n = sFRectangle.X + sFRectangle.W + 6;
        }
        int n2 = sFRectangle.Y + (sFRectangle.H - 34) / 2;
        return new SFPoint(n, n2);
    }

    public final void ycy() {
        qxr qxr2 = this.vxh();
        boolean bl = qxr2.aap(this.ctkm);
        this.ctkn.bew(!bl);
        this.ctkn.abw(qxr2.adi(qyi.ckbm));
        this.ctko.bew(!bl);
        this.ctko.adf(qxr2.adi(SFColorRGBA.BRIGHT_WHITE));
        this.ctkq.abw(qxr2.adi(SFColorRGBA.BRIGHT_WHITE));
        float f = qxr2.vwj();
        for (int i = 0; i < 16; ++i) {
            float f2 = (float)i / 15.0f;
            this.ctku[i] = new SFColorRGBA(rzd.ctkj.r + (rzd.ctkk.r - rzd.ctkj.r) * f2, rzd.ctkj.g + (rzd.ctkk.g - rzd.ctkj.g) * f2, rzd.ctkj.b + (rzd.ctkk.b - rzd.ctkj.b) * f2, f);
            this.ctkv[i] = new SFColorRGBA(rzd.ctkl.r, rzd.ctkl.g, rzd.ctkl.b, f);
            this.ctkw[i] = new SFColorRGBA(rzd.ctkk.r, rzd.ctkk.g, rzd.ctkk.b, f * f2);
            this.ctkx[i] = new SFColorRGBA(rzd.ctkl.r, rzd.ctkl.g, rzd.ctkl.b, f * f2);
        }
        this.ctlj = -1;
        this.ctli = -1;
        this.fob(0);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ycy();
        this.bzb(true);
        this.ctkm.mgb().aaa(true, this.ctlo);
        qxr.crqb.aaa(true, this.ctlo);
        this.ctkm.anvb.vff().sqw().aaa(true, this.ctlo);
        this.ctla = this.ctkm.axkj.ryj() + 3.0;
        this.imx();
    }

    @Override
    public void cne() {
        this.byw(false);
        this.bzb(false);
        this.ctkm.mgb().aaa(false, this.ctlo);
        qxr.crqb.aaa(false, this.ctlo);
        this.ctkm.anvb.vff().sqw().aaa(false, this.ctlo);
        this.abw(null);
        if (this.ctky != null && this.ctky.ovj() != null) {
            this.ctky.ous();
        }
        this.ctky = null;
        super.cne();
    }

    private void bzb(boolean bl) {
        npu npu2 = this.ctkm.anvb.xtg();
        if (npu2 != null && npu2.sqw().aaa(this.ctlk) != bl) {
            npu2.sqw().aaa(bl, this.ctlk);
        }
        if (bl) {
            SFGuiManagerDarkfall sFGuiManagerDarkfall = this.ctkm.mfz();
            if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
                return;
            }
            SFManagerForCharacter sFManagerForCharacter = sFGuiManagerDarkfall.aofz;
            this.crsp = sFManagerForCharacter.auoo.btz(SFManagerForCharacter.cipc.auuh);
            this.crst = new now[SFManagerForCharacter.cipk.length];
            for (int i = 0; i < this.crst.length; ++i) {
                this.crst[i] = sFManagerForCharacter.auoo.btz(SFManagerForCharacter.cipk[i].auuh);
            }
        }
        if (this.crsp != null) {
            this.crsp.sqw().aaa(bl, this.ctlk);
        }
        if (this.crst != null) {
            for (int i = 0; i < this.crst.length; ++i) {
                if (this.crst[i] == null) continue;
                this.crst[i].sqw().aaa(bl, this.ctlk);
            }
        }
        if (!bl) {
            this.crsp = null;
            this.crst = null;
        }
    }

    private boolean ycz() {
        npu npu2 = this.ctkm.anvb.xtg();
        return npu2 == null || npu2.sse();
    }

    private static int aam(now now2) {
        return now2 instanceof nra ? ((nra)now2).sti() : 0;
    }

    void imx() {
        int n;
        int n2;
        boolean bl = false;
        if (this.crst != null) {
            for (n2 = 0; n2 < this.crst.length; ++n2) {
                bl |= rzd.aam(this.crst[n2]) >= 1;
            }
        }
        int n3 = n2 = bl && this.ycz() ? 1 : 0;
        if (n2 != this.Shown) {
            this.Shown = n2;
            this.bew(n2 == 0 || !this.vxh().aaq(this.ctkm));
            if (n2 != 0) {
                if (!this.vxh().vwd()) {
                    this.ycx();
                }
            } else {
                this.ydb();
            }
        }
        if ((n = rzd.aam(this.crsp)) == this.ctkz) {
            return;
        }
        int n4 = n - this.ctkz;
        boolean bl2 = this.Shown && this.ctkz >= 0 && n4 > 0 && this.ctkm.axkj.ryj() >= this.ctla;
        this.ctkz = n;
        this.ctkr.bdy(rzd.fny(n));
        if (bl2) {
            this.fnz(n4);
        }
    }

    public static String fny(int n) {
        String string = Integer.toString(Math.abs(n));
        StringBuilder stringBuilder = new StringBuilder(string.length() + 4);
        if (n < 0) {
            stringBuilder.append('-');
        }
        int n2 = string.length() % 3;
        for (int i = 0; i < string.length(); ++i) {
            if (i > 0 && (i - n2) % 3 == 0) {
                stringBuilder.append(',');
            }
            stringBuilder.append(string.charAt(i));
        }
        return stringBuilder.toString();
    }

    private String yda() {
        SFPveMasteryConfig sFPveMasteryConfig = SFGamelogicInfo.vlv();
        int n = sFPveMasteryConfig != null ? sFPveMasteryConfig.getEssencePoolCap() : 0;
        String string = rzd.fny(Math.max(0, this.ctkz));
        return n > 0 ? hhp.akxx.aaa(ctjn, new String[]{string, rzd.fny(n)}) : hhp.akxx.aaa(ctjo, new String[]{string});
    }

    private void fnz(int n) {
        if (this.ovj() == null) {
            return;
        }
        if (this.ctky == null) {
            this.ctky = new kyo(this.ctkm, null, SFPoint.ZERO, new SFSize(84, 16), this.ctkt, "");
        }
        if (this.ctky.ovj() == null) {
            this.ovj().aal(this.ctky);
        }
        this.ctld = this.ctlb ? this.ctld + n : n;
        this.ctky.bdy("+" + rzd.fny(this.ctld));
        this.ctle = this.ovn() + 36;
        this.ctlf = this.ovo() - 16 - 2;
        this.ctlg = -1;
        if (this.ctlf - 14 < 0) {
            this.ctlf = this.ovo() + 34 + 2;
            this.ctlg = 1;
        }
        this.ctlc = this.ctkm.axkj.ryj();
        this.ctlh = -1;
        this.ctli = -1;
        this.ctlj = -1;
        this.ctky.bew(false);
        this.ctky.ovx();
        this.ctlb = true;
        this.byw(true);
        this.tick();
    }

    void tick() {
        double d;
        int n;
        if (!this.ctlb || this.ctky == null) {
            this.byw(false);
            return;
        }
        double d2 = this.ctkm.axkj.ryj() - this.ctlc;
        if (d2 >= 1.4) {
            this.ydb();
            return;
        }
        double d3 = d2 / 1.4;
        int n2 = (int)Math.round(14.0 * (1.0 - (1.0 - d3) * (1.0 - d3)));
        if (n2 != this.ctlh) {
            this.ctlh = n2;
            this.ctky.ahl(this.ctle, this.ctlf + this.ctlg * n2);
        }
        if ((n = rzd.foa((int)Math.round((d = d2 <= 0.6 ? 1.0 : 1.0 - (d2 - 0.6) / 0.7999999999999999) * 15.0))) != this.ctli) {
            this.ctli = n;
            this.ctky.aaa(this.ctkw[n], this.ctkx[n]);
        }
        double d4 = d2 >= 0.5 ? 0.0 : 1.0 - d2 / 0.5;
        this.fob(rzd.foa((int)Math.round(d4 * 15.0)));
    }

    private static int foa(int n) {
        return n < 0 ? 0 : (n >= 16 ? 15 : n);
    }

    private void fob(int n) {
        if (n == this.ctlj || this.ctku[n] == null) {
            return;
        }
        this.ctlj = n;
        this.ctkr.aaa(this.ctku[n], this.ctkv[n]);
    }

    private void ydb() {
        this.ctlb = false;
        this.ctld = 0;
        this.byw(false);
        this.fob(0);
        if (this.ctky != null) {
            this.ctky.bew(true);
            this.ctky.ahl(-10000, -10000);
        }
    }

    private void byw(boolean bl) {
        if (bl == this.ctlp) {
            return;
        }
        this.ctlp = bl;
        this.ctkm.axkj.rym().aaa(bl, this.ctll);
    }

    private SFRectangle ydc() {
        Object object;
        Object object2;
        if (this.ctkm.antb != null && this.ctkm.antb.mfm()) {
            object2 = this.ctkm.antb.mfl();
            this.abw((SFComponent)object2);
            object = ((SFComponent)object2).ovv();
            if (object != null && ((SFRectangle)object).W > 0 && ((SFRectangle)object).H > 0) {
                return object;
            }
        }
        object2 = this.ctkm.annr.amya;
        object = this.ctkm.aae(this.ctkm.annr.anft, (SFSize)object2);
        return new SFRectangle(((SFPoint)object).X, ((SFPoint)object).Y, ((SFSize)object2).W, ((SFSize)object2).H);
    }

    private void abw(SFComponent sFComponent) {
        if (sFComponent == this.ctlm) {
            return;
        }
        if (this.ctlm != null) {
            this.aaa(this.ctlm.ouy(), false);
            this.aaa(this.ctlm.ouz(), false);
        }
        this.ctlm = sFComponent;
        if (this.ctlm != null) {
            this.aaa(this.ctlm.ouy(), true);
            this.aaa(this.ctlm.ouz(), true);
        }
    }

    private void aaa(ndi ndi2, boolean bl) {
        if (ndi2.aaa(this.ctln) != bl) {
            ndi2.aaa(bl, this.ctln);
        }
    }

    @Override
    public SFCursor mpq() {
        return this.ctkm.axla;
    }

    @Override
    public void lzu() {
        super.lzu();
        if (this.aryk || !this.Shown) {
            return;
        }
        ArrayList<kdu> arrayList = new ArrayList<kdu>(2);
        arrayList.add(new kdu(this.ctkm.axbd, this.yda()));
        arrayList.add(new kdu(this.ctkm.axba, hhp.akxx.ayf(ctjp)));
        this.ctkm.aaa(ctjm, arrayList);
    }

    @Override
    public void lyq() {
        this.aryk = true;
        this.aovp = false;
        this.ckaz = this.ctkm.pah().X;
        this.ckba = this.ctkm.pah().Y;
        this.ckbb = this.ckaz - this.ovn();
        this.ckbc = this.ckba - this.ovo();
        this.oxc();
    }

    @Override
    public void lxz() {
        if (!this.aryk) {
            super.lxz();
            return;
        }
        this.aryk = false;
        this.oxd();
        if (this.aovp) {
            this.aovp = false;
            this.buu(false);
            this.vxh().amb(this.ovn(), this.ovo());
        }
    }

    @Override
    public void lxy() {
        if (!this.aryk) {
            super.lxy();
            return;
        }
        if (!(this.aovp || Math.abs(this.ctkm.pah().X - this.ckaz) <= 4 && Math.abs(this.ctkm.pah().Y - this.ckba) <= 4)) {
            this.aovp = true;
            this.buu(true);
        }
        if (this.aovp) {
            int n = SFDarkfallConfig.sab();
            int n2 = SFDarkfallConfig.sac();
            this.ahl(Math.max(0, Math.min(this.ctkm.pah().X - this.ckbb, n - 124)), Math.max(0, Math.min(this.ctkm.pah().Y - this.ckbc, n2 - 34)));
        }
    }

    @Override
    public void mgl() {
        this.aovp = false;
        this.aryk = false;
        this.buu(false);
        super.mgl();
    }

    @Override
    public void lyr() {
        qxr qxr2 = this.vxh();
        ljb ljb2 = new ljb(this.ctkm);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SFHideBackgroundBinding.aaa(new rzi(this, qxr2), arrayList, arrayList2);
        for (int i = 0; i < arrayList.size(); ++i) {
            ljb2.aaa((String)arrayList.get(i), (ndk)arrayList2.get(i));
        }
        ljb2.aaa((qxr2.xvz() ? nfb.cydm : nfb.cydl).fjh(), new rzj(this, qxr2));
        float[] fArray = new float[]{1.0f, 0.75f, 0.5f, 0.25f};
        for (int i = 0; i < fArray.length; ++i) {
            float f = fArray[i];
            ljb2.aaa(nfb.ckik.fjh() + " " + Math.round(f * 100.0f) + "%", new rzk(this, qxr2, f));
        }
        ljb2.pzv();
    }

    private void buu(boolean bl) {
        for (int i = 0; i < this.ctkp.length; ++i) {
            this.ctkp[i].bew(!bl);
        }
    }
}

