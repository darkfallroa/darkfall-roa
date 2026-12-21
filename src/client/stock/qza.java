// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.components.SFEnchantRecipeCatalog;

public class qza
extends qye {
    private static final int ckfl = 20;
    private final qze ckfm;
    private boolean ckfn = false;
    private boolean cgzt = false;
    private int ckfo = 0;
    private final Map ckfp = new HashMap();
    private final ndk ckfq = new qzb(this);
    private final ndk ckfr = new qzc(this);
    private final ndk curx = new qzd(this);

    public qza(SFGuiDarkfall sFGuiDarkfall, String string) {
        super(sFGuiDarkfall, string);
        this.ckfm = new qze(sFGuiDarkfall, null);
        this.ckfm.bew(true);
        this.vxm();
        this.vxo();
    }

    @Override
    protected qxr vxh() {
        return this.ckat.cjxh;
    }

    @Override
    protected qyi vxi() {
        return this.ckfm;
    }

    @Override
    protected int vxk() {
        return this.foc(1);
    }

    @Override
    protected int wbx() {
        return this.yde();
    }

    @Override
    protected nkh vxj() {
        return this.ckfn ? this.ckat.annr.ckgq : this.ckat.annr.ckgp;
    }

    @Override
    protected void vxl() {
        this.ckfn = false;
    }

    @Override
    protected void aaa(ljb ljb2) {
        qxr qxr2 = this.vxh();
        ljb2.aaa((qxr2.vwi() ? nfb.ckim : nfb.ckil).fjh(), new sdn(this, qxr2));
    }

    @Override
    public void cnd() {
        super.cnd();
        this.ckat.axkj.rym().aaa(true, this.ckfq);
        this.ckat.ceyz.uxs().aaa(true, this.ckfr);
        this.cgzt = true;
        ruy.crvz.xwm().aaa(true, this.curx);
    }

    @Override
    public void cne() {
        ruy.crvz.xwm().aaa(false, this.curx);
        if (this.cgzt) {
            this.ckat.axkj.rym().aaa(false, this.ckfq);
            this.cgzt = false;
        }
        this.ckat.ceyz.uxs().aaa(false, this.ckfr);
        this.vxt();
        super.cne();
    }

    void vyy() {
        if (--this.ckfo > 0) {
            return;
        }
        this.ckfo = 20;
        Integer[] integerArray = this.ckat.ceyz.uxr();
        boolean bl = false;
        boolean bl2 = false;
        for (int i = 0; i < integerArray.length; ++i) {
            hsf hsf2;
            hsa hsa2 = hsa.cxo(integerArray[i]);
            if (hsa2 == null || (hsf2 = this.ckat.mfz().aofz.aag(hsa2)) == null) continue;
            qxv.cjyn.eps(integerArray[i]);
            Float f = this.ckfp.put(integerArray[i], Float.valueOf(hsf2.mkr()));
            if (f == null || f.floatValue() != hsf2.mkr()) {
                bl2 = true;
            }
            if (f == null || !(hsf2.mkr() > f.floatValue())) continue;
            bl = true;
            qxv.cjyn.aaa(integerArray[i], hsa2.miq().fjh(), hsf2.mkr() - f.floatValue(), hsf2.mkr());
        }
        if (bl && !this.ckax) {
            this.ckfn = true;
            this.vxn();
        }
        if (bl2) {
            this.vxp();
        }
    }

    void yir() {
        ruz ruz2 = ruy.crvz.xwn();
        if (ruz2 == null) {
            return;
        }
        nkh nkh2 = SFEnchantRecipeCatalog.dbc(ruz2.crwc);
        String string = ruz2.crwd + "  ^Cyellow^" + ruz2.crwe + "^N^";
        if (ruz2.crwf) {
            string = ruz2.crwd + "  ^Cyellow^" + ruz2.crwe + "^N^  ^Cacid^MAX^N^";
        }
        this.aaa(nkh2, string, qjt.cpi("milestone"));
    }
}

