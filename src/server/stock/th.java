// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class th
extends ieb {
    private SFVector3 ve = null;
    private jei vf = null;
    private SFGUID eQ = null;
    private SFGUID vc = null;
    private SFGUID vd = null;
    private boolean QS = false;
    private SFGUID RelationGUID = null;
    private SFGUID vg = null;
    private SFGUID vh = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.QS && this.bu() != null && this.bu().isReadyToRun()) {
            this.iX();
            this.jc();
            this.QS = true;
        }
    }

    private void iX() {
        if (!this.bu().isReadyToRun()) {
            assert (false);
            return;
        }
        if (this.iU() == null) {
            assert (false);
            return;
        }
        if (this.bu().Jr() == null) {
            assert (false);
            return;
        }
        lcu lcu2 = (lcu)this.MessageDelegator.ef(782);
        lcu2.DeltaPos = this.iV();
        lcu2.DeltaRot = this.iW();
        lcu2.amv = this.iU();
        lcu2.amw = this.bu().Jr();
        lcu2.ada = this.getGUID();
        lcu2.V = true;
        lcu2.awP = true;
        lcu2.RelationGUID = this.iU();
        lcu2.dIO = 64;
        this.vg = lcu2.getGUID();
        this.MessageDelegator.a(lcu2);
    }

    public void c(mq mq2) {
        jei jei2 = mq2.jJ();
        SFVector3 sFVector3 = jei2.cx(this.iV());
        sFVector3.add(mq2.jH());
        jei jei3 = new jei(this.iW());
        jei3.P(jei2);
        this.bu().Q(sFVector3);
        this.bu().m(jei3);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 768: {
                if (sFResponseBase.gJ().equals(this.vg)) {
                    gbx gbx2 = (gbx)sFResponseBase;
                    if (gbx2.getResult() != 0) {
                        assert (false);
                        return;
                    }
                    this.RelationGUID = gbx2.Jr();
                    this.iZ();
                    break;
                }
                super.receiveResponse(sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void iZ() {
        assert (this.vh == null);
        this.L(this.MessageDelegator.DT());
        kgi kgi2 = (kgi)this.MessageDelegator.a(775, this.getGUID(), bvd.cVY);
        kgi2.bh(this.jw());
        kgi2.bi(this.bu().getGUID());
        kgi2.b(false);
        kgi2.E(true);
        kgi2.sA(65);
        kgi2.setCollider(true);
        kgi2.RelationType = 1282;
        kgi2.setDeltaPos(this.iV());
        kgi2.setDeltaRot(this.iW());
        kgi2.G(this.jx());
        this.MessageDelegator.w(kgi2);
    }

    private void jc() {
        this.H(this.bu().getGUID());
    }

    private void H(SFGUID sFGUID) {
        if (sFGUID == null) {
            dkh.c(5, this.getClass().getName(), "stopPositionalUpdates(): MeshObjectGUID is null");
            return;
        }
        SFGUID sFGUID2 = bvd.i(bvd.cVY, sFGUID.getNodeID());
        int[] nArray = new int[]{2, 3, 5};
        lcv lcv2 = (lcv)this.MessageDelegator.a(21249, this.getGUID(), sFGUID2);
        lcv2.RV = 2;
        lcv2.bT = sFGUID;
        lcv2.kVe = nArray;
        this.MessageDelegator.w(lcv2);
    }

    public void iY() {
        if (this.bu() == null) {
            dkh.c(5, this.getClass().getName(), "removeServerPositionalRelation() MeshObject == NULL.");
            return;
        }
        if (!this.bu().isReadyToRun()) {
            dkh.c(5, this.getClass().getName(), "removeServerPositionalRelation() MeshObject is not ready to run.");
            return;
        }
        if (this.jh() == null) {
            dkh.c(5, this.getClass().getName(), "removeServerPositionalRelation() Relation GUID == NULL.");
            return;
        }
        clc clc2 = (clc)this.MessageDelegator.ef(778);
        clc2.DeltaPos = this.iV();
        clc2.DeltaRot = this.iW();
        clc2.amv = this.iU();
        clc2.amw = this.bu().Jr();
        clc2.ada = this.getGUID();
        clc2.V = false;
        clc2.awP = false;
        clc2.jse = false;
        clc2.RelationGUID = this.jh();
        clc2.dIO = 1;
        this.MessageDelegator.a(clc2);
        this.ja();
    }

    private void ja() {
        bvf bvf2 = (bvf)this.MessageDelegator.a(770, this.getGUID(), bvd.cVY);
        bvf2.RelationType = 1282;
        bvf2.RelationGUID = this.jx();
        this.MessageDelegator.w(bvf2);
        this.L(null);
    }

    public SFVector3 iV() {
        return this.ve;
    }

    public void m(SFVector3 sFVector3) {
        this.ve = sFVector3;
    }

    public jei iW() {
        return this.vf;
    }

    public void a(jei jei2) {
        this.vf = jei2;
    }

    public SFGUID bR() {
        return this.eQ;
    }

    public void j(SFGUID sFGUID) {
        this.eQ = sFGUID;
    }

    public SFGUID jw() {
        return this.vc;
    }

    public void K(SFGUID sFGUID) {
        this.vc = sFGUID;
    }

    public SFGUID iU() {
        return this.vd;
    }

    public void F(SFGUID sFGUID) {
        this.vd = sFGUID;
    }

    public SFGUID jh() {
        return this.RelationGUID;
    }

    public void G(SFGUID sFGUID) {
        this.RelationGUID = sFGUID;
    }

    public SFGUID nk() {
        return this.vg;
    }

    public void Z(SFGUID sFGUID) {
        this.vg = sFGUID;
    }

    public SFGUID jx() {
        return this.vh;
    }

    public void L(SFGUID sFGUID) {
        this.vh = sFGUID;
    }

    @Override
    protected void a(lkm lkm2) {
        assert (lkm2.mD != null);
        if (lkm2.mD == null) {
            dkh.c(5, "SFMovableLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest() PlayerPSOGUID==" + lkm2.mD);
            return;
        }
        if (lft.JX(this.br())) {
            assert (this.bBU() != null);
            if (this.bBU() == null) {
                dkh.c(5, "SFMovableLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest()  OwnerPlayerPSOGUID==" + this.bBU());
                return;
            }
        }
        if (this.bsI() == null) {
            exh exh2 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh2);
            exh2.aeC = false;
            exh2.fGM = this.br();
            this.MessageDelegator.w(exh2);
            return;
        }
        if (lft.JZ(this.br()) || lft.JY(this.br())) {
            exh exh3 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh3);
            exh3.aeC = true;
            exh3.aNR = this.bsI().getGUID();
            exh3.fGM = this.br();
            exh3.dNu = this.cp();
            this.MessageDelegator.w(exh3);
            return;
        }
        if (lkm2.mD.equals(this.bBU())) {
            exh exh4 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh4);
            exh4.aeC = true;
            exh4.aNR = this.bsI().getGUID();
            exh4.fGM = this.br();
            exh4.dNu = this.cp();
            this.MessageDelegator.w(exh4);
            return;
        }
        int n2 = this.br();
        if (n2 == lft.lbb) {
            if (!lkm2.mD.equals(this.bBU())) {
                exh exh5 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
                this.MessageDelegator.a(lkm2, exh5);
                exh5.aeC = false;
                exh5.fGM = this.br();
                this.MessageDelegator.w(exh5);
            }
            return;
        }
        if (this.iMk.contains(lkm2.mD)) {
            dkh.c(5, "SFMovableLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest() PlayerPSOGUID==" + lkm2.mD + " has already a pending request");
            exh exh6 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh6);
            exh6.aeC = false;
            exh6.fGM = this.br();
            this.MessageDelegator.w(exh6);
            return;
        }
        if (n2 == lft.lbc) {
            hgv hgv2 = (hgv)this.MessageDelegator.a(11109, this.getGUID(), this.bBU());
            hgv2.hXj = lkm2.mD;
            hgv2.cT = this.bBU();
            hgv2.hXk = 0;
            hgv2.bu = this.qD;
            this.MessageDelegator.w(hgv2);
            this.iMk.add(lkm2.mD);
            this.iMj.put(this.qD, lkm2);
            ++this.qD;
            return;
        }
    }

    @Override
    protected void a(lyj lyj2) {
        if (!this.iMj.containsKey(lyj2.ac())) {
            dkh.c(5, "SFMovableLocalStorageObjectServer", "handlePartyCheckPlayerResponseMessage() There is no entry for message tag " + lyj2.ac());
            assert (false);
            return;
        }
        boolean bl2 = lyj2.lBN;
        lkm lkm2 = (lkm)this.iMj.remove(lyj2.ac());
        assert (lkm2 != null);
        boolean bl3 = this.iMk.remove(lkm2.mD);
        assert (bl3);
        if (this.bsI() == null) {
            dkh.c(5, "SFMovableLocalStorageObjectServer", "handleLocalStorageObjectAccessRequest() Bank has not been created.");
            exh exh2 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh2);
            exh2.aeC = false;
            exh2.fGM = this.br();
            this.MessageDelegator.w(exh2);
            assert (false);
            return;
        }
        if (bl2) {
            exh exh3 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh3);
            exh3.aeC = true;
            exh3.aNR = this.bsI().getGUID();
            exh3.fGM = this.br();
            exh3.dNu = this.cp();
            this.MessageDelegator.w(exh3);
        } else {
            exh exh4 = (exh)this.MessageDelegator.a(25861, this.GUID, lkm2.cC());
            this.MessageDelegator.a(lkm2, exh4);
            exh4.aeC = false;
            exh4.fGM = this.br();
            this.MessageDelegator.w(exh4);
        }
    }
}

