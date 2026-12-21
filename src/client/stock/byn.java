// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;

public class byn
extends bvy {
    private fni nsu = null;

    public byn() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.SET_PLAYER_ACCESS_LEVEL;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        this.nsu = (fni)foo2;
        if (this.nsu.dqb == null) {
            this.fdb();
            return;
        }
        if (this.nsu.fne < 0) {
            this.fdb();
            return;
        }
        if (SFDarkfallConfig.sah()) {
            if (!ddt.txa) {
                this.fdb();
                return;
            }
            cux cux2 = (cux)this.apq(foo2.TargetObjectGUID);
            if (cux2 == null) {
                this.fdb();
                return;
            }
            gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, this.GUID);
            gdz2.dbz = cux2.bes().getGUID();
            this.MessageDelegator.abd(gdz2);
            return;
        }
        gdz gdz3 = (gdz)this.MessageDelegator.aap(5639, this.GUID, net.aagg);
        gdz3.aai = this.nsu.dqb;
        this.MessageDelegator.abd(gdz3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gdz gdz2) {
        if (gdz2.dbz == null) {
            this.fdb();
            return;
        }
        gyt gyt2 = (gyt)this.MessageDelegator.aap(11070, this.GUID, gdz2.dbz);
        gyt2.fne = this.nsu.fne;
        this.MessageDelegator.abd(gyt2);
    }
}

