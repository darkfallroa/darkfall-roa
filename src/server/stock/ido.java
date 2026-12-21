// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public abstract class ido
extends gcu {
    protected int aLj = 1;

    public ido(boolean bl2) {
        super(bl2);
        this.ObjectType = 134;
    }

    public final int bBF() {
        return this.aLj;
    }

    @Override
    public final boolean atE() {
        return this.aLj == 1;
    }

    @Override
    public boolean bbc() {
        return true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caF()) {
            case 13312: {
                switch (sFMessageBase.caC()) {
                    case 13332: {
                        this.a((cqi)sFMessageBase);
                        break;
                    }
                    default: {
                        this.a((yd)sFMessageBase);
                    }
                }
                return;
            }
        }
        switch (sFMessageBase.caC()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }

    protected final void BI(int n2) {
        if (this.aLj == n2) {
            return;
        }
        this.aLj = n2;
        if (this.aLj == 3) {
            this.BJ(1442110);
        }
        if (!this.ServerObject) {
            return;
        }
        eqj eqj2 = (eqj)this.MessageDelegator.a(12056, this.GUID, bvd.cVY);
        eqj2.RV = 1;
        eqj2.aLj = this.aLj;
        this.MessageDelegator.w(eqj2);
    }

    protected abstract void a(cqi var1);

    protected abstract void a(yd var1);

    protected final void BJ(int n2) {
        if (n2 <= 0) {
            dkh.c(5, "SFWildlifeObject", "sendAnimationStartMessage() AnimationState is invalid.");
            return;
        }
        if (this.bu() == null) {
            dkh.c(5, "SFWildlifeObject", "sendAnimationStartMessage() MeshObject is null.");
            return;
        }
        jgp jgp2 = (jgp)this.MessageDelegator.a(7425, this.GUID, this.bu().getGUID());
        jgp2.jzv = n2;
        this.MessageDelegator.x(jgp2);
    }

    protected final void bBG() {
        if (this.bu() == null) {
            dkh.c(5, "SFWildlifeObject", "sendAnimationStopMessage() MeshObject is null.");
            return;
        }
        glv glv2 = (glv)this.MessageDelegator.a(7426, this.GUID, this.bu().getGUID());
        this.MessageDelegator.x(glv2);
    }
}

