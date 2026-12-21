// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class flg
extends dqf {
    private Set ggC = kvs.cgA();
    private Map ggD = kvs.cgz();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25601: {
                this.a((fdf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fdf fdf2) {
        jpy jpy2 = (jpy)this.MessageDelegator.a(25602, this.getGUID(), fdf2.cC());
        this.MessageDelegator.a(fdf2, jpy2);
        assert (fdf2.eHW != null);
        if (fdf2.eHW == null) {
            jpy2.fm = false;
            this.MessageDelegator.w(jpy2);
            return;
        }
        gzi gzi2 = new gzi();
        dvv dvv2 = gzi2.lk(fdf2.eHW);
        if (dvv2 == null) {
            assert (false);
            jpy2.fm = false;
            this.MessageDelegator.w(jpy2);
            return;
        }
        if (this.ggC.contains(dvv2.awC())) {
            assert (false);
            jpy2.fm = false;
            this.MessageDelegator.w(jpy2);
            return;
        }
        SFGUID sFGUID = this.MessageDelegator.DT();
        jpy2.fm = true;
        this.MessageDelegator.w(jpy2);
        haq haq2 = new haq();
        haq2.setGUID(sFGUID);
        this.ggD.put(sFGUID, haq2);
        this.MessageDelegator.a(haq2);
        haq2.a(dvv2);
    }
}

