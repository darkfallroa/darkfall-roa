// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.SFComponentClanCreationForm;

public class kfo
implements ndq {
    final /* synthetic */ SFComponentClanCreationForm axyc;

    public kfo(SFComponentClanCreationForm sFComponentClanCreationForm) {
        this.axyc = sFComponentClanCreationForm;
    }

    public void aac(ezp ezp2) {
        this.axyc.pea();
        this.axyc.clhf = false;
        if (ezp2.kui() == 0) {
            this.axyc.ous();
            return;
        }
        this.axyc.bvj(true);
        this.axyc.bdb(SFComponentClanCreationForm.eso(ezp2.kui()));
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aac((ezp)object);
    }
}

