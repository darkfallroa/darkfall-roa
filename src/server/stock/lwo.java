// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class lwo
extends gky {
    private SFVector3 lzS;
    private float efi;
    private SFGUID aHs;
    private String ezd;
    private SFAINavMeshGenerator$SFAINavMeshType MT;

    lwo() {
        super(4122);
    }

    public String ayH() {
        return this.ezd;
    }

    public SFAINavMeshGenerator$SFAINavMeshType ayI() {
        return this.MT;
    }

    public SFGUID ayM() {
        return this.aHs;
    }

    public SFVector3 crD() {
        return this.lzS;
    }

    public float alc() {
        return this.efi;
    }

    public void hI(String string) {
        this.ezd = string;
    }

    public void b(SFAINavMeshGenerator$SFAINavMeshType sFAINavMeshGenerator$SFAINavMeshType) {
        this.MT = sFAINavMeshGenerator$SFAINavMeshType;
    }

    public void fQ(SFGUID sFGUID) {
        this.aHs = sFGUID;
    }

    public void dg(SFVector3 sFVector3) {
        this.lzS = sFVector3;
    }

    public void en(float f2) {
        this.efi = f2;
    }
}

