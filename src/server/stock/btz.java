// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class btz
extends lnv {
    public static final int cQQ = 0;
    public static final int cQR = 1;
    public SFVector3 Position = null;
    public int ResourceType = -1;
    public String DisplayName = null;
    public double amg = -1.0;
    public double Duration = -1.0;
    public int bxp = -1;
    public SFGUID cQS;

    btz() {
        super(11099);
    }

    public btz Ws() {
        btz btz2 = new btz();
        if (this.Position != null) {
            btz2.Position = new SFVector3(this.Position);
        }
        btz2.ResourceType = this.ResourceType;
        btz2.DisplayName = this.DisplayName;
        btz2.amg = this.amg;
        btz2.Duration = this.Duration;
        btz2.bxp = this.bxp;
        btz2.cQS = this.cQS;
        btz2.l(this.cC());
        btz2.hD(this.alC());
        return btz2;
    }
}

