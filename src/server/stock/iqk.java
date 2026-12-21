// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.event.SFGUIEventType;
import spenefett.util.SFGUID;

public class iqk
implements hqr {
    public final SFGUID GUID;
    private luo ite;

    protected iqk(SFGUID sFGUID) {
        this.GUID = sFGUID;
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
}

