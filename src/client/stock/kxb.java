// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFCursor;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNStub;

public class kxb
extends laz {
    final nfo baqg = new nfo();
    final nfo baqh = new nfo();
    private final kyn baqi;
    private final int baqj;
    final SFComponentText baqk;
    final kvo baql;
    final nkm baqm;
    private final kym baqn;
    private final ArrayList baqo = new ArrayList();
    private final ndk baqp = new kxc(this);
    private final ndn baqq = new kxn(this);
    private final ndn baqr = new kxy(this);
    private final ndn baqs = new kyf(this);
    private final ndn baqt = new kyg(this);
    private final ndn baqu = new kyh(this);
    private final ndn baqv = new kyi(this);
    private final ndn baqw = new kyj(this);
    private final ndn baqx = new kyk(this);
    private final ndn baqy = new kxd(this);
    private final ndn baqz = new kxe(this);
    private final ndn bara = new kxf(this);
    private final ndn barb = new kxg(this);
    private final ndn barc = new kxh(this);
    private final ndn bard = new kxi(this);
    private final ndn bare = new kxj(this);
    private final ndn barf = new kxk(this);
    private final ndn barg = new kxl(this);
    private final ndn barh = new kxm(this);
    private final ndn bari = new kxo(this);
    private final ndn barj = new kxp(this);
    private final ndn bark = new kxq(this);
    private final ndn barl = new kxr(this);
    private final ndn barm = new kxs(this);
    private final ndn barn = new kxt(this);
    private final ndn baro = new kxu(this);
    private final ndn barp = new kxv(this);
    private final ndn barq = new kxw(this);
    private final ndn barr = new kxx(this);
    private final ndn bars = new kxz(this);
    private final ndn bart = new kya(this);
    private final jzt baru = new kyb(this);
    boolean Initialized;
    private kyl barv;
    int apkn;
    int apko;
    private int barw = 1;
    boolean apkp;
    boolean apks;
    private boolean barx;
    private boolean bary;
    public final kah barz = new kyc(this);
    private final ndk basa = new kyd(this);

    public kxb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kyn kyn2, int n) {
        this(kbr2, string, sFPoint, sFSize, kyn2, n, 1);
    }

    public kxb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kyn kyn2, int n, int n2) {
        super(kbr2, string, sFPoint, sFSize, kyn2.batn);
        this.baqi = kyn2;
        this.baqj = n;
        this.barw = n2;
        this.baqm = new nkm(this.axfv.axkj);
        this.baqk = new SFComponentText(this.axfv, null, SFPoint.ZERO, SFSize.btwg, kyn2.bato, "", false);
        this.aal(this.baqk);
        this.baql = new kvo(this.axfv, null, SFPoint.ZERO, SFSize.btwg, kyn2.batp);
        this.aal(this.baql);
        this.baql.bew(true);
        this.baqn = new kym(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.baqi.batt);
        this.aal(this.baqn);
        this.baqn.batm.abw(this.baqi.batu);
        this.mva();
    }

    public final void aaa(kyl kyl2) {
        assert (kyl2 != null);
        assert (!this.Initialized);
        assert (this.barv == null);
        this.barv = kyl2;
    }

    public final void bgj(boolean bl) {
        assert (this.Initialized);
        if (bl == this.barx) {
            return;
        }
        this.barx = bl;
        this.pqz();
    }

    public final boolean pqu() {
        return this.baqi.bato instanceof kwz;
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
        if (this.barx) {
            this.barx = false;
            this.pqz();
        }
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
        this.owt();
        int n = this.acg(this.ovk());
        this.barz.abb(n, this.axfv.ozc());
    }

    @Override
    public void lxy() {
        assert (this.Initialized);
        super.lxy();
        if (this.axfv.pad()) {
            int n = this.acg(this.ovk());
            this.barz.abb(n, true);
        }
    }

    @Override
    protected int aaa(SFDimension sFDimension, SFDirection1D sFDirection1D, int n) {
        assert (this.Initialized);
        if (sFDimension == SFDimension.HORIZONTAL) {
            return n;
        }
        int n2 = this.baqk.pqq();
        n /= n2;
        int n3 = this.baqk.pqn();
        n += sFDirection1D.SignValue;
        n = Math.max(n, 0);
        if ((n = Math.min(n, n3)) >= n3) {
            n = n3 - 1;
        }
        n2 = this.baqk.pqq();
        return n *= n2;
    }

    @Override
    public void lzy() {
        assert (this.Initialized);
        super.lzy();
        this.pqz();
        this.muu();
    }

    protected void muu() {
        boolean bl = this.owp();
        int n = 100;
        int n2 = 100;
        int n3 = 0;
        if (bl) {
            n3 = 2;
            lih lih2 = (lih)this.baql.ppg();
            SFPoint sFPoint = lih2.pyp();
            n = sFPoint.X;
            n2 = sFPoint.Y;
        }
        SFJNStub.ImeUi_SetCaretPosition(n3, n, n2);
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
    }

    protected String bam(String string) {
        if (this.barv != null) {
            string = this.barv.bar(string);
        }
        return string;
    }

    protected void muv() {
        if (this.barv != null) {
            this.barv.mvt();
        }
        this.baqh.say();
    }

    protected void muw() {
        this.muy();
        this.aak(this.baql.ovv());
        this.pqx();
        this.baqg.say();
        if (this.barv != null) {
            this.barv.mvu();
        }
        this.muu();
    }

    protected void mux() {
        SFSize sFSize = this.apks ? this.ovl() : SFSize.btwg;
        this.baqn.aak(sFSize);
        this.baqn.batm.aak(sFSize);
    }

    protected void pqv() {
        if (this.bary) {
            this.barz.mvn();
        }
        this.baql.bew(!this.bary);
        for (int i = 0; i < this.baqo.size(); ++i) {
            ((kvo)this.baqo.get(i)).bew(!this.bary);
        }
        this.baqm.bpn(this.bary);
        this.baqm.skh().aaa(this.bary, this.baqp);
        if (this.bary) {
            this.axfv.axkj.aag(this.basa);
        } else {
            this.pqw();
        }
    }

    void pqw() {
        if (this.bary == this.axfv.aaa(this.baru)) {
            return;
        }
        this.axfv.aaa(this.bary, this.baru);
    }

    private void muy() {
        int n;
        SFPoint sFPoint = this.dhw(this.apkn);
        int n2 = sFPoint.X;
        if (this.apkp) {
            String string = this.apkn < this.baqk.pqo().length() ? this.baqk.pqo().substring(this.apkn, this.apkn + 1) : "0";
            SFSize sFSize = this.axfv.aaa(this.baqk.pqp().bapz, string);
            n = sFSize.W;
        } else {
            int n3 = this.baqi.batr;
            n2 -= n3 / 2;
            n = n3;
        }
        SFRectangle sFRectangle = new SFRectangle(n2, sFPoint.Y, n, this.baqk.pqq());
        this.baql.aai(sFRectangle);
    }

    private void pqx() {
        int n = this.apkn;
        int n2 = this.apko;
        if (n > n2) {
            int n3 = n;
            n = n2;
            n2 = n3;
        }
        SFPoint sFPoint = this.baqk.dhv(n);
        SFPoint sFPoint2 = this.baqk.ace(sFPoint);
        SFPoint sFPoint3 = this.baqk.dhv(n2);
        SFPoint sFPoint4 = this.baqk.ace(sFPoint3);
        assert (this.baqo.size() == this.baqk.pqn());
        for (int i = 0; i < this.baqo.size(); ++i) {
            kvo kvo2 = (kvo)this.baqo.get(i);
            if (i < sFPoint.Y || i > sFPoint3.Y) {
                kvo2.ddu(this.baqi.bats);
                kvo2.ddw(0);
                continue;
            }
            SFPoint sFPoint5 = new SFPoint(0, i);
            SFPoint sFPoint6 = new SFPoint(this.baqk.dhu(i), i);
            int n4 = this.baqk.ace((SFPoint)sFPoint5).X;
            int n5 = this.baqk.ace((SFPoint)sFPoint6).X;
            if (i == sFPoint.Y) {
                n4 = sFPoint2.X;
            }
            if (i == sFPoint3.Y) {
                n5 = sFPoint4.X;
            }
            kvo2.ddu(this.baqi.bats + n4);
            kvo2.ddw(Math.max(0, n5 - n4));
        }
    }

    private SFPoint dhw(int n) {
        SFPoint sFPoint = this.baqk.dhw(n);
        sFPoint = this.aaa((SFComponent)this.baqk, sFPoint);
        return sFPoint;
    }

    private int acg(SFPoint sFPoint) {
        sFPoint = this.baqk.aaa((SFComponent)this, sFPoint);
        return this.baqk.acg(sFPoint);
    }

    boolean ban(String string) {
        if (this.baqk.pqo().equals(string)) {
            return false;
        }
        if ((string = this.bam(string)).length() > this.baqj) {
            return false;
        }
        this.baqk.bdx(string);
        this.mva();
        this.muv();
        return true;
    }

    private void mva() {
        int n;
        int n2;
        if (this.pqu()) {
            n2 = this.ovt() - this.baqi.bats * 2;
            n = this.axfv.aaa(this.baqi.bato.bapz, this.baqk.pqo(), true, n2, false);
            if (n == 0) {
                n = this.axfv.aaa(this.baqi.bato.bapz, "w", true, n2, false);
            }
        } else {
            n2 = this.axfv.aaa((kbp)this.baqi.bato.bapz, (String)this.baqk.pqo()).W;
            n = this.baqi.bato.bapz.axkb * 2;
        }
        if (n2 < this.barw) {
            n2 = this.barw;
        }
        this.ahm(n2 + this.baqi.bats * 2, n);
        if (this.apks) {
            this.baqn.aak(this.ovl());
            this.baqn.batm.aak(this.ovl());
        }
        this.baqk.ahl(this.baqi.bats, 0);
        this.baqk.ahm(Math.max(0, n2), Math.max(0, n));
        this.pqy();
    }

    protected void pqy() {
        int n;
        int n2 = this.baqk.pqn();
        for (n = this.baqo.size() - 1; n >= n2; --n) {
            kvo kvo2 = (kvo)this.baqo.remove(n);
            kvo2.ous();
        }
        n = this.aao(this.baqk);
        int n3 = this.baqk.pqq();
        for (int i = this.baqo.size(); i < n2; ++i) {
            kvo kvo3 = new kvo(this.axfv, null, new SFPoint(0, i * n3), new SFSize(0, n3), this.baqi.batq);
            this.aal(kvo3);
            this.baqo.add(kvo3);
            this.aab((SFComponent)kvo3, n);
        }
    }

    boolean agl(int n, int n2) {
        this.apkn = n;
        this.apko = n2;
        if (this.Initialized) {
            this.muw();
        }
        return true;
    }

    private boolean cyi(int n) {
        String string = this.baqk.pqo();
        if (n >= string.length()) {
            return false;
        }
        char c = string.charAt(n);
        return Character.isLetterOrDigit(c);
    }

    void aae(char c) {
        int n;
        assert (this.Initialized);
        if (c < ' ') {
            return;
        }
        if (this.apkp && this.apko == this.apkn && (n = this.apkn + 1) <= this.baqk.pqo().length()) {
            this.barz.abb(n, true);
        }
        this.barz.bap(new String(new char[]{c}));
    }

    void aab(SFDirection1D sFDirection1D, boolean bl, boolean bl2) {
        int n;
        block13: {
            int n2;
            block12: {
                assert (sFDirection1D == SFDirection1D.BACKWARD || sFDirection1D == SFDirection1D.FORWARD);
                n = this.apkn;
                n2 = this.baqk.pqo().length();
                if (!bl2) break block12;
                switch (sFDirection1D) {
                    case BACKWARD: {
                        if (n > 0) {
                            boolean bl3 = this.cyi(n - 1);
                            --n;
                            while (n > 0 && bl3 == this.cyi(n - 1)) {
                                --n;
                            }
                        }
                        break block13;
                    }
                    case FORWARD: {
                        if (n < n2) {
                            boolean bl4 = this.cyi(n);
                            ++n;
                            while (n < n2 && bl4 == this.cyi(n)) {
                                ++n;
                            }
                        }
                        break block13;
                    }
                    default: {
                        assert (false) : sFDirection1D;
                        break block13;
                    }
                }
            }
            if ((n += sFDirection1D.SignValue) < 0) {
                n = 0;
            }
            if (n > n2) {
                n = n2;
            }
        }
        this.barz.abb(n, bl);
    }

    void aaa(SFDirection1D sFDirection1D, boolean bl) {
        SFPoint sFPoint = this.baqk.dhv(this.apkn);
        int n = sFPoint.Y;
        switch (sFDirection1D) {
            case BACKWARD: {
                if (n <= 0) {
                    return;
                }
                --n;
                break;
            }
            case FORWARD: {
                if (n >= this.baqk.pqn() - 1) {
                    return;
                }
                ++n;
                break;
            }
            default: {
                assert (false);
                return;
            }
        }
        int n2 = this.baqk.ace((SFPoint)sFPoint).X;
        SFPoint sFPoint2 = new SFPoint(n2, n * this.baqk.pqq());
        int n3 = this.baqk.acg(sFPoint2);
        if (n3 > this.baqk.pqo().length()) {
            n3 = this.baqk.pqo().length();
        }
        this.barz.abb(n3, bl);
    }

    void abq(int n, boolean bl) {
        assert (n == -1 || n == 1);
        SFPoint sFPoint = this.baqk.dhv(this.apkn);
        int n2 = 0;
        switch (n) {
            case -1: {
                n2 = 0;
                break;
            }
            case 1: {
                n2 = this.baqk.dhu(sFPoint.Y);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        int n3 = this.baqk.acd(new SFPoint(n2, sFPoint.Y));
        this.barz.abb(n3, bl);
    }

    void abr(int n, boolean bl) {
        assert (n == -1 || n == 1);
        int n2 = n == -1 ? 0 : this.baqk.pqo().length();
        this.barz.abb(n2, bl);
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
            this.barz.abb(this.apkn - 1, true);
        }
        this.barz.bap("");
    }

    void mvc() {
        if (this.apko == this.apkn && this.apkn < this.baqk.pqo().length()) {
            this.barz.abb(this.apkn + 1, true);
        }
        this.barz.bap("");
    }

    private void pqz() {
        boolean bl;
        boolean bl2 = bl = this.owp() || this.barx;
        if (bl == this.bary) {
            return;
        }
        this.bary = bl;
        this.pqv();
    }

    private void bal(boolean bl) {
        this.aaa(bl, this.baqq, 37, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.baqr, 37, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.baqs, 37, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.baqt, 37, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.baqu, 39, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.baqv, 39, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.baqw, 39, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.baqx, 39, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.barg, 38, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barh, 38, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.bari, 40, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barj, 40, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.baqy, 36, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.bara, 36, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.baqz, 36, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.barb, 36, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.barc, 35, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.bare, 35, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.bard, 35, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.barf, 35, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.bark, 45, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barl, 8, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barm, 46, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barn, 34, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barn, 33, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barn, 38, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barn, 40, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barn, 9, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.barn, 101, SFKeyModifier.SetOfNone);
        this.aaa(bl, this.baro, 65, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.barp, 88, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.barq, 67, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.barr, 86, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.bart, 88, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.bars, 67, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.barr, 86, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.barp, 46, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.barq, 45, SFKeyModifier.SetOfCtrl);
        this.aaa(bl, this.barr, 45, SFKeyModifier.SetOfShift);
        this.aaa(bl, this.bart, 46, SFKeyModifier.SetOfShiftCtrl);
        this.aaa(bl, this.bars, 45, SFKeyModifier.SetOfShiftCtrl);
    }
}

