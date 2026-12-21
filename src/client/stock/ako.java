// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFObjectSpaceInfoManager;
import spenefett.gamelogic.framework.clientcontrol.SFSubscriptionConstants;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.jni.SFJNStub;

public class ako
extends akn {
    private static final int cgul = 200;
    private final LinkedList cgum = new LinkedList();
    public static final boolean ekt = false;
    final ajx eku;
    public final akf ekv;
    public final SFObjectSpaceInfoManager ekw;
    public final akk ekx;
    private alg dfl;
    private List eky = ner.rzj();
    private List ekz = ner.rzj();
    private List ela = ner.rzj();
    private List elb = ner.rzj();
    private List elc = ner.rzj();
    private HashSet eld = (HashSet)ner.rzl();
    private HashMap ele = (HashMap)ner.rzk();
    private IdentityHashMap elf = new IdentityHashMap();
    private IdentityHashMap elg = new IdentityHashMap();
    private HashMap elh = (HashMap)ner.rzk();
    private HashMap eli = (HashMap)ner.rzk();
    private List dgp = ner.rzj();
    private static final int elj = 200;
    private static long[] elk = new long[200];
    private static boolean[] ell = new boolean[200];
    private static int[] elm = new int[200];
    private static int[] eln = new int[200];
    private static int[] elo = new int[200];
    private static int[] elp = new int[200];
    private static int[] elq = new int[200];
    private static float[] elr = new float[200];
    private static float[] els = new float[200];
    private static float[] elt = new float[200];
    private static float[] elu = new float[200];
    private long elv = 1L;
    private static int elw = 0;

    public ako() {
        this.eku = new ajx(this);
        this.ekv = new akf(this);
        this.ekw = new SFObjectSpaceInfoManager();
        this.ekx = new akk(this);
    }

    @Override
    public final void initialize() {
        super.initialize();
        this.eku.setGUID(net.bozm);
        this.MessageDelegator.aaa(this.eku);
        this.ekv.setGUID(net.bozn);
        this.MessageDelegator.aaa(this.ekv);
        mar mar2 = (mar)this.MessageDelegator.aaq(275, this.getGUID(), new SFGUID(this.getGUID().getNodeID(), 1800, 2));
        mar2.ajyf = 0;
        mar2.ned = 1000;
        mar2.ajnu = true;
        mar2.dhk = this.getGUID();
        mar2.ajnd = 1024;
        this.MessageDelegator.aab(mar2);
    }

    private final SFGUID bgn() {
        long l = 0xFFF9000000000000L | (long)net.boqm << 38;
        long l2 = this.elv | l;
        ++this.elv;
        return new SFGUID(l2);
    }

    private SFGUID aab(akq akq2) {
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = akq2.emb.ari();
        sFGUID = sFGUID2 != null ? net.aal(akq2.ema.cci(), akq2.emb.eja.getNodeID(), sFGUID2.getObjectSpaceGUID()) : net.acu(akq2.ema.cci(), akq2.emb.eja.getNodeID());
        return sFGUID;
    }

    private void aab(akq akq2, boolean bl) {
        assert (akq2 != null);
        if (akq2.ema.ccj() == 37 && dyv.cgp(akq2.ema.cck()) == 1024) {
            return;
        }
        SFGUID sFGUID = this.aab(akq2);
        gze gze2 = (gze)this.MessageDelegator.aap(11033, this.GUID, akq2.emb.eja);
        gze2.goz = 2;
        gze2.eer = sFGUID;
        gze2.ObjectType = akq2.ema.ccj();
        gze2.gyv = akq2.ema.cck();
        if (bl) {
            this.MessageDelegator.abc(gze2);
        } else {
            this.ela.add(gze2);
        }
    }

    private void aac(akq akq2) {
        boolean bl = akq2.emg;
        if (bl) {
            this.aae(akq2);
        }
        akq2.emb.aaa(akq2);
        if (bl) {
            this.aad(akq2);
        }
    }

    private void aad(akq akq2) {
        maf maf2;
        assert (!akq2.emg);
        this.aac(akq2);
        awk awk2 = akq2.ema;
        if (awk2.gyz == null && awk2.gza == null) {
            awk2.gza = akq2;
            akq2.emg = true;
            return;
        }
        SFGUID sFGUID = awk2.ccq() ? akq2.emb.eja : this.aab(akq2);
        aih aih2 = awk2.aar(akq2.emc);
        if (aih2 == null) {
            aih2 = awk2.aab(this.bgn(), akq2.emc);
            maf2 = (maf)this.MessageDelegator.aaq(281, this.getGUID(), net.boze);
            maf2.dnz = aih2.dnz;
            maf2.fux = new SFGUID[]{sFGUID};
            maf2.zie = 0;
            this.MessageDelegator.aab(maf2);
        } else {
            maf2 = (maf)this.MessageDelegator.aaq(281, this.getGUID(), net.boze);
            maf2.dnz = aih2.dnz;
            maf2.fux = new SFGUID[]{sFGUID};
            maf2.zie = 2;
            this.MessageDelegator.aab(maf2);
        }
        ++aih2.dcd;
        akq2.emg = true;
        if (awk2.gza != null) {
            aih2 = awk2.aar(awk2.gza.emc);
            if (aih2 == null) {
                aih2 = awk2.aab(this.bgn(), awk2.gza.emc);
                maf2 = (maf)this.MessageDelegator.aaq(281, this.getGUID(), net.boze);
                maf2.dnz = aih2.dnz;
                maf2.fux = new SFGUID[]{awk2.ccq() ? awk2.gza.emb.eja : this.aab(awk2.gza)};
                maf2.zie = 0;
                this.MessageDelegator.aab(maf2);
            } else {
                maf2 = (maf)this.MessageDelegator.aaq(281, this.getGUID(), net.boze);
                maf2.dnz = aih2.dnz;
                maf2.fux = new SFGUID[]{awk2.ccq() ? awk2.gza.emb.eja : this.aab(awk2.gza)};
                maf2.zie = 2;
                this.MessageDelegator.aab(maf2);
            }
            awk2.gza = null;
            ++aih2.dcd;
        }
    }

    private void aae(akq akq2) {
        assert (akq2.emg);
        awk awk2 = akq2.ema;
        SFGUID sFGUID = awk2.ccq() ? akq2.emb.eja : this.aab(akq2);
        if (awk2.gza != null) {
            if (awk2.gza != akq2) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "removeSubscriptionFromMulticast(): SingleSubscription in " + String.valueOf(awk2) + " isn't same as " + String.valueOf(akq2));
                assert (false);
                return;
            }
            awk2.gza = null;
            akq2.emg = false;
            return;
        }
        aih aih2 = awk2.aar(akq2.emc);
        if (aih2 == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "removeSubscriptionFromMulticast(): Stateobject " + String.valueOf(awk2) + " doesn't have a multicast group for propertyindexmask in " + String.valueOf(akq2));
            assert (false);
            return;
        }
        --aih2.dcd;
        if (aih2.dcd == 0) {
            awk2.aaq(aih2.doa);
            maf maf2 = (maf)this.MessageDelegator.aaq(281, this.getGUID(), net.boze);
            maf2.zie = 1;
            maf2.dnz = aih2.dnz;
            this.MessageDelegator.aab(maf2);
        } else {
            maf maf3 = (maf)this.MessageDelegator.aaq(281, this.getGUID(), net.boze);
            maf3.zie = 3;
            maf3.dnz = aih2.dnz;
            maf3.fux = new SFGUID[]{sFGUID};
            this.MessageDelegator.aab(maf3);
        }
        akq2.emg = false;
    }

    private void aaa(awk awk2, long l, SFGUID sFGUID) {
        assert (awk2 != null);
        this.dgp.clear();
        boolean bl = awk2 instanceof awv;
        if (!SFStateObjectConstants$StateObjectTypes.containsNoProperties(awk2.ccg())) {
            int n;
            Object object;
            awk2.aab(this.dfl.bin() - 1, this.dgp);
            if (!ajm.aam(l)) {
                int n2;
                object = ajm.aak(l);
                if (object != null) {
                    n2 = ((int[])object).length;
                    for (n = 0; n < n2; ++n) {
                        awk2.aaa((int)object[n], this.dfl.bin() - 1, this.dgp);
                    }
                }
                if ((object = ajm.aal(l)) != null) {
                    n2 = ((Object)object).length;
                    for (n = 0; n < n2; ++n) {
                        awk2.aab((int)object[n], this.dfl.bin() - 1, this.dgp);
                    }
                }
            }
            if (this.dgp.isEmpty() && !bl) {
                return;
            }
            if (ajm.aaj(l)) {
                object = this.dgp.iterator();
                while (object.hasNext()) {
                    n = ((asq)object.next()).dhv;
                    if (!ajm.aaa(l, n)) continue;
                    object.remove();
                }
                if (this.dgp.isEmpty() && !bl) {
                    return;
                }
            }
        }
        int n = this.dfl.bin() - 1;
        if (bl && !awk2.amz(5)) {
            awv awv2 = (awv)awk2;
            if (!ajm.aaa(l, 5)) {
                int n3;
                if (awv2.hak < 0) {
                    awv2.hak = nih.dxt(awv2.cbv());
                }
                nip[] nipArray = awv2.cdc();
                int n4 = n3 + 3;
                for (n3 = awv2.cdd(); n3 < n4; ++n3) {
                    int n5 = n3 % 3;
                    if (nipArray[n5] == null || nipArray[n5].gli <= n) continue;
                    this.aaa(sFGUID, awv2.hak, nipArray[n5]);
                }
            }
        }
        Collections.sort(this.dgp);
        asq[] asqArray = this.dgp.toArray(new asq[this.dgp.size()]);
        if (awk2.ccq()) {
            this.aaa(sFGUID, awk2.ccj(), awk2.cci(), asqArray);
        } else if (asqArray.length > 0) {
            this.aaa(sFGUID, awk2.cci(), asqArray);
        }
    }

    private void aae(awk awk2) {
        if (awk2.gyz == null && awk2.gza == null) {
            return;
        }
        if (awk2.gyz != null) {
            for (int i = 0; i < awk2.gyz.length; ++i) {
                aih aih2 = awk2.gyz[i];
                this.aaa(awk2, aih2.doa, aih2.dnz);
            }
        }
        if (awk2.gza != null) {
            this.aaa(awk2, awk2.gza.emc, awk2.ccq() ? awk2.gza.emb.eja : this.aab(awk2.gza));
        }
    }

    private void aaf(akq akq2) {
        asq[] asqArray;
        assert (akq2 != null);
        awk awk2 = akq2.ema;
        this.dgp.clear();
        boolean bl = awk2 instanceof awv;
        if (!SFStateObjectConstants$StateObjectTypes.containsNoProperties(awk2.ccg())) {
            awk2.aab(-1, this.dgp);
            if (!akq2.bgt()) {
                int n;
                int n2;
                asqArray = (asq[])akq2.bgu();
                if (asqArray != null) {
                    n2 = asqArray.length;
                    for (n = 0; n < n2; ++n) {
                        awk2.aaa((int)asqArray[n], -1, this.dgp);
                    }
                }
                if ((asqArray = (asq[])akq2.bgv()) != null) {
                    n2 = asqArray.length;
                    for (n = 0; n < n2; ++n) {
                        awk2.aab((int)asqArray[n], -1, this.dgp);
                    }
                }
            }
        }
        if (bl && (asqArray = ((awv)awk2).cde()) != null) {
            this.dgp.add(asqArray);
        }
        Collections.sort(this.dgp);
        asqArray = this.dgp.toArray(new asq[this.dgp.size()]);
        if (asqArray != null && asqArray.length > 0) {
            this.aaa(akq2.emb, this.aab(akq2), awk2.ccj(), awk2.cck(), asqArray);
        } else {
            this.aaa(akq2.emb, this.aab(akq2), awk2.ccj(), awk2.cck(), null);
        }
    }

    public final void aad(akh akh2) {
        if (akh2 == null) {
            return;
        }
        for (qot qot2 : this.cgum) {
            if (qot2.cgun != akh2) continue;
            nhv.aav(4, "SFSubscriptionManagerServerNew", "[#328] resync already in flight for " + String.valueOf(akh2.eja) + " (" + qot2.cgup + " of " + qot2.cguo.size() + " emitted) - RESTARTING it; the client grafted again and never saw the rest of the envelope");
            qot2.veh();
            this.aab(akh2, 8);
            return;
        }
        qot qot3 = new qot(akh2);
        this.cgum.add(qot3);
        this.aab(akh2, 8);
        nhv.aav(2, "SFSubscriptionManagerServerNew", "[#328] resync queued for " + String.valueOf(akh2.eja) + ": " + qot3.cguo.size() + " subscriptions, " + this.cgum.size() + " job(s) pending");
    }

    private void veg() {
        int n = 200;
        while (n > 0 && !this.cgum.isEmpty()) {
            qot qot2 = (qot)this.cgum.getFirst();
            if (this.ekv.afb(qot2.cgun.eja) != qot2.cgun) {
                nhv.aav(2, "SFSubscriptionManagerServerNew", "[#328] resync abandoned for " + String.valueOf(qot2.cgun.eja) + " - subscriber no longer current after " + qot2.cgup + " of " + qot2.cguo.size());
                this.cgum.removeFirst();
                continue;
            }
            while (n > 0 && qot2.edw < qot2.cguo.size()) {
                SFGUID sFGUID = (SFGUID)qot2.cguo.get(qot2.edw++);
                --n;
                akq akq2 = qot2.cgun.afh(sFGUID);
                if (akq2 == null) continue;
                if (!(akq2.ema instanceof awc) && this.dfl.aet(sFGUID) == null) {
                    ++qot2.cguq;
                    continue;
                }
                if (this.elg.containsKey(akq2)) continue;
                this.aaf(akq2);
                ++qot2.cgup;
            }
            if (qot2.edw < qot2.cguo.size()) continue;
            if (!qot2.cgur) {
                qot2.cgur = true;
                break;
            }
            this.aab(qot2.cgun, 16);
            nhv.aav(2, "SFSubscriptionManagerServerNew", "[#328] resync complete for " + String.valueOf(qot2.cgun.eja) + ": emitted " + qot2.cgup + " of " + qot2.cguo.size() + ", skipped " + qot2.cguq + " subscription(s) whose object no longer exists");
            this.cgum.removeFirst();
        }
    }

    @Override
    protected void bgf() {
        SFMessageBase sFMessageBase;
        int n;
        int n2;
        this.veg();
        this.ekv.bgf();
        if (!this.ekz.isEmpty()) {
            n2 = this.ekz.size();
            for (n = 0; n < n2; ++n) {
                sFMessageBase = (SFMessageBase)this.ekz.get(n);
                if (sFMessageBase instanceof guv) {
                    this.aaa((guv)sFMessageBase);
                    continue;
                }
                if (sFMessageBase instanceof guw) {
                    this.aaa((guw)sFMessageBase);
                    continue;
                }
                nhv.aav(5, "SFSubscriptionManagerServerNew", "doTick(): Can't happen. " + String.valueOf(sFMessageBase));
                assert (false);
            }
            this.ekz.clear();
        }
        if (!this.elb.isEmpty()) {
            for (maf maf2 : this.elb) {
                this.MessageDelegator.aab(maf2);
            }
            this.elb.clear();
        }
        if (!this.elf.isEmpty()) {
            for (awk awk2 : this.elf.keySet()) {
                this.aae(awk2);
            }
            this.elf.clear();
            this.bgq();
        }
        if (!this.elg.isEmpty()) {
            for (akq akq2 : this.elg.keySet()) {
                this.aaf(akq2);
                this.aad(akq2);
            }
            this.elg.clear();
        }
        if (!this.eky.isEmpty()) {
            Iterator iterator = this.eky.iterator();
            while (iterator.hasNext()) {
                if (!this.aaa((gxo)iterator.next())) continue;
                iterator.remove();
            }
        }
        if (!this.ela.isEmpty()) {
            n2 = this.ela.size();
            for (n = 0; n < n2; ++n) {
                sFMessageBase = (SFMessageBase)this.ela.get(n);
                this.MessageDelegator.abc(sFMessageBase);
            }
            this.ela.clear();
        }
        this.dfl.bik().afj(this.ekp);
        if (!this.elh.isEmpty()) {
            for (akr akr2 : this.elh.values()) {
                if (!akr2.aar(this.MessageDelegator.fcs())) continue;
                this.aaa(akr2);
            }
        }
    }

    private void aaa(akr akr2) {
        gvf gvf2 = (gvf)this.MessageDelegator.aap(21773, this.getGUID(), akr2.emt);
        gvf2.dhk = akr2.emu;
        gvf2.ajxv = akr2.emw;
        this.ekv.aaa(akr2, gvf2);
        this.MessageDelegator.abc(gvf2);
    }

    @Override
    protected void bgm() {
        this.dfl.aig(this.ekp);
    }

    public alg bgo() {
        return this.dfl;
    }

    public void aaa(alg alg2) {
        this.dfl = alg2;
    }

    public final void aab(awj awj2) {
        this.ekx.aaa(awj2);
    }

    public final void aaf(awk awk2) {
        this.ekx.aac(awk2);
        this.aaa(awk2, true);
    }

    public final void aag(awk awk2) {
        this.ekx.aad(awk2);
        this.eli.remove(awk2.cci());
    }

    public final void aah(awk awk2) {
        if (awk2 == null) {
            return;
        }
        if ((awk2.gyz == null || awk2.gyz.length == 0) && awk2.gza == null) {
            return;
        }
        this.elf.put(awk2, awk2);
    }

    void aaa(awk awk2, boolean bl) {
        akp akp2 = (akp)this.eli.remove(awk2.cci());
        if (akp2 == null) {
            return;
        }
        if (bl && akp2.elz != null) {
            for (Object object : akp2.elz) {
                this.aaa(awk2, (ajn)object);
            }
        }
        if (akp2.ely != null) {
            for (Object object : akp2.ely) {
                this.aah((SFMessageBase)object);
            }
        }
    }

    private void aaa(ajn ajn2) {
        akp akp2 = (akp)this.eli.get(ajn2.eer);
        if (akp2 == null) {
            akp2 = new akp(this);
            this.eli.put(ajn2.eer, akp2);
        }
        if (akp2.elz == null) {
            akp2.elz = ner.dwb(1);
        }
        akp2.elz.add(ajn2);
    }

    private void aab(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        akp akp2 = (akp)this.eli.get(sFGUID);
        if (akp2 == null) {
            akp2 = new akp(this);
            this.eli.put(sFGUID, akp2);
        }
        if (akp2.ely == null) {
            akp2.ely = ner.dwb(1);
        }
        akp2.ely.add(sFMessageBase);
    }

    private void aaa(awk awk2, ajn ajn2) {
        if (ajn2.eew) {
            guv guv2 = (guv)this.MessageDelegator.aap(21761, this.GUID, this.GUID);
            guv2.eet = ajn2.eet;
            guv2.eeq = ajn2.eeq;
            guv2.eer = ajn2.eer;
            guv2.eeu = ajn2.eeu;
            guv2.eev = ajn2.eev;
            this.aaa(guv2);
        } else {
            guw guw2 = (guw)this.MessageDelegator.aap(21762, this.GUID, this.GUID);
            guw2.eeq = ajn2.eeq;
            guw2.ajev = new SFGUID[]{ajn2.eer};
            guw2.eex = ajn2.eex;
            guw2.ees = ajn2.ees;
            this.aaa(guw2);
        }
    }

    private void aah(SFMessageBase sFMessageBase) {
        this.receiveMessage(sFMessageBase);
    }

    private void aaa(mas mas2) {
        if (!mas2.bixy) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleMiddlewareTrafficSensorResponseMessage(): Could not create traffic sensor");
            assert (false);
        } else {
            nhv.aav(3, "SFSubscriptionManagerServerNew", "handleMiddlewareTrafficSensorEventMessage(): Created traffic sensor");
        }
    }

    private void aaa(maq maq2) {
        agz.dfp.aaa(this.MessageDelegator.fcs(), maq2.bixd);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 276: {
                this.aaa((mas)sFMiddlewareMessage);
                break;
            }
            case 277: {
                this.aaa((maq)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11013: {
                this.aaa((gwv)sFMessageBase);
                break;
            }
            case 11116: {
                this.aaa((gxd)sFMessageBase);
                break;
            }
            case 11787: {
                this.aad((fuh)sFMessageBase);
                break;
            }
            case 11046: {
                this.aaa((gyl)sFMessageBase);
                break;
            }
            case 11095: {
                this.aaa((gzm)sFMessageBase);
                break;
            }
            case 11055: {
                this.eky.add((gxo)sFMessageBase);
                break;
            }
            case 11097: {
                this.aaa((gxz)sFMessageBase);
                break;
            }
            case 13061: {
                this.aaa((gsj)sFMessageBase);
                break;
            }
            case 16652: {
                this.aaa((feq)sFMessageBase);
                break;
            }
            case 21769: {
                this.aaa((gux)sFMessageBase);
                break;
            }
            case 21761: {
                guv guv2 = (guv)sFMessageBase;
                if (guv2.eeq == null) {
                    nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): SubscriberGUID is null.");
                    return;
                }
                if (guv2.eer == null) {
                    nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): ObjectGUID is null.");
                    return;
                }
                if (guv2.eev == null) {
                    nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): KeySet is null.");
                    return;
                }
                this.ekz.add(guv2);
                break;
            }
            case 21763: {
                this.aaa((gvc)sFMessageBase);
                break;
            }
            case 21762: {
                guw guw2 = (guw)sFMessageBase;
                if (guw2.eeq == null) {
                    nhv.aav(5, "SFSubscriptionManagerServerNew", "receiveMessage(): SubscriberGUID is null for " + String.valueOf(guw2));
                    return;
                }
                if (guw2.ajev == null) {
                    nhv.aav(5, "SFSubscriptionManagerServerNew", "receiveMessage(): ObjectGUIDs array is null for " + String.valueOf(guw2));
                    return;
                }
                this.ekz.add(guw2);
                break;
            }
            case 21764: {
                this.aaa((gvd)sFMessageBase);
                break;
            }
            case 21765: {
                this.aab((gvi)sFMessageBase);
                break;
            }
            case 21766: {
                this.aaa((guu)sFMessageBase);
                break;
            }
            case 21767: {
                this.aaa((gve)sFMessageBase);
                break;
            }
            case 21770: {
                this.aaa((gvb)sFMessageBase);
                break;
            }
            case 21771: {
                this.aaa((gvg)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void aaa(gvb gvb2) {
        if (gvb2.ajxs) {
            if ((gvb2.ajxt & 1) != 0) {
                agz.dfp.acv(gvb2.doe);
            }
            if ((gvb2.ajxt & 2) != 0) {
                agz.dfp.aap(gvb2.dof);
            }
            if ((gvb2.ajxt & 4) != 0) {
                agz.dfp.aaq(gvb2.dog);
            }
            if ((gvb2.ajxt & 8) != 0) {
                agz.dfp.aar(gvb2.doh);
            }
            if ((gvb2.ajxt & 0x10) != 0) {
                agz.dfp.aas(gvb2.doi);
            }
            if ((gvb2.ajxt & 0x20) != 0) {
                agz.dfp.aat(gvb2.doj);
            }
            if ((gvb2.ajxt & 0x40) != 0) {
                agz.dfp.aau(gvb2.dok);
            }
            if ((gvb2.ajxt & 0x80) != 0) {
                agz.dfp.aav(gvb2.dol);
            }
            if ((gvb2.ajxt & 0x100) != 0) {
                agz.dfp.aaw(gvb2.dom);
            }
            if ((gvb2.ajxt & 0x200) != 0) {
                agz.dfp.acw(gvb2.don);
            }
            if ((gvb2.ajxt & 0x400) != 0) {
                agz.dfp.aax(gvb2.doo);
            }
            if ((gvb2.ajxt & 0x800) != 0) {
                agz.dfp.aay(gvb2.dop);
            }
            if ((gvb2.ajxt & 0x1000) != 0) {
                agz.dfp.aaz(gvb2.doq);
            }
            if ((gvb2.ajxt & 0x2000) != 0) {
                agz.dfp.aba(gvb2.dor);
            }
            if ((gvb2.ajxt & 0x4000) != 0) {
                agz.dfp.abb(gvb2.dos);
            }
            if ((gvb2.ajxt & 0x8000) != 0) {
                agz.dfp.abc(gvb2.dot);
            }
            if ((gvb2.ajxt & 0x10000) != 0) {
                agz.dfp.abd(gvb2.dou);
            }
        }
        gvb gvb3 = (gvb)this.MessageDelegator.aap(21770, this.getGUID(), gvb2.aej());
        gvb3.ajxs = false;
        gvb3.ajxt = Integer.MAX_VALUE;
        gvb3.doe = agz.dfp.atz();
        gvb3.dof = agz.dfp.aua();
        gvb3.dog = agz.dfp.aub();
        gvb3.doh = agz.dfp.auc();
        gvb3.doi = agz.dfp.aud();
        gvb3.doj = agz.dfp.aue();
        gvb3.dok = agz.dfp.auf();
        gvb3.dol = agz.dfp.aug();
        gvb3.dom = agz.dfp.auh();
        gvb3.don = agz.dfp.aui();
        gvb3.doo = agz.dfp.auj();
        gvb3.dop = agz.dfp.auk();
        gvb3.doq = agz.dfp.aul();
        gvb3.dor = agz.dfp.aum();
        gvb3.dos = agz.dfp.aun();
        gvb3.dot = agz.dfp.auo();
        gvb3.dou = agz.dfp.aup();
        this.MessageDelegator.abc(gvb3);
    }

    private final void aaa(gvg gvg2) {
        switch (gvg2.ajyf) {
            case 1: {
                akr akr2 = new akr(gvg2.aej(), this.MessageDelegator.kbu(), gvg2.emw, gvg2.emv);
                this.elh.put(akr2.emu, akr2);
                gvh gvh2 = (gvh)this.MessageDelegator.aap(21772, this.getGUID(), gvg2.aej());
                gvh2.ajyf = 1;
                gvh2.dhk = akr2.emu;
                this.MessageDelegator.abc(gvh2);
                break;
            }
            case 2: {
                if (gvg2.dhk == null) {
                    nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionStatisticsSensorRequestMessage(): SensorGUID is null");
                    return;
                }
                akr akr3 = (akr)this.elh.remove(gvg2.dhk);
                if (akr3 == null) {
                    nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionStatisticsSensorRequestMessage(): Could not find sensor with GUID " + String.valueOf(gvg2.dhk));
                    return;
                }
                if (!gvg2.ajnu) break;
                gvh gvh3 = (gvh)this.MessageDelegator.aap(21772, this.getGUID(), gvg2.aej());
                gvh3.ajyf = 2;
                gvh3.dhk = akr3.emu;
                this.MessageDelegator.abc(gvh3);
            }
        }
    }

    private final void aaa(gxz gxz2) {
        if (gxz2.del == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSystemModifyAOIContentsRequestMessage(): SystemOSGUID is null");
            return;
        }
        if (gxz2.eer == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSystemModifyAOIContentsRequestMessage(): ObjectGUID is null");
            return;
        }
        akh akh2 = this.ekv.afb(gxz2.del);
        if (akh2 == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSystemModifyAOIContentsRequestMessage(): Subscriber " + String.valueOf(gxz2.del) + " was not found.");
            return;
        }
        agm agm2 = null;
        if (akh2.ejc) {
            agm2 = ((akd)akh2).eik;
        } else if (!akh2.ejd) {
            agm2 = ((ake)akh2).eil;
        }
        if (agm2 == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSystemModifyAOIContentsRequestMessage(): Subscriber " + String.valueOf(akh2) + " doesn't have an AOI on this node");
            return;
        }
        if (gxz2.akcm) {
            agm2.aab(gxz2.eer, gxz2.ResourceType);
        } else {
            agm2.aac(gxz2.eer, gxz2.ResourceType);
        }
    }

    private final void aaa(gwv gwv2) {
        if (gwv2.del == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateAOIRequest(): SystemOSGUID is null");
            return;
        }
        if (gwv2.akaf) {
            if (gwv2.dho == null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateAOIRequest(): MeshObjectGUID is null for SystemOSGUID " + String.valueOf(gwv2.del));
                return;
            }
            ake ake2 = (ake)this.ekv.afb(gwv2.del);
            if (ake2 == null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateAOIRequest(): Subscriber " + String.valueOf(gwv2.del) + " was not found.");
                return;
            }
            agm agm2 = ake2.eil;
            if (agm2.ark()) {
                agm2.acr(false);
            }
            if ((double)gwv2.dnw < 5.0) {
                gwv2.dnw = SFSubscriptionConstants.ejy;
            }
            SFGUID sFGUID = agm2.aaa(gwv2.dho, gwv2.dnw, gwv2.ResourceType);
            if (jtd.asx(SFSubscriptionConstants.ckaj)) {
                agm2.aaq(gwv2.dho, SFSubscriptionConstants.ckaj);
            }
            agm2.bsb(gwv2.dho);
            gww gww2 = (gww)this.MessageDelegator.aap(11014, this.GUID, gwv2.aej());
            gww2.aals = sFGUID;
            gww2.ivp = null;
            agm2.aaa(gwv2.dho, gww2);
        } else {
            akd akd2 = (akd)this.ekv.afb(gwv2.del);
            if (akd2 == null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateAOIRequest(): Subscriber " + String.valueOf(gwv2.del) + " was not found.");
                return;
            }
            agm agm3 = akd2.eik;
            if ((double)gwv2.dnw < 5.0) {
                gwv2.dnw = SFSubscriptionConstants.ejy;
            }
            SFGUID sFGUID = agm3.aaa(gwv2.Position, gwv2.dnw);
            this.aaa(gwv2.aej(), sFGUID, gwv2.ivp);
        }
    }

    private void aaa(gxd gxd2) {
        if (gxd2.Position == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateSpawnPointMapMarker() position is null");
            return;
        }
        if (gxd2.afnv == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateSpawnPointMapMarker() probability is null");
            return;
        }
        if (gxd2.afnu == null || gxd2.afnu[0] == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateSpawnPointMapMarker() monsters is null");
            return;
        }
        if (gxd2.ivp == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateSpawnPointMapMarker() SpawnPointGUID is null");
            return;
        }
        if (gxd2.dnv <= 0) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateSpawnPointMapMarker() no active spawns");
            return;
        }
        if (gxd2.dnw <= 0.0f) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateSpawnPointMapMarker() AOIRadius <= 0");
            return;
        }
        int n = SFGamelogicInfo.sby().arm(gxd2.afnu[0]);
        String string = SFResourceConstants.brt(n);
        if (string == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleCreateSpawnPointMapMarker() displayName is NULL");
            string = "error";
        }
        float f = 0.0f;
        int n2 = 0;
        String[] stringArray = new String[gxd2.afnu.length];
        for (String string2 : gxd2.afnu) {
            String string3;
            int n3 = SFResourceConstants.aql(string2);
            float f2 = SFResourceConstants.bry(n3);
            stringArray[n2] = string3 = SFResourceConstants.brt(n3);
            if (f2 > f) {
                f = f2;
                string = string3;
                n = n3;
            }
            ++n2;
        }
        int n4 = gxd2.Position.y <= -1000.0f ? SFResourceConstants.upn : SFResourceConstants.bsg(n);
        gwi gwi2 = (gwi)this.MessageDelegator.aap(11117, this.getGUID(), net.bpgu);
        gwi2.pjv = gxd2.ivp;
        gwi2.Position = gxd2.Position;
        gwi2.dnw = gxd2.dnw;
        gwi2.dnt = stringArray;
        gwi2.dnu = gxd2.afnv;
        gwi2.dnv = gxd2.dnv;
        gwi2.ResourceType = n4;
        gwi2.DisplayName = string;
        gwi2.pkk = gxd2.pkk;
        gwi2.ajwp = 0;
        this.MessageDelegator.abd(gwi2);
    }

    private final void aaa(gzm gzm2) {
        if (gzm2.del == null) {
            return;
        }
        if (gzm2.aals == null) {
            return;
        }
        akh akh2 = this.ekv.afb(gzm2.del);
        if (akh2 == null) {
            return;
        }
        if (akh2 instanceof ake) {
            return;
        }
        if (!(akh2 instanceof akd)) {
            return;
        }
        akd akd2 = (akd)akh2;
        agm agm2 = akd2.eik;
        if (gzm2.Position != null) {
            agm2.aaa(gzm2.aals, gzm2.Position);
        }
        if (gzm2.dnw > 0.0f) {
            agm2.aab(gzm2.aals, gzm2.dnw);
        }
        gzn gzn2 = (gzn)this.MessageDelegator.aap(11096, this.getGUID(), gzm2.aej());
        this.MessageDelegator.aab(gzm2, gzn2);
        this.MessageDelegator.abd(gzn2);
    }

    private final void aaa(gyl gyl2) {
        if (gyl2.del == null) {
            return;
        }
        akh akh2 = this.ekv.afb(gyl2.del);
        if (akh2 == null) {
            return;
        }
        if (akh2 instanceof ake) {
            ake ake2 = (ake)akh2;
            ake2.eil.acr(true);
            this.ekx.aaa(ake2);
            gym gym2 = (gym)this.MessageDelegator.aap(11047, this.GUID, gyl2.aej());
            this.MessageDelegator.abc(gym2);
        } else {
            if (gyl2.aals == null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleRemoveAOIRequest(): AOIGUID is null.");
                return;
            }
            akd akd2 = (akd)akh2;
            akd2.eik.abw(gyl2.aals);
        }
    }

    public final void bgp() {
        nhv.aav(3, "SUBS", "#####################################");
        nhv.aav(3, "SUBS", "      SUBSCRIPTION SYSTEM STATE      ");
        nhv.aav(3, "SUBS", "#####################################");
        for (SFGUID sFGUID : this.ele.keySet()) {
            nhv.aav(3, "SUBS", "  SpecialEffectsForObject " + String.valueOf(sFGUID));
            HashSet hashSet = (HashSet)this.ele.get(sFGUID);
            for (SFGUID sFGUID2 : hashSet) {
                nhv.aav(3, "SUBS", "    EffectGUID " + String.valueOf(sFGUID2));
            }
        }
        this.ekv.ahq(1);
        this.ekw.aga(1);
        nhv.aav(3, "SFSubscriptionManagerServerNew", "########    DUMP FINISHED    ########");
    }

    private boolean aaa(gxo gxo2) {
        if (gxo2.aiwv == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleForwardToSubscriptionMessage(): MessageToForward is null.");
            return true;
        }
        gxo2.aiwv.aal(this.GUID);
        SFGUID sFGUID = gxo2.aiwv.ess();
        awk awk2 = this.dfl.aet(sFGUID);
        if (awk2 == null) {
            if (this.dfl.agb(sFGUID)) {
                return false;
            }
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleForwardToSubscriptionMessage(): Message from unknown object provided: " + String.valueOf(sFGUID));
            return true;
        }
        boolean bl = false;
        if (gxo2.akbu == 0.0f) {
            for (akh akh2 : awk2.cct().keySet()) {
                SFGUID sFGUID2 = null;
                SFGUID sFGUID3 = akh2.ari();
                sFGUID2 = sFGUID3 != null ? net.aal(sFGUID, akh2.eja.getNodeID(), sFGUID3.getObjectSpaceGUID()) : net.acu(sFGUID, akh2.eja.getNodeID());
                SFMessageBase sFMessageBase = (SFMessageBase)gxo2.aiwv.clone();
                sFMessageBase.bfa(sFGUID2);
                this.MessageDelegator.abd(sFMessageBase);
            }
            bl = true;
        } else {
            for (akh akh3 : awk2.cct().keySet()) {
                if (gxo2.bja(akh3.eja) || !akh3.afi(sFGUID)) continue;
                SFGUID sFGUID4 = null;
                SFGUID sFGUID5 = akh3.ari();
                sFGUID4 = sFGUID5 != null ? net.aal(sFGUID, akh3.eja.getNodeID(), sFGUID5.getObjectSpaceGUID()) : net.acu(sFGUID, akh3.eja.getNodeID());
                SFMessageBase sFMessageBase = (SFMessageBase)gxo2.aiwv.clone();
                sFMessageBase.bfa(sFGUID4);
                this.MessageDelegator.abd(sFMessageBase);
                gxo2.biz(akh3.eja);
            }
            if (this.MessageDelegator.fcs().TotalTime >= (double)gxo2.akbu) {
                bl = true;
            }
        }
        return bl;
    }

    private void aaa(gsj gsj2) {
        if (gsj2.hjp == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSpecialEffectStartLocalMessage(): SpecialEffectGUID is null.");
            return;
        }
        if (gsj2.ajth == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSpecialEffectStartLocalMessage(): SpecialEffectConfig is null.");
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = gsj2.ajth;
        awk awk2 = this.dfl.aet(sFSpecialEffectConfig.TargetObjectGUID);
        if (awk2 == null) {
            return;
        }
        SFGUID sFGUID = sFSpecialEffectConfig.IgnoreSubscriberGUID;
        for (akh akh2 : awk2.cct().keySet()) {
            Cloneable cloneable;
            if (akh2.ejc || sFGUID != null && sFGUID.equals(akh2.eja)) continue;
            assert (akh2.afi(sFSpecialEffectConfig.TargetObjectGUID));
            SFGUID sFGUID2 = null;
            int n = akh2.eja.getNodeID();
            sFGUID2 = n >= 1024 && n <= 65500 ? ((cloneable = akh2.ari()) != null ? net.aal(net.bpfw, n, cloneable.getObjectSpaceGUID()) : net.acu(net.bpfw, n)) : net.acu(net.bpfw, n);
            cloneable = (gsl)this.MessageDelegator.aap(13062, this.GUID, sFGUID2);
            ((gsl)cloneable).hjp = gsj2.hjp;
            ((gsl)cloneable).ajth = sFSpecialEffectConfig;
            this.MessageDelegator.abd((SFMessageBase)cloneable);
        }
    }

    void aaa(gux gux2) {
        SFGUID sFGUID = gux2.pdx.getOSGUID();
        if (gux2.ajxa) {
            this.eld.add(sFGUID);
        } else {
            this.eld.remove(sFGUID);
        }
    }

    void aaa(guv guv2) {
        Object object;
        akh akh2 = this.ekv.afb(guv2.eeq);
        if (akh2 == null) {
            object = this.ekv.afc(guv2.eeq);
            if (object == null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): Could not find subscriberinfo for subscriber " + String.valueOf(guv2.eeq) + "- Unable to create subscription of object " + String.valueOf(guv2.eer) + " PSOGUID " + String.valueOf(guv2.dgh));
                return;
            }
            if (!guv2.eeu && !((akg)object).dgh.equals(guv2.dgh)) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): SubscriberInfo.PSOGUID=" + String.valueOf(((akg)object).dgh) + " PSOGUID=" + String.valueOf(guv2.dgh));
                return;
            }
            akh2 = this.ekv.aae(guv2.eeq, guv2.dgh);
            if (((akg)object).eiy != null) {
                akh2.afj(((akg)object).eiy);
            }
        }
        object = guv2.eer.getOSGUID();
        awk awk2 = this.dfl.aet(guv2.eer);
        if (awk2 == null) {
            if (this.dfl.agb(guv2.eer)) {
                ajn ajn2 = new ajn();
                ajn2.eeq = guv2.eeq;
                ajn2.eer = guv2.eer;
                ajn2.eet = guv2.eet;
                ajn2.eeu = guv2.eeu;
                ajn2.eev = guv2.eev;
                ajn2.eew = true;
                ajn2.eex = false;
                this.aaa(ajn2);
            } else if (!((SFGUID)object).equals(net.boxo)) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): Subscriber " + String.valueOf(akh2) + ": Could not find SO " + String.valueOf(guv2.eer));
            }
            return;
        }
        if (this.eld.contains(object) && (akh2.ari() == null || !akh2.ari().equalsObjectSpace((SFGUID)object))) {
            return;
        }
        this.ekx.aaa(akh2, awk2, guv2.eet, guv2.eev);
    }

    private void aaa(gvc gvc2) {
        if (gvc2.eeq == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveByAOIMessage(): SubscriberGUID is null.");
            return;
        }
        if (gvc2.eer == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveByAOIMessage(): ObjectGUID is null.");
            return;
        }
        akh akh2 = this.ekv.afb(gvc2.eeq);
        if (akh2 == null) {
            return;
        }
        akq akq2 = akh2.afh(gvc2.eer);
        if (akq2 == null) {
            if (gvc2.eet) {
                return;
            }
            return;
        }
        awk awk2 = akq2.ema;
        this.ekx.aaa(akh2, akq2);
    }

    void aaa(akh akh2) {
        ArrayList arrayList = ner.rzj();
        arrayList.addAll(akh2.bgi().keySet());
        for (SFGUID sFGUID : arrayList) {
            if (!akh2.afi(sFGUID)) continue;
            this.aac(akh2.afh(sFGUID), true);
        }
    }

    void aab(gvi gvi2) {
        if (gvi2.eeq == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): SubscriberGUID is null.");
            return;
        }
        if (gvi2.eer == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): ObjectGUID is null.");
            return;
        }
        akh akh2 = this.ekv.afb(gvi2.eeq);
        if (akh2 == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + String.valueOf(gvi2.eeq) + " was not found.");
            return;
        }
        akq akq2 = akh2.afh(gvi2.eer);
        if (akq2 == null) {
            awk awk2 = this.dfl.aet(gvi2.eer);
            if (awk2 != null) {
                if (akh2 instanceof ake && akh2.ari() != null && akh2.ari().equalsObjectSpace(awk2.cci())) {
                    akh2.aaa(gvi2);
                    return;
                }
                if (akh2 instanceof akd) {
                    akh2.aaa(gvi2);
                    return;
                }
                if (akh2 instanceof ake && akh2.ari() != null && akh2.ari().getObjectSpaceGUID() == awk2.cci().getObjectSpaceGUID() - 20000000) {
                    akh2.aaa(gvi2);
                    return;
                }
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + String.valueOf(akh2) + " does not subscribe to object " + String.valueOf(awk2));
                return;
            }
            awc awc2 = this.dfl.agc(gvi2.eer);
            if (awc2 != null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + String.valueOf(akh2) + " does not subscribe to relation " + String.valueOf(awc2));
                return;
            }
            if (this.dfl.agb(gvi2.eer)) {
                this.aab(gvi2.eer, gvi2);
            } else {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + String.valueOf(akh2) + ": Could not find SO for " + String.valueOf(gvi2.eer));
                assert (false);
            }
            return;
        }
        if (gvi2.ajyk == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + String.valueOf(akh2) + ": IgnoreUpdatePropertyIDs array is invalid.");
            return;
        }
        int[] nArray = gvi2.ajyk;
        boolean bl = false;
        int n = nArray.length;
        for (int i = 0; i < n; ++i) {
            if (!akq2.ema.amw(nArray[i])) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + String.valueOf(akh2) + ": SO " + String.valueOf(akq2.ema) + " does not contain fixed property " + nArray[i]);
                continue;
            }
            bl = true;
            if (gvi2.afnn == 1) {
                akq2.ahz(nArray[i]);
                continue;
            }
            if (gvi2.afnn != 2) continue;
            akq2.aia(nArray[i]);
            bl = true;
        }
        if (bl) {
            this.aac(akq2);
        }
    }

    void aaa(guw guw2) {
        awk awk2;
        assert (guw2.ajev != null);
        akh akh2 = this.ekv.afb(guw2.eeq);
        if (akh2 == null) {
            akg akg2 = this.ekv.afc(guw2.eeq);
            if (akg2 == null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): Could not find subscriberinfo for subscriber " + String.valueOf(guw2.eeq));
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): Unable to create subscriptions of " + Arrays.toString(guw2.ajev));
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): SubscriptionForInventoryItem=" + guw2.eex);
                return;
            }
            akh2 = this.ekv.aae(akg2.eiw, akg2.dgh);
            if (akg2.eiy != null) {
                akh2.afj(akg2.eiy);
            }
        }
        int n = guw2.ajev.length;
        for (int i = 0; i < n; ++i) {
            awk2 = this.dfl.aet(guw2.ajev[i]);
            if (awk2 == null) {
                if (this.dfl.agb(guw2.ajev[i])) {
                    ajn ajn2 = new ajn();
                    ajn2.eeq = guw2.eeq;
                    ajn2.eer = guw2.ajev[i];
                    ajn2.eet = false;
                    ajn2.eeu = akh2.ejc;
                    ajn2.eev = null;
                    ajn2.eew = false;
                    ajn2.eex = guw2.eex;
                    if (i == guw2.ajev.length - 1) {
                        ajn2.ees = guw2.ees;
                    }
                    this.aaa(ajn2);
                    continue;
                }
                if (guw2.eex) continue;
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): StateObject " + String.valueOf(guw2.ajev[i]) + " was not found.");
                continue;
            }
            this.ekx.aab(akh2, awk2);
            this.aaa(awk2, false);
        }
        if (guw2.ees != null) {
            SFGUID sFGUID = guw2.ees;
            List list = this.dfl.agd(sFGUID);
            if (list == null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): Could not find any endpoint relations for " + String.valueOf(sFGUID));
                return;
            }
            if (list.size() > 1) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): More than one endpoint relations found for " + String.valueOf(sFGUID));
                return;
            }
            awk2 = this.dfl.agc((SFGUID)list.get(0));
            this.aaa(akh2, awk2, null, true);
        }
    }

    void aaa(gvd gvd2) {
        Object object;
        if (gvd2.eeq == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): SubscriberGUID is null.");
            return;
        }
        if (gvd2.ajev == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): ObjectGUIDs array is null.");
            return;
        }
        akh akh2 = this.ekv.afb(gvd2.eeq);
        if (akh2 == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): Subscriber " + String.valueOf(gvd2.eeq) + " was not found.");
            return;
        }
        SFGUID[] sFGUIDArray = gvd2.ajev;
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            object = akh2.afh(sFGUIDArray[i]);
            if (object == null) {
                if (gvd2.eex) continue;
                nhv.aav(5, "SFSubscriptionManagerServer", "handleSubscriptionRemoveExplicitMessage() Subscriber " + String.valueOf(akh2) + " does not subscribe to object " + String.valueOf(sFGUIDArray[i]));
                awk awk2 = this.dfl.aet(sFGUIDArray[i]);
                if (awk2 == null) continue;
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): " + String.valueOf(awk2));
                continue;
            }
            this.aac((akq)object, true);
        }
        if (gvd2.ajxu != null) {
            SFGUID sFGUID = gvd2.ajxu;
            List list = this.dfl.agd(sFGUID);
            if (list == null) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): Could not find any endpoint relations for " + String.valueOf(sFGUID));
                return;
            }
            if (list.size() > 1) {
                nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): More than one endpoint relations found for " + String.valueOf(sFGUID));
                return;
            }
            object = this.dfl.agc((SFGUID)list.get(0));
            if (akh2.afi(((awk)object).cci())) {
                this.aah(akh2, (awk)object, true);
            }
        }
    }

    final void aaa(akq akq2, aki aki2, boolean bl) {
        this.elg.put(akq2, akq2);
        this.ekx.aaa(akq2.emb, akq2, aki2, bl);
    }

    final void aab(akq akq2, aki aki2, boolean bl) {
        this.aab(akq2, bl);
        if (this.elg.remove(akq2) == null) {
            this.aae(akq2);
        }
        this.ekx.aab(akq2.emb, akq2, aki2, bl);
    }

    public final void aah(akh akh2, awk awk2, boolean bl) {
        akq akq2 = akh2.afh(awk2.cci());
        assert (akq2 != null);
        this.aac(akq2, bl);
    }

    public final void aac(akq akq2, boolean bl) {
        akq2.emb.aaa(akq2, bl);
    }

    boolean aaa(akh akh2, awk awk2, aki aki2, boolean bl) {
        return akh2.aaa(awk2, aki2, bl);
    }

    void aaa(akh akh2, SFGUID sFGUID, aki aki2, boolean bl) {
        assert (akh2 != null);
        assert (sFGUID != null);
        Map map2 = this.dfl.bil().aeu(sFGUID);
        if (map2 == null) {
            return;
        }
        for (awk awk2 : map2.values()) {
            if (!this.ekx.aaa(akh2, awk2, bl, aki2)) continue;
            this.aaa(akh2, awk2, aki2, bl);
        }
    }

    void aab(awk awk2, boolean bl) {
        ArrayList arrayList = ner.dwb(awk2.cct().size());
        arrayList.addAll(awk2.cct().keySet());
        for (akh akh2 : arrayList) {
            this.aah(akh2, awk2, bl);
        }
    }

    boolean aah(SFGUID sFGUID, SFGUID sFGUID2) {
        HashSet hashSet = (HashSet)this.ele.get(sFGUID);
        if (hashSet == null) {
            hashSet = (HashSet)ner.rzl();
            this.ele.put(sFGUID, hashSet);
            hashSet.add(sFGUID2);
            return true;
        }
        return hashSet.add(sFGUID2);
    }

    void afp(SFGUID sFGUID) {
        this.ele.remove(sFGUID);
    }

    void aai(SFGUID sFGUID, SFGUID sFGUID2) {
        HashSet hashSet = (HashSet)this.ele.get(sFGUID);
        if (hashSet == null) {
            return;
        }
        if (!hashSet.remove(sFGUID2)) {
            return;
        }
        if (hashSet.isEmpty()) {
            this.ele.remove(sFGUID);
        }
    }

    Collection afq(SFGUID sFGUID) {
        return (Collection)this.ele.get(sFGUID);
    }

    void aaa(akh akh2, Map map2) {
        for (avl avl2 : map2.values()) {
            if (!(avl2.cbs() instanceof avg)) continue;
            SFGUID sFGUID = avl2.cbs().cbm();
            SFGUID sFGUID2 = net.acu(net.boyz, sFGUID.getNodeID());
            guw guw2 = (guw)this.MessageDelegator.aap(21762, this.getGUID(), sFGUID2);
            guw2.eeq = akh2.eja;
            guw2.ajev = new SFGUID[]{sFGUID};
            guw2.ees = null;
            guw2.eex = true;
            this.MessageDelegator.abd(guw2);
        }
    }

    private void aad(fuh fuh2) {
        nhv.aav(5, "SFSubscriptionManagerServerNew", "quest-icon-refresh received refresh request FromGUID=" + String.valueOf(fuh2.aej()) + " ToGUID=" + String.valueOf(fuh2.ess()));
        awk awk2 = this.dfl.aet(fuh2.aej());
        nhv.aav(5, "SFSubscriptionManagerServerNew", "quest-icon-refresh QuestLogicSO=" + String.valueOf(awk2) + " SubscriberCount=" + (awk2 == null ? -1 : awk2.cct().size()));
        if (fuh2.eeq != null) {
            akh akh2 = this.ekv.ejw(fuh2.eeq.getNodeID());
            if (akh2 != null && akh2.bdz() != null) {
                this.aae(akh2);
                return;
            }
            nhv.aav(5, "SFSubscriptionManagerServerNew", "quest-icon-refresh no subscriber for acting client node " + fuh2.eeq.getNodeID() + " -- falling back to per-object refresh");
        }
        if (awk2 == null) {
            return;
        }
        if (awk2.ccj() != 68) {
            return;
        }
        for (akh akh3 : awk2.cct().keySet()) {
            if (akh3.bdz() == null) continue;
            this.aae(akh3, awk2);
        }
    }

    private void aae(akh akh2) {
        awk awk2;
        ArrayList arrayList = ner.rzj();
        for (akq akq2 : akh2.bgi().values()) {
            awk2 = akq2.ema;
            if (awk2 == null || awk2.ccj() != 96) continue;
            arrayList.add(awk2);
        }
        int n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            awk2 = (awk)arrayList.get(i);
            awk awk3 = this.ekx.aao(awk2);
            if (awk3 == null) continue;
            if (akh2.afi(awk3.cci())) {
                this.aae(akh2, awk3);
                continue;
            }
            this.ekx.aai(akh2, awk2, true);
        }
    }

    void aae(akh akh2, awk awk2) {
        nhv.aav(5, "SFSubscriptionManagerServerNew", "requestPersonalizedQuestLists() entered. Subscriber=" + String.valueOf(akh2) + " SubscriberGUID=" + String.valueOf(akh2.eja) + " CreatureGUID=" + String.valueOf(akh2.bdz()) + " PSOGUID=" + String.valueOf(akh2.ari()) + " QuestLogicSO=" + String.valueOf(awk2.cci()) + " SO=" + String.valueOf(awk2));
        assert (akh2.bdz() != null);
        fuh fuh2 = (fuh)this.MessageDelegator.aap(11787, this.ekv.getGUID(), awk2.cci());
        fuh2.aifz = 1;
        fuh2.eeq = akh2.eja;
        fuh2.den = akh2.bdz();
        nhv.aav(5, "SFSubscriptionManagerServerNew", "requestPersonalizedQuestLists() sending single-player request FromGUID=" + String.valueOf(this.ekv.getGUID()) + " ToGUID=" + String.valueOf(awk2.cci()) + " SubscriberGUID=" + String.valueOf(fuh2.eeq) + " CharacterGUID=" + String.valueOf(fuh2.den));
        this.MessageDelegator.abd(fuh2);
        if (akh2.aht(3)) {
            fuh2 = (fuh)this.MessageDelegator.aap(11787, this.ekv.getGUID(), akh2.ari());
            fuh2.aifz = 2;
            fuh2.eeq = akh2.eja;
            fuh2.den = akh2.bdz();
            fuh2.jik = awk2.cci();
            this.MessageDelegator.abd(fuh2);
        }
    }

    private void aab(akh akh2, int n) {
        if (akh2 == null) {
            return;
        }
        gze gze2 = (gze)this.MessageDelegator.aap(11033, this.GUID, akh2.eja);
        gze2.goz = n;
        gze2.ObjectType = 0;
        gze2.gyv = 0;
        gze2.eer = akh2.eja;
        this.MessageDelegator.abc(gze2);
    }

    private void aaa(akh akh2, SFGUID sFGUID, int n, int n2, asq[] asqArray) {
        assert (akh2 != null);
        assert (sFGUID != null);
        assert (n > 0);
        gze gze2 = (gze)this.MessageDelegator.aap(11033, this.GUID, akh2.eja);
        gze2.goz = 1;
        gze2.ObjectType = n;
        gze2.gyv = n2;
        gze2.eer = sFGUID;
        if (asqArray != null) {
            gze2.ajzz = asqArray;
        }
        this.MessageDelegator.abc(gze2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        gww gww2 = (gww)this.MessageDelegator.aap(11014, this.GUID, sFGUID);
        gww2.aals = sFGUID2;
        gww2.ivp = sFGUID3;
        this.MessageDelegator.abc(gww2);
    }

    void aab(akh akh2, SFGUID sFGUID) {
        assert (akh2 != null);
        assert (sFGUID != null);
        Map map2 = this.dfl.bil().aeu(sFGUID);
        if (map2 == null) {
            return;
        }
        for (Object object : map2.values()) {
            if (!akh2.afi(((awk)object).cci())) continue;
            this.aah(akh2, (awk)object, false);
        }
        Map map3 = this.dfl.bil().aez(sFGUID);
        if (map3 == null) {
            return;
        }
        for (awc awc2 : map3.values()) {
            if (!akh2.afi(awc2.cci())) continue;
            this.aah(akh2, awc2, false);
        }
    }

    private void aaa(SFGUID sFGUID, int n, nip nip2) {
        if (elw == 200) {
            this.bgq();
        }
        ako.elk[ako.elw] = sFGUID.getGUID();
        ako.ell[ako.elw] = nip2.btmd;
        ako.eln[ako.elw] = nip2.btmc;
        ako.elm[ako.elw] = nip2.cjwu ? n | 0x100 : n;
        ako.elo[ako.elw] = nip2.btme;
        ako.elp[ako.elw] = nip2.btmf;
        ako.elq[ako.elw] = nip2.btmg;
        ako.elr[ako.elw] = nip2.btmh;
        ako.els[ako.elw] = nip2.btmi;
        ako.elt[ako.elw] = nip2.btmj;
        ako.elu[ako.elw] = nip2.btmk;
        ++elw;
    }

    private void bgq() {
        if (elw > 0) {
            SFJNStub.sendMCPosUpdates(this.GUID.getGUID(), elw, elk, ell, eln, elm, elo, elp, elq, elr, els, elt, elu);
            elw = 0;
        }
    }

    private void aaa(SFGUID sFGUID, int n, SFGUID sFGUID2, asq[] asqArray) {
        assert (asqArray != null);
        assert (asqArray.length > 0);
        gyz gyz2 = (gyz)this.MessageDelegator.aap(11051, this.GUID, sFGUID);
        gyz2.ObjectType = n;
        gyz2.eer = sFGUID2;
        gyz2.ajzz = asqArray;
        this.MessageDelegator.abc(gyz2);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, asq[] asqArray) {
        gze gze2 = (gze)this.MessageDelegator.aap(11033, this.GUID, sFGUID);
        gze2.goz = 4;
        gze2.eer = sFGUID2;
        if (asqArray != null) {
            gze2.ajzz = asqArray;
        }
        this.MessageDelegator.abc(gze2);
    }

    private void aaa(guu guu2) {
        if (guu2.eeq == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionAddListenerMessage(): SubscriberGUID is null.");
            return;
        }
        if (guu2.eer == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionAddListenerMessage(): ObjectGUID is null.");
            return;
        }
        akh akh2 = this.ekv.afb(guu2.eeq);
        if (akh2 == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionAddListenerMessage(): Subscriber " + String.valueOf(guu2.eeq) + " was not found.");
            return;
        }
        akh2.aaf(guu2.eer, guu2.aej());
    }

    private void aaa(gve gve2) {
        if (gve2.eeq == null) {
            nhv.aav(0, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveListenerMessage(): SubscriberGUID is null.");
            return;
        }
        if (gve2.eer == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveListenerMessage(): ObjectGUID is null.");
            return;
        }
        akh akh2 = this.ekv.afb(gve2.eeq);
        if (akh2 == null) {
            nhv.aav(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveListenerMessage(): Subscriber " + String.valueOf(gve2.eeq) + " was not found.");
            return;
        }
        akh2.aag(gve2.eer, gve2.aej());
    }

    private void aaa(feq feq2) {
        if (feq2.rjq <= 0) {
            return;
        }
        if (feq2.eeq == null) {
            return;
        }
        akh akh2 = this.ekv.afb(feq2.eeq);
        if (akh2 == null) {
            return;
        }
        switch (feq2.rjq) {
            case 4: {
                nhv.aav(3, "SFSubscriptionManagerServerNew", "handleCommandSystemMessage() #####################################");
                nhv.aav(3, "SFSubscriptionManagerServerNew", "handleCommandSystemMessage()            SUBSCRIBER STATE          ");
                nhv.aav(3, "SFSubscriptionManagerServerNew", "handleCommandSystemMessage() #####################################");
                akh2.ahs(0);
                nhv.aav(3, "SFSubscriptionManagerServerNew", "handleCommandSystemMessage() ########    DUMP FINISHED    ########");
                break;
            }
            case 1: {
                this.bgp();
                if (!(akh2 instanceof ake)) break;
                SFGUID sFGUID = net.acu(net.boyz, 65534);
                feq2.bfa(sFGUID);
                this.MessageDelegator.abd(feq2);
                break;
            }
            default: {
                return;
            }
        }
    }
}

