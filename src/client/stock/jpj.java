// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class jpj {
    final SFGuiManagerDarkfall avit;
    private SFGUID ili;
    private final njj aviu;
    kdw arhk;
    private boolean auut = false;
    private static final kuw aviv = new kuw(nfb.bqlc);
    private final ndk aviw = new jpk(this);
    private final ndk avix = new jpl(this);
    private final ndf aviy = new jpm(this);

    public jpj(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.avit = sFGuiManagerDarkfall;
        this.aviu = njj2;
        this.avit.aofz.aumq.mma().aaa(true, this.aviw);
        this.initialize();
    }

    public void dispose() {
        this.bal(false);
    }

    public void acv(SFGUID sFGUID, SFGUID sFGUID2) {
        this.ili = sFGUID;
        if (this.avit.mkz().ants.mfm()) {
            if (this.avit.mkz().ants.ore().equals(sFGUID)) {
                this.avit.mkz().ants.bay(false);
                return;
            }
        } else {
            this.avit.mkz().ants.bay(false);
        }
        this.avit.mkz().ants.bky(sFGUID);
        this.avit.mkz().ants.bay(true);
    }

    public void abp(String string, String string2) {
        this.aviu.btqb.aah(guj.aaa(this.avit.bcar.btqa, net.dgh, string, string2, this.ili));
    }

    void bbe(String string) {
        this.avit.mkz().aaa(string, null, new kuw[]{aviv}, null, aviv, aviv, this.avix);
    }

    private void initialize() {
        this.bal(true);
    }

    void ofo() {
        if (this.auut) {
            return;
        }
        if (!this.avit.mkz().antr.mfm()) {
            return;
        }
        this.auut = true;
        this.avit.bcal.aag(new jpn(this));
    }

    void ofp() {
        this.auut = false;
        if (!this.avit.mkz().antr.mfm()) {
            return;
        }
        SFGUID sFGUID = this.avit.mkz().antr.ore();
        Collection collection = this.avit.aofz.aumq.mmo();
        for (hrv hrv2 : collection) {
            if (!hrv2.aobr.equals(sFGUID)) continue;
            return;
        }
        this.avit.mkz().antr.bay(false);
    }

    private void bal(boolean bl) {
        this.aviu.btpz.aab(bl, guk.class, this.aviy);
    }
}

