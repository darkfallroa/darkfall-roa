// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class csr {
    private final css rck;
    private final SFGUID rcl;
    private boolean rcm = false;

    public csr(css css2, SFGUID sFGUID) {
        this.rck = css2;
        this.rcl = sFGUID;
    }

    public void aaa(cnw cnw2) {
        if (this.rcm) {
            return;
        }
        this.gzz();
    }

    public void aaa(dhs dhs2) {
        assert (dhs2 != null);
        if (this.rcm) {
            return;
        }
        this.gzz();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFCreatureListener: CreatureObjectGUID=");
        stringBuilder.append(this.rck.getGUID());
        stringBuilder.append(" NotifyObjectGUID=");
        stringBuilder.append(this.rcl);
        return stringBuilder.toString();
    }

    private void gzz() {
        ekm ekm2 = this.rck.getMessageDelegator();
        fja fja2 = (fja)ekm2.aap(23557, this.rck.getGUID(), this.rcl);
        ekm2.abd(fja2);
        this.rcm = true;
    }
}

