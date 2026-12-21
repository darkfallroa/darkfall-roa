// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;

class ozm
implements ActionListener {
    final /* synthetic */ ozk bzgk;

    ozm(ozk ozk2) {
        this.bzgk = ozk2;
    }

    @Override
    public void actionPerformed(ActionEvent actionEvent) {
        nhv.aav(5, this.getClass().getName(), "SFEffectDialog() :" + Runtime.getRuntime().freeMemory() / 0x100000L + " MB ");
        new lzl().aah(SFGamelogicInfo.jde(), SFDarkfallConfig.bprh + ozk.bzgd);
        this.bzgk.bzgb.clear();
        this.bzgk.bzgc.updateUI();
        nhv.aav(5, this.getClass().getName(), "SFEffectDialog() :" + Runtime.getRuntime().freeMemory() / 0x100000L + " MB ");
    }
}

