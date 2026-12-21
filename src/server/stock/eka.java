// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class eka
extends esw
implements lct {
    private int fpR = 0;
    private boolean fpS = false;
    private Map fpT = kvs.cgz();
    private Map fpU = kvs.cgz();
    private Map fpV = kvs.cgz();

    SFGUID a(int n2, bup bup2) {
        dd dd2 = new dd(this);
        dd2.GUID = this.MessageDelegator.DT();
        dd2.ff = bup2;
        dd2.fg = n2;
        dd2.fh = 0;
        dd2.fi = 0;
        this.fpV.put(dd2.GUID, dd2);
        return dd2.GUID;
    }

    boolean l(SFGUID sFGUID, boolean bl2) {
        dd dd2 = (dd)this.fpV.remove(sFGUID);
        if (dd2 == null) {
            return false;
        }
        if (bl2) {
            dd2.ff.Xj();
        }
        this.MessageDelegator.gA(dd2.GUID);
        return true;
    }

    SFGUID a(lqm lqm2, float f2, float f3, float f4, float f5) {
        ayg ayg2 = new ayg(this);
        ayg2.GUID = this.MessageDelegator.DT();
        ayg2.bpB = lqm2;
        geb geb2 = (geb)this.MessageDelegator.ef(532);
        geb2.wE = true;
        geb2.i(this.GUID);
        geb2.ey(true);
        geb2.b(true);
        geb2.c(true);
        geb2.a(SFGUID.DUMMY_GUID);
        geb2.OuterRadius = f5;
        geb2.ggh = new SFVector3(f2, f3, f4);
        this.MessageDelegator.a(geb2);
        ayg2.bpA = geb2;
        this.fpT.put(ayg2.GUID, ayg2);
        return ayg2.GUID;
    }

    void m(SFGUID sFGUID, boolean bl2) {
        ayg ayg2 = (ayg)this.fpT.get(sFGUID);
        if (ayg2.bpA != null) {
            ayg2.ScheduledForRemoval = true;
        } else {
            this.gd(ayg2.GUID);
        }
        if (bl2) {
            ayg2.bpB.cpl();
        }
    }

    void gd(SFGUID sFGUID) {
        ayg ayg2 = (ayg)this.fpT.remove(sFGUID);
        assert (ayg2.ab != null);
        assert (ayg2.bpA == null);
        agc agc2 = (agc)this.MessageDelegator.ef(535);
        agc2.i(this.GUID);
        agc2.ey(false);
        agc2.a(ayg2.ab);
        this.MessageDelegator.a(agc2);
        this.MessageDelegator.gA(sFGUID);
        this.fpU.remove(ayg2.ab);
    }

    public void a(fwe fwe2) {
        for (ayg ayg2 : this.fpT.values()) {
            if (ayg2.bpA == null || !ayg2.bpA.getGUID().equals(fwe2.pt)) continue;
            ayg2.bpA = null;
            if (fwe2.getResult() != 0) {
                ayg2.ab = SFGUID.RESERVED_GUID;
            } else {
                ayg2.ab = fwe2.Jr();
                this.fpU.put(ayg2.ab, ayg2);
            }
            return;
        }
    }

    public void a(fif fif2) {
        ayg ayg2 = (ayg)this.fpU.get(fif2.ckF);
        if (ayg2 == null) {
            return;
        }
        boolean bl2 = false;
        if (fif2.egx != null && fif2.egx.length != 0) {
            for (SFGUID sFGUID : fif2.egx) {
                if (!ayg2.bpC.remove(sFGUID)) continue;
                bl2 = true;
            }
        }
        if (fif2.egu != null && fif2.egu.length != 0) {
            int n2 = fif2.egu.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                SFGUID sFGUID;
                int n3 = fif2.egv[i2];
                if (!lft.Kn(n3) || ayg2.bpC.contains(sFGUID = fif2.egu[i2])) continue;
                ayg2.bpC.add(sFGUID);
                bl2 = true;
            }
        }
        if (bl2) {
            ayg2.bpB.LF(ayg2.bpC.size());
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 512: {
                this.a((fwe)sFResponseBase);
                break;
            }
            case 530: {
                this.a((fif)sFResponseBase);
                break;
            }
            case 531: {
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    void a(bkk bkk2) {
        this.fpS = false;
        for (dd dd2 : this.fpV.values()) {
            if (dd2.fh + dd2.fg > this.fpR) continue;
            dd2.fh = this.fpR;
            dd2.fi = bkk2.cxD;
            dd2.ff.jy(dd2.fi);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11086: {
                this.a((bkk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.fpV.isEmpty()) {
            return;
        }
        if (this.fpS) {
            return;
        }
        if (sFGameTime.TotalTime - (double)this.fpR >= 1.0) {
            this.fpR = (int)sFGameTime.TotalTime;
            aen aen2 = (aen)this.MessageDelegator.a(11085, this.getGUID(), bvd.cWf);
            this.MessageDelegator.y(aen2);
            this.fpS = true;
        }
    }
}

