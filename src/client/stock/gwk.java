// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gwk
extends gxv {
    public static final int ajzn = 0;
    public static final int ajzo = 1;
    public SFVector3 Position = null;
    public int ResourceType = -1;
    public String DisplayName = null;
    public String dno = null;
    public int dnp = -1;
    public double dnq = -1.0;
    public double dnr = -1.0;
    public double Duration = -1.0;
    public int ajwp = -1;
    public SFGUID pjv;
    public int qzf = -1;

    gwk() {
        super(11099);
    }

    public gwk loo() {
        gwk gwk2 = new gwk();
        if (this.Position != null) {
            gwk2.Position = new SFVector3(this.Position);
        }
        gwk2.ResourceType = this.ResourceType;
        gwk2.DisplayName = this.DisplayName;
        gwk2.dno = this.dno;
        gwk2.dnp = this.dnp;
        gwk2.dnq = this.dnq;
        gwk2.dnr = this.dnr;
        gwk2.Duration = this.Duration;
        gwk2.ajwp = this.ajwp;
        gwk2.pjv = this.pjv;
        gwk2.qzf = this.qzf;
        gwk2.aal(this.aej());
        gwk2.bfa(this.ess());
        return gwk2;
    }
}

