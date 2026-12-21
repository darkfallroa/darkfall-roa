// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFGUID;

public class hqi
implements qlv {
    final /* synthetic */ SFGuiDarkfall ceze;

    public hqi(SFGuiDarkfall sFGuiDarkfall) {
        this.ceze = sFGuiDarkfall;
    }

    @Override
    public void bpz(SFGUID sFGUID) {
        if (sFGUID != null && sFGUID.equals(this.ceze.crio)) {
            this.ceze.yop();
        }
    }
}

