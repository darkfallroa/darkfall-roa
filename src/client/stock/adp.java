// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class adp
extends cgf {
    private Map aqr = ner.rzk();

    @Override
    public void initialize() {
        this.Initialized = true;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            default: 
        }
        assert (false) : "MsgType = " + sFMessageBase.kor();
    }

    public void aab(adk adk2) {
        if (adk2 == null) {
            assert (false);
            return;
        }
        aiq aiq2 = adk2.ael();
        assert (aiq2 != null) : "PSO is null!";
        gpo gpo2 = (gpo)this.MessageDelegator.aap(7683, this.GUID, net.aagg);
        gpo2.bio(adk2.aej());
        gpo2.aam(adk2.aek());
        gpo2.ayj(true);
        gpo2.avt(aiq2.getGUID());
        gpo2.drn = aiq2.axu();
        gpo2.ajcy = aiq2.axw();
        gpo2.ajcz = aiq2.avw();
        gpo2.ajda = aiq2.avy();
        this.MessageDelegator.abd(gpo2);
    }

    public void aaa(adk adk2, int n, String string, SFGUID sFGUID, int n2) {
        adk2.aal(sFGUID);
        adk2.abk(n);
        adk2.aaz(string);
        SFGUID sFGUID2 = null;
        if (n2 == -1) {
            assert (false);
            return;
        }
        sFGUID2 = ngb.sbn().dwy(n2).dlu(50);
        adk2.aam(sFGUID2);
        this.aqr.put(sFGUID2.getObjectSpaceGUID(), adk2);
        SFGUID sFGUID3 = net.ajp(0, sFGUID2.getObjectSpaceGUID());
        adk2.ael().setGUID(sFGUID3);
        adk2.ael().azt().dfe = sFGUID3.getObjectSpaceGUID();
        if (!adk2.isValid()) {
            assert (false);
            return;
        }
    }

    public adk aaa(int n, boolean bl) {
        if (bl) {
            return (adk)this.aqr.remove(n);
        }
        return (adk)this.aqr.get(n);
    }
}

