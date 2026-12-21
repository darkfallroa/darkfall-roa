// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dwz
extends duw {
    SFGUID aadc;

    @Override
    public void cleanUp() {
        super.cleanUp();
        if (this.aadc == null) {
            assert (false);
            return;
        }
        gdk gdk2 = (gdk)this.MessageDelegator.aap(1035, this.GUID, this.aadc);
        gdk2.cqp(4);
        this.MessageDelegator.abd(gdk2);
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        super.setPosition(sFVector3);
        if (this.aadc == null) {
            assert (false);
            return;
        }
        if (this.MessageDelegator != null) {
            gdk gdk2 = (gdk)this.MessageDelegator.aap(1035, this.GUID, this.aadc);
            gdk2.cqp(1);
            gdk2.setPosition(this.Position);
            this.MessageDelegator.abd(gdk2);
        }
    }

    @Override
    public void setRotation(nir nir2) {
        super.setRotation(nir2);
        if (this.aadc == null) {
            assert (false);
            return;
        }
        if (this.MessageDelegator != null) {
            gdk gdk2 = (gdk)this.MessageDelegator.aap(1035, this.GUID, this.aadc);
            gdk2.cqp(2);
            gdk2.setRotation(this.Rotation);
            this.MessageDelegator.abd(gdk2);
        }
    }

    public SFGUID kah() {
        return this.aadc;
    }

    public void bec(SFGUID sFGUID) {
        this.aadc = sFGUID;
    }
}

