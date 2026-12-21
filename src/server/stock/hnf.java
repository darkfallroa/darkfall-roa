// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFCursor$TYPE;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.jni.SFJNIUtils;

public abstract class hnf {
    public static final int iqn = 9999;
    public static final SFVector2 iqo = new SFVector2(1.0f, 1.0f);
    public static final xr bK = xr.Xf;
    public final dsu JP;
    public final bkv cvq;
    public final emf cvz;
    public final fol iqp;
    public final gdn iqq = new gdn(SFCursor$TYPE.ARROW);
    public final gdn iqr = new gdn(SFCursor$TYPE.CROSS);
    public final gdn iqs = new gdn(SFCursor$TYPE.HAND);
    public final gdn iqt = new gdn(SFCursor$TYPE.HELP);
    public final gdn iqu = new gdn(SFCursor$TYPE.NO);
    public final gdn iqv = new gdn(SFCursor$TYPE.SIZENESW);
    public final gdn iqw = new gdn(SFCursor$TYPE.SIZENWSE);
    public final gdn iqx = new gdn(SFCursor$TYPE.SIZENWSE);
    public final gdn iqy = new gdn(SFCursor$TYPE.SIZENESW);
    public final gdn iqz = new gdn(SFCursor$TYPE.SIZENS);
    public final gdn iqA = new gdn(SFCursor$TYPE.SIZENS);
    public final gdn iqB = new gdn(SFCursor$TYPE.SIZEWE);
    public final gdn iqC = new gdn(SFCursor$TYPE.SIZEWE);
    public final gdn iqD = new gdn(SFCursor$TYPE.SIZEALL);
    public final gdn iqE = new gdn(SFCursor$TYPE.IBEAM);
    public final gdn iqF = new gdn(SFCursor$TYPE.WAIT);
    private final eys iqG = new eys();
    private final eys fvx = new eys();
    private final eys fnN = new eys();
    private final hdz iqH;
    private final kbt fvI = new kbt();
    private final List iqI = new ArrayList();
    public final knd iqJ;
    public final hoh iqK;
    private final hcz iqL = new cwj(this);
    private final hcz bAU = new cxp(this);
    private boolean bO;
    private eqi iqM;
    private eqi iqN;
    private List iqO;
    private lzk iqP;
    private gdn cDP;
    private boolean hBI;
    private fvj dQt;
    private boolean iqQ;
    private boolean iqR;
    private SFPoint iqS = SFPoint.ZERO;
    private SFPoint iqT;
    private boolean iqU;
    eqi iqV;

    public hnf(dsu dsu2, bkv bkv2, emf emf2, fol fol2, SFSize sFSize) {
        assert (bkv2 != null);
        Object object = Locale.getDefault();
        String string = ((Locale)object).getLanguage();
        String string2 = ((Locale)object).getCountry();
        bK.debug("Default Locale = " + string + "_" + string2);
        object = System.getProperty("user.language", "(not given)");
        string = System.getProperty("user.region", "(not given)");
        bK.debug("Specified Locale = " + (String)object + "_" + string);
        this.JP = dsu2;
        this.cvq = bkv2;
        this.cvz = emf2;
        this.iqp = fol2;
        this.iqH = new hdz(this.cvq, false);
        this.iqJ = new knd(bkv2, emf2);
        this.bO = true;
        this.iqK = new hoh(this, (String)null, sFSize, false);
        this.iqK.initialize();
        this.d(true);
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        assert (!this.bO);
    }

    public final boolean isConstructed() {
        return this.bO;
    }

    public final void a(boolean bl2, fvj fvj2) {
        assert (this.bO);
        assert (fvj2 != null);
        if (bl2) {
            assert (this.dQt == null);
            this.b(fvj2);
        } else {
            assert (this.dQt == fvj2);
            this.b((fvj)null);
        }
    }

    public final boolean a(fvj fvj2) {
        assert (this.bO);
        return this.dQt == fvj2;
    }

    public final fvj bsS() {
        assert (this.bO);
        return this.dQt;
    }

    public final gve bsT() {
        return this.iqG;
    }

    public final gve aFR() {
        return this.fvx;
    }

    public final gve aDt() {
        return this.fnN;
    }

    public final void C(SFPoint sFPoint) {
        assert (this.bO);
        if (sFPoint.equals(this.iqS)) {
            return;
        }
        this.iqS = sFPoint;
        this.btB();
        this.Jg();
        this.iqH.aM(this.btk());
    }

    public final void lr(boolean bl2) {
        assert (this.bO);
        this.btB();
        if (this.iqQ) {
            return;
        }
        this.iqQ = true;
        this.iqR = bl2;
        this.iqT = this.iqS;
        assert (!this.iqU);
        this.iqU = true;
        this.btt();
        this.iqU = false;
    }

    public final void aGl() {
        assert (this.bO);
        if (!this.iqQ) {
            return;
        }
        this.iqQ = false;
        assert (!this.iqU);
        this.iqU = true;
        this.btu();
        this.iqU = false;
    }

    public final void zR(int n2) {
        if (n2 > 5) {
            n2 = 5;
        }
        assert (this.bO);
        this.btB();
        this.ar(n2);
    }

    public final void c(int n2, boolean bl2, Set set) {
        assert (this.bO);
        this.btB();
        boolean bl3 = this.a(n2, bl2, set);
        assert (kax.nt(bl3));
    }

    public final void zS(int n2) {
        assert (this.bO);
        boolean bl2 = this.bL(n2);
        assert (kax.nt(bl2));
    }

    public final boolean q(Set set) {
        assert (this.bO);
        return this.o(set);
    }

    public final boolean bsU() {
        assert (this.bO);
        return this.o(SFKeyModifier.SetOfShift);
    }

    public final boolean bsV() {
        assert (this.bO);
        return this.o(SFKeyModifier.SetOfCtrl);
    }

    public final boolean bsW() {
        assert (this.bO);
        return this.o(SFKeyModifier.SetOfAlt);
    }

    public final avs bsX() {
        assert (this.bO);
        return this.biB();
    }

    public final gc bsY() {
        assert (this.bO);
        return this.biC();
    }

    public final void d(eqi eqi2, int n2) {
        assert (this.bO);
        assert (eqi2 != null);
        assert (n2 > 0);
        gwy gwy2 = new gwy(this.JP);
        gwy2.a(eqi2, n2, this.btb(), 0.0f, 1.0f);
    }

    public final int bsZ() {
        assert (this.bO);
        return this.btv();
    }

    public final int bta() {
        assert (this.bO);
        return this.Jc();
    }

    public final double btb() {
        assert (this.bO);
        return this.btw();
    }

    public final int btc() {
        assert (this.bO);
        return this.btx();
    }

    public final float btd() {
        return this.bty();
    }

    public final lex bte() {
        return this.btz();
    }

    public final void btf() {
        assert (this.bO);
        if (!this.hBI) {
            this.hBI = true;
        }
        this.biA();
    }

    public final hoh btg() {
        assert (this.bO);
        return this.Ji();
    }

    public final eqi bth() {
        assert (this.bO);
        return this.iqM;
    }

    public final void t(eqi eqi2) {
        assert (this.bO);
        assert (eqi2 == this.iqM);
        this.iqM = null;
        this.biG();
    }

    public final void u(eqi eqi2) {
        assert (this.bO);
        if (this.x(eqi2)) {
            this.biG();
        }
    }

    public final void a(String string, eqi eqi2) {
        assert (this.bO);
        assert (eqi2 == null || !eqi2.isInitialized());
        zo zo2 = this.a("modal desktop for " + string, this.iqK.getSize());
        this.u(null);
        this.btB();
        this.iqK.c(zo2);
        zo2.c(eqi2);
    }

    public final void v(eqi eqi2) {
        assert (this.bO);
        assert (eqi2 != null);
        assert (eqi2.isInitialized());
        assert (eqi2.aFV() instanceof zo);
        zo zo2 = (zo)eqi2.aFV();
        this.a(zo2);
    }

    public final void a(lex lex2) {
        assert (this.bO);
        this.b(lex2);
    }

    public final void a(SFPoint sFPoint, lzk lzk2, List list) {
        this.a(sFPoint, lzk2, list, null);
    }

    public final void a(SFPoint sFPoint, lzk lzk2, List list, az az2) {
        boolean bl2;
        assert (this.bO);
        if (this.iqN != null) {
            this.bti();
        }
        this.iqO = list;
        if (this.iqO.size() == 0 && az2 == null) {
            return;
        }
        az[] azArray = new az[this.iqO.size()];
        this.iqO.toArray(azArray);
        if (sFPoint == null) {
            sFPoint = this.iqS;
        }
        SFSize sFSize = this.btA();
        sFPoint = sFPoint.newAdded(sFSize);
        this.iqN = this.a(sFPoint, lzk2, azArray, az2);
        SFSize sFSize2 = this.iqK.getSize();
        boolean bl3 = this.iqN.aFX().X + this.iqN.getWidth() > sFSize2.W;
        boolean bl4 = bl2 = this.iqN.aFX().Y + this.iqN.getHeight() > sFSize2.H;
        if (bl3 && bl2) {
            int n2 = sFPoint.X - sFSize.W - this.iqN.getWidth();
            int n3 = sFPoint.Y - sFSize.H - this.iqN.getHeight();
            this.iqN.aI(n2, n3);
        } else if (bl3) {
            int n4 = sFSize2.W - this.iqN.getWidth();
            this.iqN.aI(n4, this.iqN.aFX().Y);
        } else if (bl2) {
            int n5 = sFSize2.H - this.iqN.getHeight();
            this.iqN.aI(this.iqN.aFX().X, n5);
        }
        this.btg().c(this.iqN);
    }

    public final void a(lzk lzk2, List list) {
        this.a(lzk2, list, null);
    }

    public final void a(lzk lzk2, List list, az az2) {
        assert (this.bO);
        this.a(this.iqS, lzk2, list, az2);
    }

    public final void a(lzk lzk2, eqi eqi2) {
        boolean bl2;
        assert (this.bO);
        if (this.iqN != null) {
            this.bti();
        }
        SFSize sFSize = this.btA();
        SFPoint sFPoint = this.iqS.newAdded(sFSize);
        eqi2.x(sFPoint);
        this.iqN = eqi2;
        SFSize sFSize2 = this.iqK.getSize();
        boolean bl3 = this.iqN.aFX().X + this.iqN.getWidth() > sFSize2.W;
        boolean bl4 = bl2 = this.iqN.aFX().Y + this.iqN.getHeight() > sFSize2.H;
        if (bl3 && bl2) {
            int n2 = sFPoint.X - this.iqN.getWidth();
            int n3 = sFPoint.Y - this.iqN.getHeight();
            this.iqN.aI(n2, n3);
        } else if (bl3) {
            int n4 = sFSize2.W - this.iqN.getWidth();
            this.iqN.aI(n4, this.iqN.aFX().Y);
        } else if (bl2) {
            int n5 = sFSize2.H - this.iqN.getHeight();
            this.iqN.aI(this.iqN.aFX().X, n5);
        }
        this.btg().c(this.iqN);
    }

    public final void aN(List list) {
        assert (this.bO);
        assert (list != null);
        LinkedList linkedList = new LinkedList();
        if (this.iqO != null) {
            linkedList.addAll(this.iqO);
        }
        linkedList.addAll(list);
        this.a(this.iqS, this.iqP, linkedList);
    }

    public final void bti() {
        assert (this.bO);
        assert (this.iqN != null);
        if (this.iqN.isInitialized()) {
            this.iqN.remove();
        }
        this.iqN = null;
        this.iqP = null;
        this.iqO = null;
    }

    public final eqi btj() {
        assert (this.bO);
        return this.iqN;
    }

    public final SFSize b(dhe dhe2, String string) {
        assert (this.bO);
        return this.a(dhe2, string);
    }

    public final SFSize c(dhe dhe2, String string) {
        assert (this.bO);
        return this.b(dhe2, string, false, 999999, false);
    }

    public final int c(dhe dhe2, String string, boolean bl2, int n2, boolean bl3) {
        assert (this.bO);
        return this.b((dhe)dhe2, (String)string, (boolean)bl2, (int)n2, (boolean)bl3).H;
    }

    public final double btk() {
        assert (this.bO);
        return this.Jd();
    }

    public final SFPoint d(SFPoint sFPoint, SFSize sFSize) {
        int n2 = sFSize.W;
        n2 = Math.max(n2, 0);
        n2 = Math.min(n2, this.iqK.getWidth());
        int n3 = sFSize.H;
        n3 = Math.max(n3, 0);
        n3 = Math.min(n3, this.iqK.getHeight());
        int n4 = sFPoint.X;
        n4 = Math.max(n4, 0);
        n4 = Math.min(n4, this.iqK.getWidth() - n2);
        int n5 = sFPoint.Y;
        n5 = Math.max(n5, 0);
        n5 = Math.min(n5, this.iqK.getHeight() - n3);
        if (this.iqK.getWidth() - n4 < n4 + n2) {
            n4 = this.iqK.getWidth() - n4;
            n4 -= n2;
            n4 ^= 0xFFFFFFFF;
        }
        if (this.iqK.getHeight() - n5 < n5 + n3) {
            n5 = this.iqK.getHeight() - n5;
            n5 -= n3;
            n5 ^= 0xFFFFFFFF;
        }
        return new SFPoint(n4, n5);
    }

    public final SFPoint e(SFPoint sFPoint, SFSize sFSize) {
        int n2 = sFSize.W;
        n2 = Math.max(n2, 0);
        n2 = Math.min(n2, this.iqK.getWidth());
        int n3 = sFSize.H;
        n3 = Math.max(n3, 0);
        n3 = Math.min(n3, this.iqK.getHeight());
        int n4 = sFPoint.X;
        int n5 = sFPoint.Y;
        if (n4 < 0) {
            n4 ^= 0xFFFFFFFF;
            n4 += n2;
            n4 = this.iqK.getWidth() - n4;
        }
        if (n5 < 0) {
            n5 ^= 0xFFFFFFFF;
            n5 += n3;
            n5 = this.iqK.getHeight() - n5;
        }
        n4 = Math.min(n4, this.iqK.getWidth() - n2);
        n4 = Math.max(n4, 0);
        n5 = Math.min(n5, this.iqK.getHeight() - n3);
        n5 = Math.max(n5, 0);
        return new SFPoint(n4, n5);
    }

    public final gdn aGj() {
        assert (this.bO);
        return this.cDP;
    }

    public final void c(gdn gdn2) {
        assert (this.bO);
        if (this.cDP == gdn2) {
            return;
        }
        this.cDP = gdn2;
        this.biD();
    }

    public final hvg btl() {
        assert (this.bO);
        hvg hvg2 = this.Jb();
        this.a(hvg2);
        return hvg2;
    }

    public final void c(hvg hvg2) {
        assert (this.bO);
        this.b(hvg2);
    }

    public final double Oe() {
        assert (this.bO);
        return this.biE();
    }

    public final int Of() {
        assert (this.bO);
        return this.biF();
    }

    public final boolean btm() {
        assert (this.bO);
        return this.iqQ;
    }

    public final boolean btn() {
        assert (this.bO);
        assert (this.iqU);
        return this.iqR;
    }

    public final SFPoint aFW() {
        assert (this.bO);
        return this.iqS;
    }

    public final SFPoint bto() {
        assert (this.bO);
        assert (this.iqQ);
        return new SFPoint(this.iqS.X - this.iqT.X, this.iqS.Y - this.iqT.Y);
    }

    public final String clipboardRead() {
        return SFJNIUtils.lsb.clipboardRead();
    }

    public final String btp() {
        String string = this.clipboardRead();
        if (string == null) {
            return null;
        }
        return string.replaceAll("[\r\n\t]", "");
    }

    public final boolean clipboardWrite(String string) {
        return SFJNIUtils.lsb.clipboardWrite(string);
    }

    public final kca a(String string, String string2, ljj[] ljjArray, Object object, ljj ljj2, ljj ljj3, hcz hcz2) {
        return this.a(string, string2, ljjArray, null, false, object, ljj2, ljj3, hcz2);
    }

    public final kca a(String string, String string2, ljj[] ljjArray, String string3, boolean bl2, Object object, ljj ljj2, ljj ljj3, hcz hcz2) {
        kca kca2 = this.a(string, string2, ljjArray, string3, bl2, object, ljj2, ljj3);
        this.a("Prompt", (eqi)kca2);
        kca2.aGt();
        new app(kca2, hcz2);
        return kca2;
    }

    public final kbt btq() {
        return this.fvI;
    }

    public final void btr() {
        if (this.iqM != null) {
            return;
        }
        this.w(this.btg());
    }

    public final void bts() {
        ArrayList<hoh> arrayList = new ArrayList<hoh>();
        for (hoh hoh2 : eoq.a(this.iqK.yk(), hoh.class)) {
            if (!hoh2.itf) continue;
            arrayList.add(hoh2);
        }
        for (hoh hoh2 : arrayList) {
            this.a(hoh2);
        }
    }

    public final void a(eys eys2) {
        this.iqI.add(eys2);
    }

    public final void f(char c2) {
        assert (this.bO);
        this.g(c2);
    }

    public final void g(SFSize sFSize) {
        assert (this.bO);
        this.a(sFSize);
    }

    public final List d(dhe dhe2, String string, boolean bl2, int n2, boolean bl3) {
        if (bl2) {
            return this.a(dhe2, string, n2, bl3);
        }
        return hnf.lZ(string);
    }

    public final String c(List list, boolean bl2) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : list) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append("\r\n");
            }
            stringBuilder.append(bl2 ? string.trim() : string);
        }
        return stringBuilder.toString();
    }

    protected void ah() {
        assert (this.bO);
        if (this.iqH.isStarted()) {
            this.iqH.stop();
        }
        this.bts();
        this.fnN.aKM();
        this.iqK.cleanup();
        this.d(false);
        assert (this.fvx.isEmpty());
        assert (this.iqG.isEmpty());
        assert (this.fnN.isEmpty());
        this.bO = false;
    }

    protected zo a(String string, SFSize sFSize) {
        return new zo(this, string, sFSize, true);
    }

    protected abstract boolean o(Set var1);

    protected abstract void b(lex var1);

    protected abstract SFSize a(dhe var1, String var2);

    protected abstract SFSize b(dhe var1, String var2, boolean var3, int var4, boolean var5);

    protected abstract void biA();

    protected abstract avs biB();

    protected abstract gc biC();

    protected abstract void biD();

    protected hvg Jb() {
        return new hvg();
    }

    protected void a(hvg hvg2) {
        kax.bz(hvg2);
    }

    protected void b(hvg hvg2) {
        kax.bz(hvg2);
    }

    protected abstract double biE();

    protected abstract int biF();

    protected double Jd() {
        return 1.0;
    }

    protected void Jg() {
        this.iqG.aKM();
        if (this.iqM != null) {
            this.iqM.aGi();
            return;
        }
        this.btg().aGi();
        this.w(this.btg());
    }

    protected void btt() {
        this.fvx.aKM();
        if (this.iqM != null) {
            this.iqM.aGk();
        } else {
            this.btg().aGk();
        }
    }

    protected void btu() {
        this.fvx.aKM();
        if (this.iqM != null) {
            this.iqM.aGl();
        } else {
            this.btg().aGl();
        }
    }

    protected boolean ar(int n2) {
        hoh hoh2 = this.btg();
        hoh2.rm(n2);
        return false;
    }

    protected void cK() {
        assert (this.iqM == null);
        this.btg().aGm();
    }

    protected boolean a(int n2, boolean bl2, Set set) {
        if (this.fvI.a(n2, set)) {
            return true;
        }
        this.btg().b(n2, bl2, set);
        return false;
    }

    protected boolean bL(int n2) {
        this.btg().rl(n2);
        return false;
    }

    protected abstract int btv();

    protected abstract int Jc();

    protected abstract double btw();

    protected abstract int btx();

    protected abstract float bty();

    protected abstract lex btz();

    protected abstract kca a(String var1, String var2, ljj[] var3, String var4, boolean var5, Object var6, ljj var7, ljj var8);

    protected void biG() {
    }

    protected void eG() {
    }

    protected abstract an a(SFPoint var1, lzk var2, az[] var3, az var4);

    protected abstract SFSize btA();

    protected hoh Ji() {
        return (hoh)this.iqK.yl();
    }

    protected void g(char c2) {
        if (this.dQt == null) {
            return;
        }
        this.dQt.d(c2);
    }

    protected void Jj() {
        assert (this.bO);
    }

    protected void a(SFSize sFSize) {
        this.iqK.e(sFSize);
    }

    private void b(fvj fvj2) {
        if (fvj2 == this.dQt) {
            return;
        }
        this.dQt = fvj2;
        this.Jj();
    }

    protected final void aGn() {
        this.x(null);
        this.eG();
    }

    protected final void btB() {
        if (this.iqN != null) {
            this.bti();
        }
        if (this.iqH.isStarted()) {
            this.iqH.stop();
        }
    }

    private void w(eqi eqi2) {
        gdn gdn2 = eqi2.aGj();
        this.c(gdn2);
    }

    private boolean x(eqi eqi2) {
        assert (this.iqV == null);
        if (eqi2 == this.iqM) {
            return false;
        }
        if (this.iqH.isStarted()) {
            this.iqH.stop();
        }
        if (this.iqM != null) {
            this.iqV = this.iqM;
            this.iqM = null;
            this.iqV.aGn();
            this.iqV = null;
        }
        this.iqM = eqi2;
        return true;
    }

    private final void a(hoh hoh2) {
        assert (this.bO);
        hoh2.remove();
    }

    private List a(dhe dhe2, String string, int n2, boolean bl2) {
        List list = hnf.lZ(string);
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string2 : list) {
            List list2 = this.b(dhe2, string2, n2, bl2);
            arrayList.addAll(list2);
        }
        if (arrayList.size() == 0) {
            arrayList.add("");
        }
        return arrayList;
    }

    private static List lZ(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c2 = string.charAt(i2);
            int n3 = 0;
            if (i2 + 1 < string.length()) {
                char c3 = string.charAt(i2 + 1);
                if (c2 == '\r' && c3 == '\n' || c2 == '\n' && c3 == '\r') {
                    n3 = 2;
                } else if (c2 == '\r' || c2 == '\n') {
                    n3 = 1;
                }
            } else if (c2 == '\r' || c2 == '\n') {
                n3 = 1;
            }
            if (n3 <= 0) continue;
            String string2 = string.substring(n2, i2);
            arrayList.add(string2);
            n2 = i2 += n3;
        }
        arrayList.add(string.substring(n2));
        return arrayList;
    }

    private List b(dhe dhe2, String string, int n2, boolean bl2) {
        assert (n2 >= 0);
        ArrayList<String> arrayList = new ArrayList<String>();
        BreakIterator breakIterator = BreakIterator.getLineInstance();
        breakIterator.setText(string);
        int n3 = 0;
        int n4 = breakIterator.first();
        while (n4 != -1) {
            assert (n4 >= n3);
            if (n4 != n3) {
                String string2 = string.substring(n3, n4);
                arrayList.add(string2);
                n3 = n4;
            }
            n4 = breakIterator.next();
        }
        ArrayList<String> arrayList2 = new ArrayList<String>();
        for (int i2 = 0; i2 < arrayList.size(); ++i2) {
            String string3;
            String string4 = (String)arrayList.get(i2);
            int n5 = this.b((dhe)dhe2, (String)(bl2 ? string4.trim() : string4)).W;
            if (n5 > n2) {
                if (string4.length() <= 1) {
                    arrayList2.add(string4);
                    continue;
                }
                int n6 = string4.length() - 1;
                while (true) {
                    string3 = string4.substring(0, n6);
                    if (n6 <= 1 || (n5 = this.b((dhe)dhe2, (String)(bl2 ? string3.trim() : string3)).W) <= n2) break;
                    --n6;
                }
                assert (n6 > 0);
                arrayList2.add(string3);
                arrayList.set(i2, string4.substring(n6));
                --i2;
                continue;
            }
            String string5 = string4;
            while (i2 + 1 < arrayList.size()) {
                string3 = string5 + (String)arrayList.get(i2 + 1);
                n5 = this.b((dhe)dhe2, (String)(bl2 ? string3.trim() : string3)).W;
                if (n5 > n2) break;
                string5 = string3;
                ++i2;
            }
            arrayList2.add(string5);
        }
        return arrayList2;
    }

    private void d(boolean bl2) {
        this.iqH.bpa().a(bl2, this.iqL);
        this.JP.aun().a(bl2, this.bAU);
    }

    static /* synthetic */ boolean a(hnf hnf2) {
        return hnf2.bO;
    }

    static /* synthetic */ eqi b(hnf hnf2) {
        return hnf2.iqM;
    }

    static /* synthetic */ List c(hnf hnf2) {
        return hnf2.iqI;
    }

    static /* synthetic */ boolean d(hnf hnf2) {
        return hnf2.hBI;
    }

    static /* synthetic */ boolean a(hnf hnf2, boolean bl2) {
        hnf2.hBI = bl2;
        return hnf2.hBI;
    }
}

