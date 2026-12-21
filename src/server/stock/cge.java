// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class cge
extends esw {
    private final jhk dCK;
    private kjn aEA = null;
    private boolean dCL = true;
    private int aPE = 1;
    private SFGUID WM = null;

    public cge(jhk jhk2) {
        this.dCK = jhk2;
    }

    @Override
    public void initialize() {
        this.aEA = (kjn)this.MessageDelegator;
    }

    public void a(fdk fdk2, boolean bl2) {
        int n2 = fdk2.getType();
        if (n2 == crm.dXr) {
            if (!this.dCK.bPX().iWc) {
                dkh.c(5, "SFTestActionHandler", "triggerTestAction() You must enable moving the camera first.");
                return;
            }
            this.dCK.bPV().a(fdk2);
        } else if (n2 == crm.dXt) {
            if (!this.dCK.bPX().iWc) {
                dkh.c(5, "SFTestActionHandler", "triggerTestAction() You must enable moving the camera first.");
                return;
            }
            this.dCK.bPV().a(fdk2);
        } else if (n2 == crm.dXu) {
            if (!this.dCK.bPX().iWc) {
                dkh.c(5, "SFTestActionHandler", "triggerTestAction() You must enable moving the camera first.");
                return;
            }
            this.dCK.bPV().a(fdk2);
        } else if (n2 == crm.dXs) {
            if (!this.dCK.bPX().iWc) {
                dkh.c(5, "SFTestActionHandler", "triggerTestAction() You must enable moving the camera first.");
                return;
            }
            this.dCK.bPV().a(fdk2);
        } else if (n2 == crm.dXv) {
            this.d(fdk2, bl2);
        } else if (n2 == crm.dXw) {
            this.e(fdk2, bl2);
        } else if (n2 == crm.dXx) {
            this.f(fdk2, bl2);
        } else if (n2 == crm.dXy) {
            this.g(fdk2, bl2);
        } else if (n2 == crm.dXp) {
            this.b(fdk2, bl2);
        } else if (n2 == crm.dXq) {
            this.c(fdk2, bl2);
        } else if (n2 == crm.dXz) {
            this.dCL = !this.dCL;
            dtg dtg2 = (dtg)this.MessageDelegator.a(12810, this.GUID, this.ado());
            dtg2.oM(3);
            dtg2.setActive(this.dCL);
            this.MessageDelegator.w(dtg2);
        } else {
            dkh.c(5, "SFTestActionHandler", "triggerTestAction() Unhandled action provided: '" + fdk2.getName() + "'");
        }
    }

    private SFGUID ado() {
        return this.dCK.bPW().dy().getGUID();
    }

    private void b(fdk fdk2, boolean bl2) {
        if (!hip.bqA()) {
            return;
        }
        float f2 = 10.0f;
        float f3 = -10.0f;
        SFGUID sFGUID = bvd.i(this.ado(), 3);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm(f2);
        dsr2.Cb(1);
        dsr2.fU(352);
        if (knm.kBY) {
            dsr2.kF(dsr2.aaB() | 4);
        }
        if (dsr2.bDA() > 0.0 && dsr2.bDJ()) {
            int n2 = (int)dsr2.bDA() * 1;
            float f4 = f3 / (float)n2;
            dkh.c(0, "SFTestActionHandler", "handleAddFixedModifier() ExpirationTime=" + dsr2.bDA() + " NumberOfTicks=" + n2 + " TickIncrease=" + f4);
            dsr2.Cc(n2);
            dsr2.fe(f4);
            dsr2.fd(0.0f);
            dsr2.ff(f3);
        } else if (dsr2.bDA() == -2.0 && dsr2.bDJ()) {
            dsr2.Cc(1);
            dsr2.fd(0.0f);
            dsr2.fe(f3);
            dsr2.fd(0.0f);
            dsr2.ff(0.0f);
        } else {
            dsr2.Cc(0);
            dsr2.fe(0.0f);
            dsr2.fd(f3);
            dsr2.ff(f3);
        }
        dsr2.jU(this.GUID);
        dsr2.Cd(lft.kYQ);
        dsr2.Ce(arc.aRg);
        dsr2.ab(4896);
        dsr2.lR(this.aPE);
        ++this.aPE;
        knr knr2 = (knr)this.MessageDelegator.a(5377, this.GUID, sFGUID);
        knr2.hXf = true;
        knr2.kCX = new igd[]{dsr2};
        dkh.c(0, "SFTestActionHandler", "handleAddFixedModifier() Sending ModifierAddMessage to " + knr2.alC());
        this.MessageDelegator.w(knr2);
    }

    private void c(fdk fdk2, boolean bl2) {
        if (!hip.bqA()) {
            return;
        }
        float f2 = lbh.ckg().IL(1) * 20.0f + 3.0f;
        float f3 = 10.0f;
        SFGUID sFGUID = bvd.i(this.ado(), 3);
        dsr dsr2 = new dsr();
        dsr2.setGUID(this.MessageDelegator.DT());
        dsr2.bm(f2);
        dsr2.Cb(1);
        dsr2.fU(352);
        if (dsr2.bDA() > 0.0 && dsr2.bDJ()) {
            int n2 = (int)dsr2.bDA() * 1;
            float f4 = f3 / (float)n2;
            dkh.c(0, "SFTestActionHandler", "handleAddRandomModifier() ExpirationTime=" + dsr2.bDA() + " NumberOfTicks=" + n2 + " TickIncrease=" + f4);
            dsr2.Cc(n2);
            dsr2.fe(f4);
            dsr2.fd(0.0f);
            dsr2.ff(f3);
        } else if (dsr2.bDA() == -2.0 && dsr2.bDJ()) {
            dsr2.Cc(1);
            dsr2.fd(0.0f);
            dsr2.fe(f3);
            dsr2.fd(0.0f);
            dsr2.ff(0.0f);
        } else {
            dsr2.Cc(0);
            dsr2.fe(0.0f);
            dsr2.fd(f3);
            dsr2.ff(f3);
        }
        dsr2.jU(this.GUID);
        dsr2.Cd(lft.kYQ);
        dsr2.Ce(arc.aRg);
        dsr2.ab(4896);
        dsr2.lR(this.aPE);
        ++this.aPE;
        knr knr2 = (knr)this.MessageDelegator.a(5377, this.GUID, sFGUID);
        knr2.hXf = true;
        knr2.kCX = new igd[]{dsr2};
        dkh.c(0, "SFTestActionHandler", "handleAddRandomModifier() Sending ModifierAddMessage to " + knr2.alC());
        this.MessageDelegator.w(knr2);
    }

    private void d(fdk fdk2, boolean bl2) {
        if (!hip.bqA()) {
            return;
        }
    }

    private void e(fdk fdk2, boolean bl2) {
        if (!hip.bqA()) {
            return;
        }
    }

    private void f(fdk fdk2, boolean bl2) {
        if (!hip.bqA()) {
            return;
        }
    }

    private void g(fdk fdk2, boolean bl2) {
        if (!hip.bqA()) {
            return;
        }
    }
}

