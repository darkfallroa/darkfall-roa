// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class ibg
extends esw
implements lct {
    private boolean vJ = true;
    private laj iIB = new laj();
    private ias iIC = new ias();
    private dpj iID = new dpj();

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.iIB != null) {
            this.MessageDelegator.bv(this.iIB.getGUID());
        }
        if (this.iIC != null) {
            this.MessageDelegator.bv(this.iIC.getGUID());
        }
        if (this.iID != null) {
            this.MessageDelegator.bv(this.iID.getGUID());
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            this.vJ = false;
            this.bAN();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2576: {
                this.b((ljs)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aYq() {
        ghc ghc2 = new ghc();
        ljs ljs2 = (ljs)this.MessageDelegator.a(2576, this.getGUID(), bvd.cXH);
        ljs2.llS = ghc2;
        this.MessageDelegator.w(ljs2);
    }

    private void b(ljs ljs2) {
        if (ljs2.llS == null) {
            return;
        }
        ghc ghc2 = ljs2.llS;
        this.iIB.a(ghc2);
        this.iIC.a(ghc2);
        this.iID.a(ghc2);
    }

    private void bAN() {
        this.iIB.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.iIB);
        this.iIC.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.iIC);
        this.iID.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.iID);
    }
}

