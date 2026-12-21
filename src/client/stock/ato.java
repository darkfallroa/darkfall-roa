// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class ato
extends atj {
    public SFGUID GUID = null;
    public SFGUID gpb = null;
    public SFGUID gpc = null;
    public int ResourceType = 0;
    public int gpd = 0;
    public int gjm = 0;
    public float god = 0.0f;
    public int gpe = -1;
    public int gpf = -1;
    public int gpg = -1;
    public boolean gph = false;

    public ato() {
        super(24);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceName='");
        stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        ato ato2 = (ato)asq2;
        ato2.GUID = this.GUID;
        ato2.gpb = this.gpb;
        ato2.gpc = this.gpc;
        ato2.ResourceType = this.ResourceType;
        ato2.gpd = this.gpd;
        ato2.gjm = this.gjm;
        ato2.god = this.god;
        ato2.gpe = this.gpe;
        ato2.gpg = this.gpg;
        ato2.gph = this.gph;
    }
}

