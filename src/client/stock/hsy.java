// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hsy
implements ndf {
    static final /* synthetic */ boolean aojy;
    final /* synthetic */ SFGuiManagerDarkfall aojz;

    public hsy(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.aojz = sFGuiManagerDarkfall;
    }

    public void aac(fvx fvx2) {
        if (!aojy && !SFGuiManagerDarkfall.aaq(this.aojz)) {
            throw new AssertionError();
        }
        this.aojz.aaa(fvx2.aigw, -1, fvx2.nhn, fvx2, fvx2.ahxo, fvx2.zbe, null, fvx2.zbf);
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aac((fvx)object);
    }

    static {
        aojy = !SFGuiManagerDarkfall.class.desiredAssertionStatus();
    }
}

