// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class bym
extends bvy {
    private fnt nso = null;
    private SFGUID dgi = null;

    public bym() {
        this.njf = SFFunctionConstants$FunctionObjectTypes.RECALL_OF_PLAYER;
    }

    @Override
    public final void aaa(int n, foo foo2) {
        assert (foo2 != null);
        this.nso = (fnt)foo2;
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
        gdz3.aai = this.nso.dqb;
        this.MessageDelegator.abd(gdz3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 5636: {
                this.aab((gdw)sFMessageBase);
                break;
            }
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gdw gdw2) {
        if (gdw2.nla == null) {
            this.fdb();
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, gdw2.nla);
        feg2.rjq = 2;
        feg2.dqb = null;
        feg2.ahab = this.nso.egp;
        this.MessageDelegator.abd(feg2);
        this.fdb();
    }

    private void aaa(gdz gdz2) {
        if (gdz2.dbz == null) {
            this.fdb();
            return;
        }
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.GUID, gdz2.dbz);
        gdv2.aiwq = 1;
        this.MessageDelegator.abd(gdv2);
    }
}

