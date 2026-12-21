// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.event.SFGUIEventType;

public class ljg
extends liq
implements lkj,
lkm {
    public final ljd bcgr;
    private lkk bcgs;

    @Override
    public boolean equals(Object object) {
        return this == object;
    }

    protected ljg() {
        this.bcgr = lio.pzf().bcej;
    }

    @Override
    public final boolean aaa(SFGUIEventType sFGUIEventType) {
        if (this.bcgs == null) {
            return false;
        }
        return this.bcgs.aab(sFGUIEventType);
    }

    @Override
    public final void aaa(SFGUIEventType sFGUIEventType, lkj lkj2) {
        if (this.bcgs == null) {
            this.bcgs = new lkk(this);
        }
        this.bcgs.aac(sFGUIEventType, lkj2);
    }

    @Override
    public final void aab(SFGUIEventType sFGUIEventType, lkj lkj2) {
        if (this.bcgs == null) {
            this.bcgs = new lkk(this);
        }
        this.bcgs.aad(sFGUIEventType, lkj2);
    }

    @Override
    public final void aaa(ljy ljy2) {
        if (this.bcgs == null) {
            return;
        }
        this.bcgs.aac(ljy2);
    }

    @Override
    public void aab(ljy ljy2) {
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " GUID=" + String.valueOf(this.GUID);
    }
}

