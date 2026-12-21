// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFItemInteractionDispatcher;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFCursor;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.SFVector2;
import spenefett.util.jni.SFJNIUtils;

public abstract class kbr {
    public static final int axkg = 9999;
    public static final SFVector2 axkh = new SFVector2(1.0f, 1.0f);
    public static final hhq axki = hhq.akxy;
    public final nde axkj;
    public final nkr axkk;
    public final kab axkl;
    public final kby axkm;
    public final SFCursor axkn = new SFCursor(SFCursor.TYPE.ARROW);
    public final SFCursor axko = new SFCursor(SFCursor.TYPE.CROSS);
    public final SFCursor axkp = new SFCursor(SFCursor.TYPE.HAND);
    public final SFCursor axkq = new SFCursor(SFCursor.TYPE.HELP);
    public final SFCursor axkr = new SFCursor(SFCursor.TYPE.NO);
    public final SFCursor axks = new SFCursor(SFCursor.TYPE.SIZENESW);
    public final SFCursor axkt = new SFCursor(SFCursor.TYPE.SIZENWSE);
    public final SFCursor axku = new SFCursor(SFCursor.TYPE.SIZENWSE);
    public final SFCursor axkv = new SFCursor(SFCursor.TYPE.SIZENESW);
    public final SFCursor axkw = new SFCursor(SFCursor.TYPE.SIZENS);
    public final SFCursor axkx = new SFCursor(SFCursor.TYPE.SIZENS);
    public final SFCursor axky = new SFCursor(SFCursor.TYPE.SIZEWE);
    public final SFCursor axkz = new SFCursor(SFCursor.TYPE.SIZEWE);
    public final SFCursor axla = new SFCursor(SFCursor.TYPE.SIZEALL);
    public final SFCursor axlb = new SFCursor(SFCursor.TYPE.IBEAM);
    public final SFCursor axlc = new SFCursor(SFCursor.TYPE.WAIT);
    private final nfo axld = new nfo();
    private final nfo axle = new nfo();
    private final nfo axlf = new nfo();
    private final nfo axlg = new nfo();
    private final nfo axlh = new nfo();
    private final nfo axli = new nfo();
    private final nkq axlj;
    private final kca axlk = new kca();
    final List axll = new ArrayList();
    public final kce axlm;
    public final kom axln;
    public final SFItemInteractionDispatcher axlo = new SFItemInteractionDispatcher();
    private final ndk axlp = new kbs(this);
    private final ndk axlq = new kbt(this);
    boolean amkw;
    SFComponent axlr;
    private SFComponent axls;
    private SFComponent axlt;
    private hus axlu;
    private kqg cwfn;
    private List axlv;
    private nkh axlw;
    private SFCursor axlx;
    boolean axly;
    protected jzt alok;
    private boolean axlz;
    private boolean axma;
    private SFPoint arrc = SFPoint.ZERO;
    private SFPoint axmb;
    private boolean axmc;
    private boolean axmd;
    private boolean axme;
    private boolean axmf;
    private boolean axmg;
    boolean pdl = false;
    private Runnable cwfo;
    private boolean cwfp;
    SFComponent axmh;

    public kbr(nde nde2, nkr nkr2, kab kab2, kby kby2, SFSize sFSize) {
        assert (nkr2 != null);
        Object object = Locale.getDefault();
        String string = ((Locale)object).getLanguage();
        String string2 = ((Locale)object).getCountry();
        if (!string.isEmpty() && !string2.isEmpty()) {
            axki.brn("Default Locale = " + string + "_" + string2);
        }
        object = System.getProperty("user.language", "(not given)");
        string = System.getProperty("user.region", "(not given)");
        if (!((String)object).isEmpty() && !string.isEmpty()) {
            axki.brn("Specified Locale = " + (String)object + "_" + string);
        }
        this.axkj = nde2;
        this.axkk = nkr2;
        this.axkl = kab2;
        this.axkm = kby2;
        this.axlj = new nkq(this.axkk, false);
        this.axlm = new kce(nkr2, kab2);
        this.amkw = true;
        this.axln = new kom(this, null, sFSize, false);
        this.axln.ouv();
        this.bal(true);
    }

    public final void oys() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public final boolean oyt() {
        return this.amkw;
    }

    public final void aaa(boolean bl, jzt jzt2) {
        assert (this.amkw);
        assert (jzt2 != null);
        if (bl) {
            assert (this.alok == null);
            this.aab(jzt2);
        } else {
            assert (this.alok == jzt2);
            this.aab((jzt)null);
        }
    }

    public final boolean aaa(jzt jzt2) {
        assert (this.amkw);
        return this.alok == jzt2;
    }

    public final jzt oyu() {
        assert (this.amkw);
        return this.alok;
    }

    public final ndi oyv() {
        return this.axld;
    }

    public final ndi oyw() {
        return this.axle;
    }

    ndi ovb() {
        return this.axlf;
    }

    public final ndi oyx() {
        return this.axlh;
    }

    public final ndi oyy() {
        return this.axli;
    }

    public final void abm(SFPoint sFPoint) {
        assert (this.amkw);
        if (sFPoint.equals(this.arrc)) {
            return;
        }
        this.arrc = sFPoint;
        this.pbb();
        this.ozr();
        this.mgm();
        this.axlj.aiw(this.ozy());
    }

    public final void bfd(boolean bl) {
        assert (this.amkw);
        this.pbb();
        if (this.axlz) {
            return;
        }
        this.axlz = true;
        this.axma = bl;
        this.axmb = this.arrc;
        assert (!this.axmg);
        this.axmg = true;
        this.axlo.aaa(SFItemInteractionDispatcher.InteractionEvent.LEFT_CLICK_PRESSED, new Object[]{this.ozu()});
        this.pat();
        this.axmg = false;
    }

    public final void bfe(boolean bl) {
        assert (this.amkw);
        this.pbb();
        if (this.axmc) {
            return;
        }
        this.axmc = true;
        this.axmd = bl;
        this.axmb = this.arrc;
        assert (!this.axmg);
        this.axmg = true;
        this.axlo.aaa(SFItemInteractionDispatcher.InteractionEvent.RIGHT_CLICK_PRESSED, new Object[]{this.ozu()});
        this.pav();
        this.axmg = false;
    }

    public final void bff(boolean bl) {
        assert (this.amkw);
        this.pbb();
        if (this.axme) {
            return;
        }
        this.axme = true;
        this.axmf = bl;
        this.axmb = this.arrc;
        assert (!this.axmg);
        this.axmg = true;
        this.axlo.aaa(SFItemInteractionDispatcher.InteractionEvent.MIDDLE_CLICK_PRESSED, new Object[]{this.ozu()});
        this.pax();
        this.axmg = false;
    }

    public final void oyz() {
        assert (this.amkw);
        if (!this.axlz) {
            return;
        }
        this.axlz = false;
        assert (!this.axmg);
        this.axmg = true;
        this.axlo.aaa(SFItemInteractionDispatcher.InteractionEvent.LEFT_CLICK_RELEASED, new Object[]{this.ozu()});
        this.pau();
        this.axmg = false;
    }

    public final void oza() {
        assert (this.amkw);
        if (!this.axmc) {
            return;
        }
        this.axmc = false;
        assert (!this.axmg);
        this.axmg = true;
        this.axlo.aaa(SFItemInteractionDispatcher.InteractionEvent.RIGHT_CLICK_RELEASED, new Object[]{this.ozu()});
        this.paw();
        this.axmg = false;
    }

    public final void ozb() {
        assert (this.amkw);
        if (!this.axme) {
            return;
        }
        this.axme = false;
        assert (!this.axmg);
        this.axmg = true;
        this.axlo.aaa(SFItemInteractionDispatcher.InteractionEvent.MIDDLE_CLICK_RELEASED, new Object[]{this.ozu()});
        this.pay();
        this.axmg = false;
    }

    public final void def(int n) {
        if (n > 5) {
            n = 5;
        }
        assert (this.amkw);
        this.pbb();
        this.cww(n);
    }

    public final void aac(int n, boolean bl, Set set) {
        assert (this.amkw);
        if (!kbr.fqy(n) || this.axls == null || this.cwfo == null) {
            this.pbb();
        }
        this.aae(n, true, bl);
        if (this.cwfp && this.fqz(n)) {
            return;
        }
        if (this.axlo.aaa(SFItemInteractionDispatcher.InteractionEvent.KEY_PRESSED, new Object[]{n, set})) {
            return;
        }
        boolean bl2 = this.aaa(n, bl, set);
        assert (nfe.bpc((boolean)bl2));
    }

    public final void deg(int n) {
        assert (this.amkw);
        boolean bl = this.cwx(n);
        this.aae(n, false, false);
        assert (nfe.bpc((boolean)bl));
    }

    public final void aad(Runnable runnable) {
        this.cwfo = runnable;
    }

    public final void yoo() {
        if (this.axls != null && this.cwfo != null) {
            this.yoq();
        }
    }

    private static boolean fqy(int n) {
        return n == 16 || n == 160 || n == 161;
    }

    public final boolean yop() {
        if (this.axls == null || this.cwfo == null) {
            return false;
        }
        this.yoq();
        return true;
    }

    private void yoq() {
        Runnable runnable = this.cwfo;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final boolean aav(Set set) {
        assert (this.amkw);
        return this.aaw(set);
    }

    public final boolean ozc() {
        assert (this.amkw);
        return this.aaw(SFKeyModifier.SetOfShift);
    }

    private void aae(int n, boolean bl, boolean bl2) {
        String string;
        String string2;
        lml lml2 = lll.bdfa;
        if (SFGuiDarkfall.anuk == null) {
            return;
        }
        lmn lmn2 = SFGuiDarkfall.anuk.aaj((lmi)lml2);
        if (lmn2 != null && (string2 = "VK_" + lmn2.qgx().fjh()).equalsIgnoreCase(string = lnh.dki((int)n))) {
            smt.cax((boolean)bl);
            if (bl && this.pdl && !bl2) {
                this.pdl = false;
                this.axli.say();
            }
            if (this.pdl != bl) {
                this.pdl = bl;
                this.axli.say();
            }
        }
    }

    public final boolean ozd() {
        return this.pdl;
    }

    public final boolean yor() {
        return smt.isHeld();
    }

    public final void cag(boolean bl) {
        this.cwfp = bl;
    }

    private String yos() {
        if (SFGuiDarkfall.anuk == null) {
            return null;
        }
        lmn lmn2 = SFGuiDarkfall.anuk.aaj((lmi)lll.bdfa);
        return lmn2 == null ? null : lmn2.qgx().fjh();
    }

    private boolean fqz(int n) {
        String string = this.yos();
        return string != null && ("VK_" + string).equalsIgnoreCase(lnh.dki((int)n));
    }

    private boolean aaj(char c) {
        String string = this.yos();
        return string != null && string.length() == 1 && Character.toUpperCase(c) == Character.toUpperCase(string.charAt(0));
    }

    public final boolean oze() {
        assert (this.amkw);
        return this.aaw(SFKeyModifier.SetOfCtrl);
    }

    public final boolean ozf() {
        assert (this.amkw);
        return this.aaw(SFKeyModifier.SetOfAlt);
    }

    public final kae ozg() {
        assert (this.amkw);
        return this.pao();
    }

    public final kaf ozh() {
        assert (this.amkw);
        return this.pap();
    }

    public final void aac(SFComponent sFComponent, int n) {
        assert (this.amkw);
        assert (sFComponent != null);
        assert (n > 0);
        kcg kcg2 = new kcg(this.axkj);
        kcg2.aaa(sFComponent, n, this.ozk(), 0.0f, 1.0f);
    }

    public final int ozi() {
        assert (this.amkw);
        return this.osw();
    }

    public final int ozj() {
        assert (this.amkw);
        return this.mgj();
    }

    public final double ozk() {
        assert (this.amkw);
        return this.osx();
    }

    public final int ozl() {
        assert (this.amkw);
        return this.osy();
    }

    public final float ozm() {
        return this.osz();
    }

    public final njs ozn() {
        return this.ota();
    }

    public final void ozo() {
        assert (this.amkw);
        if (!this.axly) {
            this.axly = true;
        }
        this.pan();
    }

    public final kom ozp() {
        assert (this.amkw);
        return this.mgn();
    }

    public final SFComponent ozq() {
        assert (this.amkw);
        return this.axlr;
    }

    public final void aat(SFComponent sFComponent) {
        assert (this.amkw);
        assert (sFComponent == this.axlr);
        this.axlr = null;
        this.paz();
    }

    public final void aau(SFComponent sFComponent) {
        assert (this.amkw);
        if (this.aay(sFComponent)) {
            this.paz();
        }
    }

    public final void aaa(String string, SFComponent sFComponent) {
        assert (this.amkw);
        assert (sFComponent == null || !sFComponent.ouu());
        koo koo2 = this.aab("modal desktop for " + string, this.axln.ovl());
        this.aau(null);
        this.pbb();
        this.axln.aal((SFComponent)koo2);
        koo2.aal(sFComponent);
    }

    public final void aav(SFComponent sFComponent) {
        assert (this.amkw);
        assert (sFComponent != null);
        assert (sFComponent.ouu());
        assert (sFComponent.ovj() instanceof koo);
        koo koo2 = (koo)sFComponent.ovj();
        this.aaa((kom)koo2);
    }

    public final void aaa(njs njs2) {
        assert (this.amkw);
        this.aab(njs2);
    }

    public final void aaa(SFPoint sFPoint, nkh nkh2, List list) {
        this.aaa(sFPoint, nkh2, list, null);
    }

    public final void aaa(SFPoint sFPoint, nkh nkh2, List list, kdu kdu2) {
        boolean bl;
        assert (this.amkw);
        if (this.axls != null) {
            this.ozs();
        }
        this.axlv = list;
        if (this.axlv.size() == 0 && kdu2 == null) {
            return;
        }
        kdu[] kduArray = new kdu[this.axlv.size()];
        this.axlv.toArray(kduArray);
        if (sFPoint == null) {
            sFPoint = this.arrc;
        }
        SFSize sFSize = this.otb();
        sFPoint = sFPoint.newAdded(sFSize);
        this.axls = this.aaa(sFPoint, nkh2, kduArray, kdu2);
        SFSize sFSize2 = this.axln.ovl();
        boolean bl2 = this.axls.ovm().X + this.axls.ovt() > sFSize2.W;
        boolean bl3 = bl = this.axls.ovm().Y + this.axls.ovu() > sFSize2.H;
        if (bl2 && bl) {
            int n = sFPoint.X - sFSize.W - this.axls.ovt();
            int n2 = sFPoint.Y - sFSize.H - this.axls.ovu();
            this.axls.ahl(n, n2);
        } else if (bl2) {
            int n = sFSize2.W - this.axls.ovt();
            this.axls.ahl(n, this.axls.ovm().Y);
        } else if (bl) {
            int n = sFSize2.H - this.axls.ovu();
            this.axls.ahl(this.axls.ovm().X, n);
        }
        this.ozp().aal(this.axls);
    }

    public final void aaa(nkh nkh2, List list) {
        this.aaa(nkh2, list, null);
    }

    public final void aaa(nkh nkh2, List list, kdu kdu2) {
        assert (this.amkw);
        this.aaa(this.arrc, nkh2, list, kdu2);
    }

    public final void aac(nkh nkh2) {
        kvo kvo2 = new kvo(this, null, new SFPoint(0, 0), null, nkh2);
        this.aab(null, kvo2);
    }

    public final void aad(nkh nkh2) {
        kvo kvo2 = new kvo(this, null, new SFPoint(0, 0), null, nkh2);
        this.aaa((nkh)null, (SFComponent)kvo2);
    }

    private void ozr() {
        if (this.axlt != null) {
            this.axlt.ovx();
            this.axlt.abk(this.arrc.newAdded(this.otb()));
        }
    }

    private final SFComponent aaw(SFComponent sFComponent) {
        return this.aad(sFComponent, null);
    }

    private final SFComponent aad(SFComponent sFComponent, SFPoint sFPoint) {
        boolean bl;
        assert (this.amkw);
        SFSize sFSize = this.otb();
        SFPoint sFPoint2 = (sFPoint == null ? this.arrc : sFPoint).newAdded(sFSize);
        sFComponent.abk(sFPoint2);
        SFSize sFSize2 = this.axln.ovl();
        boolean bl2 = sFComponent.ovm().X + sFComponent.ovt() > sFSize2.W;
        boolean bl3 = bl = sFComponent.ovm().Y + sFComponent.ovu() > sFSize2.H;
        if (bl2 && bl) {
            int n = sFPoint2.X - sFComponent.ovt();
            int n2 = sFPoint2.Y - sFComponent.ovu();
            sFComponent.ahl(n, n2);
        } else if (bl2) {
            int n = sFSize2.W - sFComponent.ovt();
            sFComponent.ahl(n, sFComponent.ovm().Y);
        } else if (bl) {
            int n = sFSize2.H - sFComponent.ovu();
            sFComponent.ahl(sFComponent.ovm().X, n);
        }
        return sFComponent;
    }

    public final void aaa(SFPoint sFPoint, SFComponent sFComponent) {
        assert (this.amkw);
        if (this.axls != null) {
            this.ozs();
        }
        this.axls = this.aad(sFComponent, sFPoint);
        this.ozp().aal(this.axls);
    }

    public final void aaa(nkh nkh2, SFComponent sFComponent) {
        assert (this.amkw);
        if (this.axls != null) {
            this.ozs();
        }
        this.axls = this.aaw(sFComponent);
        this.ozp().aal(this.axls);
    }

    public final void aab(nkh nkh2, SFComponent sFComponent) {
        assert (this.amkw);
        if (this.axlt != null) {
            this.ozt();
        }
        this.axlt = this.aaw(sFComponent);
        this.ozp().aal(this.axlt);
    }

    public final void aaa(String[] stringArray, ndk[] ndkArray) {
        int n;
        SFSize sFSize;
        String string;
        assert (this.amkw);
        if (!(this instanceof SFGuiDarkfall)) {
            return;
        }
        if (stringArray.length != ndkArray.length) {
            return;
        }
        SFGuiDarkfall sFGuiDarkfall = (SFGuiDarkfall)((Object)this);
        kbp kbp2 = sFGuiDarkfall.axci.aztz.bapz;
        int n2 = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            string = stringArray[i];
            sFSize = this.aaa(kbp2, string);
            n2 = Math.max(n2, sFSize.W);
        }
        if ((n2 += this.aaa((kbp)kbp2, (String)"I").W) < 125) {
            n2 = 125;
        }
        SFSize sFSize2 = new SFSize(n2, stringArray.length * sFGuiDarkfall.axcd.aztr);
        string = new kqg((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, sFSize2, sFGuiDarkfall.axae, stringArray, ndkArray);
        if (this.axlu != null) {
            this.ozv();
        }
        this.cwfn = string;
        sFSize2 = sFSize2.aau(sFGuiDarkfall.anox.aorp.axdw.axud.piq());
        this.axlu = new kbu(this, sFGuiDarkfall, null, SFPoint.ZERO, sFSize2, sFGuiDarkfall.anow, new kea[0]);
        this.axlu.aaz((SFComponent)string);
        sFSize = this.axln.ovl();
        int n3 = this.axlu.ovt();
        int n4 = this.axlu.ovu();
        int n5 = this.arrc.X;
        if (n5 + n3 > sFSize.W) {
            n5 = sFSize.W - n3;
        }
        if (n5 < 0) {
            n5 = 0;
        }
        if ((n = this.arrc.Y - (n4 - 5)) < 0) {
            n = this.arrc.Y;
        }
        if (n + n4 > sFSize.H) {
            n = sFSize.H - n4;
        }
        if (n < 0) {
            n = 0;
        }
        this.axlu.ahl(n5, n);
        this.ozp().aal((SFComponent)this.axlu);
    }

    public final kqg yot() {
        return this.axlu == null ? null : this.cwfn;
    }

    public final void aaa(SFComponent sFComponent, String[] stringArray, ndk[] ndkArray) {
        SFSize sFSize;
        assert (this.amkw);
        if (!(this instanceof SFGuiDarkfall)) {
            return;
        }
        if (sFComponent == null || stringArray.length != ndkArray.length) {
            return;
        }
        SFGuiDarkfall sFGuiDarkfall = (SFGuiDarkfall)((Object)this);
        kbp kbp2 = sFGuiDarkfall.axci.aztz.bapz;
        int n = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            sFSize = this.aaa(kbp2, stringArray[i]);
            n = Math.max(n, sFSize.W);
        }
        if ((n += this.aaa((kbp)kbp2, (String)"I").W) < 125) {
            n = 125;
        }
        SFSize sFSize2 = new SFSize(n, stringArray.length * sFGuiDarkfall.axcd.aztr);
        sFSize = new kqg((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, sFSize2, sFGuiDarkfall.axae, stringArray, ndkArray);
        if (this.axlu != null) {
            this.ozv();
        }
        this.cwfn = sFSize;
        sFSize2 = sFSize2.aau(sFGuiDarkfall.anox.aorp.axdw.axud.piq());
        this.axlu = new kbv(this, sFGuiDarkfall, null, SFPoint.ZERO, sFSize2, sFGuiDarkfall.anow, new kea[0]);
        this.axlu.aaz((SFComponent)sFSize);
        SFPoint sFPoint = this.ozp().aaa(sFComponent, new SFPoint(0, sFComponent.ovu()));
        this.axlu.abk(sFPoint);
        SFSize sFSize3 = this.axln.ovl();
        int n2 = this.axlu.ovm().X;
        int n3 = this.axlu.ovm().Y;
        if (n2 + this.axlu.ovt() > sFSize3.W) {
            n2 = sFSize3.W - this.axlu.ovt();
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n3 + this.axlu.ovu() > sFSize3.H) {
            n3 = sFSize3.H - this.axlu.ovu();
        }
        if (n3 < 0) {
            n3 = 0;
        }
        this.axlu.ahl(n2, n3);
        this.ozp().aal((SFComponent)this.axlu);
    }

    public final void aej(List list) {
        assert (this.amkw);
        assert (list != null);
        LinkedList linkedList = new LinkedList();
        if (this.axlv != null) {
            linkedList.addAll(this.axlv);
        }
        linkedList.addAll(list);
        this.aaa(this.arrc, this.axlw, linkedList);
    }

    public final void ozs() {
        assert (this.amkw);
        assert (this.axls != null);
        if (this.axls.ouu()) {
            this.axls.ous();
        }
        this.axls = null;
        this.axlw = null;
        this.axlv = null;
        this.cwfo = null;
        this.ozp().owb();
    }

    public final void ozt() {
        assert (this.amkw);
        if (this.axlt != null && this.axlt.ouu()) {
            this.axlt.ous();
            this.axlt = null;
        }
    }

    private SFComponent ozu() {
        SFComponent sFComponent = this.ozp().aab(this.arrc, SFComponent.class);
        if (sFComponent != null && sFComponent.ovj() != null) {
            sFComponent = sFComponent.ovj();
        }
        return sFComponent;
    }

    public final void ozv() {
        assert (this.amkw);
        assert (this.axlu != null);
        if (this.axlu.ouu()) {
            SFComponent sFComponent = this.axlu.pcu();
            if (sFComponent != null && sFComponent.ouu()) {
                sFComponent.ous();
            }
            this.axlu.ous();
        }
        this.axlu = null;
        this.cwfn = null;
    }

    public final void ozw() {
        if (this.axlu != null && !this.axlu.ovz()) {
            this.ozv();
        }
    }

    public final SFComponent ozx() {
        assert (this.amkw);
        return this.axls;
    }

    public final SFSize aaa(kbp kbp2, String string) {
        assert (this.amkw);
        return this.aac(kbp2, string);
    }

    public final SFSize aab(kbp kbp2, String string) {
        assert (this.amkw);
        return this.aac(kbp2, string, false, 999999, false);
    }

    public final int aaa(kbp kbp2, String string, boolean bl, int n, boolean bl2) {
        assert (this.amkw);
        return this.aac((kbp)kbp2, (String)string, (boolean)bl, (int)n, (boolean)bl2).H;
    }

    public final double ozy() {
        assert (this.amkw);
        return this.mgk();
    }

    public final SFPoint aad(SFPoint sFPoint, SFSize sFSize) {
        int n = sFSize.W;
        n = Math.max(n, 0);
        n = Math.min(n, this.axln.ovt());
        int n2 = sFSize.H;
        n2 = Math.max(n2, 0);
        n2 = Math.min(n2, this.axln.ovu());
        int n3 = sFPoint.X;
        n3 = Math.max(n3, 0);
        n3 = Math.min(n3, this.axln.ovt() - n);
        int n4 = sFPoint.Y;
        n4 = Math.max(n4, 0);
        n4 = Math.min(n4, this.axln.ovu() - n2);
        if (this.axln.ovt() - n3 < n3 + n) {
            n3 = this.axln.ovt() - n3;
            n3 -= n;
            n3 ^= 0xFFFFFFFF;
        }
        if (this.axln.ovu() - n4 < n4 + n2) {
            n4 = this.axln.ovu() - n4;
            n4 -= n2;
            n4 ^= 0xFFFFFFFF;
        }
        return new SFPoint(n3, n4);
    }

    public final SFPoint aac(lay lay2) {
        SFRectangle sFRectangle = lay2.yqu();
        return this.aad(sFRectangle.getLocation(), sFRectangle.getSize());
    }

    public final void aaa(lay lay2, SFPoint sFPoint) {
        SFRectangle sFRectangle = lay2.xye();
        SFPoint sFPoint2 = this.aae(sFPoint, sFRectangle.getSize());
        lay2.ahl(sFPoint2.X - sFRectangle.X, sFPoint2.Y - sFRectangle.Y);
    }

    public final SFPoint aae(SFPoint sFPoint, SFSize sFSize) {
        int n = sFSize.W;
        n = Math.max(n, 0);
        n = Math.min(n, this.axln.ovt());
        int n2 = sFSize.H;
        n2 = Math.max(n2, 0);
        n2 = Math.min(n2, this.axln.ovu());
        int n3 = sFPoint.X;
        int n4 = sFPoint.Y;
        if (n3 < 0) {
            n3 ^= 0xFFFFFFFF;
            n3 += n;
            n3 = this.axln.ovt() - n3;
        }
        if (n4 < 0) {
            n4 ^= 0xFFFFFFFF;
            n4 += n2;
            n4 = this.axln.ovu() - n4;
        }
        n3 = Math.min(n3, this.axln.ovt() - n);
        n3 = Math.max(n3, 0);
        n4 = Math.min(n4, this.axln.ovu() - n2);
        n4 = Math.max(n4, 0);
        return new SFPoint(n3, n4);
    }

    public final SFPoint abn(SFSize sFSize) {
        int n = (this.axln.ovt() - sFSize.W) / 2;
        int n2 = (this.axln.ovu() - sFSize.H) / 2;
        return new SFPoint(Math.max(n, 0), Math.max(n2, 0));
    }

    public final SFCursor ozz() {
        assert (this.amkw);
        return this.axlx;
    }

    public final void aac(SFCursor sFCursor) {
        assert (this.amkw);
        if (this.axlx == sFCursor) {
            return;
        }
        this.axlx = sFCursor;
        this.paq();
    }

    public final kbx paa() {
        assert (this.amkw);
        kbx kbx2 = this.mgi();
        this.aaa(kbx2);
        return kbx2;
    }

    public final void aac(kbx kbx2) {
        assert (this.amkw);
        this.aab(kbx2);
    }

    public final double pab() {
        assert (this.amkw);
        return this.par();
    }

    public final int pac() {
        assert (this.amkw);
        return this.pas();
    }

    public final boolean pad() {
        assert (this.amkw);
        return this.axlz;
    }

    public boolean pae() {
        assert (this.amkw);
        return this.axmc;
    }

    public final boolean paf() {
        assert (this.amkw);
        assert (this.axmg);
        return this.axma;
    }

    public boolean pag() {
        assert (this.amkw);
        assert (this.axmg);
        return this.axmd;
    }

    public final SFPoint pah() {
        assert (this.amkw);
        return this.arrc;
    }

    public final SFPoint pai() {
        assert (this.amkw);
        assert (this.axlz);
        return new SFPoint(this.arrc.X - this.axmb.X, this.arrc.Y - this.axmb.Y);
    }

    public final String clipboardRead() {
        return SFJNIUtils.bvkt.clipboardRead();
    }

    public final String paj() {
        String string = this.clipboardRead();
        if (string == null) {
            return null;
        }
        return string.replaceAll("[\r\n\t]", "");
    }

    public final boolean clipboardWrite(String string) {
        return SFJNIUtils.bvkt.clipboardWrite(string);
    }

    public final kdw aaa(String string, String string2, kuw[] kuwArray, Object object, kuw kuw2, kuw kuw3, ndk ndk2) {
        return this.aaa(string, string2, kuwArray, null, false, object, kuw2, kuw3, ndk2);
    }

    public final kdw aaa(String string, String string2, kuw[] kuwArray, String string3, boolean bl, Object object, kuw kuw2, kuw kuw3, ndk ndk2) {
        return this.aaa(string, string2, kuwArray, string3, bl, object, kuw2, kuw3, ndk2, null);
    }

    public final kdw aaa(String string, String string2, kuw[] kuwArray, String string3, boolean bl, Object object, kuw kuw2, kuw kuw3, ndk ndk2, kuy kuy2) {
        return this.aaa(string, string2, null, kuwArray, string3, bl, object, kuw2, kuw3, ndk2, kuy2);
    }

    public final kdw aaa(String string, String string2, rds[] rdsArray, kuw[] kuwArray, String string3, boolean bl, Object object, kuw kuw2, kuw kuw3, ndk ndk2, kuy kuy2) {
        kdw kdw2 = this.aaa(string, string2, rdsArray, kuwArray, string3, bl, object, kuw2, kuw3, kuy2);
        this.aaa("Prompt", (SFComponent)kdw2);
        kdw2.owt();
        new kbw((SFComponent)kdw2, ndk2);
        return kdw2;
    }

    public final kca pak() {
        return this.axlk;
    }

    public final void pal() {
        if (this.axlr != null) {
            return;
        }
        this.aax((SFComponent)this.ozp());
    }

    public final void pam() {
        ArrayList<kom> arrayList = new ArrayList<kom>();
        for (kom kom2 : nle.aaa((Collection)this.axln.oxp(), kom.class)) {
            if (!kom2.azkt) continue;
            arrayList.add(kom2);
        }
        for (kom kom2 : arrayList) {
            this.aaa(kom2);
        }
    }

    public final void aaa(nfo nfo2) {
        this.axll.add(nfo2);
    }

    public final void aaf(char c) {
        assert (this.amkw);
        if (this.cwfp && this.aaj(c)) {
            return;
        }
        this.aag(c);
    }

    public final void aal(SFSize sFSize) {
        assert (this.amkw);
        this.aab(sFSize);
    }

    public final List aab(kbp kbp2, String string, boolean bl, int n, boolean bl2) {
        if (bl) {
            return this.aaa(kbp2, string, n, bl2);
        }
        return kbr.bct(string);
    }

    public final String aab(List list, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : list) {
            if (stringBuilder.length() > 0) {
                stringBuilder.append("\r\n");
            }
            stringBuilder.append(bl ? string.trim() : string);
        }
        return stringBuilder.toString();
    }

    protected void lxh() {
        assert (this.amkw);
        if (this.axlj.sla()) {
            this.axlj.slc();
        }
        this.pam();
        this.axlh.say();
        this.axln.ouw();
        this.bal(false);
        assert (this.axle.saz());
        assert (this.axlf.saz());
        assert (this.axld.saz());
        assert (this.axlh.saz());
        this.amkw = false;
    }

    protected koo aab(String string, SFSize sFSize) {
        return new koo(this, string, sFSize, true);
    }

    protected abstract boolean aaw(Set var1);

    protected abstract void aab(njs var1);

    protected abstract SFSize aac(kbp var1, String var2);

    protected abstract SFSize aac(kbp var1, String var2, boolean var3, int var4, boolean var5);

    protected abstract void pan();

    protected abstract kae pao();

    protected abstract kaf pap();

    protected abstract void paq();

    protected kbx mgi() {
        return new kbx();
    }

    public void aaa(kbx kbx2) {
        nfe.ahn((Object[])new Object[]{kbx2});
    }

    public void aab(kbx kbx2) {
        nfe.ahn((Object[])new Object[]{kbx2});
    }

    protected abstract double par();

    protected abstract int pas();

    protected double mgk() {
        return 1.0;
    }

    public void mgm() {
        this.axld.say();
        if (this.axlr != null) {
            this.axlr.owa();
            return;
        }
        this.ozp().owa();
        this.aax((SFComponent)this.ozp());
    }

    protected void pat() {
        this.axle.say();
        this.ozw();
        if (this.axlr != null) {
            this.axlr.owd();
        } else {
            this.ozp().owd();
        }
    }

    protected void pau() {
        this.axle.say();
        if (this.axlr != null) {
            this.axlr.owe();
        } else {
            this.ozp().owe();
        }
    }

    protected void pav() {
        this.axlf.say();
        this.ozw();
        if (this.axlr != null) {
            this.axlr.owf();
        } else {
            this.ozp().owf();
        }
    }

    protected void paw() {
        this.axlf.say();
        if (this.axlr != null) {
            this.axlr.owg();
        } else {
            this.ozp().owg();
        }
    }

    protected void pax() {
        this.axlg.say();
        this.ozw();
        if (this.axlr != null) {
            this.axlr.owh();
        } else {
            this.ozp().owh();
        }
    }

    protected void pay() {
        this.axlg.say();
        if (this.axlr != null) {
            this.axlr.owi();
        } else {
            this.ozp().owi();
        }
    }

    public boolean cww(int n) {
        kom kom2 = this.ozp();
        kom2.ddz(n);
        return false;
    }

    public void lzu() {
        assert (this.axlr == null);
        this.ozp().owj();
    }

    public boolean aaa(int n, boolean bl, Set set) {
        if (this.axlk.aab(n, set)) {
            return true;
        }
        this.ozp().aab(n, bl, set);
        return false;
    }

    public boolean cwx(int n) {
        this.ozp().ddy(n);
        return false;
    }

    protected abstract int osw();

    protected abstract int mgj();

    protected abstract double osx();

    protected abstract int osy();

    protected abstract float osz();

    protected abstract njs ota();

    protected abstract kdw aaa(String var1, String var2, kuw[] var3, String var4, boolean var5, Object var6, kuw var7, kuw var8);

    protected kdw aaa(String string, String string2, kuw[] kuwArray, String string3, boolean bl, Object object, kuw kuw2, kuw kuw3, kuy kuy2) {
        return this.aaa(string, string2, kuwArray, string3, bl, object, kuw2, kuw3);
    }

    protected kdw aaa(String string, String string2, rds[] rdsArray, kuw[] kuwArray, String string3, boolean bl, Object object, kuw kuw2, kuw kuw3, kuy kuy2) {
        return this.aaa(string, string2, kuwArray, string3, bl, object, kuw2, kuw3, kuy2);
    }

    protected void paz() {
    }

    public void mgl() {
    }

    protected abstract lay aaa(SFPoint var1, nkh var2, kdu[] var3, kdu var4);

    protected abstract SFSize otb();

    protected kom mgn() {
        return (kom)this.axln.oxq();
    }

    protected void aag(char c) {
        if (this.alok == null) {
            return;
        }
        this.alok.aac(c);
    }

    public void mgo() {
        assert (this.amkw);
    }

    public void aab(SFSize sFSize) {
        this.axln.aak(sFSize);
    }

    private void aab(jzt jzt2) {
        if (jzt2 == this.alok) {
            return;
        }
        this.alok = jzt2;
        this.mgo();
    }

    protected final void pba() {
        this.aay(null);
        this.mgl();
    }

    protected final void pbb() {
        if (this.axls != null) {
            this.ozs();
        }
        if (this.axlj.sla()) {
            this.axlj.slc();
        }
    }

    private void aax(SFComponent sFComponent) {
        SFCursor sFCursor = sFComponent.owc();
        this.aac(sFCursor);
    }

    private boolean aay(SFComponent sFComponent) {
        assert (this.axmh == null);
        if (sFComponent == this.axlr) {
            return false;
        }
        if (this.axlj.sla()) {
            this.axlj.slc();
        }
        if (this.axlr != null) {
            this.axmh = this.axlr;
            this.axlr = null;
            this.axmh.owk();
            this.axmh = null;
        }
        this.axlr = sFComponent;
        return true;
    }

    private final void aaa(kom kom2) {
        assert (this.amkw);
        kom2.ous();
    }

    private List aaa(kbp kbp2, String string, int n, boolean bl) {
        List list = kbr.bct(string);
        ArrayList<String> arrayList = new ArrayList<String>();
        for (int i = 0; i < list.size(); ++i) {
            String string2 = (String)list.get(i);
            List list2 = this.aab(kbp2, string2, n, bl);
            if (list2.isEmpty()) {
                if (i + 1 >= list.size()) continue;
                arrayList.add("");
                continue;
            }
            arrayList.addAll(list2);
        }
        if (arrayList.size() == 0) {
            arrayList.add("");
        }
        return arrayList;
    }

    private static List bct(String string) {
        ArrayList<String> arrayList = new ArrayList<String>();
        int n = 0;
        for (int i = 0; i < string.length(); ++i) {
            char c = string.charAt(i);
            int n2 = 0;
            if (i + 1 < string.length()) {
                char c2 = string.charAt(i + 1);
                if (c == '\r' && c2 == '\n' || c == '\n' && c2 == '\r') {
                    n2 = 2;
                } else if (c == '\r' || c == '\n') {
                    n2 = 1;
                }
            } else if (c == '\r' || c == '\n') {
                n2 = 1;
            }
            if (n2 <= 0) continue;
            String string2 = string.substring(n, i);
            arrayList.add(string2);
            n = (i += n2 - 1) + 1;
        }
        arrayList.add(string.substring(n));
        return arrayList;
    }

    private List aab(kbp kbp2, String string, int n, boolean bl) {
        assert (n >= 0);
        ArrayList<String> arrayList = new ArrayList<String>();
        BreakIterator breakIterator = BreakIterator.getLineInstance();
        breakIterator.setText(string);
        int n2 = 0;
        int n3 = breakIterator.first();
        while (n3 != -1) {
            assert (n3 >= n2);
            if (n3 != n2) {
                String string2 = string.substring(n2, n3);
                arrayList.add(string2);
                n2 = n3;
            }
            n3 = breakIterator.next();
        }
        ArrayList<Object> arrayList2 = new ArrayList<Object>();
        for (int i = 0; i < arrayList.size(); ++i) {
            Object object;
            String string3 = (String)arrayList.get(i);
            int n4 = this.aaa((kbp)kbp2, (String)(bl ? string3.trim() : string3)).W;
            if (n4 > n) {
                if (string3.length() <= 1) {
                    arrayList2.add(string3);
                    continue;
                }
                int n5 = string3.length() - 1;
                while (true) {
                    object = string3.substring(0, n5);
                    if (n5 <= 1 || (n4 = this.aaa((kbp)kbp2, (String)(bl ? ((String)object).trim() : object)).W) <= n) break;
                    --n5;
                }
                assert (n5 > 0);
                arrayList2.add(object);
                arrayList.set(i, string3.substring(n5));
                --i;
                continue;
            }
            Object object2 = string3;
            while (i + 1 < arrayList.size()) {
                object = (String)object2 + (String)arrayList.get(i + 1);
                n4 = this.aaa((kbp)kbp2, (String)(bl ? ((String)object).trim() : object)).W;
                if (n4 > n) break;
                object2 = object;
                ++i;
            }
            arrayList2.add(object2);
        }
        return arrayList2;
    }

    private void bal(boolean bl) {
        this.axlj.slb().aaa(bl, (ndm)this.axlp);
        this.axkj.rym().aaa(bl, (ndm)this.axlq);
    }
}

