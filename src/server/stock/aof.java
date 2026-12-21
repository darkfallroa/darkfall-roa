// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aof
extends lzg
implements lct {
    private double aLV = 1.4;
    private boolean aLW = false;

    public aof() {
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
    public void a(enm[] enmArray, boolean bl2) {
        if (enmArray == null) {
            dkh.c(5, "SFRotateY", "handleSubscriptionEvent() PropertyUpdates is null for object " + this.GUID);
            return;
        }
        for (int i2 = 0; i2 < enmArray.length; ++i2) {
            this.b(enmArray[i2]);
        }
    }

    protected void b(enm enm2) {
        switch (enm2.tj) {
            default: 
        }
    }

    private void b(SFGameTime sFGameTime, SFGUID sFGUID) {
        double d2 = Math.PI * sFGameTime.FrameTime * this.aLV;
        SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, 0.0f);
        SFVector3 sFVector32 = new SFVector3(0.0f, (float)d2, 0.0f);
        enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, sFGUID);
        enl2.setPosition(sFVector3);
        enl2.setRotation(new jei(sFVector32));
        enl2.qT(64);
        this.MessageDelegator.w(enl2);
    }

    private void d(SFGUID sFGUID, boolean bl2) {
        eff eff2 = (eff)this.MessageDelegator.a(1031, this.GUID, sFGUID);
        eff2.gS(bl2);
        this.MessageDelegator.w(eff2);
    }
}

