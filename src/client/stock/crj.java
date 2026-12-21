// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class crj
extends cra {
    private String gql = null;
    private SFRaceAlliance dnn = SFRaceAlliance.UNKNOWN;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private SFGUID lms = null;
    int qys = 0;

    public crj() {
        super(true);
        this.bhs(0);
        this.ObjectType = 159;
    }

    @Override
    public void bhs(int n) {
        if (this.gwq() > n) {
            int n2 = this.gwq() - n;
            Iterator iterator = this.qvl.keySet().iterator();
            for (int i = 0; iterator.hasNext() && i < n2; ++i) {
                SFGUID sFGUID = (SFGUID)iterator.next();
                epd epd2 = (epd)this.MessageDelegator.aap(17422, this.getGUID(), sFGUID);
                epd2.afsp = 2;
                epd2.gao = this.gql;
                epd2.afsq = null;
                epd2.jmw = this.lms;
                epd2.gan = this.bvu();
                this.MessageDelegator.abd(epd2);
                iterator.remove();
            }
        }
        super.bhs(n);
    }

    public void aaa(eol eol2) {
        if (!this.qvl.containsKey(eol2.dbz)) {
            return;
        }
        if (eol2.afmq != this.dnn.ordinal() || !eol2.fxx || !this.bht(eol2.dak)) {
            this.abt(eol2.dbz, 13);
        }
    }

    @Override
    public void bhy(int n) {
        for (SFGUID sFGUID : this.qvl.keySet()) {
            epd epd2 = (epd)this.MessageDelegator.aap(17422, this.getGUID(), sFGUID);
            epd2.afsp = n;
            epd2.gao = this.gql;
            epd2.afsq = null;
            epd2.jmw = this.lms;
            epd2.gan = this.bvu();
            this.MessageDelegator.abd(epd2);
        }
        this.qvl.clear();
    }

    @Override
    public int abt(SFGUID sFGUID, int n) {
        int n2 = this.awf(sFGUID);
        if (n2 == 13) {
            epd epd2 = (epd)this.MessageDelegator.aap(17422, this.getGUID(), sFGUID);
            epd2.afsp = n;
            epd2.gao = this.gql;
            epd2.afsq = null;
            epd2.jmw = this.lms;
            epd2.gan = this.bvu();
            this.MessageDelegator.abd(epd2);
        }
        return n2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.qys != 0) {
            hdw hdw2 = (hdw)this.MessageDelegator.aap(12059, this.getGUID(), net.boyy);
            hdw2.gql = this.gql;
            hdw2.grq = this.eae().ordinal();
            hdw2.afnn = this.qys;
            this.MessageDelegator.abd(hdw2);
            this.qys = 0;
        }
    }

    @Override
    public int bvu() {
        return 7;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            super.receiveMessage(sFMessageBase);
        }
    }

    public SFRaceAlliance eae() {
        return this.dnn;
    }

    public void aad(SFRaceAlliance sFRaceAlliance) {
        if (sFRaceAlliance == this.dnn) {
            return;
        }
        this.dnn = sFRaceAlliance;
        this.qys |= 2;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        if (this.gql == null) {
            this.gql = string;
        } else {
            if (this.gql.equals(string)) {
                return;
            }
            this.qys |= 1;
        }
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        this.gqn = sFVector3;
    }

    public float dxb() {
        return this.gqo;
    }

    public void abo(float f) {
        this.gqo = f;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }
}

