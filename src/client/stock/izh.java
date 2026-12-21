// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class izh
extends kzs {
    private final nky asvr;
    private final lgj asvs;
    final SFGuiDarkfall asvt;
    private static final int asvu = 16;
    private static final int asvv = 4;
    final Map asvw = new HashMap();
    izl asvx = null;
    private final Map asvy = new HashMap();

    public izh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nky nky2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nky2, new izi(nky2));
    }

    private izh(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nky nky2, lgj lgj2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axck, true, new kzt[]{new kzt(250, sFGuiDarkfall.awub)}, lgj2);
        this.asvr = nky2;
        this.asvs = lgj2;
        this.asvt = sFGuiDarkfall;
    }

    public final void nqs() {
        this.asvy.clear();
        this.asvs.pwj();
    }

    public final void aaa(izl izl2) {
        this.asvx = izl2;
    }

    public final void nqt() {
        this.asvy.clear();
        this.psm();
    }

    boolean aab(izm izm2) {
        if (this.asvx == null || izm2 == null || izm2.aswd == null) {
            return true;
        }
        Boolean bl = (Boolean)this.asvy.get(izm2);
        if (bl != null) {
            return bl;
        }
        boolean bl2 = this.asvx.aaa(izm2);
        this.asvy.put(izm2, bl2);
        return bl2;
    }

    boolean aac(izm izm2) {
        izm izm3 = (izm)this.asvr.abw(izm2);
        while (izm3 != null) {
            if (izm3.nqx() ? this.aac(izm3) : this.aab(izm3)) {
                return true;
            }
            izm3 = (izm)this.asvr.abx(izm3);
        }
        return false;
    }

    @Override
    protected kzu nqu() {
        return new izk(this, this);
    }

    @Override
    protected /* synthetic */ kpy nqv() {
        return this.nqu();
    }
}

