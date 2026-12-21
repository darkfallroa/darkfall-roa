// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class adz
extends cgf
implements cgj {
    private SFGameTime auo = null;
    private int aup = 0;
    private double auq = 5.0;
    private SFGUID aur;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aur != null) {
            if (this.auo == null) {
                this.auo = this.MessageDelegator.fcs();
                this.aho();
                ++this.aup;
            } else if (this.auo.TotalTime + this.auq <= this.MessageDelegator.fcs().TotalTime) {
                this.auo = this.MessageDelegator.fcs();
                this.aho();
                ++this.aup;
            }
        }
    }

    private void aho() {
        gyg gyg2 = (gyg)this.MessageDelegator.aap(11025, this.GUID, this.aur);
        gyg2.aco(this.MessageDelegator.fcs());
        this.MessageDelegator.abd(gyg2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 11026) {
            this.aaa((gyk)sFMessageBase);
        } else {
            super.receiveMessage(sFMessageBase);
        }
    }

    private void aaa(gyk gyk2) {
        --this.aup;
    }

    public final SFGUID ahp() {
        return this.aur;
    }

    public final void aar(SFGUID sFGUID) {
        this.aur = sFGUID;
    }
}

