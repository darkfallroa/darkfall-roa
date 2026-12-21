// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aeg
extends duz
implements cgj {
    private double awk = 1.4;
    private boolean awl = false;

    public aeg() {
        this.ObjectType = 72;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void aaa(asq[] asqArray, boolean bl) {
        if (asqArray == null) {
            nhv.aav(5, "SFRotateY", "handleSubscriptionEvent() PropertyUpdates is null for object " + String.valueOf(this.GUID));
            return;
        }
        for (int i = 0; i < asqArray.length; ++i) {
            this.aaa(asqArray[i]);
        }
    }

    protected void aaa(asq asq2) {
        switch (asq2.dhv) {
            default: 
        }
    }

    private void aab(SFGameTime sFGameTime, SFGUID sFGUID) {
        double d = Math.PI * sFGameTime.FrameTime * this.awk;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3(0.0f, (float)d, 0.0f);
        gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, sFGUID);
        gda2.setPosition(sFVector3);
        gda2.setRotation(new nir(sFVector32));
        gda2.cqj(64);
        this.MessageDelegator.abd(gda2);
    }

    private void aaa(SFGUID sFGUID, boolean bl) {
        gcx gcx2 = (gcx)this.MessageDelegator.aap(1031, this.GUID, sFGUID);
        gcx2.asv(bl);
        this.MessageDelegator.abd(gcx2);
    }
}

