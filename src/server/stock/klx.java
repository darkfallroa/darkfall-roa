// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class klx
extends esw
implements lct {
    boolean vJ = true;
    boolean aNe = false;
    private final float kzX = 2.0f;
    private final float kzY = 3.0f;
    private static float aNi = 2.2f;
    hqv aNj = null;

    @Override
    public void initialize() {
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            this.vJ = false;
            this.aNe = true;
        } else if (this.ObserverObjects != null && this.aNe) {
            SFGUID sFGUID = null;
            for (int i2 = 0; i2 < this.ObserverObjects.size(); ++i2) {
                sFGUID = (SFGUID)this.ObserverObjects.get(i2);
                hzk hzk2 = (hzk)this.MessageDelegator.ef(1030);
                hzk2.Bv(1);
                hzk2.Bu(4);
                hzk2.Bw(1);
                this.MessageDelegator.a(hzk2);
                aNi = aNi < 3.0f ? (aNi += 0.08f) : 2.0f;
                gkv gkv2 = (gkv)this.MessageDelegator.ef(771);
                this.MessageDelegator.a(gkv2);
            }
            this.aNe = false;
        }
    }
}

