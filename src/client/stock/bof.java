// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.SFClanBankAccessPolicy;
import spenefett.gamelogic.framework.object.physicalobject.guardtowers.SFGuardTowerKOSPolicy;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bof {
    private SFGUID lms = null;
    private SFGUID jmw = null;
    private float lmt = 0.0f;
    private float lmu = 0.0f;
    private Map kvn = ner.rzk();
    private Map cckt = ner.rzk();
    private int gqj = 0;
    private int lmv = 0;
    private SFVector3 gqn = null;
    private float gqo = 0.0f;
    private String gql = null;
    private boc lmw = null;
    private bog llw = null;
    private Map lmx = ner.rzk();
    private Map fzn = ner.rzk();
    private boolean lmy = false;
    private double kxr = 0.0;
    private SFCityType kvk = SFCityType.ClanCity;
    private boolean lmz = false;
    private SFClanBankAccessPolicy azgg = SFClanBankAccessPolicy.AccessToAll;
    private SFGuardTowerKOSPolicy kzj = SFGuardTowerKOSPolicy.KillOnlyEnemies;
    private nmc lna = null;
    private static final long ccku = 2000L;

    public bof(bog bog2) {
        assert (bog2 != null);
        this.llw = bog2;
        this.lmw = new boc(this.llw.eig());
    }

    public void initialize() {
        this.lmw.setGUID(this.llw.getMessageDelegator().kbu());
        this.lmw.aaa(this);
        this.llw.getMessageDelegator().aaa(this.lmw);
    }

    public void cleanUp() {
        if (this.lmw.getGUID() != null) {
            this.llw.getMessageDelegator().aoi(this.lmw.getGUID());
        }
        for (SFGUID sFGUID : this.lmx.values()) {
            this.llw.getMessageDelegator().bel(sFGUID);
        }
        for (SFGUID sFGUID : this.fzn.values()) {
            this.llw.getMessageDelegator().bel(sFGUID);
        }
    }

    public void ehr() {
        for (SFGUID sFGUID : this.lmw.eho()) {
            SFGUID sFGUID2 = net.bmt(sFGUID);
            this.alu(sFGUID2);
        }
    }

    public void aaa(evt evt2) {
        this.lmw.aaa(evt2);
    }

    public SFGUID ehs() {
        return this.jmw;
    }

    public void alr(SFGUID sFGUID) {
        this.jmw = sFGUID;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public void als(SFGUID sFGUID) {
        this.lms = sFGUID;
    }

    public SFVector3 dxc() {
        return this.gqn;
    }

    public void abs(SFVector3 sFVector3) {
        this.gqn = sFVector3;
    }

    public float dxb() {
        return this.gqo;
    }

    public void abo(float f) {
        this.gqo = f;
    }

    public int eht() {
        return this.gqj;
    }

    public void aln(int n) {
        this.gqj = n;
    }

    public float ehu() {
        return this.lmu;
    }

    public void afw(float f) {
        this.lmu = f;
    }

    public void aaa(int[] nArray, float[] fArray) {
        if (nArray == null || fArray == null) {
            return;
        }
        assert (nArray.length == fArray.length);
        for (int i = 0; i < nArray.length; ++i) {
            this.kvn.put(nArray[i], Float.valueOf(fArray[i]));
            this.aae(nArray[i], fArray[i]);
        }
    }

    public void aaa(int[] nArray, float[] fArray, int[] nArray2) {
        boolean bl = this.aaa(this.kvn, nArray, fArray, nArray2);
    }

    private boolean aaa(Map map2, int[] nArray, float[] fArray, int[] nArray2) {
        int n;
        boolean bl = false;
        assert (nArray != null);
        assert (fArray != null);
        assert (nArray.length == fArray.length);
        long l = System.currentTimeMillis();
        for (int i = 0; i < nArray.length; ++i) {
            int n2 = nArray[i];
            float f = fArray[i];
            n = nArray2 != null && i < nArray2.length ? nArray2[i] : -1;
            long l2 = n > 0 ? l + (long)n * 1000L : -1L;
            Long l3 = (Long)this.cckt.get(n2);
            long l4 = l3 != null ? l3 : -1L;
            this.cckt.put(n2, l2);
            if (map2.containsKey(n2)) {
                boolean bl2 = ((Float)map2.get(n2)).floatValue() != f;
                boolean bl3 = bof.aac(l4, l2);
                if (!bl2 && !bl3) continue;
                bl = true;
                this.aal(n2, f);
                map2.remove(n2);
                map2.put(n2, Float.valueOf(f));
                continue;
            }
            bl = true;
            map2.put(n2, Float.valueOf(f));
            this.aae(n2, f);
        }
        if (map2.size() != nArray.length) {
            Iterator iterator = map2.keySet().iterator();
            while (iterator.hasNext()) {
                Integer n3 = (Integer)iterator.next();
                boolean bl4 = false;
                for (n = 0; n < nArray.length; ++n) {
                    if (n3 != nArray[n]) continue;
                    bl4 = true;
                    break;
                }
                if (bl4) continue;
                bl = true;
                this.ajw(n3);
                this.cckt.remove(n3);
                iterator.remove();
            }
        }
        return bl;
    }

    private static boolean aac(long l, long l2) {
        if (l <= 0L && l2 <= 0L) {
            return false;
        }
        if (l <= 0L || l2 <= 0L) {
            return true;
        }
        long l3 = l - l2;
        if (l3 < 0L) {
            l3 = -l3;
        }
        return l3 > 2000L;
    }

    private double eer(int n) {
        Long l = (Long)this.cckt.get(n);
        if (l == null || l <= 0L) {
            return -2.0;
        }
        long l2 = l - System.currentTimeMillis();
        if (l2 <= 0L) {
            return -2.0;
        }
        return (double)l2 / 1000.0;
    }

    private azz abl(int n, float f) {
        azz azz2 = new azz();
        azz2.aiu(this.avf(n));
        azz2.abc(this.eer(n));
        azz2.aou(6);
        azz2.aiv(this.llw.eig().getGUID());
        azz2.aox(SFResourceConstants.uxx);
        azz2.apa(n);
        azz2.aov(2);
        nfl nfl2 = (nfl)SFGamelogicInfo.sbv().dxj(n);
        assert (nfl2 != null);
        assert (nfl2.sau() != null);
        assert (nfl2.sau().length == 1);
        azz2.aot(nfl2.sau()[0].AttributeType);
        azz2.ack(f);
        azz2.acm(f);
        azz2.aoz(nfl2.getType());
        azz2.aoy(SFSkillConstants.whd);
        return azz2;
    }

    private void alt(SFGUID sFGUID) {
        if (this.kvn.isEmpty()) {
            return;
        }
        int n = this.kvn.size();
        Map map2 = this.kvn;
        azz[] azzArray = new azz[n];
        int n2 = 0;
        for (Map.Entry entry : map2.entrySet()) {
            azzArray[n2] = this.abl((Integer)entry.getKey(), ((Float)entry.getValue()).floatValue());
            ++n2;
        }
        gbd gbd2 = (gbd)this.llw.getMessageDelegator().aap(5377, this.llw.getGUID(), sFGUID);
        gbd2.airo = true;
        gbd2.airp = azzArray;
        this.llw.getMessageDelegator().abd(gbd2);
    }

    private void alu(SFGUID sFGUID) {
        if (this.kvn.isEmpty()) {
            return;
        }
        int n = this.kvn.size();
        Map map2 = this.kvn;
        SFGUID[] sFGUIDArray = new SFGUID[n];
        int n2 = 0;
        for (Integer n3 : map2.keySet()) {
            sFGUIDArray[n2] = this.avf(n3);
            ++n2;
        }
        gbh gbh2 = (gbh)this.llw.getMessageDelegator().aap(5379, this.llw.getGUID(), sFGUID);
        gbh2.nlw = sFGUIDArray;
        gbh2.airo = true;
        gbh2.xqc = null;
        this.llw.getMessageDelegator().abd(gbh2);
    }

    private void aae(int n, float f) {
        azz[] azzArray = new azz[]{this.abl(n, f)};
        for (SFGUID sFGUID : this.lmw.eho()) {
            SFGUID sFGUID2 = net.bmt(sFGUID);
            gbd gbd2 = (gbd)this.llw.getMessageDelegator().aap(5377, this.llw.getGUID(), sFGUID2);
            gbd2.airo = true;
            gbd2.airp = azzArray;
            this.llw.getMessageDelegator().abd(gbd2);
        }
    }

    private void ajw(int n) {
        SFGUID[] sFGUIDArray = new SFGUID[]{this.avf(n)};
        Set set2 = this.lmw.eho();
        for (SFGUID sFGUID : set2) {
            SFGUID sFGUID2 = net.bmt(sFGUID);
            gbh gbh2 = (gbh)this.llw.getMessageDelegator().aap(5379, this.llw.getGUID(), sFGUID2);
            gbh2.nlw = sFGUIDArray;
            gbh2.airo = true;
            gbh2.xqc = null;
            this.llw.getMessageDelegator().abd(gbh2);
        }
    }

    private Set egm() {
        Set set2 = ner.rzl();
        for (bnv bnv2 : this.llw.eig().efb().values()) {
            if (!bnv2.bla()) continue;
            set2.add(bnv2.ego());
        }
        return set2;
    }

    private void aal(int n, float f) {
        SFGUID sFGUID = this.avf(n);
        boolean bl = this.eer(n) != -2.0;
        for (SFGUID sFGUID2 : this.lmw.eho()) {
            Object object;
            SFGUID sFGUID3 = net.bmt(sFGUID2);
            if (bl) {
                object = new SFGUID[]{sFGUID};
                gbh gbh2 = (gbh)this.llw.getMessageDelegator().aap(5379, this.llw.getGUID(), sFGUID3);
                gbh2.nlw = object;
                gbh2.airo = true;
                gbh2.xqc = null;
                this.llw.getMessageDelegator().abd(gbh2);
                azz[] azzArray = new azz[]{this.abl(n, f)};
                gbd gbd2 = (gbd)this.llw.getMessageDelegator().aap(5377, this.llw.getGUID(), sFGUID3);
                gbd2.airo = true;
                gbd2.airp = azzArray;
                this.llw.getMessageDelegator().abd(gbd2);
                continue;
            }
            object = (gbi)this.llw.getMessageDelegator().aap(5380, this.llw.getGUID(), sFGUID3);
            object.cxi = sFGUID;
            object.hix = f;
            this.llw.getMessageDelegator().abd((SFMessageBase)object);
        }
    }

    private SFGUID avf(int n) {
        if (this.lmx.containsKey(n)) {
            return (SFGUID)this.lmx.get(n);
        }
        SFGUID sFGUID = this.llw.getMessageDelegator().kbu();
        this.lmx.put(n, sFGUID);
        return sFGUID;
    }

    public int ehv() {
        return this.lmv;
    }

    public void avg(int n) {
        this.lmv = n;
    }

    public float ehw() {
        return this.lmt;
    }

    public void afx(float f) {
        this.lmt = f;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
        if (this.gql != null) {
            this.lna = new nmc(this.gql);
        }
    }

    private boolean ehx() {
        return !this.kvn.isEmpty();
    }

    public void alv(SFGUID sFGUID) {
        if (!this.ehx()) {
            return;
        }
        SFGUID sFGUID2 = net.bmt(sFGUID);
        this.alt(sFGUID2);
    }

    public void alw(SFGUID sFGUID) {
        if (!this.ehx()) {
            return;
        }
        SFGUID sFGUID2 = net.bmt(sFGUID);
        this.alu(sFGUID2);
    }

    public void alm(SFGUID sFGUID) {
        this.alu(sFGUID);
        this.lmw.alm(sFGUID);
    }

    public void alx(SFGUID sFGUID) {
    }

    public void aly(SFGUID sFGUID) {
    }

    public void all(SFGUID sFGUID) {
        this.lmw.all(sFGUID);
    }

    public boolean ehy() {
        return this.lmz;
    }

    public void aif(boolean bl) {
        this.lmz = bl;
        this.lmw.ehm();
    }

    public boolean ehz() {
        return this.lmy;
    }

    public void aig(boolean bl) {
        this.lmy = bl;
    }

    public double dzw() {
        return this.kxr;
    }

    public void acu(double d) {
        this.kxr = d;
    }

    public nmc eia() {
        return this.lna;
    }

    public SFCityType dxi() {
        return this.kvk;
    }

    public void aaa(SFCityType sFCityType) {
        this.kvk = sFCityType;
    }

    public SFClanBankAccessPolicy pjk() {
        return this.azgg;
    }

    public void aaa(SFClanBankAccessPolicy sFClanBankAccessPolicy) {
        this.azgg = sFClanBankAccessPolicy;
    }

    public SFGuardTowerKOSPolicy ebw() {
        return this.kzj;
    }

    public void aac(SFGuardTowerKOSPolicy sFGuardTowerKOSPolicy) {
        this.kzj = sFGuardTowerKOSPolicy;
    }
}

