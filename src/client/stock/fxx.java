// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fxx
extends fya
implements ekp {
    private boolean aimp = false;
    private int nhn = -1;
    private SFGUID aimq = null;
    private SFVector3 Position = null;
    private SFVector3 Rotation = null;
    private boolean aimr = false;
    private SFGUID aims = null;
    private boolean aimt;
    private boolean ServerObject = true;
    private SFGUID aagg;
    private boolean aimu = true;
    private SFMeshObjectConstants$MeshTypes pld = null;

    fxx() {
        super(11521);
    }

    fxx(int n) {
        super(n);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }

    public SFGUID leu() {
        return this.aimq;
    }

    public void bhv(SFGUID sFGUID) {
        this.aimq = sFGUID;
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

    public boolean lev() {
        return this.aimr;
    }

    public void axg(boolean bl) {
        this.aimr = bl;
    }

    public SFGUID lew() {
        return this.aims;
    }

    public void bhw(SFGUID sFGUID) {
        this.aims = sFGUID;
    }

    public boolean lex() {
        return this.aimt;
    }

    public void axh(boolean bl) {
        this.aimt = bl;
    }

    public boolean ano() {
        return this.ServerObject;
    }

    public void ams(boolean bl) {
        this.ServerObject = bl;
    }

    public SFGUID ley() {
        return this.aagg;
    }

    public void bem(SFGUID sFGUID) {
        this.aagg = sFGUID;
    }

    public boolean lez() {
        return this.aimu;
    }

    public void axi(boolean bl) {
        this.aimu = bl;
    }

    public SFMeshObjectConstants$MeshTypes gat() {
        return this.pld;
    }

    public void aae(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        this.pld = sFMeshObjectConstants$MeshTypes;
    }

    public boolean lfa() {
        return this.aimp;
    }

    public void axj(boolean bl) {
        this.aimp = bl;
    }
}

