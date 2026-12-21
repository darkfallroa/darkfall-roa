// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class box
implements bss {
    private crp lxp = null;
    private bsr lxq = null;

    public box(crp crp2, ekm ekm2) {
        this.lxp = crp2;
        this.lxq = new bsr(this.lxp.getGUID());
        this.lxq.setGUID(ekm2.kbu());
        ekm2.aaa(this.lxq);
        this.lxp.aaa(this);
    }

    public void aaa(fly fly2) {
        this.lxq.receiveMessage(fly2);
    }

    @Override
    public void aac(float f, SFGUID sFGUID, boolean bl) {
        aga aga2 = (aga)this.lxp.gvx().adb(352);
        if (aga2 == null) {
            this.lxq.aae(f, sFGUID, bl);
        } else {
            this.lxq.aaa(f, sFGUID, bl, aga2.aom(), aga2.aov());
        }
    }
}

