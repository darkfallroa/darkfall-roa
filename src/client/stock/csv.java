// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class csv {
    private final css reg;
    public final SFGUID reh;

    public csv(css css2, SFGUID sFGUID) {
        this.reg = css2;
        this.reh = sFGUID;
    }

    public void bij(int n) {
        this.bix(n);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLifeModeListener: CreatureObjectGUID=");
        stringBuilder.append(this.reg.getGUID());
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.reh);
        return stringBuilder.toString();
    }

    private void bix(int n) {
        assert (n > 0);
        ekm ekm2 = this.reg.getMessageDelegator();
        fix fix2 = (fix)ekm2.aap(23554, this.reg.getGUID(), this.reh);
        fix2.haw = n;
        ekm2.abd(fix2);
    }
}

