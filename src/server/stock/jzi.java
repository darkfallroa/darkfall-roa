// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class jzi
extends esw
implements lct,
lug {
    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    @Override
    public void b(gcu gcu2) {
        if (gcu2 instanceof guh) {
            this.a((guh)gcu2);
        } else assert (false) : "Unknown PO";
    }

    @Override
    public boolean b(gcu gcu2, efr efr2) {
        return true;
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
    }

    public void a(guh guh2) {
        dkh.c(5, "SFGunManager", "handleDeadGun() THIS SHOULD NEVER BE CALLED. ");
    }
}

