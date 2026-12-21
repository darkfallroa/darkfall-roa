// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aix
extends esw
implements lct {
    private igg ed = null;
    cs aCb = null;
    private SFGUID aCc = null;
    private int[] aCd = new int[255];
    int State = 65539;
    float MaxVelocity = 0.0f;
    int aCe = 0;

    @Override
    public void initialize() {
        avq avq2 = new avq(false);
        this.ed = (igg)avq2.a("dwarf_f.xml", SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        if (this.ed == null) {
            return;
        }
        this.ed.setGUID(this.MessageDelegator.DT());
        this.ed.setPosition(act.agL.createCopy());
        this.ed.setRotation(new jei());
        this.MessageDelegator.a(this.ed);
        this.aCb = new cs();
        this.aCb.a(this.ed);
        this.aCb.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.aCb);
        hnx hnx2 = (hnx)this.MessageDelegator.ef(2052);
        hnx2.isX = 7195;
        hnx2.ada = this.GUID;
        hnx2.anu = bvd.cyr;
        hnx2.wp = bvd.cWY;
        hnx2.bT = this.ed.getGUID();
        hnx2.fe = 2040030;
        hnx2.vo = 0.3f;
        hnx2.itc = 0.5f;
        hnx2.itd = 3.5f;
        hnx2.isY = false;
        hnx2.Active = true;
        hnx2.wq = new SFVector3(0.0f, 1.5f, 0.0f);
        this.MessageDelegator.a(hnx2);
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.awP = true;
        kzf2.ada = this.GUID;
        kzf2.kQO = 6145;
        kzf2.elU = 1.1E-4f;
        kzf2.elV = 1.1E-4f;
        kzf2.bT = this.GUID;
        kzf2.V = true;
        this.MessageDelegator.a(kzf2);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.azW() == 5376 && this.aCc == null) {
            this.aCc = sFResponseBase.Jr();
            igp igp2 = (igp)this.MessageDelegator.ef(3329);
            igp2.Cn(8);
            igp2.ey(false);
            igp2.i(this.GUID);
            igp2.c(this.ed.Jr());
            igp2.jV(this.aCc);
            this.MessageDelegator.a(igp2);
        }
    }

    @Override
    public void cleanUp() {
        if (this.ed != null) {
            this.MessageDelegator.bv(this.aCb.getGUID());
            this.aCb = null;
            jwh jwh2 = (jwh)this.MessageDelegator.ef(2057);
            jwh2.FW(2);
            jwh2.ba(bvd.cyr);
            jwh2.fg(bvd.cWY);
            jwh2.i(this.GUID);
            this.MessageDelegator.a(jwh2);
            kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
            kzf2.awP = false;
            kzf2.ada = this.GUID;
            kzf2.kQO = 2;
            kzf2.bT = this.aCc;
            this.MessageDelegator.a(jwh2);
            this.MessageDelegator.bv(this.ed.getGUID());
            this.ed = null;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        SFVector3 sFVector3;
        kof kof2;
        if (this.ed != null && (kof2 = this.MessageDelegator.aKm().bkz().br(bvd.cyr)) != null) {
            gqz gqz2 = (gqz)kof2;
            sFVector3 = gqz2.getRotation().bPb();
            this.ed.x(new SFVector3(0.0f, sFVector3.y + 3.14f, 0.0f));
        }
        int n2 = 65539;
        float f2 = 0.0f;
        sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        if (this.aCd[17] == 1) {
            sFVector3.add(new SFVector3(0.0f, 0.0f, -1.0f));
            n2 = 0x10000E;
            f2 = 3.7f;
            if (this.aCd[42] == 1) {
                n2 = 0x100190;
                f2 = 5.5f;
            }
        }
        if (this.aCd[30] == 1) {
            sFVector3.add(new SFVector3(1.0f, 0.0f, 0.0f));
            n2 = 0x100011;
            f2 = 2.8f;
        }
        if (this.aCd[32] == 1) {
            sFVector3.add(new SFVector3(-1.0f, 0.0f, 0.0f));
            n2 = 0x100010;
            f2 = 2.8f;
        }
        if (this.aCd[31] == 1) {
            sFVector3.add(new SFVector3(0.0f, 0.0f, 1.0f));
            n2 = 983050;
            f2 = 2.5f;
        }
        if (this.aCd[17] == 1 && this.aCd[30] == 1) {
            n2 = 0x100012;
        }
        if (this.aCd[17] == 1 && this.aCd[32] == 1) {
            n2 = 0x10000F;
        }
        if (this.aCd[31] == 1 && this.aCd[30] == 1) {
            n2 = 983051;
        }
        if (this.aCd[31] == 1 && this.aCd[32] == 1) {
            n2 = 983049;
        }
        if (this.aCd[57] == 1 && this.aCe == 0) {
            n2 = 196793;
            this.wY();
        } else if (!sFVector3.isZero()) {
            this.z(sFVector3);
        }
        if (this.MaxVelocity != f2) {
            this.MaxVelocity = f2;
            igp igp2 = (igp)this.MessageDelegator.ef(3329);
            igp2.iQR = 2;
            igp2.ada = this.GUID;
            igp2.bT = this.ed.getGUID();
            igp2.iQS = this.MaxVelocity;
            this.MessageDelegator.a(igp2);
        }
        if (n2 != this.State) {
            this.State = n2;
            this.dY(this.State);
        }
        this.aCe = this.aCd[57];
    }

    public void dY(int n2) {
        jgp jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, this.ed.getGUID());
        jgp2.jzv = n2;
        this.MessageDelegator.w(jgp2);
    }

    public boolean a(cms cms2) {
        ffh[] ffhArray = cms2.ahy();
        ffh ffh22 = null;
        int n2 = 0;
        for (ffh ffh22 : ffhArray) {
            if (ffh22 == null) {
                dkh.c(4, "spenefett.gamelogic.darkfall.logicobject.worldbuilder.SFWorldbuilderLogic", "handleKeyInput() : Got a NULL keyEvent!");
                return false;
            }
            n2 = ffh22.getScanCode();
            if (n2 < 0 || n2 > 255) continue;
            if (ffh22.aOm()) {
                this.aCd[n2] = 1;
            }
            if (!ffh22.aOl()) continue;
            this.aCd[n2] = 0;
        }
        return this.aCd[87] != 1 || this.aCd[29] != 1 && this.aCd[157] != 1;
    }

    public void wY() {
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.awP = false;
        kzf2.ada = this.GUID;
        kzf2.bT = this.aCc;
        kzf2.kQO = 16;
        kzf2.amE = true;
        this.MessageDelegator.a(kzf2);
    }

    void z(SFVector3 sFVector3) {
        kzf kzf2 = (kzf)this.MessageDelegator.ef(3333);
        kzf2.awP = false;
        kzf2.ada = this.GUID;
        kzf2.bT = this.aCc;
        kzf2.kQO = 8;
        kzf2.kQP = sFVector3;
        this.MessageDelegator.a(kzf2);
    }
}

