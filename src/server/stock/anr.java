// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class anr
extends om {
    public SFGUID bT = null;
    public SFGUID eQ = null;
    public SFVector3 Position = null;
    public SFVector3 SourcePosition = null;
    public int aKP = -1;
    public int ResourceType = 0;
    public boolean aKQ = false;
    public boolean aKR = false;
    public float aKS;

    anr() {
        this.fdI = 6145;
    }

    public SFGUID aj() {
        return this.bT;
    }

    public void c(SFGUID sFGUID) {
        this.bT = sFGUID;
    }

    public SFGUID bR() {
        return this.eQ;
    }

    public void j(SFGUID sFGUID) {
        this.eQ = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getSourcePosition() {
        return this.SourcePosition;
    }

    public void setSourcePosition(SFVector3 sFVector3) {
        this.SourcePosition = sFVector3;
    }

    public int Aq() {
        return this.aKP;
    }

    public void eA(int n2) {
        this.aKP = n2;
    }

    public int br() {
        return this.ResourceType;
    }

    public void S(int n2) {
        this.ResourceType = n2;
    }

    public boolean Ar() {
        return this.aKQ;
    }

    public void bn(boolean bl2) {
        this.aKQ = bl2;
    }

    public boolean As() {
        return this.aKR;
    }

    public void bo(boolean bl2) {
        this.aKR = bl2;
    }
}

