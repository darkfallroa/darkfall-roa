// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentClanCreationForm;

public class kfn
implements ndq {
    final /* synthetic */ SFComponentClanCreationForm axyb;

    public kfn(SFComponentClanCreationForm sFComponentClanCreationForm) {
        this.axyb = sFComponentClanCreationForm;
    }

    public void aab(ezt ezt2) {
        this.axyb.pea();
        if (ezt2.agnd != null) {
            this.axyb.bdb(new nmc(ezt2.agnd).fjh());
        } else {
            this.axyb.aaa(ezt2.agnf, SFRaceAlliance.getRaceAllianceFromOrdinal(ezt2.agne));
        }
        this.axyb.anzq.mfz().aofz.oah().aaa(false, this.axyb.axxy);
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.aab((ezt)object);
    }
}

