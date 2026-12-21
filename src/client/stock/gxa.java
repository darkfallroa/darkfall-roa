// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class gxa
extends gxv {
    public static final int akal = 0;
    public static final int akam = 1;
    public SFGUID yvw;
    public SFVector3 aggx;
    public SFVector3[] akan;
    public int ResourceType;
    public String DisplayName;
    public int ajwp = 0;

    gxa() {
        super(11118);
    }

    public gxa lor() {
        gxa gxa2 = new gxa();
        if (this.aggx != null) {
            gxa2.aggx = this.aggx;
        }
        gxa2.yvw = this.yvw;
        gxa2.akan = this.akan;
        gxa2.ResourceType = this.ResourceType;
        gxa2.DisplayName = this.DisplayName;
        gxa2.ajwp = this.ajwp;
        return gxa2;
    }
}

