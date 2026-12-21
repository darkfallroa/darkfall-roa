// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kbc {
    private final drx aZn;
    private final SFGUID dD;
    private boolean jYk = false;

    public kbc(drx drx2, SFGUID sFGUID) {
        this.aZn = drx2;
        this.dD = sFGUID;
    }

    public void h(keb keb2) {
        if (this.jYk) {
            return;
        }
        this.bWu();
    }

    public void d(evf evf2) {
        assert (evf2 != null);
        if (this.jYk) {
            return;
        }
        this.bWu();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCreatureListener: CreatureObjectGUID=");
        stringBuilder.append(this.aZn.getGUID());
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.dD);
        return stringBuilder.toString();
    }

    private void bWu() {
        exv exv2 = this.aZn.getMessageDelegator();
        asz asz2 = (asz)exv2.a(23557, this.aZn.getGUID(), this.dD);
        exv2.w(asz2);
        this.jYk = true;
    }
}

