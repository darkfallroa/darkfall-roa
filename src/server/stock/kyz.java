// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public class kyz
extends esw
implements lct {
    private dll iL = null;
    private cgz kQw = null;
    private SFGameTime fbO = null;

    public dll dy() {
        return this.iL;
    }

    public void a(dll dll2) {
        this.iL = dll2;
        this.ciK();
    }

    public cgz ciI() {
        return this.kQw;
    }

    @Override
    public void cleanUp() {
        if (this.kQw != null) {
            this.MessageDelegator.bv(this.kQw.getGUID());
            this.kQw = null;
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.fbO = sFGameTime;
        if (hip.bqy() || this.GUID.getNodeID() == 7000) {
            return;
        }
        if (this.kQw != null) {
            this.kQw.doTick(sFGameTime);
        }
    }

    public void ciJ() {
        this.iL = null;
        if (hip.bqy() || this.GUID.getNodeID() == 7000) {
            return;
        }
        if (this.kQw != null) {
            this.MessageDelegator.bv(this.kQw.getGUID());
            this.kQw = null;
        }
    }

    public void aeb() {
        if (this.kQw != null) {
            this.kQw.aeb();
        }
    }

    private void ciK() {
        assert (this.iL != null);
        if (hsj.bvJ().isDescendant(this.iL.br(), lft.kYg)) {
            this.kQw = new cgz();
            this.kQw.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.kQw);
            this.kQw.a(this.iL);
        }
    }
}

