// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.framework.SFComponent;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFCursor;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNStub;

public class iav
extends laz
implements hjg,
jzv {
    final nfo apkd = new nfo();
    final nfo apke = new nfo();
    private final icb apkf;
    private final int apkg;
    private final icc apkh;
    final kvo apki;
    private final kvo apkj;
    final nkm apkk;
    private final hkc apkl;
    boolean Initialized;
    private ica apkm;
    int apkn;
    int apko;
    boolean apkp;
    private kug apkq;
    private kvo apkr;
    boolean apks;
    String allx = "";
    private final SFGuiDarkfall apkt;
    private SFComponent apku = null;
    private int apkv = -1;
    private ias apkw = null;
    private final ndk apkx = new iaw(this);
    private final ndn apky = new ibh(this);
    private final ndn apkz = new ibs(this);
    private final ndn apla = new ibu(this);
    private final ndn aplb = new ibv(this);
    private final ndn aplc = new ibw(this);
    private final ndn apld = new ibx(this);
    private final ndn aple = new iby(this);
    private final ndn aplf = new ibz(this);
    private final ndn aplg = new iax(this);
    private final ndn aplh = new iay(this);
    private final ndn apli = new iaz(this);
    private final ndn aplj = new iba(this);
    private final ndn aplk = new ibb(this);
    private final ndn apll = new ibc(this);
    private final ndn aplm = new ibd(this);
    private final ndn apln = new ibe(this);
    private final ndn aplo = new ibf(this);
    private final ndn aplp = new ibg(this);
    private final ndn aplq = new ibi(this);
    private final ndn aplr = new ibj(this);
    private final ndn apls = new ibk(this);
    private final ndn aplt = new ibl(this);
    private final ndn aplu = new ibm(this);
    private final ndn aplv = new ibn(this);
    private final ndn aplw = new ibo(this);
    private final ndk aplx = new ibp(this);
    private final jzt aply = new ibq(this);
    final kah aplz = new ibr(this);

    public iav(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, icb icb2, int n) {
        super(sFGuiDarkfall, string, sFPoint, iav.aaa(sFGuiDarkfall, icb2, ""), icb2.apnh);
        this.apkt = sFGuiDarkfall;
        this.apkf = icb2;
        this.apkg = n;
        this.apkk = new nkm(this.axfv.axkj);
        this.apkj = new kvo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, icb2.apnk);
        this.aal(this.apkj);
        this.apki = new kvo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, icb2.apnj);
        this.aal(this.apki);
        this.apki.bew(true);
        this.apkl = new hkc(sFGuiDarkfall.anur.anyk, "", icb2.apni.bapz, icb2.apni.baqa, true, 0L);
        this.apkh = new icc(sFGuiDarkfall, "Chat Entry", SFPoint.ZERO, SFSize.btwg, this.apkl, false);
        this.aal(this.apkh);
        this.mva();
    }

    public final void aaa(ica ica2) {
        assert (ica2 != null);
        assert (!this.Initialized);
        assert (this.apkm == null);
        this.apkm = ica2;
    }

    public final kah mut() {
        return this.aplz;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.muy();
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
        return this.axfv.axlb;
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        int n = this.apkl.aah(this.ovk());
        this.aplz.abb(n, this.axfv.ozc());
    }

    @Override
    public boolean cww(int n) {
        assert (this.Initialized);
        this.ovj().ddz(n);
        return false;
    }

    @Override
    public void lxy() {
        assert (this.Initialized);
        super.lxy();
        if (this.axfv.pad()) {
            int n = this.apkl.aah(this.ovk());
            this.aplz.abb(n, true);
        }
    }

    @Override
    protected int aaa(SFDimension sFDimension, SFDirection1D sFDirection1D, int n) {
        int n2;
        assert (this.Initialized);
        int n3 = 0;
        switch (sFDimension) {
            case HORIZONTAL: {
                n = this.apkl.aah(new SFPoint(n, 0));
                n3 = this.allx.length();
                break;
            }
            case VERTICAL: {
                n2 = this.apkf.apni.bapz.axkb * 2;
                n /= n2;
                n3 = this.mvd();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        switch (sFDirection1D) {
            case FORWARD: {
                if (++n <= n3) break;
                n = n3;
                break;
            }
            case BACKWARD: {
                if (--n >= 0) break;
                n = 0;
                break;
            }
            case NONE: {
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        switch (sFDimension) {
            case HORIZONTAL: {
                n = this.apkl.cwv((int)n).X;
                break;
            }
            case VERTICAL: {
                if (n >= n3) {
                    n = n3 - 1;
                }
                n2 = this.apkf.apni.bapz.axkb * 2;
                n *= n2;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        return n;
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        boolean bl = this.owp();
        this.apki.bew(!bl);
        this.apkk.bpn(bl);
        this.apkk.skh().aaa(bl, this.apkx);
        this.axfv.aaa(bl, this.aply);
        this.muu();
    }

    protected void muu() {
        boolean bl = this.owp();
        int n = 100;
        int n2 = 100;
        int n3 = 0;
        if (bl) {
            n3 = 1;
            lih lih2 = (lih)this.apki.ppg();
            SFPoint sFPoint = lih2.pyp();
            n = sFPoint.X;
            n2 = sFPoint.Y;
        }
        SFJNStub.ImeUi_SetCaretPosition(n3, n, n2);
    }

    protected String bam(String string) {
        if (this.apkm != null) {
            string = this.apkm.bar(string);
        }
        return string;
    }

    protected void muv() {
        if (this.apkm != null) {
            this.apkm.mvt();
        }
        this.apke.say();
    }

    protected void muw() {
        this.muy();
        this.muz();
        this.apkd.say();
        if (this.apkm != null) {
            this.apkm.mvu();
        }
        this.muu();
    }

    protected void mux() {
        if (!this.apks) {
            if (this.apkq != null) {
                this.apkq.ous();
                this.apkq = null;
            }
        } else if (this.apkq == null) {
            this.apkq = new kug(this.axfv, null, SFPoint.ZERO, this.ovl());
            this.aal(this.apkq);
            this.apkr = new kvo(this.axfv, null, SFPoint.ZERO, this.ovl(), this.apkf.apnn);
            this.apkq.aal(this.apkr);
            this.apkr.abw(this.apkf.apno);
        }
    }

    private void muy() {
        SFRectangle sFRectangle = this.apkl.cwv(this.apkn);
        sFRectangle = !this.apkp ? new SFRectangle(sFRectangle.X + this.apkf.apnm - 1, 0, this.apkf.apnl, this.ovu()) : new SFRectangle(sFRectangle.X + this.apkf.apnm - 1, 0, sFRectangle.W < this.apkf.apnl ? this.apkf.apnl : sFRectangle.W, this.ovu());
        this.apki.aai(sFRectangle);
        this.aak(sFRectangle);
    }

    private void muz() {
        int n = this.apkn;
        int n2 = this.apko;
        if (n > n2) {
            int n3 = n;
            n = n2;
            n2 = n3;
        }
        SFRectangle sFRectangle = this.apkl.cwv(n);
        SFRectangle sFRectangle2 = this.apkl.cwv(n2);
        int n4 = sFRectangle2.X - sFRectangle.X;
        if (n4 < this.apkf.apnl) {
            n4 = this.apkf.apnl;
        }
        SFRectangle sFRectangle3 = new SFRectangle(sFRectangle.X, sFRectangle.Y, n4, this.ovu());
        this.apkj.ahl(sFRectangle3.X + this.apkf.apnm - 1, 0);
        this.apkj.ahm(sFRectangle3.W, this.ovu());
    }

    boolean ban(String string) {
        if (this.allx.equals(string)) {
            return false;
        }
        if ((string = this.bam(string)).length() > this.apkg) {
            return false;
        }
        this.apkl.aah(string, 100000, 1);
        this.allx = string;
        this.mva();
        this.muv();
        return true;
    }

    private void mva() {
        this.apkl.afy(100000, 99990);
        int n = this.apkl.lzs() + this.apkf.apnm * 2;
        if (n < this.ovt()) {
            n = this.ovt();
        }
        int n2 = this.apkl.lzt() < this.ovu() ? this.ovu() : this.apkl.lzt();
        SFSize sFSize = new SFSize(n, n2);
        this.aak(sFSize);
        this.apkh.ahl(this.apkf.apnm, this.ovu() - this.apkl.lzt() - 1);
        this.apkh.ahm(sFSize.W, sFSize.H);
    }

    private static SFSize aaa(kbr kbr2, icb icb2, String string) {
        int n = kbr2.aaa((kbp)icb2.apni.bapz, (String)string).W;
        int n2 = icb2.apni.bapz.axkb * 2;
        return new SFSize(n + icb2.apnm * 2, n2);
    }

    boolean agl(int n, int n2) {
        if (n == this.apkn && n2 == this.apko) {
            return false;
        }
        this.apkn = n;
        this.apko = n2;
        this.muw();
        return true;
    }

    private boolean cyi(int n) {
        if (n >= this.allx.length()) {
            return false;
        }
        char c = this.allx.charAt(n);
        return Character.isLetterOrDigit(c);
    }

    void aae(char c) {
        assert (this.Initialized);
        if (c < ' ' || c == '^') {
            return;
        }
        if (this.apkp && this.apko == this.apkn && this.apkn + 1 <= this.allx.length()) {
            this.aaa(SFDirection1D.FORWARD, false, true);
        }
        this.aplz.bap(new String(new char[]{c}));
    }

    private int aaz(int n, boolean bl) {
        hkb hkb2 = this.apkl.cwu(n);
        if (hkb2 == null) {
            return n;
        }
        if (hkb2.alkr == SFChatEntryDisplayElementType.deText || hkb2.alkr == SFChatEntryDisplayElementType.deTextLink) {
            return n;
        }
        if (bl) {
            if (n == hkb2.alla) {
                return n;
            }
            return hkb2.alla + hkb2.lzp();
        }
        return hkb2.alla;
    }

    /*
     * Unable to fully structure code
     */
    void aaa(SFDirection1D var1_1, boolean var2_2, boolean var3_3) {
        block22: {
            block23: {
                if (!iav.apma && var1_1 != SFDirection1D.BACKWARD && var1_1 != SFDirection1D.FORWARD) {
                    throw new AssertionError();
                }
                var4_4 = this.apkn;
                var5_5 = this.allx.length();
                if (!var2_2) break block23;
                switch (ibt.apna[var1_1.ordinal()]) {
                    case 2: {
                        if (var4_4 > 0) {
                            var6_6 = this.aaz(var4_4 - 1, false);
                            if (var6_6 != var4_4 - 1) {
                                var4_4 = var6_6;
                            } else {
                                var7_9 = this.apkl.cwu(var6_6);
                                if (var7_9 != null) {
                                    var4_4 = var6_6;
                                    while (!this.cyi(var4_4) && var4_4 > 0) {
                                        var6_6 = this.aaz(var4_4 - 1, false);
                                        if (var6_6 != var4_4 - 1 || var6_6 < 0) {
                                            if (var6_6 < 0) break;
                                            var4_4 = var6_6;
                                            break;
                                        }
                                        var4_4 = var6_6;
                                    }
                                    while (this.cyi(var6_6) && var6_6 >= 0 && (var6_6 = this.aaz((var4_4 = var6_6) - 1, false)) == var4_4 - 1 && var6_6 >= 0) {
                                    }
                                }
                            }
                        }
                        break block22;
                    }
                    case 1: {
                        if (var4_4 >= this.allx.length()) break block22;
                        var6_7 = this.aaz(var4_4 + 1, false);
                        var7_10 = this.apkl.cwu(var6_7);
                        if (var6_7 != var4_4) ** GOTO lbl-1000
                        var6_7 = var7_10.alla + var7_10.lzp();
                        var7_10 = this.apkl.cwu(var6_7);
                        if (this.cyi(var6_7) || var7_10 == null) {
                            var4_4 = var6_7;
                        } else if (var7_10 != null) {
                            var4_4 = var6_7;
                            while (this.cyi(var4_4) && var4_4 <= this.allx.length() && (var6_7 = this.aaz(var4_4 + 1, false)) == var4_4 + 1 && var6_7 <= this.allx.length()) {
                                var4_4 = var6_7;
                            }
                            while (!this.cyi(var4_4) && var4_4 < this.allx.length()) {
                                var6_7 = this.aaz(var4_4 + 1, false);
                                if (var6_7 != var4_4 + 1 || var6_7 > this.allx.length()) {
                                    if (var6_7 <= this.allx.length()) {
                                        var4_4 = var6_7;
                                    }
                                    break block22;
                                }
                                var4_4 = var6_7;
                            }
                        }
                        break block22;
                    }
                    default: {
                        if (!iav.apma) {
                            throw new AssertionError((Object)var1_1);
                        }
                        break block22;
                    }
                }
            }
            var6_8 = this.apkl.cwu(var4_4);
            if ((var4_4 += var1_1.SignValue) < 0) {
                var4_4 = 0;
            }
            if ((var4_4 = this.aaz(var4_4, var1_1.SignValue > 0)) > var5_5) {
                var4_4 = var5_5;
            }
        }
        this.aplz.abb(var4_4, var3_3);
    }

    void aba(int n, boolean bl) {
        assert (n == -1 || n == 1);
        int n2 = n == -1 ? 0 : this.allx.length();
        this.aplz.abb(n2, bl);
    }

    void bbw(boolean bl) {
        if (bl == this.apkp) {
            return;
        }
        this.apkp = bl;
        if (this.Initialized) {
            this.muw();
        }
    }

    void mvb() {
        if (this.apko == this.apkn && this.apkn > 0) {
            this.aaa(SFDirection1D.BACKWARD, false, true);
        }
        this.aplz.bap("");
    }

    void mvc() {
        if (this.apko == this.apkn && this.apkn < this.allx.length()) {
            this.aaa(SFDirection1D.FORWARD, false, true);
        }
        this.aplz.bap("");
    }

    private int mvd() {
        return 1;
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.apky, 37, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apkz, 37, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.apla, 37, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplb, 37, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.aplc, 39, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apld, 39, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.aple, 39, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplf, 39, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.aplg, 36, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.aplg, 36, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplh, 36, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.aplh, 36, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.apli, 35, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apli, 35, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplj, 35, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.aplj, 35, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.aplk, 45, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apll, 8, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.aplm, 46, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apln, 34, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apln, 33, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apln, 38, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apln, 40, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apln, 9, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.apln, 101, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.aplo, 88, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplp, 67, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplq, 86, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.apls, 88, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.aplr, 67, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.aplq, 86, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.aplo, 46, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.aplp, 45, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplq, 45, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.apls, 46, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.aplr, 45, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.aplt, 73, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplu, 66, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplv, 82, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.aplw, 75, SFKeyModifier.SetOfCtrl);
    }

    @Override
    public boolean aab(SFComponent sFComponent) {
        return sFComponent instanceof ipi || sFComponent instanceof iqg;
    }

    @Override
    public void mot() {
    }

    @Override
    public void mou() {
        if (this.apku == null) {
            return;
        }
        hkb hkb2 = this.apkl.cwu(this.apkv);
        if (hkb2 == null) {
            this.apku.bew(false);
            this.apkv = -1;
            this.apku = null;
            return;
        }
        this.agl(hkb2.alla, hkb2.alla + hkb2.lzp());
        this.aplz.bap("");
        this.apku.bew(false);
        this.apku = null;
        this.apkv = -1;
    }

    @Override
    public void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint) {
    }

    public final boolean aaa(iqg iqg2, boolean bl) {
        Object object;
        SFPoint sFPoint = this.ovk();
        int n = this.apkl.aah(sFPoint);
        if (bl && n == this.apkv) {
            return true;
        }
        hsf hsf2 = iqg2.nhb();
        if (hsf2 == null || hsf2.aobs == null) {
            return false;
        }
        if (this.apku != null) {
            object = this.apkl.cwu(this.apkv);
            if (object == null) {
                this.apku.bew(false);
                this.apkv = -1;
                this.apku = null;
                return false;
            }
            this.agl(((hkb)object).alla, ((hkb)object).alla + ((hkb)object).lzp());
            this.aplz.bap("");
            this.apku = null;
            this.apkv = -1;
            n = this.apkl.aah(sFPoint);
        } else {
            iqg2.bew(true);
        }
        object = (hsa)hsf2.aobs;
        ArrayList arrayList = ner.rzj();
        this.apkt.aaa(hsf2, (SFGuiItemClass)object, (List)arrayList);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('^');
        stringBuilder.append('S');
        stringBuilder.append(((SFGuiItemClass)object).mip());
        for (Object object2 : arrayList) {
            stringBuilder.append('\u00a7');
            stringBuilder.append(((kdu)object2).aai(this.apkt));
        }
        stringBuilder.append('^');
        String string = stringBuilder.toString();
        this.agl(n, n);
        this.aplz.bap(string);
        if (!bl) {
            for (Object object2 = this.ovj(); object2 != null; object2 = ((SFComponent)object2).ovj()) {
                if (!(object2 instanceof hus)) continue;
                ((hus)object2).owt();
                break;
            }
            this.owt();
        }
        if (bl) {
            this.apkv = n;
            this.apku = iqg2;
            return true;
        }
        iqg2.bew(false);
        this.apkv = -1;
        this.apku = null;
        return false;
    }

    public final boolean aab(ipi ipi2, boolean bl) {
        Object object;
        SFPoint sFPoint = this.ovk();
        int n = this.apkl.aah(sFPoint);
        if (bl && n == this.apkv) {
            return true;
        }
        if (this.apku != null) {
            object = this.apkl.cwu(this.apkv);
            if (object == null) {
                this.apku.bew(false);
                this.apkv = -1;
                this.apku = null;
                return false;
            }
            this.agl(((hkb)object).alla, ((hkb)object).alla + ((hkb)object).lzp());
            this.aplz.bap("");
            this.apku = null;
            this.apkv = -1;
            n = this.apkl.aah(sFPoint);
        } else {
            ipi2.bew(true);
        }
        object = ipi2.ngb();
        hry hry2 = (hry)((hsc)object).aobs;
        ArrayList arrayList = ner.rzj();
        this.apkt.aaa((hrv)object, hry2, (List)arrayList);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('^');
        stringBuilder.append('O');
        stringBuilder.append(hry2.mip());
        for (kdu kdu2 : arrayList) {
            stringBuilder.append('\u00a7');
            stringBuilder.append(kdu2.aai(this.apkt));
        }
        stringBuilder.append('^');
        String string = stringBuilder.toString();
        this.agl(n, n);
        if (!this.aplz.bap(string)) {
            ipi2.bew(false);
            return false;
        }
        if (bl) {
            this.apkv = n;
            this.apku = ipi2;
            return true;
        }
        ipi2.bew(false);
        this.apkv = -1;
        this.apku = null;
        return false;
    }

    void mve() {
        if (this.apkn != this.apko) {
            int n = this.apkn < this.apko ? this.apkn : this.apko;
            int n2 = this.apkn > this.apko ? this.apkn : this.apko;
            this.aplz.abb(n2, false);
            this.aplz.bap("^I0^");
            this.aplz.abb(n, false);
            this.aplz.bap("^I1^");
            this.aplz.abb(n, false);
        } else {
            hkb hkb2 = this.apkl.cwu(this.apkn);
            boolean bl = false;
            if (hkb2 == null && this.apkn > 0) {
                hkb2 = this.apkl.cwu(this.apkn - 1);
            }
            if (hkb2 != null) {
                bl = hkb2.alky.axkd;
            }
            if (bl) {
                this.aplz.bap("^I0^");
            } else {
                this.aplz.bap("^I1^");
            }
        }
    }

    void mvf() {
        if (this.apkn != this.apko) {
            int n = this.apkn < this.apko ? this.apkn : this.apko;
            int n2 = this.apkn > this.apko ? this.apkn : this.apko;
            this.aplz.abb(n2, false);
            this.aplz.bap("^W" + this.apkl.allu.axkc + "^");
            this.aplz.abb(n, false);
            this.aplz.bap("^W1^");
            this.aplz.abb(n, false);
        } else {
            hkb hkb2 = this.apkl.cwu(this.apkn);
            boolean bl = false;
            if (hkb2 == null && this.apkn > 0) {
                hkb2 = this.apkl.cwu(this.apkn - 1);
            }
            if (hkb2 != null) {
                boolean bl2 = bl = hkb2.alky.axkc != this.apkl.allu.axkc;
            }
            if (bl) {
                this.aplz.bap("^W" + this.apkl.allu.axkc + "^");
            } else {
                this.aplz.bap("^W1^");
            }
        }
    }

    void mvg() {
        int n = this.apkn < this.apko ? this.apkn : this.apko;
        this.agl(n, n);
        this.aplz.bap("^N^");
    }

    private String abc(SFColorRGBA sFColorRGBA) {
        Object object = Integer.toHexString(sFColorRGBA.getColor().getRGB()).substring(2);
        while (((String)object).length() < 6) {
            object = "0" + (String)object;
        }
        return "^C" + (String)object + "^";
    }

    void mvh() {
        this.apkw.apjy.aaa(false, this.aplx);
        if (this.apkw.apjx == null) {
            return;
        }
        String string = this.abc(this.apkw.apjx);
        hkb hkb2 = this.apkl.cwu(this.apkn < this.apko ? this.apkn : this.apko);
        String string2 = hkb2 == null ? this.abc(this.apkl.allt) : this.abc(hkb2.alkz);
        if (this.apkn != this.apko) {
            int n = this.apkn < this.apko ? this.apkn : this.apko;
            int n2 = this.apkn > this.apko ? this.apkn : this.apko;
            this.aplz.abb(n2, false);
            this.aplz.bap(string2);
            this.aplz.abb(n, false);
            this.aplz.bap(string);
            this.aplz.abb(n, false);
        } else {
            this.aplz.bap(string);
        }
        this.owt();
    }

    void mvi() {
        this.apkt.anrv.mfn();
        hus hus2 = this.apkt.anrv.mfl();
        SFPoint sFPoint = this.abj(this.apkl.cwv(this.apkn).getLocation());
        sFPoint = new SFPoint(sFPoint.X, sFPoint.Y - hus2.ovu());
        hus2.abk(sFPoint);
        this.apkw = (ias)hus2.pcu();
        this.apkw.apjy.aaa(true, this.aplx);
    }
}

