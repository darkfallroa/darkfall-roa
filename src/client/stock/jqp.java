// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jqp {
    private final SFGuiManagerDarkfall avob;
    private boolean auut = false;
    private final ndk avoc = new jqq(this);

    public jqp(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.avob = sFGuiManagerDarkfall;
        this.avob.aofz.aumq.mma().aaa(true, this.avoc);
    }

    public void aac(SFGUID sFGUID, SFGUID sFGUID2, SFVector3 sFVector3) {
        if (this.avob.mkz().antq.mfm()) {
            if (this.avob.mkz().antq.osp().equals(sFGUID)) {
                this.avob.mkz().antq.bay(false);
                return;
            }
            this.avob.mkz().antq.bay(false);
        }
        this.avob.mkz().antq.aan(sFGUID, sFVector3);
        this.avob.mkz().antq.bay(true);
    }

    public void dispose() {
        this.avob.aofz.aumq.mma().aaa(false, this.avoc);
    }

    void ofo() {
        if (this.auut) {
            return;
        }
        if (!this.avob.mkz().antq.mfm()) {
            return;
        }
        this.auut = true;
        this.avob.bcal.aag(new jqr(this));
    }

    void opb() {
        this.auut = false;
        if (!this.avob.mkz().antq.mfm()) {
            return;
        }
        SFGUID sFGUID = this.avob.mkz().antq.osp();
        Collection collection = this.avob.aofz.aumq.mmo();
        for (hrv hrv2 : collection) {
            if (!hrv2.aobr.equals(sFGUID)) continue;
            return;
        }
        this.avob.mkz().antq.bay(false);
    }
}

