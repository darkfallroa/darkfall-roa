// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class dov
extends cgf
implements cgj {
    private static final float yid = 1.5707964f;
    private SFGameTime sce = null;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.sce = sFGameTime;
    }

    public void aaa(SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32, float f) {
        float f2 = ((float)Math.random() - 0.5f) * 2.0f * 1.5707964f;
        nir nir2 = new nir(f2, 0.0f, 0.0f);
        SFVector3 sFVector33 = new SFVector3(sFVector3);
        sFVector33.subtract(sFVector32);
        if (sFVector33.length() > 0.001f) {
            sFVector33 = nir2.akc(sFVector33);
            sFVector33.normalize();
            mga mga2 = (mga)this.MessageDelegator.aae(3084);
            mga2.setActive(true);
            mga2.bjk(false);
            mga2.avf(false);
            mga2.ahm(sFGUID);
            mga2.blu(this.getGUID());
            mga2.aia(sFVector33);
            mga2.avw(1.0f);
            mga2.doe(3);
            this.MessageDelegator.aaa(mga2);
        }
    }
}

