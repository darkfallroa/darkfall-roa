// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class ntx
extends cgf {
    ntv bvrw = null;

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.bvrw != null) {
            this.MessageDelegator.aoi(this.bvrw.getGUID());
            this.bvrw = null;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11089: {
                this.aaa((gxk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gxk gxk2) {
        if (gxk2.rjq == 1) {
            this.bqk(gxk2.akbi);
            return;
        }
        if (this.bvrw == null) {
            return;
        }
        if ((gxk2.rjq & 8) > 0) {
            this.bvrw.azt(gxk2.Speed);
        }
        if ((gxk2.rjq & 0x10) > 0) {
            this.bvrw.azu(gxk2.avy);
        }
        if ((gxk2.rjq & 4) > 0) {
            this.bvrw.azr(gxk2.sok);
        }
        if ((gxk2.rjq & 0x20) > 0) {
            this.bvrw.bqj(gxk2.akbk);
        }
        if ((gxk2.rjq & 0x40) > 0) {
            this.bvrw.ebd(gxk2.akbl);
        }
        if ((gxk2.rjq & 0x100) > 0) {
            this.bvrw.ebe(gxk2.akbm);
        }
        if ((gxk2.rjq & 0x80) > 0) {
            this.bvrw.azs(gxk2.svb);
        }
        if ((gxk2.rjq & 2) > 0) {
            this.bvrw.ebf(gxk2.akbj);
        }
    }

    private void bqk(boolean bl) {
        if (bl) {
            if (this.bvrw != null) {
                return;
            }
            this.bvrw = new ntv();
            this.bvrw.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.bvrw);
        } else {
            if (this.bvrw == null) {
                return;
            }
            this.MessageDelegator.aoi(this.bvrw.getGUID());
            this.bvrw = null;
        }
    }
}

