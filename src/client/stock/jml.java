// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class jml {
    private final SFGuiManagerDarkfall auwo;
    private SFGUID ili;
    private final njj auwp;
    kdw arhk;
    private boolean auut = false;
    private static final kuw auwq = new kuw(nfb.bqlc);
    private final ndk auwr = new jmm(this);
    private final ndk auws = new jmn(this);
    private final ndf auwt = new jmo(this);

    public jml(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.auwo = sFGuiManagerDarkfall;
        this.auwp = njj2;
        this.auwo.aofz.aumq.mma().aaa(true, this.auwr);
        this.initialize();
    }

    public void dispose() {
        this.bal(false);
    }

    public void acq(SFGUID sFGUID, SFGUID sFGUID2) {
        this.ili = sFGUID;
        if (this.auwo.mkz().antt.mfm()) {
            if (this.auwo.mkz().antt.ore().equals(sFGUID)) {
                this.auwo.mkz().antt.bay(false);
                return;
            }
        } else {
            this.auwo.mkz().antt.bay(false);
        }
        this.auwo.mkz().antt.bkw(sFGUID);
        this.auwo.mkz().antt.bay(true);
    }

    public void bcg(String string) {
        this.auwp.btqb.aah(guh.aaa(this.auwo.bcar.btqa, net.dgh, string, this.ili));
    }

    void bbe(String string) {
        this.auwo.mkz().aaa(string, null, new kuw[]{auwq}, null, auwq, auwq, this.auws);
    }

    private void initialize() {
        this.bal(true);
    }

    void ofo() {
        if (this.auut) {
            return;
        }
        if (!this.auwo.mkz().antr.mfm()) {
            return;
        }
        this.auut = true;
        this.auwo.bcal.aag(new jmp(this));
    }

    void ofp() {
        this.auut = false;
        if (!this.auwo.mkz().antr.mfm()) {
            return;
        }
        SFGUID sFGUID = this.auwo.mkz().antr.ore();
        Collection collection = this.auwo.aofz.aumq.mmo();
        for (hrv hrv2 : collection) {
            if (!hrv2.aobr.equals(sFGUID)) continue;
            return;
        }
        this.auwo.mkz().antr.bay(false);
    }

    private void bal(boolean bl) {
        this.auwp.btpz.aab(bl, gui.class, this.auwt);
    }
}

