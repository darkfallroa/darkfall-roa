// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class scu
extends kay {
    private final kvo cuml;
    private boolean cumm;
    final /* synthetic */ scr cumn;

    scu(scr scr2) {
        this.cumn = scr2;
        super(scr2.culm, null, SFPoint.ZERO, new SFSize(16, 16));
        this.cuml = new kvo((kbr)scr2.culm, null, SFPoint.ZERO, new SFSize(16, 16), scr.cumf);
        this.aal(this.cuml);
    }

    void yhx() {
        boolean bl = this.cumn.culn.yax();
        this.cuml.abw(bl ? sjj.cwby : (this.cumm ? sjj.cwca : sjj.cwce));
    }

    @Override
    public void lzu() {
        super.lzu();
        this.cumm = true;
        this.yhx();
        ArrayList<kdu> arrayList = new ArrayList<kdu>();
        arrayList.add(new kdu(this.cumn.culm.axbn, nfb.cxml.fjh()));
        arrayList.add(new kdu(this.cumn.culm.axbq, (this.cumn.culn.yax() ? nfb.cxmm : nfb.cxmn).fjh()));
        this.cumn.culm.aaa(null, arrayList);
    }

    @Override
    public void muh() {
        super.muh();
        this.cumm = false;
        this.yhx();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.cumn.culn.byr(!this.cumn.culn.yax());
    }
}

