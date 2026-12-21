// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dzc
extends izh {
    SFGUID eLd;

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.eLd == null) {
            assert (false);
            return;
        }
        adv adv2 = (adv)this.MessageDelegator.a(1035, this.GUID, this.eLd);
        adv2.dm(4);
        this.MessageDelegator.w(adv2);
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        super.setPosition(sFVector3);
        if (this.eLd == null) {
            assert (false);
            return;
        }
        if (this.MessageDelegator != null) {
            adv adv2 = (adv)this.MessageDelegator.a(1035, this.GUID, this.eLd);
            adv2.dm(1);
            adv2.setPosition(this.Position);
            this.MessageDelegator.w(adv2);
        }
    }

    @Override
    public void setRotation(jei jei2) {
        super.setRotation(jei2);
        if (this.eLd == null) {
            assert (false);
            return;
        }
        if (this.MessageDelegator != null) {
            adv adv2 = (adv)this.MessageDelegator.a(1035, this.GUID, this.eLd);
            adv2.dm(2);
            adv2.setRotation(this.Rotation);
            this.MessageDelegator.w(adv2);
        }
    }

    public SFGUID axV() {
        return this.eLd;
    }

    public void fK(SFGUID sFGUID) {
        this.eLd = sFGUID;
    }
}

