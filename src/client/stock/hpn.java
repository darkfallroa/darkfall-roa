// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import spenefett.gui.darkfall.SFGuiController;

public class hpn
implements ndf {
    final /* synthetic */ SFGuiController annf;

    public hpn(SFGuiController sFGuiController) {
        this.annf = sFGuiController;
    }

    public void aaa(etv etv2) {
        this.annf.anmr = etv2.agbc;
        Arrays.sort(this.annf.anmr);
        this.annf.mfv();
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aaa((etv)object);
    }
}

