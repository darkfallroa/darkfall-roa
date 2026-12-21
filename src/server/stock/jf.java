// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jf
extends all {
    public SFGUID GUID = null;
    public int ResourceType = 0;
    public int jW = 0;
    public float oM = 0.0f;
    public float oN = 0.0f;

    public jf() {
        super(25);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        jf jf2 = (jf)enm2;
        jf2.GUID = this.GUID;
        jf2.ResourceType = this.ResourceType;
        jf2.jW = this.jW;
        jf2.oM = this.oM;
        jf2.oN = this.oN;
    }
}

