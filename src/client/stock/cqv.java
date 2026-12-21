// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class cqv {
    private SFMeshObjectConstants$MeshTypes pld = null;
    private SFGUID GUID = null;
    private String FileName = null;
    private SFVector3 Position = null;
    private nir Rotation = null;
    private SFColorRGBA quz = null;
    private String oia = null;
    private boolean WorldbuilderSaveable = false;

    public SFMeshObjectConstants$MeshTypes gat() {
        return this.pld;
    }

    public void aae(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        this.pld = sFMeshObjectConstants$MeshTypes;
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

    public nir getRotation() {
        return this.Rotation;
    }

    public void setRotation(nir nir2) {
        this.Rotation = nir2;
    }

    public SFColorRGBA gvs() {
        return this.quz;
    }

    public void aak(SFColorRGBA sFColorRGBA) {
        this.quz = sFColorRGBA;
    }

    public String gtz() {
        return this.oia;
    }

    public void setShaderName(String string) {
        this.oia = string;
    }

    public boolean isWorldbuilderSaveable() {
        return this.WorldbuilderSaveable;
    }

    public void setWorldbuilderSaveable(boolean bl) {
        this.WorldbuilderSaveable = bl;
    }

    public cqv gvt() {
        cqv cqv2 = new cqv();
        cqv2.aae(this.pld);
        cqv2.setFileName(this.FileName);
        if (this.quz != null) {
            cqv2.aak(new SFColorRGBA(this.quz));
        }
        if (this.oia != null) {
            cqv2.setShaderName(this.oia);
        }
        return cqv2;
    }
}

