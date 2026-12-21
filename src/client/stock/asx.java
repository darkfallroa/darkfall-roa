// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class asx
extends atj {
    public int ID = 0;
    public String gnq = null;
    public int ResourceType = 0;
    public int aigi = 0;
    public SFVector3 Position = null;
    public boolean gnr = false;

    public asx() {
        super(2);
    }

    @Override
    protected void aab(asq asq2) {
        super.aab(asq2);
        asx asx2 = (asx)asq2;
        asx2.ID = this.ID;
        asx2.gnq = this.gnq;
        asx2.ResourceType = this.ResourceType;
        asx2.Position = new SFVector3(this.Position.x, this.Position.y, this.Position.z);
        asx2.gnr = this.gnr;
    }
}

