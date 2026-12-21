// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kzh
extends kzs {
    private static final int bavw = 0;
    private static final int bavx = 1;
    private static final int bavy = 2;
    private final nky bavz;
    private final lgj bawa;
    private boolean Initialized;

    public kzh(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kzj kzj2, nky nky2) {
        this(kbr2, string, sFPoint, sFSize, kzj2, nky2, new kzi(nky2));
    }

    private kzh(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kzj kzj2, nky nky2, kzi kzi2) {
        super(kbr2, string, sFPoint, sFSize, kzh.aab(kzj2), true, kzh.aaa(kzj2), kzi2);
        this.bavz = nky2;
        this.bawa = kzi2;
    }

    public void aab(SFComponent sFComponent, SFComponent sFComponent2) {
        this.bavz.slr();
        kzh.aaa(this.bavz, sFComponent, sFComponent2);
        this.bawa.pwj();
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    private static kzt[] aaa(kzj kzj2) {
        kzt[] kztArray = new kzt[]{new kzt(400, kzj2.bawh), new kzt(150, kzj2.bawi)};
        assert (kztArray.length == 2);
        return kztArray;
    }

    private static void aaa(nky nky2, SFComponent sFComponent, SFComponent sFComponent2) {
        nky2.aaa((Object)sFComponent2, (Object)sFComponent, null);
        if (sFComponent2 instanceof kay) {
            kay kay2 = (kay)sFComponent2;
            for (SFComponent sFComponent3 : kay2.oxp()) {
                kzh.aaa(nky2, kay2, sFComponent3);
            }
        }
    }

    private static kzv aab(kzj kzj2) {
        return new kzv(kzj2.bawd, kzj2.bawe, kzj2.bawf, kzj2.bawg);
    }
}

