// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class ljh {
    private SFMeshObjectConstants$MeshTypes ckE = null;
    private SFGUID GUID = null;
    private String FileName = null;
    private SFVector3 Position = null;
    private jei Rotation = null;
    private SFColorRGBA cpf = null;
    private String Hj = null;
    private boolean WorldbuilderSaveable = false;

    public SFMeshObjectConstants$MeshTypes Jq() {
        return this.ckE;
    }

    public void d(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        this.ckE = sFMeshObjectConstants$MeshTypes;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public String getFileName() {
        return this.FileName;
    }

    public void setFileName(String string) {
        this.FileName = string;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public jei getRotation() {
        return this.Rotation;
    }

    public void setRotation(jei jei2) {
        this.Rotation = jei2;
    }

    public SFColorRGBA LA() {
        return this.cpf;
    }

    public void p(SFColorRGBA sFColorRGBA) {
        this.cpf = sFColorRGBA;
    }

    public String kG() {
        return this.Hj;
    }

    public void setShaderName(String string) {
        this.Hj = string;
    }

    public boolean isWorldbuilderSaveable() {
        return this.WorldbuilderSaveable;
    }

    public void setWorldbuilderSaveable(boolean bl2) {
        this.WorldbuilderSaveable = bl2;
    }

    public ljh cmD() {
        ljh ljh2 = new ljh();
        ljh2.d(this.ckE);
        ljh2.setFileName(this.FileName);
        if (this.cpf != null) {
            ljh2.p(new SFColorRGBA(this.cpf));
        }
        if (this.Hj != null) {
            ljh2.setShaderName(this.Hj);
        }
        return ljh2;
    }
}

