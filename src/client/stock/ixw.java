// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTargeting;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ixw
extends kay {
    kba asqm;
    final /* synthetic */ SFComponentTargeting asqn;

    public ixw(SFComponentTargeting sFComponentTargeting, kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        this.asqn = sFComponentTargeting;
        super(kbr2, string, sFPoint, sFSize);
    }

    public void aaa(kba kba2) {
        if (this.asqm != null) {
            this.asqm.aab(false, this.asqn.aspp);
            this.asqm.ous();
        }
        this.asqm = kba2;
        this.asqm.aab(true, this.asqn.aspp);
        this.aal(this.asqm);
    }

    public void reset() {
        if (this.asqm != null) {
            this.asqm.aab(false, this.asqn.aspp);
            this.asqm.ous();
            this.asqm = null;
        }
    }
}

