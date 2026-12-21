// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cun
extends esw {
    private Map eag = kvs.cgz();

    @Override
    public void initialize() {
        this.Initialized = true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            default: 
        }
        assert (false) : "MsgType = " + sFMessageBase.caC();
    }

    public void b(ee ee2) {
        if (ee2 == null) {
            assert (false);
            return;
        }
        jis jis2 = ee2.cE();
        assert (jis2 != null) : "PSO is null!";
        dob dob2 = (dob)this.MessageDelegator.a(7683, this.GUID, bvd.cWf);
        dob2.fx(ee2.cC());
        dob2.m(ee2.cD());
        dob2.fs(true);
        dob2.bq(jis2.getGUID());
        dob2.kX = jis2.uw();
        dob2.exv = jis2.uy();
        dob2.exw = jis2.us();
        dob2.exx = jis2.ut();
        this.MessageDelegator.w(dob2);
    }

    public void a(ee ee2, int n2, String string, SFGUID sFGUID, int n3) {
        ee2.l(sFGUID);
        ee2.L(n2);
        ee2.s(string);
        SFGUID sFGUID2 = null;
        if (n3 == -1) {
            assert (false);
            return;
        }
        sFGUID2 = lp.hR().aO(n3).ul(50);
        ee2.m(sFGUID2);
        this.eag.put(sFGUID2.getObjectSpaceGUID(), ee2);
        SFGUID sFGUID3 = bvd.T(0, sFGUID2.getObjectSpaceGUID());
        ee2.cE().setGUID(sFGUID3);
        ee2.cE().bRt().M = sFGUID3.getObjectSpaceGUID();
        if (!ee2.isValid()) {
            assert (false);
            return;
        }
    }

    public ee n(int n2, boolean bl2) {
        if (bl2) {
            return (ee)this.eag.remove(n2);
        }
        return (ee)this.eag.get(n2);
    }
}

