// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class ras {
    private final SFGuiManagerDarkfall cksb;
    private final njj cksc;

    public ras(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.cksb = sFGuiManagerDarkfall;
        this.cksc = njj2;
    }

    public final void aep(String string, String string2) {
        if (string2 == null || string2.trim().length() == 0) {
            return;
        }
        this.aba(103, string, string2.trim());
    }

    public final void cgi(String string) {
        this.aba(104, string, "");
    }

    private void aba(int n, String string, String string2) {
        SFGUID sFGUID = this.cksb.aofz.eyp();
        if (sFGUID == null || string == null || string.trim().length() == 0) {
            return;
        }
        feg feg2 = (feg)this.cksc.btqa.atl(16645);
        feg2.rjq = n;
        feg2.dqb = string.trim();
        feg2.agzy = string2;
        feg2.bfa(sFGUID);
        this.cksc.btqb.aah(feg2);
    }
}

