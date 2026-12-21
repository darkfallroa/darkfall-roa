// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;

public class qzn
implements ndu {
    final /* synthetic */ SFGuiDarkfall crji;

    public qzn(SFGuiDarkfall sFGuiDarkfall) {
        this.crji = sFGuiDarkfall;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.crji.anur.aar(sFPersistence);
    }
}

