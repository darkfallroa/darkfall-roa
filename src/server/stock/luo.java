// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.hid.gui.event.SFGUIEventType;

public class luo {
    private final Object luH;
    private Map itz;

    public luo(Object object) {
        this.luH = object;
    }

    public final boolean a(SFGUIEventType sFGUIEventType) {
        if (this.itz == null) {
            return false;
        }
        hsv hsv2 = (hsv)this.itz.get((Object)sFGUIEventType);
        if (hsv2 == null) {
            return false;
        }
        if (hsv2.iyA == null) {
            return false;
        }
        return !hsv2.iyA.isEmpty();
    }

    public final void a(SFGUIEventType sFGUIEventType, dwf dwf2) {
        hsv hsv2;
        if (this.itz == null) {
            this.itz = kvs.cgz();
        }
        if ((hsv2 = (hsv)this.itz.get((Object)sFGUIEventType)) == null) {
            hsv2 = new hsv(this, null);
            this.itz.put(sFGUIEventType, hsv2);
        }
        if (hsv2.iyz > 0) {
            if (hsv2.iyB == null) {
                hsv2.iyB = kvs.cgD();
            }
            hsv2.iyB.add(new gms(dwf2, true));
        } else {
            hsv2.iyA.add(dwf2);
        }
    }

    public final void b(SFGUIEventType sFGUIEventType, dwf dwf2) {
        if (this.itz == null) {
            dkh.c(5, "SFGUIEventManager", "removeHandler(): Handler " + dwf2 + " for " + (Object)((Object)sFGUIEventType) + " on " + this.luH + " doesn't exist");
            assert (false);
            return;
        }
        hsv hsv2 = (hsv)this.itz.get((Object)sFGUIEventType);
        if (hsv2 == null) {
            dkh.c(5, "SFGUIEventManager", "removeHandler(): Handler " + dwf2 + " for " + (Object)((Object)sFGUIEventType) + " on " + this.luH + " doesn't exist");
            assert (false);
            return;
        }
        if (hsv2.iyz > 0) {
            if (hsv2.iyB == null) {
                hsv2.iyB = kvs.cgD();
            }
            hsv2.iyB.add(new gms(dwf2, false));
        } else {
            if (!hsv2.iyA.remove(dwf2)) {
                dkh.c(5, "SFGUIEventManager", "removeHandler(): Handler " + dwf2 + " for " + (Object)((Object)sFGUIEventType) + " on " + this.luH + " doesn't exist");
                assert (false);
            }
            if (hsv2.iyA.isEmpty() && hsv2.iyB.isEmpty()) {
                this.itz.remove((Object)sFGUIEventType);
                if (this.itz.isEmpty()) {
                    this.itz = null;
                }
            }
        }
    }

    public final void b(jlx jlx2) {
        hsv hsv2;
        if (this.itz != null && (hsv2 = (hsv)this.itz.get((Object)jlx2.jKj)) != null) {
            ++hsv2.iyz;
            for (Object object : hsv2.iyA) {
                object.a(jlx2);
            }
            --hsv2.iyz;
            if (hsv2.iyz == 0 && hsv2.iyB != null) {
                for (Object object : hsv2.iyB) {
                    if (((Boolean)((gms)object).fGJ).booleanValue()) {
                        this.a(jlx2.jKj, (dwf)((gms)object).fGI);
                        continue;
                    }
                    this.b(jlx2.jKj, (dwf)((gms)object).fGI);
                }
                hsv2.iyB = null;
            }
        }
    }
}

