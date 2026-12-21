// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dos {
    private boolean xvx = false;
    private SFGUID eer = null;
    private SFGUID psc = null;
    private SFGUID xvy = null;
    private int xvz = 5;
    private int xwa = 0;
    private SFVector3 Position = null;
    private nir Rotation = null;

    public boolean jcm() {
        return this.xvx;
    }

    public void arx(boolean bl) {
        this.xvx = bl;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public SFGUID jcn() {
        return this.psc;
    }

    public void bby(SFGUID sFGUID) {
        this.psc = sFGUID;
    }

    public SFGUID jco() {
        return this.xvy;
    }

    public void bbz(SFGUID sFGUID) {
        this.xvy = sFGUID;
    }

    public int jcp() {
        return this.xvz;
    }

    public void cby(int n) {
        this.xvz = n;
    }

    public int jcq() {
        return this.xwa;
    }

    public void cbz(int n) {
        this.xwa = n;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public String toString() {
        return "SFReportSensorInfo: ObjectGUID=" + String.valueOf(this.eer) + " ReportSensorGUID=" + String.valueOf(this.psc) + " Position" + String.valueOf(this.Position);
    }
}

