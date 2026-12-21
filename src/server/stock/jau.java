// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class jau
extends esw {
    private HashMap jtS = (HashMap)kvs.cgz();
    private cir nj = new cir();
    private fro fVR = null;

    public void doTick(SFGameTime sFGameTime) {
        if (this.nj.isEmpty()) {
            return;
        }
        List list = this.nj.W(sFGameTime.TotalTime);
        if (list == null) {
            return;
        }
        for (lhk lhk2 : list) {
            lhk2.KF(lhk2.clH() + 1);
            if (lhk2.clG()) {
                this.a(lhk2);
                continue;
            }
            if (lhk2.bou() == 0) {
                this.jtS.remove(lhk2.getGUID());
                this.f(lhk2.aj(), lhk2.getGUID(), lhk2.clH());
                continue;
            }
            this.a(lhk2);
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        this.fVR = lp.hR().i(this.MessageDelegator.getGUID().getNodeID(), 15);
        this.fVR.jb(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4353: {
                this.a((bbw)sFMessageBase);
                break;
            }
            case 4355: {
                this.a((cju)sFMessageBase);
                break;
            }
            case 4356: {
                this.a((bgw)sFMessageBase);
                break;
            }
            case 11034: {
                this.c((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private SFGUID DT() {
        return this.fVR.DT();
    }

    private void c(lpv lpv2) {
        if (this.jtS.isEmpty()) {
            return;
        }
        SFGUID sFGUID = lpv2.lqR;
        ArrayList arrayList = kvs.Il(2);
        for (lhk lhk2 : this.jtS.values()) {
            if (!lhk2.aj().equals(sFGUID)) continue;
            arrayList.add(lhk2);
        }
        if (!arrayList.isEmpty()) {
            int n2 = arrayList.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                lhk lhk3 = (lhk)arrayList.get(i2);
                this.A(lhk3.getGUID(), false);
            }
        }
    }

    private void a(bbw bbw2) {
        boolean bl2 = false;
        if (bbw2.bT == null) {
            bl2 = true;
        } else if (bbw2.StartTime < 0.0) {
            bl2 = true;
        } else if (bbw2.mN <= 0.0) {
            bl2 = true;
        } else if (bbw2.bwu < 0) {
            bl2 = true;
        }
        if (bl2) {
            this.O(bbw2.bT, null);
            return;
        }
        SFGUID sFGUID = null;
        switch (bbw2.bwt) {
            case 1: {
                sFGUID = this.a(bbw2.bwt, bbw2.bT, bbw2.StartTime, bbw2.mN, 0, false);
                break;
            }
            case 2: {
                sFGUID = this.a(bbw2.bwt, bbw2.bT, bbw2.StartTime, bbw2.mN, 0, true);
                break;
            }
            case 3: {
                sFGUID = this.a(bbw2.bwt, bbw2.bT, bbw2.StartTime, bbw2.mN, 1, true);
                break;
            }
            case 4: {
                sFGUID = this.a(bbw2.bwt, bbw2.bT, bbw2.StartTime, bbw2.mN, bbw2.bwu, false);
                break;
            }
            default: {
                return;
            }
        }
        if (sFGUID == null) {
            // empty if block
        }
        this.O(bbw2.bT, sFGUID);
    }

    private void a(cju cju2) {
        if (cju2.bwt <= 0) {
            return;
        }
        if (cju2.dt == null) {
            return;
        }
        this.A(cju2.dt, cju2.dGW);
    }

    private void a(bgw bgw2) {
        boolean bl2 = false;
        if (bgw2.dt == null) {
            bl2 = true;
        } else if (bgw2.bT == null) {
            bl2 = true;
        } else if (bgw2.StartTime < 0.0) {
            bl2 = true;
        } else if (bgw2.mN <= 0.0) {
            bl2 = true;
        } else if (bgw2.bwu < 0) {
            bl2 = true;
        }
        if (bl2) {
            this.O(bgw2.bT, null);
            return;
        }
        lhk lhk2 = (lhk)this.jtS.get(bgw2.dt);
        if (lhk2 == null) {
            this.O(bgw2.bT, null);
            return;
        }
        SFGUID sFGUID = null;
        switch (lhk2.getType()) {
            case 1: {
                sFGUID = this.a(lhk2, bgw2.bT, bgw2.StartTime, bgw2.mN, 0);
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                sFGUID = this.a(lhk2, bgw2.bT, bgw2.StartTime, bgw2.mN, bgw2.bwu);
                break;
            }
            case 4: {
                sFGUID = this.a(lhk2, bgw2.bT, bgw2.StartTime, bgw2.mN, bgw2.bwu);
                break;
            }
            default: {
                return;
            }
        }
        if (sFGUID == null) {
            // empty if block
        }
        this.O(bgw2.bT, sFGUID);
    }

    private SFGUID a(int n2, SFGUID sFGUID, double d2, double d3, int n3, boolean bl2) {
        assert (n2 > 0);
        assert (sFGUID != null);
        assert (d2 >= 0.0);
        assert (d3 > 0.0);
        assert (n3 >= 0);
        lhk lhk2 = new lhk();
        lhk2.setType(n2);
        lhk2.setGUID(this.DT());
        lhk2.c(sFGUID);
        lhk2.setStartTime(this.MessageDelegator.yx().TotalTime + d2);
        lhk2.ad(d3);
        lhk2.aZ(lhk2.getStartTime() + lhk2.bow());
        lhk2.yR(n3);
        lhk2.oL(bl2);
        if (lhk2.clG() && lhk2.bou() == 0) {
            this.jtS.put(lhk2.getGUID(), lhk2);
        } else {
            this.jtS.put(lhk2.getGUID(), lhk2);
            this.nj.a(lhk2.bxl(), lhk2);
        }
        return lhk2.getGUID();
    }

    private void A(SFGUID sFGUID, boolean bl2) {
        lhk lhk2;
        assert (sFGUID != null);
        lhk lhk3 = (lhk)this.jtS.remove(sFGUID);
        if (lhk3 == null) {
            return;
        }
        if (lhk3.getType() == 2 || (lhk2 = (lhk)this.nj.b(lhk3.bxl(), lhk3)) == null) {
            // empty if block
        }
        if (bl2) {
            double d2 = this.MessageDelegator.yx().TotalTime - lhk3.getStartTime();
            this.a(lhk3.aj(), lhk3.getGUID(), d2);
        }
    }

    private SFGUID a(lhk lhk2, SFGUID sFGUID, double d2, double d3, int n2) {
        assert (lhk2 != null);
        assert (sFGUID != null);
        assert (d2 >= 0.0);
        assert (d3 > 0.0);
        assert (n2 >= 0);
        this.nj.b(lhk2.bxl(), lhk2);
        lhk2.c(sFGUID);
        lhk2.setStartTime(this.MessageDelegator.yx().TotalTime + d2);
        lhk2.ad(d3);
        lhk2.aZ(lhk2.getStartTime() + lhk2.bow());
        lhk2.yR(n2);
        this.nj.a(lhk2.bxl(), lhk2);
        return lhk2.getGUID();
    }

    private void a(lhk lhk2) {
        assert (lhk2 != null);
        if (lhk2.clG()) {
            lhk2.aZ(this.MessageDelegator.yx().TotalTime + lhk2.bow());
        } else {
            lhk2.aZ(this.MessageDelegator.yx().TotalTime + lhk2.bow());
            lhk2.yR(lhk2.bou() - 1);
        }
        this.nj.a(lhk2.bxl(), lhk2);
        if (lhk2.bou() > 0) {
            this.f(lhk2.aj(), lhk2.getGUID(), lhk2.clH());
        }
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, double d2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (d2 >= 0.0);
        ci ci2 = (ci)this.MessageDelegator.a(4358, this.GUID, sFGUID);
        ci2.dt = sFGUID2;
        ci2.du = d2;
        this.MessageDelegator.x(ci2);
    }

    private void O(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        dzr dzr2 = (dzr)this.MessageDelegator.a(4354, this.GUID, sFGUID);
        dzr2.mP(true);
        dzr2.dt = sFGUID2;
        this.MessageDelegator.x(dzr2);
    }

    private void f(SFGUID sFGUID, SFGUID sFGUID2, int n2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        idt idt2 = (idt)this.MessageDelegator.a(4357, this.GUID, sFGUID);
        idt2.mP(true);
        idt2.dt = sFGUID2;
        idt2.iLS = n2;
        this.MessageDelegator.x(idt2);
    }
}

