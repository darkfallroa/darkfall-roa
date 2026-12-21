// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

class hzz
implements kag {
    final /* synthetic */ hzy apib;

    hzz(hzy hzy2) {
        this.apib = hzy2;
    }

    @Override
    public String mth() {
        return "Current Realm";
    }

    @Override
    public SFComponent aaa(SFPoint sFPoint, SFSize sFSize) {
        hzx hzx2 = new hzx(this.apib.mua(), null, sFPoint, sFSize, this.apib.aofz);
        return hzx2;
    }
}

