// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ecr
extends om {
    private SFGUID bT = null;
    private SFGUID eQ = null;
    private SFVector3 Position = null;
    private SFVector3 SourcePosition = null;
    private SFVector3 Vt = null;
    private SFVector3 feN = null;
    private int aKP = 0;
    private int ResourceType = 0;
    private boolean aKQ = false;
    private boolean aKR = false;
    public float aKS;

    ecr() {
        this.fdI = 6146;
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

    public SFVector3 getVelocity() {
        return this.Vt;
    }

    public void setVelocity(SFVector3 sFVector3) {
        this.Vt = sFVector3;
    }

    public SFVector3 aAB() {
        return this.feN;
    }

    public void aF(SFVector3 sFVector3) {
        this.feN = sFVector3;
    }
}

