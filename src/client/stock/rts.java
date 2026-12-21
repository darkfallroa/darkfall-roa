// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;

public class rts
implements ndu {
    final /* synthetic */ SFGuiDarkfall crjj;

    public rts(SFGuiDarkfall sFGuiDarkfall) {
        this.crjj = sFGuiDarkfall;
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.crjj.cgyh.aau(sFPersistence);
    }
}

