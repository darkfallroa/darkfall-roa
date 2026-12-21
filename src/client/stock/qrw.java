// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qrw
extends hpd {
    private SFPoint awco;
    private SFGUID jik;
    private String cezd = "";
    private int cgwf;
    private int ork;
    private int chiq = -1;

    public qrw(SFGuiDarkfall sFGuiDarkfall, int n, SFPoint sFPoint) {
        super(sFGuiDarkfall, null, "LinkedLeader" + n, 820, null);
        this.awco = sFPoint;
    }

    public void abg(SFPoint sFPoint) {
        this.awco = sFPoint;
    }

    public SFGUID azj() {
        return this.jik;
    }

    public void aab(SFGUID sFGUID, String string, int n, int n2, int n3) {
        this.jik = sFGUID;
        this.cezd = string == null ? "" : string;
        this.cgwf = n;
        this.ork = n2;
        this.chiq = n3;
        this.vht();
    }

    public void vhs() {
        this.jik = null;
        this.cezd = "";
        this.cgwf = 0;
        this.ork = 0;
        this.chiq = -1;
    }

    public void vht() {
        hus hus2 = this.mfl();
        if (!(hus2 instanceof qpw)) {
            return;
        }
        SFComponent sFComponent = hus2.pcu();
        if (sFComponent instanceof qqe) {
            ((qqe)sFComponent).aas(this.cezd, this.cgwf, this.chiq);
        }
        ((qpw)hus2).ekb(this.ork);
    }

    @Override
    protected hus mfr() {
        SFSize sFSize = qrw.aag(this.amlx);
        qqe qqe2 = new qqe(this.amlx, null, SFPoint.ZERO, qqe.chbk);
        qqe2.aas(this.cezd, this.cgwf, this.chiq);
        qpw qpw2 = new qpw(this.amlx, null, this.awco, sFSize, this.amlx.cgyk);
        qpw2.aaz(qqe2);
        qpw2.ekb(this.ork);
        return qpw2;
    }

    @Override
    public String toString() {
        return super.toString() + " LinkedLeader " + this.cezd;
    }

    public static SFSize aag(SFGuiDarkfall sFGuiDarkfall) {
        SFSize sFSize = qqe.chbk;
        SFSize sFSize2 = sFGuiDarkfall.cgyk.aorp.axdw.axud.piq();
        return sFSize.aau(sFSize2);
    }
}

