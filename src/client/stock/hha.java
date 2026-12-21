// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hha
extends hge {
    private SFVector3 akva;
    private float aacd;
    private SFGUID ivp;
    private String ixp;
    private SFAINavMeshGenerator$SFAINavMeshType ixq;

    hha() {
        super(4122);
    }

    public String dib() {
        return this.ixp;
    }

    public SFAINavMeshGenerator$SFAINavMeshType dic() {
        return this.ixq;
    }

    public SFGUID dil() {
        return this.ivp;
    }

    public SFVector3 lvq() {
        return this.akva;
    }

    public float jzl() {
        return this.aacd;
    }

    public void ahj(String string) {
        this.ixp = string;
    }

    public void aaa(SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType) {
        this.ixq = sFAINavMeshGenerator$SFAINavMeshType;
    }

    public void ajs(SFGUID sFGUID) {
        this.ivp = sFGUID;
    }

    public void ahp(SFVector3 sFVector3) {
        this.akva = sFVector3;
    }

    public void arg(float f) {
        this.aacd = f;
    }
}

