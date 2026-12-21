// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class fzx
extends epa {
    private bos hbF = null;
    private dwb hbG = null;

    public fzx() {
        this.fuB = SFFunctionConstants$FunctionObjectTypes.REMOVE_INVENTORY_ITEM;
    }

    @Override
    public void a(int n2, ayz ayz2) {
        if (ayz2 == null) {
            this.aAC();
            return;
        }
        if (ayz2.caC() != 9232) {
            this.aAC();
            return;
        }
        this.hbG = (dwb)ayz2;
        boolean bl2 = true;
        if (this.hbG.eIf <= 0) {
            bl2 = false;
        } else if (this.hbG.aNO == null) {
            bl2 = false;
        } else if (this.hbG.Mc == null) {
            bl2 = false;
        } else if (this.hbG.Mb == null) {
            bl2 = false;
        } else if (this.hbG.ahZ == null) {
            bl2 = false;
        }
        if (!bl2) {
            this.aAC();
            return;
        }
        lm lm2 = new lm();
        lm2.GUID = this.hbG.Mb;
        lm2.rZ = this.hbG.ahZ;
        this.hbF = new bos();
        this.hbF.hqw = this.MessageDelegator.getGUID();
        this.hbF.ada = this.GUID;
        this.hbF.hqx = this.hbG.eIf;
        this.hbF.hqy = this.hbG.eIf;
        this.hbF.aNO = this.hbG.aNO;
        this.hbF.Mc = this.hbG.Mc;
        this.hbF.cJf = lm2;
        this.hbF.my = null;
        this.hbF.aid = false;
        this.b(this.hbF);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11266: {
                this.a((irc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(irc irc2) {
        if (irc2.aXH) {
            // empty if block
        }
        if (this.hbG.Cq()) {
            this.a(this.hbG.SourceObjectGUID, this.hbG, irc2.aXH, null);
        }
        if (irc2.efw != null && irc2.efw.hqw != null) {
            this.MessageDelegator.gA(irc2.efw.hqw);
        }
        this.aAC();
    }
}

