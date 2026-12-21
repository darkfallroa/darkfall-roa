// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class amv {
    private boolean aJd = false;
    private SFGUID bT = null;
    private SFGUID aJe = null;
    private SFGUID aJf = null;
    private int aJg = 5;
    private int Vs = 0;
    private SFVector3 Position = null;
    private jei Rotation = null;

    public boolean zP() {
        return this.aJd;
    }

    public void bl(boolean bl2) {
        this.aJd = bl2;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public SFGUID zQ() {
        return this.aJe;
    }

    public void by(SFGUID sFGUID) {
        this.aJe = sFGUID;
    }

    public SFGUID zR() {
        return this.aJf;
    }

    public void bz(SFGUID sFGUID) {
        this.aJf = sFGUID;
    }

    public int zS() {
        return this.aJg;
    }

    public void ep(int n2) {
        this.aJg = n2;
    }

    public int oN() {
        return this.Vs;
    }

    public void co(int n2) {
        this.Vs = n2;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public String toString() {
        return "SFReportSensorInfo: ObjectGUID=" + this.bT + " ReportSensorGUID=" + this.aJe + " Position" + this.Position;
    }
}

