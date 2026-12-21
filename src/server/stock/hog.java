// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.event.SFGUIEventType;

public class hog
extends hmr
implements dwf,
hqr {
    public final guk LO;
    private luo ite;

    @Override
    public boolean equals(Object object) {
        return this == object;
    }

    protected hog() {
        this.LO = gzu.bmC().LO;
    }

    @Override
    public final boolean a(SFGUIEventType sFGUIEventType) {
        if (this.ite == null) {
            return false;
        }
        return this.ite.a(sFGUIEventType);
    }

    @Override
    public final void a(SFGUIEventType sFGUIEventType, dwf dwf2) {
        if (this.ite == null) {
            this.ite = new luo(this);
        }
        this.ite.a(sFGUIEventType, dwf2);
    }

    @Override
    public final void b(SFGUIEventType sFGUIEventType, dwf dwf2) {
        if (this.ite == null) {
            this.ite = new luo(this);
        }
        this.ite.b(sFGUIEventType, dwf2);
    }

    @Override
    public final void b(jlx jlx2) {
        if (this.ite == null) {
            return;
        }
        this.ite.b(jlx2);
    }

    @Override
    public void a(jlx jlx2) {
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " GUID=" + this.GUID;
    }
}

