// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.message.SFMessageBase;

public abstract class czd
extends SFPhysicalObject {
    protected int haw = 1;

    public czd(boolean bl) {
        super(bl);
        this.ObjectType = 134;
    }

    public final int hvh() {
        return this.haw;
    }

    @Override
    public final boolean gwi() {
        return this.haw == 1;
    }

    @Override
    public boolean dpf() {
        return true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kov()) {
            case 13312: {
                switch (sFMessageBase.kor()) {
                    case 13332: {
                        this.aaa((ekz)sFMessageBase);
                        break;
                    }
                    default: {
                        this.aab((eli)sFMessageBase);
                    }
                }
                return;
            }
        }
        switch (sFMessageBase.kor()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }

    protected final void bmf(int n) {
        if (this.haw == n) {
            return;
        }
        this.haw = n;
        if (this.haw == 3) {
            this.bmg(1442110);
        }
        if (!this.qva) {
            return;
        }
        heq heq2 = (heq)this.MessageDelegator.aap(12056, this.GUID, net.boyy);
        heq2.afnn = 1;
        heq2.haw = this.haw;
        this.MessageDelegator.abd(heq2);
    }

    protected abstract void aaa(ekz var1);

    protected abstract void aab(eli var1);

    protected final void bmg(int n) {
        if (n <= 0) {
            nhv.aav(5, "SFWildlifeObject", "sendAnimationStartMessage() AnimationState is invalid.");
            return;
        }
        if (this.gdz() == null) {
            nhv.aav(5, "SFWildlifeObject", "sendAnimationStartMessage() MeshObject is null.");
            return;
        }
        enh enh2 = (enh)this.MessageDelegator.aap(7425, this.GUID, this.gdz().getGUID());
        enh2.pou = n;
        this.MessageDelegator.abf(enh2);
    }

    protected final void hvi() {
        if (this.gdz() == null) {
            nhv.aav(5, "SFWildlifeObject", "sendAnimationStopMessage() MeshObject is null.");
            return;
        }
        eni eni2 = (eni)this.MessageDelegator.aap(7426, this.GUID, this.gdz().getGUID());
        this.MessageDelegator.abf(eni2);
    }
}

