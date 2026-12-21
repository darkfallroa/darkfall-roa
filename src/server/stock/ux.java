// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ux
extends epa {
    private fzp Tg = null;
    private gcu Th = null;
    private int Ti = 0;

    public ux() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.RESOURCE_UNSPAWNER;
    }

    @Override
    public final void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9238) {
            this.aAC();
            return;
        }
        this.Tg = (fzp)ayz2;
        this.Th = (gcu)this.MessageDelegator.br(this.Tg.TargetObjectGUID);
        if (this.Th == null) {
            if (this.Tg.Cq()) {
                this.a(this.Tg, false);
            }
            this.aAC();
            return;
        }
        this.Ti = lft.Jp(this.Th.br());
        if (this.Ti <= 0) {
            if (this.Tg.Cq()) {
                this.a(this.Tg, false);
            }
            this.aAC();
            return;
        }
        if (!(this.Th instanceof mp)) {
            if (this.Tg.Cq()) {
                this.a(this.Tg, false);
            }
            this.aAC();
            return;
        }
        mp mp2 = (mp)this.Th;
        if (!mp2.jD()) {
            if (this.Tg.Cq()) {
                this.a(this.Tg, false);
            }
            this.aAC();
            return;
        }
        mp2.iI();
        this.removeObject();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1044: {
                this.a((byx)sFMessageBase);
                break;
            }
            case 9219: {
                this.a((aw)sFMessageBase);
                break;
            }
            case 11266: {
                this.a((irc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private dsy[] ey() {
        dsy[] dsyArray = new dsy[2];
        eme eme2 = (eme)this.Th.aup().js(1360);
        if (eme2 != null) {
            dsyArray[0] = eme2.FF();
        }
        efr efr2 = (efr)this.Th.aup().js(352);
        if (efr2 != null) {
            dsyArray[1] = efr2.FF();
            dsyArray[1].setType(9472);
        }
        return dsyArray;
    }

    private void a(aw aw2) {
        if (aw2.bt <= 0) {
            return;
        }
        if (aw2.bs && aw2.TargetObjectGUID == null) {
            return;
        }
        if (!aw2.bs) {
            if (this.Tg.Cq()) {
                this.a(this.Tg, false);
            }
            this.aAC();
            return;
        }
        SFGUID sFGUID = aw2.TargetObjectGUID;
        buk buk2 = this.g(sFGUID, this.Ti);
        ng ng2 = new ng();
        ng2.GT = buk2;
        htg htg2 = new htg();
        htg2.hqw = this.MessageDelegator.DT();
        htg2.ada = this.GUID;
        htg2.hqx = this.Tg.glf;
        htg2.hqy = this.Tg.glf;
        htg2.aNO = this.Tg.aNO;
        htg2.Mc = this.Tg.aNO;
        htg2.gZk = new ng[]{ng2};
        this.b(htg2);
        irn irn2 = (irn)this.MessageDelegator.a(3598, this.GUID, bvd.cZm);
        irn2.kT = bvd.dO(this.Tg.SourceObjectGUID);
        irn2.aCl = this.Tg.aCl;
        irn2.ResourceType = this.Th.br();
        this.MessageDelegator.w(irn2);
    }

    private void a(byx byx2) {
        if (!byx2.dqy) {
            if (this.Tg.Cq()) {
                this.a(this.Tg, false);
            }
            this.aAC();
            return;
        }
        this.a(this.Tg.SourceObjectGUID, this.Ti, this.ey());
    }

    private void a(irc irc2) {
        if (irc2.efw == null) {
            this.aAC();
            return;
        }
        if (this.Tg.Cq()) {
            this.a(this.Tg, true);
        }
        if (irc2.efw.hqw != null) {
            this.MessageDelegator.gA(irc2.efw.hqw);
        }
        this.aAC();
    }

    private void removeObject() {
        assert (this.Th != null);
        if (ResourceTree.isDescendant(this.Th.br(), lft.lcY)) {
            enn enn2 = (enn)this.MessageDelegator.a(17666, this.GUID, bvd.cWx);
            enn2.ftG = this.Th.getGUID();
            this.MessageDelegator.w(enn2);
        } else if (ResourceTree.isDescendant(this.Th.br(), lft.kYe)) {
            lfx lfx2 = (lfx)this.MessageDelegator.a(14594, this.GUID, bvd.cWy);
            lfx2.lhV = this.Th.getGUID();
            this.MessageDelegator.w(lfx2);
        } else if (ResourceTree.isDescendant(this.Th.br(), lft.ldi)) {
            hrl hrl2 = (hrl)this.MessageDelegator.a(3074, this.GUID, bvd.cWt);
            hrl2.ivz = this.Th.getGUID();
            this.MessageDelegator.w(hrl2);
        } else {
            if (this.Tg.Cq()) {
                this.a(this.Tg, false);
            }
            this.aAC();
            return;
        }
    }

    private void a(SFGUID sFGUID, int n2, dsy[] dsyArray) {
        assert (sFGUID != null);
        assert (n2 > 0);
        assert (dsyArray != null);
        mg mg2 = (mg)this.MessageDelegator.a(9243, this.GUID, sFGUID.getOSGUID());
        mg2.aYS = 8;
        mg2.bt = lmr.lnT;
        mg2.SourceObjectGUID = this.GUID;
        mg2.TargetObjectGUID = sFGUID;
        mg2.ResourceType = n2;
        mg2.jZ = dsyArray;
        this.MessageDelegator.w(mg2);
    }
}

