// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class jlx {
    final SFGuiManagerDarkfall auur;
    private SFGUID ili;
    private final njj auus;
    kdw arhk;
    private boolean auut = false;
    private static final kuw auuu = new kuw(nfb.bqlc);
    private final ndk auuv = new jly(this);
    private final ndk auuw = new jlz(this);
    private final ndf auux = new jma(this);

    public jlx(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.auur = sFGuiManagerDarkfall;
        this.auus = njj2;
        this.auur.aofz.aumq.mma().aaa(true, this.auuv);
        this.initialize();
    }

    public void dispose() {
        this.bal(false);
    }

    public void acp(SFGUID sFGUID, SFGUID sFGUID2) {
        this.ili = sFGUID;
        if (this.auur.mkz().antr.mfm()) {
            if (this.auur.mkz().antr.ore().equals(sFGUID)) {
                this.auur.mkz().antr.bay(false);
                return;
            }
        } else {
            this.auur.mkz().antr.bay(false);
        }
        this.auur.mkz().antr.bku(sFGUID);
        this.auur.mkz().antr.bay(true);
    }

    public void ahc(int n, int n2) {
        this.auus.btqb.aah(gun.aaa(this.auur.bcar.btqa, net.dgh, n, n2, this.ili));
    }

    void bbe(String string) {
        this.auur.mkz().aaa(string, null, new kuw[]{auuu}, null, auuu, auuu, this.auuw);
    }

    private void initialize() {
        this.bal(true);
    }

    void ofo() {
        if (this.auut) {
            return;
        }
        if (!this.auur.mkz().antr.mfm()) {
            return;
        }
        this.auut = true;
        this.auur.bcal.aag(new jmb(this));
    }

    void ofp() {
        this.auut = false;
        if (!this.auur.mkz().antr.mfm()) {
            return;
        }
        SFGUID sFGUID = this.auur.mkz().antr.ore();
        Collection collection = this.auur.aofz.aumq.mmo();
        for (hrv hrv2 : collection) {
            if (!hrv2.aobr.equals(sFGUID)) continue;
            return;
        }
        this.auur.mkz().antr.bay(false);
    }

    private void bal(boolean bl) {
        this.auus.btpz.aab(bl, guo.class, this.auux);
    }
}

