// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class crh
extends cra {
    private String gql = null;
    private String gqm = null;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private SFGUID lms = null;
    int qys = 0;

    public crh() {
        super(true);
        this.bhs(0);
        this.ObjectType = 100;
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
                epd2.ngj = this.gqm;
                epd2.afsq = null;
                epd2.jmw = this.lms;
                epd2.gan = this.bvu();
                this.MessageDelegator.abd(epd2);
                iterator.remove();
            }
        }
        super.bhs(n);
    }

    @Override
    public void bhy(int n) {
        for (SFGUID sFGUID : this.qvl.keySet()) {
            epd epd2 = (epd)this.MessageDelegator.aap(17422, this.getGUID(), sFGUID);
            epd2.afsp = n;
            epd2.gao = this.gql;
            epd2.ngj = this.gqm;
            epd2.afsq = null;
            epd2.jmw = this.lms;
            epd2.gan = this.bvu();
            this.MessageDelegator.abd(epd2);
        }
        this.qvl.clear();
    }

    public List awk(SFGUID sFGUID) {
        Map map2 = this.gxc();
        if (map2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = ner.rzj();
        for (Map.Entry entry : map2.entrySet()) {
            SFGUID sFGUID2 = (SFGUID)entry.getKey();
            SFGUID sFGUID3 = (SFGUID)entry.getValue();
            if (sFGUID3 == null || !sFGUID3.equals(sFGUID)) continue;
            arrayList.add(sFGUID2);
        }
        return arrayList;
    }

    @Override
    public int abt(SFGUID sFGUID, int n) {
        int n2 = this.awf(sFGUID);
        if (n2 == 13) {
            epd epd2 = (epd)this.MessageDelegator.aap(17422, this.getGUID(), sFGUID);
            epd2.afsp = n;
            epd2.gao = this.gql;
            epd2.ngj = this.gqm;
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
            hdp hdp2 = (hdp)this.MessageDelegator.aap(12036, this.getGUID(), net.boyy);
            hdp2.gqm = this.gqm;
            hdp2.gql = this.gql;
            hdp2.afnn = this.qys;
            this.MessageDelegator.abd(hdp2);
            this.qys = 0;
        }
    }

    @Override
    public int bvu() {
        return 3;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.qxr == null || !this.qxr.aaa(sFMessageBase, this)) {
            super.receiveMessage(sFMessageBase);
        }
    }

    public String gxr() {
        return this.gqm;
    }

    public void aew(String string) {
        if (this.gqm == null) {
            if (string == null) {
                return;
            }
            this.gqm = string;
            this.qys |= 2;
        } else {
            if (this.gqm.equals(string)) {
                return;
            }
            this.gqm = string;
            this.qys |= 2;
        }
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

