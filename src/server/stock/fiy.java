// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class fiy
extends esw {
    hmt geI = null;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.geI != null) {
            this.MessageDelegator.bv(this.geI.getGUID());
            this.geI = null;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11089: {
                this.a((dbv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(dbv dbv2) {
        if (dbv2.FO == 1) {
            this.iK(dbv2.emF);
            return;
        }
        if (this.geI == null) {
            return;
        }
        if ((dbv2.FO & 8) > 0) {
            this.geI.hh(dbv2.Speed);
        }
        if ((dbv2.FO & 0x10) > 0) {
            this.geI.hi(dbv2.lB);
        }
        if ((dbv2.FO & 4) > 0) {
            this.geI.hf(dbv2.emH);
        }
        if ((dbv2.FO & 0x20) > 0) {
            this.geI.lp(dbv2.emI);
        }
        if ((dbv2.FO & 0x40) > 0) {
            this.geI.zL(dbv2.emJ);
        }
        if ((dbv2.FO & 0x100) > 0) {
            this.geI.zM(dbv2.emL);
        }
        if ((dbv2.FO & 0x80) > 0) {
            this.geI.hg(dbv2.emK);
        }
        if ((dbv2.FO & 2) > 0) {
            this.geI.zN(dbv2.emG);
        }
    }

    private void iK(boolean bl2) {
        if (bl2) {
            if (this.geI != null) {
                return;
            }
            this.geI = new hmt();
            this.geI.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.geI);
        } else {
            if (this.geI == null) {
                return;
            }
            this.MessageDelegator.bv(this.geI.getGUID());
            this.geI = null;
        }
    }
}

