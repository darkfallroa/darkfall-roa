// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

class jfv
implements ndk {
    final /* synthetic */ jfu atqt;

    jfv(jfu jfu2) {
        this.atqt = jfu2;
    }

    @Override
    public void observeEvent() {
        this.atqt.atql.bmb();
        int n = this.atqt.amkp.mfz().aoft.omq();
        nkh nkh2 = nkh.btxu;
        String string = nfb.brlg.fjh();
        String string2 = nfb.brlh.fjh();
        if (n > 0) {
            hry hry2 = hry.cxk(n);
            hrv hrv2 = ((SFGuiItemClass)hry2).aaa(null, SFGUID.DUMMY_GUID);
            hsc hsc2 = (hsc)hrv2;
            nkh2 = hsc2.mjw().fja();
            string = hsc2.aobs.miq().fjh();
            string2 = SFGamelogicInfo.sby().dxj(n).getDescription();
        }
        this.atqt.atqm.aag(nkh2);
        this.atqt.aqxe.bdx(string);
        this.atqt.aqxf.bdx(string2);
        this.atqt.apwk.bew(nkh2 == nkh.btxu);
    }
}

