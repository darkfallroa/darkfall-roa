// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class int {
    private double iZF = 60.0;
    private SFGUID cQS;
    private SFVector3 Position;
    private int ResourceType;
    private String DisplayName;
    private double Duration;
    private double amg;
    private StringBuffer blq = new StringBuffer();
    private int[] bls = new int[3];
    private boolean iZG = false;
    private boolean iZH = true;
    private boolean iZI = false;
    private boolean iZJ = true;

    public int(SFGUID sFGUID, SFVector3 sFVector3, int n2, String string, double d2, double d3, double d4) {
        this.ResourceType = n2;
        this.DisplayName = string;
        this.Duration = d2;
        this.Position = sFVector3;
        this.amg = d3;
        this.cQS = sFGUID;
        this.iZI = true;
        this.F(d4);
    }

    public boolean F(double d2) {
        if (this.iZG) {
            return false;
        }
        double d3 = this.Duration - (d2 - this.amg);
        int n2 = SFGameTime.getNumberOfHours(d3);
        int n3 = SFGameTime.getNumberOfMinutes(d3 -= (double)n2 * 3600.0);
        int n4 = (int)(d3 -= (double)n3 * 60.0);
        if (n2 <= 0 && n3 <= 0 && n4 <= 0) {
            this.iZG = true;
            return false;
        }
        this.bls[0] = n2;
        this.bls[1] = n3;
        this.bls[2] = n4;
        if (this.iZF != 1.0 && this.bls[0] == 0 && this.bls[1] == 0) {
            this.iZF = 1.0;
        }
        this.iZI = this.bls[1] == 0 || this.iZJ || this.bls[2] == 0;
        if (this.iZJ) {
            this.iZJ = false;
        }
        return true;
    }

    public String bHC() {
        if (this.iZG) {
            return this.DisplayName;
        }
        this.blq.setLength(0);
        this.blq.append(this.DisplayName + "[");
        if (this.iZF == 60.0) {
            if (this.bls[0] < 10) {
                this.blq.append("0" + this.bls[0]);
            } else {
                this.blq.append(this.bls[0]);
            }
            if (this.bls[1] < 10) {
                this.blq.append(":0" + this.bls[1]);
            } else {
                this.blq.append(":" + this.bls[1]);
            }
        } else if (this.iZF == 1.0) {
            if (this.bls[2] < 10) {
                this.blq.append("0" + this.bls[2]);
            } else {
                this.blq.append(this.bls[2]);
            }
        }
        this.blq.append("]");
        return this.blq.toString();
    }

    public SFGUID bHD() {
        return this.cQS;
    }

    public int br() {
        return this.ResourceType;
    }

    public String getDisplayName() {
        return this.DisplayName;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public double bHE() {
        return this.amg;
    }

    public boolean bHF() {
        return this.iZG;
    }

    public boolean bHG() {
        return this.iZH;
    }

    public void ml(boolean bl2) {
        this.iZH = bl2;
    }

    public double bHH() {
        return this.iZF;
    }

    public boolean bHI() {
        return this.iZI;
    }
}

