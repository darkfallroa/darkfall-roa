// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hxx
extends kub {
    private final ndk apbc = new hxy(this);
    private final ndk apbd = new hxz(this);
    private final lev apbe;
    private final SFGuiDarkfall apbf;
    private final laz apbg;
    private boolean Initialized;
    private boolean apbh;
    private kdw apbi;
    private List apbj = ner.rzj();
    private List apbk = ner.rzj();

    hxx(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, new SFSize(1, 2), SFPoint.ZERO);
        this.apbf = sFGuiDarkfall;
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, sFSize, sFGuiDarkfall.awtk.awmg);
        this.aal(kvo2);
        this.apbe = new lev((kbr)sFGuiDarkfall, null, SFPoint.ZERO, SFSize.btwg, sFGuiDarkfall.axaf);
        this.aal(this.apbe);
        lbb lbb2 = new lbb(sFGuiDarkfall.annr.amod, SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.apbg = new laz(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(sFSize.W - 45, sFSize.H), lbb2);
        this.apbe.pvk().ouf().aaa(this.apbg);
        this.mrh();
    }

    @Override
    public void cnd() {
        super.cnd();
        this.apbh = false;
        this.Initialized = true;
        this.bal(true);
        this.mrg();
    }

    @Override
    public void cne() {
        this.apbh = true;
        this.bal(false);
        this.Initialized = false;
        this.apbk.clear();
        super.cne();
    }

    @Override
    public void lzw() {
        super.lzw();
        this.mrg();
    }

    @Override
    public boolean cww(int n) {
        return this.apbe.ddz(n);
    }

    void mrh() {
        if (this.apbh || this.apbg == null) {
            return;
        }
        this.apbj = this.apbf.mfz().aogq.nzv();
        if (!this.apbk.isEmpty()) {
            for (Object object : this.apbk) {
                ((SFComponent)object).ous();
            }
        }
        this.apbk.clear();
        int n = 0;
        for (afh afh2 : this.apbj) {
            if (afh2 == null || afh2.ahu == null) continue;
            int n2 = 100;
            if (afh2.ahu.length() > 100) {
                n2 = (afh2.ahu.length() + 99) / 100 * 50;
            }
            hxw hxw2 = new hxw(this.apbf, null, new SFPoint(0, n), new SFSize(800, n2), afh2, this.apbd);
            this.apbg.aal(hxw2);
            this.apbk.add(hxw2);
            n += n2 / 2;
        }
    }

    void mrg() {
        int n = this.ovu();
        this.apbe.ahm(this.ovt(), n);
    }

    private void bal(boolean bl) {
        this.apbe.pvk().ouf().otk().aaa(bl, this.apbc);
        this.apbf.mfz().aogq.nzu().aaa(bl, this.apbd);
    }
}

