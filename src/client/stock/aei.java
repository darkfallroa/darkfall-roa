// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class aei
extends cgf
implements cgj {
    boolean aih = true;
    boolean awm = false;
    private final float awn = 2.0f;
    private final float awo = 3.0f;
    private static float awp = 2.2f;
    moy awq = null;

    @Override
    public void initialize() {
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.aih) {
            this.aih = false;
            this.awm = true;
        } else if (this.ObserverObjects != null && this.awm) {
            SFGUID sFGUID = null;
            for (int i = 0; i < this.ObserverObjects.size(); ++i) {
                sFGUID = (SFGUID)this.ObserverObjects.get(i);
                mix mix2 = (mix)this.MessageDelegator.aae(1030);
                mix2.dqk(1);
                mix2.dqj(4);
                mix2.dql(1);
                this.MessageDelegator.aaa(mix2);
                awp = awp < 3.0f ? (awp += 0.08f) : 2.0f;
                mla mla2 = (mla)this.MessageDelegator.aae(771);
                this.MessageDelegator.aaa(mla2);
            }
            this.awm = false;
        }
    }
}

