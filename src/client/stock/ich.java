// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ich
extends laz {
    private final ndk apon = new ici(this);
    private final ndk apoo = new icj(this);
    private final ndk apop = new ick(this);
    private final ndk apoq = new icl(this);
    private final ndk apor = new icm(this);
    public final hzc apos;
    private final ndk apot = new icn(this);
    private final kau apou = new kau(null);
    private List apov = ner.rzj();
    private final TreeMap apow = ner.rzt();
    private int apox = 0;
    private int apoy = 0;
    private int apoz = 0;
    private int appa = -1;
    private int appb = -1;
    private ldl appc = null;
    boolean Initialized = false;
    private int appd = 0;
    private int appe = 0;

    hus mvz() {
        kay kay2;
        for (kay2 = this.ovj(); kay2 != null && !(kay2 instanceof hus); kay2 = kay2.ovj()) {
        }
        return (hus)kay2;
    }

    public ich(hzc hzc2, SFPoint sFPoint, SFSize sFSize) {
        super(hzc2.apeq.apde, null, sFPoint, sFSize, hzc2.apeq.apde.awut);
        this.apos = hzc2;
        this.apoy = sFSize.W;
        if (this.apoy <= hkc.allq.W) {
            this.apoy = hkc.allq.W + 1;
        }
        this.appc = new ldl(this.apos.apeq.apde, null, SFPoint.ZERO, SFSize.btwg, this.apos.apeq.apde.awzw, SFDimension.VERTICAL, this.apon, this.apoo, this.apor, this.apoq, this.apop);
        int n = this.apos.apeq.apde.awzw.bbnh.btyc.aaf(SFDimension.HORIZONTAL);
        this.appc.aaj(sFSize.W - n, 0, n, sFSize.H);
        this.aal(this.appc);
    }

    public void byt(boolean bl) {
        this.appc.cau(bl);
    }

    private int mwa() {
        return this.ovt() - this.appc.ovt();
    }

    private int mwb() {
        int n = this.ovu() - 1;
        if (n <= 0) {
            n = 1;
        }
        return n;
    }

    @Override
    public boolean cww(int n) {
        block3: {
            block2: {
                if (n >= 0) break block2;
                n = -n;
                for (int i = 0; i < n; ++i) {
                    this.mwd();
                }
                break block3;
            }
            if (n <= 0) break block3;
            for (int i = 0; i < n; ++i) {
                this.mwc();
            }
        }
        return true;
    }

    void mwc() {
        int n = this.mwl();
        if (n < 0) {
            return;
        }
        if (n >= this.apox) {
            return;
        }
        int n2 = this.cyl(n);
        ico ico2 = (ico)this.apov.get(n2);
        if (ico2.appq == n) {
            if (--n2 >= 0) {
                n = ((ico)this.apov.get((int)n2)).appq;
            }
        } else {
            n = ico2.appq;
        }
        this.cym(n + this.mwb());
    }

    public void cyb(int n) {
        while (n != 0) {
            if (n < 0) {
                this.mwd();
                ++n;
                continue;
            }
            this.mwc();
            --n;
        }
    }

    void mwd() {
        int n = this.apoz;
        if (n <= 1) {
            return;
        }
        int n2 = this.cyl(n - 1);
        ico ico2 = (ico)this.apov.get(n2);
        if (ico2.appq + ico2.appr == n) {
            ++n2;
        }
        if (n2 >= this.apov.size()) {
            return;
        }
        ico2 = (ico)this.apov.get(n2);
        this.cym(ico2.appq + ico2.appr);
    }

    void mwe() {
        this.cym(this.apoz - this.mwb());
    }

    void mwf() {
        this.cym(this.apoz + this.mwb());
    }

    void mwg() {
        this.cym(this.appc.pup() + this.mwb());
    }

    public void cyk(int n) {
        int n2;
        int n3 = this.apov.size();
        if (n3 <= n + 50) {
            return;
        }
        int n4 = n3 - n;
        int n5 = this.mwl();
        if (n5 < 0) {
            n5 = 0;
        }
        int n6 = this.mwi();
        int n7 = this.cyl(n5);
        if (n4 > n7) {
            n4 = n7;
        }
        if (n4 <= 5) {
            return;
        }
        ArrayList arrayList = ner.dwb(n + 50);
        for (n2 = n4; n2 < this.apov.size(); ++n2) {
            arrayList.add((ico)this.apov.get(n2));
        }
        for (n2 = 0; n2 < n4; ++n2) {
            ico ico2 = (ico)this.apov.get(n2);
            this.apoz -= ico2.appr;
            ico2.mwm();
            --n6;
        }
        this.apov = arrayList;
        this.apoy = 0;
        this.mwk();
        if (n6 >= this.apov.size()) {
            this.cym(this.apox);
        } else {
            ico ico3 = (ico)this.apov.get(n6);
            this.cym(ico3.appq + ico3.appr);
        }
    }

    public void aaa(String string, SFColorRGBA sFColorRGBA, long l) {
        boolean bl = this.apoz == this.apox;
        ico ico2 = new ico(this, string, this.apos.apeq.apde.anns, sFColorRGBA, l);
        this.apov.add(ico2);
        ico2.appq = this.apox;
        this.apox += ico2.cyn(this.apoy);
        this.apow.put(ico2.appq, this.apov.size() - 1);
        if (!this.Initialized) {
            this.apoz = this.apox;
            return;
        }
        if (bl) {
            this.cym(this.apox);
        } else {
            this.cym(this.apoz);
        }
    }

    @Override
    protected void aaa(boolean bl, SFComponent sFComponent, int n) {
        super.aaa(bl, sFComponent, n);
        if (sFComponent instanceof kuo) {
            this.apou.aaa(bl, (kuo)sFComponent);
        }
    }

    protected final SFGuiDarkfall mwh() {
        return (SFGuiDarkfall)this.axfv;
    }

    @Override
    public void mug() {
        super.mug();
        this.apou.abn(this.mwh().awtk.awkl);
    }

    @Override
    public void muh() {
        super.muh();
        this.apou.abn(SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    public void cne() {
        super.cne();
        this.mvz().ovg().aaa(false, this.apot);
        this.apos.aad(this);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.Initialized = true;
        this.appc.aip(1, 0);
        this.mvz().ovg().aaa(true, this.apot);
        this.mwj();
    }

    @Override
    public void lzy() {
        super.lzy();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mwj();
    }

    private int mwi() {
        int n;
        if (this.apoz >= this.apox) {
            n = this.apov.size();
        } else {
            assert (this.apoz >= 0);
            assert (this.apoz < this.apox);
            n = this.cyl(this.apoz);
        }
        return n;
    }

    protected void mwj() {
        this.appc.aaj(this.ovt() - this.appc.ovt(), 0, this.appc.ovt(), this.mwb());
        int n = this.mwi();
        this.mwk();
        if (n >= this.apov.size()) {
            this.cym(this.apox);
        } else {
            ico ico2 = (ico)this.apov.get(n);
            this.cym(ico2.appq + ico2.appr);
        }
    }

    private void mwk() {
        if (this.mwa() == this.apoy) {
            return;
        }
        this.apoy = this.mwa();
        this.apox = 0;
        this.apow.clear();
        int n = 0;
        for (ico ico2 : this.apov) {
            ico2.appq = this.apox;
            this.apow.put(ico2.appq, n);
            this.apox += ico2.cyn(this.apoy);
            ++n;
        }
    }

    private int mwl() {
        return this.apoz - this.mwb();
    }

    private int cyl(int n) {
        if (n < 0) {
            return -1;
        }
        if (n > this.apox) {
            return this.apov.size();
        }
        return (Integer)this.apow.floorEntry(n).getValue();
    }

    private void cym(int n) {
        int n2;
        ico ico2;
        int n3;
        this.appb = this.mwb();
        this.appa = this.mwa();
        if (n < this.mwb()) {
            n = this.mwb();
        }
        if (n > this.apox) {
            n = this.apox;
        } else if (n < 0) {
            n = 0;
        }
        this.apoz = n;
        int n4 = this.mwl();
        if (n4 < 0) {
            n4 = 0;
        }
        if (this.apox <= 1) {
            this.appc.aip(1, 0);
            return;
        }
        if (this.apox == n4) {
            this.appc.aip(this.apox, n4 - 1);
        } else {
            this.appc.aip(this.apox, n4);
        }
        int n5 = this.cyl(n4);
        n4 = ((ico)this.apov.get((int)n5)).appq;
        for (n3 = n5; n4 < this.apoz && n3 < this.apov.size(); ++n3, n4 += ico2.cyn(this.apoy)) {
            ico2 = (ico)this.apov.get(n3);
            assert (ico2.appq == n4);
            int n6 = ico2.cyn(this.apoy);
            if (n6 + n4 > this.apoz) {
                n6 = this.apoz - n4;
            }
            ico2.aab(new SFPoint(0, ico2.appq - this.mwl()), new SFSize(this.apoy, n6));
        }
        for (n2 = this.appd; n2 < n5; ++n2) {
            ico ico3 = (ico)this.apov.get(n2);
            ico3.mwm();
        }
        for (n2 = n3; n2 < this.appe && n2 < this.apov.size(); ++n2) {
            ico ico4 = (ico)this.apov.get(n2);
            ico4.mwm();
        }
        this.appd = n5;
        this.appe = n3;
        assert (this.appe - this.appd < 50);
    }
}

