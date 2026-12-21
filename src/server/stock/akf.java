// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class akf
extends esw
implements lct {
    private static final float aEb = 1.5707964f;
    private SFGameTime iK = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.iK = sFGameTime;
    }

    public void a(SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32, float f2) {
        float f3 = ((float)Math.random() - 0.5f) * 2.0f * 1.5707964f;
        jei jei2 = new jei(f3, 0.0f, 0.0f);
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.subtract(sFVector32);
        if (sFVector33.length() > 0.001f) {
            sFVector33 = jei2.cx(sFVector33);
            sFVector33.normalize();
            zh zh2 = (zh)this.MessageDelegator.ef(3084);
            zh2.setActive(true);
            zh2.ey(false);
            zh2.mP(false);
            zh2.c(sFGUID);
            zh2.i(this.getGUID());
            zh2.u(sFVector33);
            zh2.at(1.0f);
            zh2.cJ(3);
            this.MessageDelegator.a(zh2);
        }
    }
}

