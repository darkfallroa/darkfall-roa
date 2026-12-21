// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gpo
extends all {
    public SFGUID GUID = null;
    public SFGUID Mc = null;
    public SFGUID dFL = null;
    public int ResourceType = 0;
    public int ka = 0;
    public int jW = 0;
    public float oN = 0.0f;
    public int cRt = -1;
    public int cRs = -1;
    public boolean cRu = false;

    public gpo() {
        super(24);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" GUID=");
        stringBuilder.append(this.GUID);
        stringBuilder.append(" ResourceName='");
        stringBuilder.append(hsj.bvJ().getName(this.ResourceType));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        gpo gpo2 = (gpo)enm2;
        gpo2.GUID = this.GUID;
        gpo2.Mc = this.Mc;
        gpo2.dFL = this.dFL;
        gpo2.ResourceType = this.ResourceType;
        gpo2.ka = this.ka;
        gpo2.jW = this.jW;
        gpo2.oN = this.oN;
        gpo2.cRt = this.cRt;
        gpo2.cRs = this.cRs;
        gpo2.cRu = this.cRu;
    }
}

