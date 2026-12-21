// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class mua
extends mtz {
    public SFGUID eer = null;
    public SFGUID saj = null;
    public SFVector3 Position = null;
    public SFVector3 SourcePosition = null;
    public int bngz = -1;
    public int ResourceType = 0;
    public boolean bnha = false;
    public boolean bnhb = false;
    public float bnhc;

    mua() {
        this.bmzb = 6145;
    }

    public SFGUID bsf() {
        return this.eer;
    }

    public void ahm(SFGUID sFGUID) {
        this.eer = sFGUID;
    }

    public SFGUID hlg() {
        return this.saj;
    }

    public void axp(SFGUID sFGUID) {
        this.saj = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 fuv() {
        return this.SourcePosition;
    }

    public void adl(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public int rpz() {
        return this.bngz;
    }

    public void dut(int n) {
        this.bngz = n;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public void aai(int n) {
        this.ResourceType = n;
    }

    public boolean rqa() {
        return this.bnha;
    }

    public void bod(boolean bl) {
        this.bnha = bl;
    }

    public boolean rqb() {
        return this.bnhb;
    }

    public void boe(boolean bl) {
        this.bnhb = bl;
    }
}

