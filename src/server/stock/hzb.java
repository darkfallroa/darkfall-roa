// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hzb
extends ww {
    private int iGA = -1;
    private int iGB = 0;
    private float[] iGC = null;
    private float[] iGD = null;
    private boolean[] iGE = null;
    private SFGUID[] iGF = null;
    private String[] aOm = null;
    private String[] iGG = null;
    private SFVector3[] aOl = null;
    private SFGUID[] iGH = null;
    private String[] iGI = null;
    private int[] iGJ = null;
    private int[] iGK = null;

    protected hzb(String string, SFGUID sFGUID, SFGUID sFGUID2) {
        super(string, sFGUID, sFGUID2);
    }

    public SFGUID[] bzC() {
        return this.iGF;
    }

    public String[] bzD() {
        return this.aOm;
    }

    public void Bt(int n2) {
        this.iGA = n2;
    }

    public int bzE() {
        return this.iGA;
    }

    public void c(iiy iiy2) {
        this.Name = iiy2.oP();
    }

    public void c(hms hms2) {
        this.iGC = hms2.ipA == 0 ? new float[]{} : hms2.ipv;
        this.iGD = hms2.ipA == 0 ? new float[]{} : hms2.ipw;
        this.iGE = hms2.ipA == 0 ? new boolean[]{} : hms2.ipz;
        this.iGF = hms2.ipA == 0 ? new SFGUID[]{} : hms2.fGE;
        this.aOm = hms2.ipA == 0 ? new String[]{} : hms2.fGF;
        this.aOl = hms2.ipA == 0 ? new SFVector3[]{} : hms2.fGG;
        this.iGG = hms2.ipA == 0 ? new String[]{} : hms2.ipu;
        this.iGH = new SFGUID[hms2.ipA];
        this.iGI = new String[hms2.ipA];
        this.iGJ = new int[hms2.ipA];
        this.iGK = new int[hms2.ipA];
        if (hms2.ipA == 0) {
            this.VA = true;
        }
    }

    public void c(dpf dpf2) {
        if (this.iGH == null) {
            return;
        }
        if (this.iGH[dpf2.ac()] == null) {
            this.iGH[dpf2.ac()] = dpf2.eyG;
            if (dpf2.eyG == null) {
                ++this.iGB;
                if (this.iGB == this.iGI.length) {
                    this.VA = true;
                }
            }
        }
    }

    public void e(aem aem2) {
        if (this.iGI == null) {
            return;
        }
        if (this.iGI[aem2.ac()] == null) {
            this.iGI[aem2.ac()] = igs.U(aem2.us(), aem2.ut());
            this.iGJ[aem2.ac()] = aem2.uw();
            this.iGK[aem2.ac()] = aem2.uy();
            ++this.iGB;
            if (this.iGB == this.iGI.length) {
                this.VA = true;
            }
        }
    }

    @Override
    public String[] oQ() {
        String string = "";
        for (int i2 = 0; i2 < 50; ++i2) {
            string = string + "=";
        }
        String[] stringArray = new String[this.isComplete() ? 4 + 5 * this.aOm.length : 4];
        if (this.VA) {
            int n2 = 0;
            stringArray[n2++] = string;
            stringArray[n2++] = "Clan Holdings Information for '" + this.Name + "':";
            stringArray[n2++] = "Total number of held cities " + this.aOm.length;
            for (int i3 = 0; i3 < this.aOm.length; ++i3) {
                stringArray[n2++] = "CITY: " + this.aOm[i3];
                stringArray[n2++] = " - Mayor: " + (this.iGI[i3] == null ? "No City Mayor!" : this.iGI[i3] + " {" + igs.Cy(this.iGK[i3]) + " " + igs.Cq(this.iGJ[i3]) + "}");
                stringArray[n2++] = " - Position: " + hip.ce(this.aOl[i3]) + " {Tile: " + this.iGG[i3] + "}";
                stringArray[n2++] = " - Power: " + this.iGD[i3] + " {Max: " + this.iGC[i3] + "}";
                stringArray[n2++] = " - Vulnerable: " + (this.iGE[i3] ? "Yes" : "No");
            }
            stringArray[n2++] = string;
        } else {
            stringArray[0] = string;
            stringArray[1] = "Clan Holdings Information for '" + this.Name + "':";
            stringArray[2] = "*Holdings Unknown*";
            stringArray[3] = string;
        }
        return stringArray;
    }

    @Override
    public String toString() {
        return "Clan Holdings Values for '" + this.Name + "' - " + super.toString();
    }
}

