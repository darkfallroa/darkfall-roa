// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hvz
extends hus
implements ndu {
    private ioy aovd;

    public hvz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, ndk ndk2, boolean bl) {
        super(sFGuiDarkfall, string, sFPoint, hvz.aaa(sFGuiDarkfall, bl), bl ? sFGuiDarkfall.anpt : sFGuiDarkfall.anpu, new hvd(true), new jzq(true), new hva(true));
        this.aovd = new ioy(sFGuiDarkfall, null, SFPoint.ZERO, hvz.aaa(sFGuiDarkfall, bl), bl);
        this.aaz(this.aovd);
    }

    public static final SFSize aaa(SFGuiDarkfall sFGuiDarkfall, boolean bl) {
        hvf hvf2 = bl ? sFGuiDarkfall.anpt : sFGuiDarkfall.anpu;
        int n = sFGuiDarkfall.anvb.mdw().sti();
        kkv kkv2 = hvf2.aorp.axdw.axud;
        if (bl) {
            int n2 = kkv2.pim() + ioy.arit.W * n + kkv2.pio();
            int n3 = kkv2.pin() + ioy.arit.H + kkv2.pip();
            return new SFSize(n2, n3);
        }
        int n4 = kkv2.pim() + ioy.arit.W + kkv2.pio();
        int n5 = kkv2.pin() + ioy.arit.H * n + kkv2.pip();
        return new SFSize(n4, n5);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.aovd.persistentPersist(sFPersistence);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.asw(0.6f);
    }
}

