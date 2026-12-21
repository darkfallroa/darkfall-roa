// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class fan
extends all {
    public int ID = 0;
    public String bD = null;
    public int ResourceType = 0;
    public SFVector3 Position = null;
    public boolean dCB = false;

    public fan() {
        super(2);
    }

    @Override
    protected void a(enm enm2) {
        super.a(enm2);
        fan fan2 = (fan)enm2;
        fan2.ID = this.ID;
        fan2.bD = this.bD;
        fan2.ResourceType = this.ResourceType;
        fan2.Position = new SFVector3(this.Position.x, this.Position.y, this.Position.z);
        fan2.dCB = this.dCB;
    }
}

