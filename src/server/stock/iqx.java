// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class iqx
extends jjp
implements hbm {
    private boolean jec = false;
    private int bu = -1;
    private SFGUID acQ = null;
    private SFVector3 Position = null;
    private SFVector3 Rotation = null;
    private boolean jed = false;
    private SFGUID jee = null;
    private boolean hrM;
    private boolean ServerObject = true;
    private SFGUID cWf;
    private boolean jef = true;
    private SFMeshObjectConstants$MeshTypes ckE = null;

    iqx() {
        super(11521);
    }

    iqx(int n2) {
        super(n2);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public SFGUID rF() {
        return this.acQ;
    }

    public void aH(SFGUID sFGUID) {
        this.acQ = sFGUID;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
    }

    public SFVector3 getRotation() {
        return this.Rotation;
    }

    public void setRotation(SFVector3 sFVector3) {
        this.Rotation = sFVector3;
    }

    public boolean bIn() {
        return this.jed;
    }

    public void mo(boolean bl2) {
        this.jed = bl2;
    }

    public SFGUID bIo() {
        return this.jee;
    }

    public void kh(SFGUID sFGUID) {
        this.jee = sFGUID;
    }

    public boolean bfw() {
        return this.hrM;
    }

    public void kr(boolean bl2) {
        this.hrM = bl2;
    }

    public boolean isServerObject() {
        return this.ServerObject;
    }

    public void setServerObject(boolean bl2) {
        this.ServerObject = bl2;
    }

    public SFGUID bIp() {
        return this.cWf;
    }

    public void ip(SFGUID sFGUID) {
        this.cWf = sFGUID;
    }

    public boolean bIq() {
        return this.jef;
    }

    public void mp(boolean bl2) {
        this.jef = bl2;
    }

    public SFMeshObjectConstants$MeshTypes Jq() {
        return this.ckE;
    }

    public void d(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        this.ckE = sFMeshObjectConstants$MeshTypes;
    }

    public boolean bIr() {
        return this.jec;
    }

    public void mq(boolean bl2) {
        this.jec = bl2;
    }
}

