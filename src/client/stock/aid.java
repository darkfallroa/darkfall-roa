// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

class aid {
    SFVector3 Position;
    int ResourceType;
    String DisplayName;
    String dno;
    int dnp;
    double dnq;
    int qzf;
    double Duration;
    double dnr;

    public aid(aib aib2, SFVector3 sFVector3, int n, String string, String string2, int n2, double d, int n3, double d2, double d3) {
        this.ResourceType = n;
        this.DisplayName = string;
        this.dno = string2;
        this.dnp = n2;
        this.dnq = d;
        this.qzf = n3;
        this.Duration = d2;
        if (sFVector3 != null) {
            this.Position = new SFVector3(sFVector3);
        }
        this.dnr = d3;
    }
}

