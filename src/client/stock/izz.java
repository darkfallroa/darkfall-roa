// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Set;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class izz
extends kzs {
    private static final nkh asyk = new nkh(20, 20, "gui/locked_recipe.dds", true, true);
    final SFColorRGBA asyl;
    final SFColorRGBA asym;
    final hsf asyn;
    final nky asyo;
    private final lgj asyp;
    final nkh asyq;
    boolean Initialized;
    Set cstn = Collections.emptySet();
    boolean csto;
    double cuwy = -1.0;
    private static final double cuwz = 0.06666666666666667;
    final ndk cuxa = new sdz(this);

    protected izz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nky nky2, hsf hsf2, SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, nky2, hsf2, sFColorRGBA, sFColorRGBA2, new jaa(nky2));
    }

    protected izz(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, nky nky2, hsf hsf2, SFColorRGBA sFColorRGBA, SFColorRGBA sFColorRGBA2, lgj lgj2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, sFGuiDarkfall.axck, true, new kzt[]{new kzt(sFSize.W, sFGuiDarkfall.awub)}, lgj2);
        this.asyn = hsf2;
        this.asyl = sFColorRGBA;
        this.asym = sFColorRGBA2;
        this.asyo = nky2;
        this.asyp = lgj2;
        this.asyq = asyk;
    }

    public final void nrd() {
        this.asyp.pwj();
    }

    public final void acc(Set set2) {
        Set set3 = this.cstn = set2 == null ? Collections.emptySet() : set2;
        if (!this.Initialized) {
            return;
        }
        this.cuwy = this.axfv.axkj.ryj();
        this.psm();
        this.yji();
    }

    private void yji() {
        if (this.cstn == null || this.cstn.isEmpty() || this.csto) {
            return;
        }
        this.csto = true;
        this.axfv.axkj.aag(this.cuxa);
    }

    final boolean aax(hry hry2) {
        return hry2 != null && this.cstn != null && this.cstn.contains(hry2.Type);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.yji();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    protected jab nre() {
        return new jab(this);
    }

    @Override
    protected /* synthetic */ kzu nqu() {
        return this.nre();
    }

    @Override
    protected /* synthetic */ kpy nqv() {
        return this.nre();
    }
}

