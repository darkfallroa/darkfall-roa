// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class hih
extends esw
implements lct {
    private SFGameTime icE = null;
    private int icF = 0;
    private double icG = 5.0;
    private SFGUID icH;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.icH != null) {
            if (this.icE == null) {
                this.icE = this.MessageDelegator.yx();
                this.bqt();
                ++this.icF;
            } else if (this.icE.TotalTime + this.icG <= this.MessageDelegator.yx().TotalTime) {
                this.icE = this.MessageDelegator.yx();
                this.bqt();
                ++this.icF;
            }
        }
    }

    private void bqt() {
        fgw fgw2 = (fgw)this.MessageDelegator.a(11025, this.GUID, this.icH);
        fgw2.h(this.MessageDelegator.yx());
        this.MessageDelegator.w(fgw2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.caC() == 11026) {
            this.a((acr)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    private void a(acr acr2) {
        --this.icF;
    }

    public final SFGUID bqu() {
        return this.icH;
    }

    public final void iT(SFGUID sFGUID) {
        this.icH = sFGUID;
    }
}

