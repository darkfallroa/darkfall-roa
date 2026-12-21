// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dgu
extends dgt
implements cgj {
    private cza vto = null;

    public dgu(int n) {
        super(n, false);
    }

    public final cza ilj() {
        return this.vto;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vto == null || this.vto.hvf() == null) {
            return;
        }
        if (!((cad)this.vto.hvf()).ffv()) {
            return;
        }
        cad cad2 = (cad)this.vto.hvf();
        if (this.vtn) {
            if (!this.iki().gpr().hag().fgb().fmi().atl(this.nwj)) {
                return;
            }
            cad2.aqk(this.nwj);
        }
        if (((cad)this.vto.hvf()).fgq()) {
            cad2.aqj(this.GUID);
            this.vto.uvb();
        } else {
            gkp gkp2 = (gkp)this.MessageDelegator.aap(4879, this.getGUID(), this.getGUID());
            this.receiveMessage(gkp2);
        }
        this.Active = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4872: {
                this.aaa((gki)sFMessageBase);
                break;
            }
            case 4878: {
                this.aab((gko)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void bag(SFGUID sFGUID) {
        String string;
        assert (this.vtm.equals(sFGUID));
        this.vto = (cza)this.bap(sFGUID);
        this.Active = true;
        String string2 = string = this.vto != null ? this.vto.gwo() : null;
        if (string != null && string.contains("Councillor")) {
            ActionObservers$EVENT.COUNCILLOR.triggerEvent();
        }
    }

    private void aaa(gki gki2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        if (gki2.vtm == null) {
            return;
        }
        if (gki2.gkx == null) {
            return;
        }
        if (gki2.vtn && gki2.nwj == null) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vtm = net.acu(gki2.vtm, this.GUID.getNodeID());
        this.gkx = gki2.gkx;
        this.vtn = gki2.vtn;
        if (gki2.nwj != null) {
            this.nwj = net.acu(gki2.nwj, this.GUID.getNodeID());
        }
        this.baq(this.vtm);
    }

    private void aab(gko gko2) {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.iko();
        if (!gko2.aej().equalsObjectSpace(sFGUID)) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.vto != null) {
            gko2.aal(this.GUID);
            gko2.bfa(this.vtm);
            this.MessageDelegator.abd(gko2);
        }
        this.vtm = null;
        this.gkx = null;
        this.vtn = false;
        this.nwj = null;
        this.vto = null;
        this.ikp();
    }

    private void aaa(gkp gkp2) {
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.vsf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        gkp2.aal(this.GUID);
        gkp2.bfa(this.iko());
        this.MessageDelegator.abd(gkp2);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, this.vtm);
        this.MessageDelegator.abd(gko2);
        this.vto = null;
    }
}

