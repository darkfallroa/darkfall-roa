// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class agm
extends cgf
implements ahg {
    private static Map dbm = ner.rzk();
    private static Map dbn = ner.rzk();
    private static Map dbo = ner.rzk();
    private SFGUID dbp = null;
    private Map dbq = ner.rzk();
    private agz dbr = null;
    private SFGUID dbs = null;
    private SFMessageBase dbt = null;
    private final akh dbu;
    private int dbv;
    private Map dbw = ner.rzk();
    private int dbx;
    private Map dby = ner.rzk();
    private SFGUID dbz;
    private boolean dca;
    private final boolean dcb;

    public agm(akh akh2) {
        this.dbu = akh2;
        this.dbv = 0;
        boolean bl = this.dcb = !this.dbu.ejc;
        if (this.dcb) {
            this.dbr = new agz();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.dcb) {
            lzw lzw2 = (lzw)this.MessageDelegator.aaq(266, this.getGUID(), net.bovq);
            lzw2.ajyf = 0;
            lzw2.NodeID = this.dbu.eja.getNodeID();
            lzw2.agm = SFGUID.RESERVED_GUID;
            lzw2.dhk = SFGUID.RESERVED_GUID;
            lzw2.biug = 5000;
            this.MessageDelegator.aab(lzw2);
        }
    }

    @Override
    public void cleanUp() {
        if (this.dbp != null) {
            lzw lzw2 = (lzw)this.MessageDelegator.aaq(266, SFGUID.RESERVED_GUID, new SFGUID(this.dbp.getNodeID(), 1800, 2));
            lzw2.ajyf = 2;
            lzw2.NodeID = this.dbu.eja.getNodeID();
            lzw2.agm = SFGUID.RESERVED_GUID;
            lzw2.dhk = this.dbp;
            lzw2.biug = 5000;
            this.MessageDelegator.aab(lzw2);
            this.dbp = null;
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 267: {
                this.aaa((lzx)sFMiddlewareMessage);
                return;
            }
            case 268: {
                this.aaa((lzv)sFMiddlewareMessage);
                return;
            }
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    private final void aaa(lzx lzx2) {
        if (!lzx2.agf) {
            return;
        }
        this.dbp = lzx2.dhk;
    }

    private final void aaa(lzv lzv2) {
        assert (this.dbr != null);
        if (this.dbr.aaa(this.MessageDelegator.fcs(), this.dbx, lzv2.biua, lzv2.biub, lzv2.biue, lzv2.biuc, lzv2.biuf, lzv2.biud)) {
            float f = this.dbr.asd();
            for (ahf ahf2 : this.dbw.values()) {
                if (!ahf2.jdg()) continue;
                ahf2.aan(f);
            }
        }
    }

    private SFGUID ari() {
        if (this.dca) {
            return this.dbz;
        }
        if (this.dbu instanceof ake) {
            this.dbz = ((ake)this.dbu).ari();
            this.dca = this.dbz != null;
        } else {
            this.dca = true;
        }
        return this.dbz;
    }

    public final void aaa(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        this.dbs = sFGUID;
        this.dbt = sFMessageBase;
        if (sFGUID != null && this.dby.containsKey(sFGUID)) {
            this.MessageDelegator.abc(sFMessageBase);
            this.dbt = null;
            this.dbs = null;
        }
    }

    public final void aab(SFGUID sFGUID, int n) {
        nhz nhz2 = (nhz)this.dbq.remove(sFGUID);
        if (nhz2 == null) {
            nhz2 = new nhz(n, 0);
        }
        nhz nhz3 = nhz2;
        nhz3.bszw = (Integer)nhz3.bszw + 1;
        this.dbq.put(sFGUID, nhz2);
        this.aaa(null, sFGUID, n);
    }

    public final void aac(SFGUID sFGUID, int n) {
        nhz nhz2 = (nhz)this.dbq.remove(sFGUID);
        if (nhz2 == null) {
            nhz2 = new nhz(n, 0);
        }
        nhz nhz3 = nhz2;
        nhz3.bszw = (Integer)nhz3.bszw - 1;
        if ((Integer)nhz2.bszw > 0) {
            this.dbq.put(sFGUID, nhz2);
        }
        this.aab(null, sFGUID, n);
    }

    public final SFGUID aaa(SFGUID sFGUID, float f, int n) {
        ahh ahh2 = new ahh(sFGUID, f);
        ahh2.aaa(this);
        ahh2.setGUID(this.MessageDelegator.kbu());
        this.dbw.put(sFGUID, ahh2);
        this.MessageDelegator.aaa(ahh2);
        this.aab(sFGUID, n);
        return ahh2.getGUID();
    }

    public final SFGUID aaq(SFGUID sFGUID, float f) {
        iiy iiy2 = new iiy(sFGUID, f);
        iiy2.aaa(this);
        iiy2.setGUID(this.MessageDelegator.kbu());
        this.dbw.put(iiy2.getGUID(), iiy2);
        this.MessageDelegator.aaa(iiy2);
        return iiy2.getGUID();
    }

    public final SFGUID bsb(SFGUID sFGUID) {
        ija ija2 = new ija(sFGUID);
        ija2.aaa(this);
        ija2.setGUID(this.MessageDelegator.kbu());
        this.dbw.put(ija2.getGUID(), ija2);
        this.MessageDelegator.aaa(ija2);
        return ija2.getGUID();
    }

    public final SFGUID aaa(SFVector3 sFVector3, float f) {
        ahi ahi2 = new ahi(sFVector3, f);
        ahi2.aaa(this);
        ahi2.setGUID(this.MessageDelegator.kbu());
        this.dbw.put(ahi2.getGUID(), ahi2);
        this.MessageDelegator.aaa(ahi2);
        return ahi2.getGUID();
    }

    public final void abw(SFGUID sFGUID) {
        ahf ahf2 = (ahf)this.dbw.remove(sFGUID);
        if (ahf2 == null) {
            nhv.aav(5, "SFAreaOfInterestNew", "removeAOI(): Could not find Engine AOI for " + String.valueOf(sFGUID));
            return;
        }
        ahf2.aso();
        ahf2.asp();
        ahf2.aab(this);
        this.MessageDelegator.aoi(ahf2.getGUID());
        this.MessageDelegator.bel(ahf2.getGUID());
    }

    public final float arj() {
        if (this.dbw.isEmpty()) {
            return 0.0f;
        }
        float f = 0.0f;
        int n = 0;
        for (ahf ahf2 : this.dbw.values()) {
            if (!ahf2.jdg()) continue;
            f += ahf2.getInnerRadius();
            ++n;
        }
        if (n == 0) {
            return 0.0f;
        }
        return f /= (float)n;
    }

    public final void aab(SFGUID sFGUID, float f) {
        ahf ahf2 = (ahf)this.dbw.get(sFGUID);
        if (ahf2 != null && ahf2 instanceof ahi) {
            ahi ahi2 = (ahi)ahf2;
            ahf2.aao(f);
        }
    }

    public final void aaa(SFGUID sFGUID, SFVector3 sFVector3) {
        ahf ahf2 = (ahf)this.dbw.get(sFGUID);
        if (ahf2 != null && ahf2 instanceof ahi) {
            ahi ahi2 = (ahi)ahf2;
            ahi2.aav(sFVector3);
        }
    }

    public final boolean ark() {
        return !this.dbw.isEmpty();
    }

    public final void acr(boolean bl) {
        Comparable comparable;
        if (!this.dbw.isEmpty()) {
            ArrayList arrayList = ner.dwb(this.dbw.size());
            arrayList.addAll(this.dbw.keySet());
            Object object = arrayList.iterator();
            while (object.hasNext()) {
                comparable = (SFGUID)object.next();
                this.abw((SFGUID)comparable);
            }
        }
        if (bl && !this.dbq.isEmpty()) {
            for (Object object : this.dbq.keySet()) {
                comparable = (nhz)this.dbq.get(object);
                for (int i = 0; i < (Integer)((nhz)comparable).bszw; ++i) {
                    this.aab(null, (SFGUID)object, (Integer)((nhz)comparable).bszv);
                }
            }
            this.dbq.clear();
        }
    }

    private void aab(SFGUID sFGUID, boolean bl) {
        SFGUID sFGUID2 = this.abx(sFGUID);
        gvc gvc2 = (gvc)this.MessageDelegator.aap(21763, this.GUID, sFGUID2);
        gvc2.eeq = this.dbu.eja;
        gvc2.eer = sFGUID;
        gvc2.eet = bl;
        this.MessageDelegator.abd(gvc2);
        if (!bl) {
            --this.dbv;
        }
    }

    private void aac(SFGUID sFGUID, boolean bl) {
        SFGUID sFGUID2 = this.abx(sFGUID);
        guv guv2 = (guv)this.MessageDelegator.aap(21761, this.GUID, sFGUID2);
        guv2.eeq = this.dbu.eja;
        guv2.dgh = this.ari();
        guv2.eer = sFGUID;
        guv2.eet = bl;
        guv2.eeu = this.dbu.ejc;
        guv2.eev = this.dbu.bgh();
        this.MessageDelegator.abd(guv2);
        if (!bl) {
            ++this.dbv;
        }
    }

    private SFGUID abx(SFGUID sFGUID) {
        if (SFDarkfallConfig.sah()) {
            return net.boyz;
        }
        return net.acu(net.boyz, sFGUID.getNodeID());
    }

    boolean afc(int n) {
        Boolean bl = (Boolean)dbm.get(n);
        if (bl == null) {
            bl = SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucs);
            dbm.put(n, bl);
        }
        return bl;
    }

    boolean afd(int n) {
        Boolean bl = (Boolean)dbn.get(n);
        if (bl == null) {
            bl = SFGamelogicInfo.sby().adz(n, SFResourceConstants.uco);
            dbn.put(n, bl);
        }
        return bl;
    }

    boolean afe(int n) {
        Boolean bl = (Boolean)dbo.get(n);
        if (bl == null) {
            bl = SFGamelogicInfo.sby().adz(n, SFResourceConstants.ucn);
            dbo.put(n, bl);
        }
        return bl;
    }

    private void aad(SFGUID sFGUID, int n) {
        if (!this.afc(n)) {
            return;
        }
        if (this.dbu.ejc) {
            return;
        }
        etn etn2 = (etn)this.MessageDelegator.aap(2333, this.ari(), net.bozb);
        etn2.nsy = net.bmt(sFGUID);
        etn2.afsn = true;
        this.MessageDelegator.abc(etn2);
    }

    private void acb(SFGUID sFGUID, boolean bl) {
        if (this.dbu.ejc) {
            return;
        }
        etn etn2 = (etn)this.MessageDelegator.aap(2333, this.ari(), net.bozb);
        etn2.nsy = net.bmt(sFGUID);
        etn2.afsn = bl;
        etn2.cqqx = true;
        this.MessageDelegator.abc(etn2);
    }

    private void aae(SFGUID sFGUID, int n) {
        if (!this.afc(n)) {
            return;
        }
        if (this.dbu.ejc) {
            return;
        }
        etn etn2 = (etn)this.MessageDelegator.aap(2333, this.ari(), net.bozb);
        etn2.nsy = net.bmt(sFGUID);
        etn2.afsn = false;
        this.MessageDelegator.abc(etn2);
    }

    @Override
    public void aaa(ahf ahf2, SFGUID sFGUID, int n) {
        if (SFDarkfallConfig.sah() && !SFDarkfallConfig.dwp(sFGUID.getNodeID())) {
            return;
        }
        if (ahf2 instanceof ija) {
            this.acb(sFGUID, true);
            return;
        }
        agn agn2 = (agn)this.dby.get(sFGUID);
        if (agn2 == null) {
            agn2 = new agn(this, n);
            this.dby.put(sFGUID, agn2);
            this.aac(sFGUID, false);
            this.aad(sFGUID, n);
            if (agn2.dcg || agn2.dcf || agn2.dch) {
                ++this.dbx;
            }
            if (this.dbs != null && this.dbs.equals(sFGUID)) {
                this.MessageDelegator.abc(this.dbt);
                this.dbt = null;
                this.dbs = null;
            }
        } else {
            ++agn2.dcd;
        }
    }

    @Override
    public void aab(ahf ahf2, SFGUID sFGUID, int n) {
        if (SFDarkfallConfig.sah() && !SFDarkfallConfig.dwp(sFGUID.getNodeID())) {
            return;
        }
        if (ahf2 instanceof ija) {
            this.acb(sFGUID, false);
            return;
        }
        agn agn2 = (agn)this.dby.get(sFGUID);
        if (agn2 == null) {
            assert (false);
            return;
        }
        --agn2.dcd;
        if (agn2.dcd == 0) {
            this.aab(sFGUID, false);
            this.aae(sFGUID, n);
            this.dby.remove(sFGUID);
            if (agn2.dcg || agn2.dcf || agn2.dch) {
                --this.dbx;
            }
        }
    }

    @Override
    public void aaa(ahf ahf2, SFGUID sFGUID) {
        if (SFDarkfallConfig.sah() && !SFDarkfallConfig.dwp(sFGUID.getNodeID())) {
            return;
        }
        agn agn2 = (agn)this.dby.get(sFGUID);
        if (agn2 == null) {
            agn2 = new agn(this, 0);
            this.dby.put(sFGUID, agn2);
            this.aac(sFGUID, true);
        } else {
            ++agn2.dcd;
        }
    }

    @Override
    public void aab(ahf ahf2, SFGUID sFGUID) {
        if (SFDarkfallConfig.sah() && !SFDarkfallConfig.dwp(sFGUID.getNodeID())) {
            return;
        }
        agn agn2 = (agn)this.dby.get(sFGUID);
        if (agn2 == null) {
            assert (false);
            return;
        }
        --agn2.dcd;
        if (agn2.dcd == 0) {
            this.aab(sFGUID, false);
            this.dby.remove(sFGUID);
        }
    }

    public int arl() {
        return this.dbv;
    }

    public int arm() {
        return this.dbx;
    }
}

