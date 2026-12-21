// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class atp
extends atj {
    public SFGUID GUID = null;
    public int ResourceType = 0;
    public int gjm = 0;
    public float gpi = 0.0f;
    public float god = 0.0f;
    public String Skin = null;

    public atp() {
        super(25);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        atp atp2 = (atp)asq2;
        atp2.GUID = this.GUID;
        atp2.ResourceType = this.ResourceType;
        atp2.gjm = this.gjm;
        atp2.gpi = this.gpi;
        atp2.god = this.god;
        atp2.Skin = this.Skin;
    }
}

