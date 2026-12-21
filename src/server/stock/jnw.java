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
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$StateObjectTypes;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.jni.SFJNStub;

public class jnw
extends kpo {
    public static final boolean bX = false;
    final kjm jLI;
    public final cdc ra;
    public final ezn qZ;
    public final kw jLJ;
    private kez aFA;
    private List jLK = kvs.cgy();
    private List jLL = kvs.cgy();
    private List jLM = kvs.cgy();
    private List jLN = kvs.cgy();
    private List jLO = kvs.cgy();
    private HashSet jLP = (HashSet)kvs.cgA();
    private HashMap jLQ = (HashMap)kvs.cgz();
    private IdentityHashMap jLR = new IdentityHashMap();
    private IdentityHashMap jLS = new IdentityHashMap();
    private HashMap jLT = (HashMap)kvs.cgz();
    private HashMap jLU = (HashMap)kvs.cgz();
    private List hjW = kvs.cgy();
    private static final int jLV = 200;
    private static long[] jLW = new long[200];
    private static boolean[] jLX = new boolean[200];
    private static int[] jLY = new int[200];
    private static int[] jLZ = new int[200];
    private static int[] jMa = new int[200];
    private static int[] jMb = new int[200];
    private static int[] jMc = new int[200];
    private static float[] jMd = new float[200];
    private static float[] jMe = new float[200];
    private static float[] jMf = new float[200];
    private static float[] jMg = new float[200];
    private long jMh = 1L;
    private static int jMi = 0;

    public jnw() {
        this.jLI = new kjm(this);
        this.ra = new cdc(this);
        this.qZ = new ezn();
        this.jLJ = new kw(this);
    }

    @Override
    public final void initialize() {
        super.initialize();
        this.jLI.setGUID(bvd.cWl);
        this.MessageDelegator.a(this.jLI);
        this.ra.setGUID(bvd.cWm);
        this.MessageDelegator.a(this.ra);
        ahd ahd2 = (ahd)this.MessageDelegator.b(275, this.getGUID(), new SFGUID(this.getGUID().getNodeID(), 1800, 2));
        ahd2.awN = 0;
        ahd2.fg = 1000;
        ahd2.awP = true;
        ahd2.ab = this.getGUID();
        ahd2.awO = 1024;
        this.MessageDelegator.b(ahd2);
    }

    private final SFGUID bSJ() {
        long l2 = 0xFFF9000000000000L | (long)bvd.cSg << 38;
        long l3 = this.jMh | l2;
        ++this.jMh;
        return new SFGUID(l3);
    }

    private SFGUID b(fxk fxk2) {
        SFGUID sFGUID = null;
        SFGUID sFGUID2 = fxk2.gYp.ry();
        sFGUID = sFGUID2 != null ? bvd.f(fxk2.eqI.getGUID(), fxk2.gYp.GUID.getNodeID(), sFGUID2.getObjectSpaceGUID()) : bvd.i(fxk2.eqI.getGUID(), fxk2.gYp.GUID.getNodeID());
        return sFGUID;
    }

    private void b(fxk fxk2, boolean bl2) {
        assert (fxk2 != null);
        if (fxk2.eqI.getObjectType() == 37 && hnt.zT(fxk2.eqI.Ae()) == 1024) {
            return;
        }
        SFGUID sFGUID = this.b(fxk2);
        brv brv2 = (brv)this.MessageDelegator.a(11033, this.GUID, fxk2.gYp.GUID);
        brv2.aGI = 2;
        brv2.bT = sFGUID;
        brv2.ObjectType = fxk2.eqI.getObjectType();
        brv2.aJE = fxk2.eqI.Ae();
        if (bl2) {
            this.MessageDelegator.d(brv2);
        } else {
            this.jLM.add(brv2);
        }
    }

    private void c(fxk fxk2) {
        boolean bl2 = fxk2.gYu;
        if (bl2) {
            this.e(fxk2);
        }
        fxk2.gYp.a(fxk2);
        if (bl2) {
            this.d(fxk2);
        }
    }

    private void d(fxk fxk2) {
        htd htd2;
        assert (!fxk2.gYu);
        this.c(fxk2);
        gct gct2 = fxk2.eqI;
        if (gct2.hdR == null && gct2.hdS == null) {
            gct2.hdS = fxk2;
            fxk2.gYu = true;
            return;
        }
        SFGUID sFGUID = gct2.baT() ? fxk2.gYp.GUID : this.b(fxk2);
        iqa iqa2 = gct2.p(fxk2.gYq);
        if (iqa2 == null) {
            iqa2 = gct2.a(this.bSJ(), fxk2.gYq);
            htd2 = (htd)this.MessageDelegator.b(281, this.getGUID(), bvd.cWc);
            htd2.izc = iqa2.izc;
            htd2.aCu = new SFGUID[]{sFGUID};
            htd2.gdp = 0;
            this.MessageDelegator.b(htd2);
        } else {
            htd2 = (htd)this.MessageDelegator.b(281, this.getGUID(), bvd.cWc);
            htd2.izc = iqa2.izc;
            htd2.aCu = new SFGUID[]{sFGUID};
            htd2.gdp = 2;
            this.MessageDelegator.b(htd2);
        }
        ++iqa2.ipt;
        fxk2.gYu = true;
        if (gct2.hdS != null) {
            iqa2 = gct2.p(gct2.hdS.gYq);
            if (iqa2 == null) {
                iqa2 = gct2.a(this.bSJ(), gct2.hdS.gYq);
                htd2 = (htd)this.MessageDelegator.b(281, this.getGUID(), bvd.cWc);
                htd2.izc = iqa2.izc;
                htd2.aCu = new SFGUID[]{gct2.baT() ? gct2.hdS.gYp.GUID : this.b(gct2.hdS)};
                htd2.gdp = 0;
                this.MessageDelegator.b(htd2);
            } else {
                htd2 = (htd)this.MessageDelegator.b(281, this.getGUID(), bvd.cWc);
                htd2.izc = iqa2.izc;
                htd2.aCu = new SFGUID[]{gct2.baT() ? gct2.hdS.gYp.GUID : this.b(gct2.hdS)};
                htd2.gdp = 2;
                this.MessageDelegator.b(htd2);
            }
            gct2.hdS = null;
            ++iqa2.ipt;
        }
    }

    private void e(fxk fxk2) {
        assert (fxk2.gYu);
        gct gct2 = fxk2.eqI;
        SFGUID sFGUID = gct2.baT() ? fxk2.gYp.GUID : this.b(fxk2);
        if (gct2.hdS != null) {
            if (gct2.hdS != fxk2) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "removeSubscriptionFromMulticast(): SingleSubscription in " + gct2 + " isn't same as " + fxk2);
                assert (false);
                return;
            }
            gct2.hdS = null;
            fxk2.gYu = false;
            return;
        }
        iqa iqa2 = gct2.p(fxk2.gYq);
        if (iqa2 == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "removeSubscriptionFromMulticast(): Stateobject " + gct2 + " doesn't have a multicast group for propertyindexmask in " + fxk2);
            assert (false);
            return;
        }
        --iqa2.ipt;
        if (iqa2.ipt == 0) {
            gct2.o(iqa2.jdM);
            htd htd2 = (htd)this.MessageDelegator.b(281, this.getGUID(), bvd.cWc);
            htd2.gdp = 1;
            htd2.izc = iqa2.izc;
            this.MessageDelegator.b(htd2);
        } else {
            htd htd3 = (htd)this.MessageDelegator.b(281, this.getGUID(), bvd.cWc);
            htd3.gdp = 3;
            htd3.izc = iqa2.izc;
            htd3.aCu = new SFGUID[]{sFGUID};
            this.MessageDelegator.b(htd3);
        }
        fxk2.gYu = false;
    }

    private void a(gct gct2, long l2, SFGUID sFGUID) {
        assert (gct2 != null);
        this.hjW.clear();
        boolean bl2 = gct2 instanceof ecb;
        if (!SFStateObjectConstants$StateObjectTypes.containsNoProperties(gct2.baN())) {
            int n2;
            Object object;
            gct2.e(this.aFA.baS() - 1, this.hjW);
            if (!aev.d(l2)) {
                int n3;
                object = aev.b(l2);
                if (object != null) {
                    n3 = ((int[])object).length;
                    for (n2 = 0; n2 < n3; ++n2) {
                        gct2.a((int)object[n2], this.aFA.baS() - 1, this.hjW);
                    }
                }
                if ((object = aev.c(l2)) != null) {
                    n3 = ((Object)object).length;
                    for (n2 = 0; n2 < n3; ++n2) {
                        gct2.b((int)object[n2], this.aFA.baS() - 1, this.hjW);
                    }
                }
            }
            if (this.hjW.isEmpty() && !bl2) {
                return;
            }
            if (aev.a(l2)) {
                object = this.hjW.iterator();
                while (object.hasNext()) {
                    n2 = ((enm)object.next()).tj;
                    if (!aev.a(l2, n2)) continue;
                    object.remove();
                }
                if (this.hjW.isEmpty() && !bl2) {
                    return;
                }
            }
        }
        int n4 = this.aFA.baS() - 1;
        if (bl2 && !gct2.vt(5)) {
            ecb ecb2 = (ecb)gct2;
            if (!aev.a(l2, 5)) {
                int n5;
                if (ecb2.fdQ < 0) {
                    ecb2.fdQ = jcj.EO(ecb2.br());
                }
                mq[] mqArray = ecb2.azX();
                int n6 = n5 + 3;
                for (n5 = ecb2.azY(); n5 < n6; ++n5) {
                    int n7 = n5 % 3;
                    if (mqArray[n7] == null || mqArray[n7].wb <= n4) continue;
                    this.a(sFGUID, ecb2.fdQ, mqArray[n7]);
                }
            }
        }
        Collections.sort(this.hjW);
        enm[] enmArray = this.hjW.toArray(new enm[this.hjW.size()]);
        if (gct2.baT()) {
            this.a(sFGUID, gct2.getObjectType(), gct2.getGUID(), enmArray);
        } else if (enmArray.length > 0) {
            this.a(sFGUID, gct2.getGUID(), enmArray);
        }
    }

    private void g(gct gct2) {
        if (gct2.hdR == null && gct2.hdS == null) {
            return;
        }
        if (gct2.hdR != null) {
            for (int i2 = 0; i2 < gct2.hdR.length; ++i2) {
                iqa iqa2 = gct2.hdR[i2];
                this.a(gct2, iqa2.jdM, iqa2.izc);
            }
        }
        if (gct2.hdS != null) {
            this.a(gct2, gct2.hdS.gYq, gct2.baT() ? gct2.hdS.gYp.GUID : this.b(gct2.hdS));
        }
    }

    private void f(fxk fxk2) {
        enm[] enmArray;
        assert (fxk2 != null);
        gct gct2 = fxk2.eqI;
        this.hjW.clear();
        boolean bl2 = gct2 instanceof ecb;
        if (!SFStateObjectConstants$StateObjectTypes.containsNoProperties(gct2.baN())) {
            gct2.e(-1, this.hjW);
            if (!fxk2.aYg()) {
                int n2;
                int n3;
                enmArray = (enm[])fxk2.aYh();
                if (enmArray != null) {
                    n3 = enmArray.length;
                    for (n2 = 0; n2 < n3; ++n2) {
                        gct2.a((int)enmArray[n2], -1, this.hjW);
                    }
                }
                if ((enmArray = (enm[])fxk2.aYi()) != null) {
                    n3 = enmArray.length;
                    for (n2 = 0; n2 < n3; ++n2) {
                        gct2.b((int)enmArray[n2], -1, this.hjW);
                    }
                }
            }
        }
        if (bl2 && (enmArray = ((ecb)gct2).azZ()) != null) {
            this.hjW.add(enmArray);
        }
        Collections.sort(this.hjW);
        enmArray = this.hjW.toArray(new enm[this.hjW.size()]);
        if (enmArray != null && enmArray.length > 0) {
            this.a(fxk2.gYp, this.b(fxk2), gct2.getObjectType(), gct2.Ae(), enmArray);
        } else {
            this.a(fxk2.gYp, this.b(fxk2), gct2.getObjectType(), gct2.Ae(), null);
        }
    }

    @Override
    protected void xc() {
        SFMessageBase sFMessageBase;
        int n2;
        int n3;
        this.ra.xc();
        if (!this.jLL.isEmpty()) {
            n3 = this.jLL.size();
            for (n2 = 0; n2 < n3; ++n2) {
                sFMessageBase = (SFMessageBase)this.jLL.get(n2);
                if (sFMessageBase instanceof bvo) {
                    this.a((bvo)sFMessageBase);
                    continue;
                }
                if (sFMessageBase instanceof cko) {
                    this.a((cko)sFMessageBase);
                    continue;
                }
                dkh.c(5, "SFSubscriptionManagerServerNew", "doTick(): Can't happen. " + sFMessageBase);
                assert (false);
            }
            this.jLL.clear();
        }
        if (!this.jLN.isEmpty()) {
            for (htd htd2 : this.jLN) {
                this.MessageDelegator.b(htd2);
            }
            this.jLN.clear();
        }
        if (!this.jLR.isEmpty()) {
            for (gct gct2 : this.jLR.keySet()) {
                this.g(gct2);
            }
            this.jLR.clear();
            this.bSL();
        }
        if (!this.jLS.isEmpty()) {
            for (fxk fxk2 : this.jLS.keySet()) {
                this.f(fxk2);
                this.d(fxk2);
            }
            this.jLS.clear();
        }
        if (!this.jLK.isEmpty()) {
            Iterator iterator = this.jLK.iterator();
            while (iterator.hasNext()) {
                if (!this.a((cyc)iterator.next())) continue;
                iterator.remove();
            }
        }
        if (!this.jLM.isEmpty()) {
            n3 = this.jLM.size();
            for (n2 = 0; n2 < n3; ++n2) {
                sFMessageBase = (SFMessageBase)this.jLM.get(n2);
                this.MessageDelegator.d(sFMessageBase);
            }
            this.jLM.clear();
        }
        this.aFA.bYx().vZ(this.gVo);
        if (!this.jLT.isEmpty()) {
            for (lcl lcl2 : this.jLT.values()) {
                if (!lcl2.ad(this.MessageDelegator.yx())) continue;
                this.a(lcl2);
            }
        }
    }

    private void a(lcl lcl2) {
        ltv ltv2 = (ltv)this.MessageDelegator.a(21773, this.getGUID(), lcl2.kUQ);
        ltv2.ab = lcl2.GUID;
        ltv2.lut = lcl2.drF;
        this.ra.a(lcl2, ltv2);
        this.MessageDelegator.d(ltv2);
    }

    @Override
    protected void aWL() {
        this.aFA.GY(this.gVo);
    }

    public kez bSK() {
        return this.aFA;
    }

    public void a(kez kez2) {
        this.aFA = kez2;
    }

    public final void b(hgz hgz2) {
        this.jLJ.a(hgz2);
    }

    public final void h(gct gct2) {
        this.jLJ.b(gct2);
        this.a(gct2, true);
    }

    public final void i(gct gct2) {
        this.jLJ.c(gct2);
        this.jLU.remove(gct2.getGUID());
    }

    public final void j(gct gct2) {
        if (gct2 == null) {
            return;
        }
        if ((gct2.hdR == null || gct2.hdR.length == 0) && gct2.hdS == null) {
            return;
        }
        this.jLR.put(gct2, gct2);
    }

    void a(gct gct2, boolean bl2) {
        jpo jpo2 = (jpo)this.jLU.remove(gct2.getGUID());
        if (jpo2 == null) {
            return;
        }
        if (bl2 && jpo2.jNr != null) {
            for (Object object : jpo2.jNr) {
                this.a(gct2, (cvc)object);
            }
        }
        if (jpo2.fHF != null) {
            for (Object object : jpo2.fHF) {
                this.K((SFMessageBase)object);
            }
        }
    }

    private void a(cvc cvc2) {
        jpo jpo2 = (jpo)this.jLU.get(cvc2.bT);
        if (jpo2 == null) {
            jpo2 = new jpo(this, null);
            this.jLU.put(cvc2.bT, jpo2);
        }
        if (jpo2.jNr == null) {
            jpo2.jNr = kvs.Il(1);
        }
        jpo2.jNr.add(cvc2);
    }

    private void b(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        jpo jpo2 = (jpo)this.jLU.get(sFGUID);
        if (jpo2 == null) {
            jpo2 = new jpo(this, null);
            this.jLU.put(sFGUID, jpo2);
        }
        if (jpo2.fHF == null) {
            jpo2.fHF = kvs.Il(1);
        }
        jpo2.fHF.add(sFMessageBase);
    }

    private void a(gct gct2, cvc cvc2) {
        if (cvc2.eaD) {
            bvo bvo2 = (bvo)this.MessageDelegator.a(21761, this.GUID, this.GUID);
            bvo2.cZT = cvc2.cZT;
            bvo2.mv = cvc2.mv;
            bvo2.bT = cvc2.bT;
            bvo2.Ob = cvc2.Ob;
            bvo2.cZU = cvc2.cZU;
            this.a(bvo2);
        } else {
            cko cko2 = (cko)this.MessageDelegator.a(21762, this.GUID, this.GUID);
            cko2.mv = cvc2.mv;
            cko2.cKp = new SFGUID[]{cvc2.bT};
            cko2.dHI = cvc2.dHI;
            cko2.dHH = cvc2.dHH;
            this.a(cko2);
        }
    }

    private void K(SFMessageBase sFMessageBase) {
        this.receiveMessage(sFMessageBase);
    }

    private void b(dfj dfj2) {
        if (!dfj2.epO) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleMiddlewareTrafficSensorResponseMessage(): Could not create traffic sensor");
            assert (false);
        } else {
            dkh.c(3, "SFSubscriptionManagerServerNew", "handleMiddlewareTrafficSensorEventMessage(): Created traffic sensor");
        }
    }

    private void b(jiu jiu2) {
        lpw.lqS.a(this.MessageDelegator.yx(), jiu2.axc);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 276: {
                this.b((dfj)sFMiddlewareMessage);
                break;
            }
            case 277: {
                this.b((jiu)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11013: {
                this.a((fnx)sFMessageBase);
                break;
            }
            case 11046: {
                this.a((lzm)sFMessageBase);
                break;
            }
            case 11095: {
                this.a((lvi)sFMessageBase);
                break;
            }
            case 11055: {
                this.jLK.add((cyc)sFMessageBase);
                break;
            }
            case 11097: {
                this.a((fsb)sFMessageBase);
                break;
            }
            case 13061: {
                this.a((leh)sFMessageBase);
                break;
            }
            case 16652: {
                this.a((ern)sFMessageBase);
                break;
            }
            case 21769: {
                this.a((glz)sFMessageBase);
                break;
            }
            case 21761: {
                bvo bvo2 = (bvo)sFMessageBase;
                if (bvo2.mv == null) {
                    dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): SubscriberGUID is null.");
                    return;
                }
                if (bvo2.bT == null) {
                    dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): ObjectGUID is null.");
                    return;
                }
                if (bvo2.cZU == null) {
                    dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): KeySet is null.");
                    return;
                }
                this.jLL.add(bvo2);
                break;
            }
            case 21763: {
                this.a((edt)sFMessageBase);
                break;
            }
            case 21762: {
                cko cko2 = (cko)sFMessageBase;
                if (cko2.mv == null) {
                    dkh.c(5, "SFSubscriptionManagerServerNew", "receiveMessage(): SubscriberGUID is null for " + cko2);
                    return;
                }
                if (cko2.cKp == null) {
                    dkh.c(5, "SFSubscriptionManagerServerNew", "receiveMessage(): ObjectGUIDs array is null for " + cko2);
                    return;
                }
                this.jLL.add(cko2);
                break;
            }
            case 21764: {
                this.a((gno)sFMessageBase);
                break;
            }
            case 21765: {
                this.b((inw)sFMessageBase);
                break;
            }
            case 21766: {
                this.a((dqr)sFMessageBase);
                break;
            }
            case 21767: {
                this.a((cox)sFMessageBase);
                break;
            }
            case 21770: {
                this.b((lv)sFMessageBase);
                break;
            }
            case 21771: {
                this.a((bzu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private final void b(lv lv2) {
        if (lv2.sG) {
            if ((lv2.sH & 1) != 0) {
                lpw.lqS.dc(lv2.sI);
            }
            if ((lv2.sH & 2) != 0) {
                lpw.lqS.cP(lv2.sJ);
            }
            if ((lv2.sH & 4) != 0) {
                lpw.lqS.cQ(lv2.sK);
            }
            if ((lv2.sH & 8) != 0) {
                lpw.lqS.cR(lv2.sL);
            }
            if ((lv2.sH & 0x10) != 0) {
                lpw.lqS.cS(lv2.sM);
            }
            if ((lv2.sH & 0x20) != 0) {
                lpw.lqS.cT(lv2.sN);
            }
            if ((lv2.sH & 0x40) != 0) {
                lpw.lqS.cU(lv2.sO);
            }
            if ((lv2.sH & 0x80) != 0) {
                lpw.lqS.cV(lv2.sP);
            }
            if ((lv2.sH & 0x100) != 0) {
                lpw.lqS.cW(lv2.sQ);
            }
            if ((lv2.sH & 0x200) != 0) {
                lpw.lqS.dd(lv2.sR);
            }
            if ((lv2.sH & 0x400) != 0) {
                lpw.lqS.cX(lv2.sS);
            }
            if ((lv2.sH & 0x800) != 0) {
                lpw.lqS.cY(lv2.sT);
            }
            if ((lv2.sH & 0x1000) != 0) {
                lpw.lqS.cZ(lv2.sU);
            }
            if ((lv2.sH & 0x2000) != 0) {
                lpw.lqS.da(lv2.sV);
            }
            if ((lv2.sH & 0x4000) != 0) {
                lpw.lqS.db(lv2.sW);
            }
            if ((lv2.sH & 0x8000) != 0) {
                lpw.lqS.dc(lv2.sX);
            }
            if ((lv2.sH & 0x10000) != 0) {
                lpw.lqS.dd(lv2.sY);
            }
        }
        lv lv3 = (lv)this.MessageDelegator.a(21770, this.getGUID(), lv2.cC());
        lv3.sG = false;
        lv3.sH = Integer.MAX_VALUE;
        lv3.sI = lpw.lqS.RE();
        lv3.sJ = lpw.lqS.RF();
        lv3.sK = lpw.lqS.RG();
        lv3.sL = lpw.lqS.RH();
        lv3.sM = lpw.lqS.RI();
        lv3.sN = lpw.lqS.RJ();
        lv3.sO = lpw.lqS.RK();
        lv3.sP = lpw.lqS.RL();
        lv3.sQ = lpw.lqS.RM();
        lv3.sR = lpw.lqS.RN();
        lv3.sS = lpw.lqS.RO();
        lv3.sT = lpw.lqS.RP();
        lv3.sU = lpw.lqS.RQ();
        lv3.sV = lpw.lqS.RR();
        lv3.sW = lpw.lqS.RS();
        lv3.sX = lpw.lqS.RT();
        lv3.sY = lpw.lqS.RU();
        this.MessageDelegator.d(lv3);
    }

    private final void a(bzu bzu2) {
        switch (bzu2.awN) {
            case 1: {
                lcl lcl2 = new lcl(bzu2.cC(), this.MessageDelegator.DT(), bzu2.drF, bzu2.drE);
                this.jLT.put(lcl2.GUID, lcl2);
                hsz hsz2 = (hsz)this.MessageDelegator.a(21772, this.getGUID(), bzu2.cC());
                hsz2.awN = 1;
                hsz2.ab = lcl2.GUID;
                this.MessageDelegator.d(hsz2);
                break;
            }
            case 2: {
                if (bzu2.ab == null) {
                    dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionStatisticsSensorRequestMessage(): SensorGUID is null");
                    return;
                }
                lcl lcl3 = (lcl)this.jLT.remove(bzu2.ab);
                if (lcl3 == null) {
                    dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionStatisticsSensorRequestMessage(): Could not find sensor with GUID " + bzu2.ab);
                    return;
                }
                if (!bzu2.awP) break;
                hsz hsz3 = (hsz)this.MessageDelegator.a(21772, this.getGUID(), bzu2.cC());
                hsz3.awN = 2;
                hsz3.ab = lcl3.GUID;
                this.MessageDelegator.d(hsz3);
            }
        }
    }

    private final void a(fsb fsb2) {
        if (fsb2.HV == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSystemModifyAOIContentsRequestMessage(): SystemOSGUID is null");
            return;
        }
        if (fsb2.bT == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSystemModifyAOIContentsRequestMessage(): ObjectGUID is null");
            return;
        }
        cyl cyl2 = this.ra.el(fsb2.HV);
        if (cyl2 == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSystemModifyAOIContentsRequestMessage(): Subscriber " + fsb2.HV + " was not found.");
            return;
        }
        lfu lfu2 = null;
        if (cyl2.egR) {
            lfu2 = ((fi)cyl2).iu;
        } else if (!cyl2.egS) {
            lfu2 = ((lek)cyl2).iu;
        }
        if (lfu2 == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSystemModifyAOIContentsRequestMessage(): Subscriber " + cyl2 + " doesn't have an AOI on this node");
            return;
        }
        if (fsb2.gls) {
            lfu2.T(fsb2.bT, fsb2.ResourceType);
        } else {
            lfu2.U(fsb2.bT, fsb2.ResourceType);
        }
    }

    private final void a(fnx fnx2) {
        if (fnx2.HV == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleCreateAOIRequest(): SystemOSGUID is null");
            return;
        }
        if (fnx2.gjP) {
            if (fnx2.bp == null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleCreateAOIRequest(): MeshObjectGUID is null for SystemOSGUID " + fnx2.HV);
                return;
            }
            lek lek2 = (lek)this.ra.el(fnx2.HV);
            if (lek2 == null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleCreateAOIRequest(): Subscriber " + fnx2.HV + " was not found.");
                return;
            }
            lfu lfu2 = lek2.iu;
            if (lfu2.clj()) {
                lfu2.oG(false);
            }
            if ((double)fnx2.bvF < 5.0) {
                fnx2.bvF = ilx.iVK;
            }
            SFGUID sFGUID = lfu2.a(fnx2.bp, fnx2.bvF, fnx2.ResourceType);
            hju hju2 = (hju)this.MessageDelegator.a(11014, this.GUID, fnx2.cC());
            hju2.bvE = sFGUID;
            hju2.aHs = null;
            lfu2.d(fnx2.bp, hju2);
        } else {
            fi fi2 = (fi)this.ra.el(fnx2.HV);
            if (fi2 == null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleCreateAOIRequest(): Subscriber " + fnx2.HV + " was not found.");
                return;
            }
            lfu lfu3 = fi2.iu;
            if ((double)fnx2.bvF < 5.0) {
                fnx2.bvF = ilx.iVK;
            }
            SFGUID sFGUID = lfu3.k(fnx2.Position, fnx2.bvF);
            this.d(fnx2.cC(), sFGUID, fnx2.aHs);
        }
    }

    private final void a(lvi lvi2) {
        if (lvi2.HV == null) {
            return;
        }
        if (lvi2.bvE == null) {
            return;
        }
        cyl cyl2 = this.ra.el(lvi2.HV);
        if (cyl2 == null) {
            return;
        }
        if (cyl2 instanceof lek) {
            return;
        }
        if (!(cyl2 instanceof fi)) {
            return;
        }
        fi fi2 = (fi)cyl2;
        lfu lfu2 = fi2.iu;
        if (lvi2.Position != null) {
            lfu2.m(lvi2.bvE, lvi2.Position);
        }
        if (lvi2.bvF > 0.0f) {
            lfu2.j(lvi2.bvE, lvi2.bvF);
        }
        kmh kmh2 = (kmh)this.MessageDelegator.a(11096, this.getGUID(), lvi2.cC());
        this.MessageDelegator.a(lvi2, kmh2);
        this.MessageDelegator.w(kmh2);
    }

    private final void a(lzm lzm2) {
        if (lzm2.HV == null) {
            return;
        }
        cyl cyl2 = this.ra.el(lzm2.HV);
        if (cyl2 == null) {
            return;
        }
        if (cyl2 instanceof lek) {
            lek lek2 = (lek)cyl2;
            lek2.iu.oG(true);
            this.jLJ.a(lek2);
            eod eod2 = (eod)this.MessageDelegator.a(11047, this.GUID, lzm2.cC());
            this.MessageDelegator.d(eod2);
        } else {
            if (lzm2.bvE == null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleRemoveAOIRequest(): AOIGUID is null.");
                return;
            }
            fi fi2 = (fi)cyl2;
            fi2.iu.mC(lzm2.bvE);
        }
    }

    public final void apM() {
        dkh.c(3, "SUBS", "#####################################");
        dkh.c(3, "SUBS", "      SUBSCRIPTION SYSTEM STATE      ");
        dkh.c(3, "SUBS", "#####################################");
        for (SFGUID sFGUID : this.jLQ.keySet()) {
            dkh.c(3, "SUBS", "  SpecialEffectsForObject " + sFGUID);
            HashSet hashSet = (HashSet)this.jLQ.get(sFGUID);
            for (SFGUID sFGUID2 : hashSet) {
                dkh.c(3, "SUBS", "    EffectGUID " + sFGUID2);
            }
        }
        this.ra.kV(1);
        this.qZ.kV(1);
        dkh.c(3, "SFSubscriptionManagerServerNew", "########    DUMP FINISHED    ########");
    }

    private boolean a(cyc cyc2) {
        if (cyc2.dzr == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleForwardToSubscriptionMessage(): MessageToForward is null.");
            return true;
        }
        cyc2.dzr.l(this.GUID);
        SFGUID sFGUID = cyc2.dzr.alC();
        gct gct2 = this.aFA.cn(sFGUID);
        if (gct2 == null) {
            if (this.aFA.lA(sFGUID)) {
                return false;
            }
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleForwardToSubscriptionMessage(): Message from unknown object provided: " + sFGUID);
            return true;
        }
        boolean bl2 = false;
        if (cyc2.egE == 0.0f) {
            for (cyl cyl2 : gct2.baW().keySet()) {
                SFGUID sFGUID2 = null;
                SFGUID sFGUID3 = cyl2.ry();
                sFGUID2 = sFGUID3 != null ? bvd.f(sFGUID, cyl2.GUID.getNodeID(), sFGUID3.getObjectSpaceGUID()) : bvd.i(sFGUID, cyl2.GUID.getNodeID());
                SFMessageBase sFMessageBase = (SFMessageBase)cyc2.dzr.clone();
                sFMessageBase.hD(sFGUID2);
                this.MessageDelegator.w(sFMessageBase);
            }
            bl2 = true;
        } else {
            for (cyl cyl3 : gct2.baW().keySet()) {
                if (cyc2.eW(cyl3.GUID) || !cyl3.fa(sFGUID)) continue;
                SFGUID sFGUID4 = null;
                SFGUID sFGUID5 = cyl3.ry();
                sFGUID4 = sFGUID5 != null ? bvd.f(sFGUID, cyl3.GUID.getNodeID(), sFGUID5.getObjectSpaceGUID()) : bvd.i(sFGUID, cyl3.GUID.getNodeID());
                SFMessageBase sFMessageBase = (SFMessageBase)cyc2.dzr.clone();
                sFMessageBase.hD(sFGUID4);
                this.MessageDelegator.w(sFMessageBase);
                cyc2.eV(cyl3.GUID);
            }
            if (this.MessageDelegator.yx().TotalTime >= (double)cyc2.egE) {
                bl2 = true;
            }
        }
        return bl2;
    }

    private void a(leh leh2) {
        if (leh2.kl == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSpecialEffectStartLocalMessage(): SpecialEffectGUID is null.");
            return;
        }
        if (leh2.dxf == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSpecialEffectStartLocalMessage(): SpecialEffectConfig is null.");
            return;
        }
        SFSpecialEffectConfig sFSpecialEffectConfig = leh2.dxf;
        gct gct2 = this.aFA.cn(sFSpecialEffectConfig.TargetObjectGUID);
        if (gct2 == null) {
            return;
        }
        SFGUID sFGUID = sFSpecialEffectConfig.IgnoreSubscriberGUID;
        for (cyl cyl2 : gct2.baW().keySet()) {
            Cloneable cloneable;
            if (cyl2.egR || sFGUID != null && sFGUID.equals(cyl2.GUID)) continue;
            assert (cyl2.fa(sFSpecialEffectConfig.TargetObjectGUID));
            SFGUID sFGUID2 = null;
            int n2 = cyl2.GUID.getNodeID();
            sFGUID2 = n2 >= 1024 && n2 <= 65500 ? ((cloneable = cyl2.ry()) != null ? bvd.f(bvd.cZb, n2, cloneable.getObjectSpaceGUID()) : bvd.i(bvd.cZb, n2)) : bvd.i(bvd.cZb, n2);
            cloneable = (ccc)this.MessageDelegator.a(13062, this.GUID, sFGUID2);
            ((ccc)cloneable).kl = leh2.kl;
            ((ccc)cloneable).dxf = sFSpecialEffectConfig;
            this.MessageDelegator.w((SFMessageBase)cloneable);
        }
    }

    void a(glz glz2) {
        SFGUID sFGUID = glz2.cKV.getOSGUID();
        if (glz2.hsv) {
            this.jLP.add(sFGUID);
        } else {
            this.jLP.remove(sFGUID);
        }
    }

    void a(bvo bvo2) {
        Object object;
        cyl cyl2 = this.ra.el(bvo2.mv);
        if (cyl2 == null) {
            object = this.ra.em(bvo2.mv);
            if (object == null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): Could not find subscriberinfo for subscriber " + bvo2.mv + "- Unable to create subscription of object " + bvo2.bT + " PSOGUID " + bvo2.my);
                return;
            }
            if (!bvo2.Ob && !((sx)object).my.equals(bvo2.my)) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): SubscriberInfo.PSOGUID=" + ((sx)object).my + " PSOGUID=" + bvo2.my);
                return;
            }
            cyl2 = this.ra.s(bvo2.mv, bvo2.my);
            if (((sx)object).OB != null) {
                cyl2.fb(((sx)object).OB);
            }
        }
        object = bvo2.bT.getOSGUID();
        gct gct2 = this.aFA.cn(bvo2.bT);
        if (gct2 == null) {
            if (this.aFA.lA(bvo2.bT)) {
                cvc cvc2 = new cvc();
                cvc2.mv = bvo2.mv;
                cvc2.bT = bvo2.bT;
                cvc2.cZT = bvo2.cZT;
                cvc2.Ob = bvo2.Ob;
                cvc2.cZU = bvo2.cZU;
                cvc2.eaD = true;
                cvc2.dHI = false;
                this.a(cvc2);
            } else if (!((SFGUID)object).equals(bvd.cVv)) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateByAOIMessage(): Subscriber " + cyl2 + ": Could not find SO " + bvo2.bT);
            }
            return;
        }
        if (this.jLP.contains(object) && (cyl2.ry() == null || !cyl2.ry().equalsObjectSpace((SFGUID)object))) {
            return;
        }
        this.jLJ.a(cyl2, gct2, bvo2.cZT, bvo2.cZU);
    }

    private void a(edt edt2) {
        if (edt2.mv == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveByAOIMessage(): SubscriberGUID is null.");
            return;
        }
        if (edt2.bT == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveByAOIMessage(): ObjectGUID is null.");
            return;
        }
        cyl cyl2 = this.ra.el(edt2.mv);
        if (cyl2 == null) {
            return;
        }
        fxk fxk2 = cyl2.eZ(edt2.bT);
        if (fxk2 == null) {
            if (edt2.cZT) {
                return;
            }
            return;
        }
        gct gct2 = fxk2.eqI;
        this.jLJ.a(cyl2, fxk2);
    }

    void c(cyl cyl2) {
        ArrayList arrayList = kvs.cgy();
        arrayList.addAll(cyl2.alV().keySet());
        for (SFGUID sFGUID : arrayList) {
            if (!cyl2.fa(sFGUID)) continue;
            this.c(cyl2.eZ(sFGUID), true);
        }
    }

    void b(inw inw2) {
        if (inw2.mv == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): SubscriberGUID is null.");
            return;
        }
        if (inw2.bT == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): ObjectGUID is null.");
            return;
        }
        cyl cyl2 = this.ra.el(inw2.mv);
        if (cyl2 == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + inw2.mv + " was not found.");
            return;
        }
        fxk fxk2 = cyl2.eZ(inw2.bT);
        if (fxk2 == null) {
            gct gct2 = this.aFA.cn(inw2.bT);
            if (gct2 != null) {
                if (cyl2 instanceof lek && cyl2.ry() != null && cyl2.ry().equalsObjectSpace(gct2.getGUID())) {
                    cyl2.a(inw2);
                    return;
                }
                if (cyl2 instanceof fi) {
                    cyl2.a(inw2);
                    return;
                }
                if (cyl2 instanceof lek && cyl2.ry() != null && cyl2.ry().getObjectSpaceGUID() == gct2.getGUID().getObjectSpaceGUID() - 20000000) {
                    cyl2.a(inw2);
                    return;
                }
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + cyl2 + " does not subscribe to object " + gct2);
                return;
            }
            lzu lzu2 = this.aFA.cs(inw2.bT);
            if (lzu2 != null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + cyl2 + " does not subscribe to relation " + lzu2);
                return;
            }
            if (this.aFA.lA(inw2.bT)) {
                this.b(inw2.bT, inw2);
            } else {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + cyl2 + ": Could not find SO for " + inw2.bT);
                assert (false);
            }
            return;
        }
        if (inw2.iZM == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + cyl2 + ": IgnoreUpdatePropertyIDs array is invalid.");
            return;
        }
        int[] nArray = inw2.iZM;
        boolean bl2 = false;
        int n2 = nArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!fxk2.eqI.vq(nArray[i2])) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionUpdateMessage(): Subscriber " + cyl2 + ": SO " + fxk2.eqI + " does not contain fixed property " + nArray[i2]);
                continue;
            }
            bl2 = true;
            if (inw2.RV == 1) {
                fxk2.uP(nArray[i2]);
                continue;
            }
            if (inw2.RV != 2) continue;
            fxk2.uQ(nArray[i2]);
            bl2 = true;
        }
        if (bl2) {
            this.c(fxk2);
        }
    }

    void a(cko cko2) {
        gct gct2;
        assert (cko2.cKp != null);
        cyl cyl2 = this.ra.el(cko2.mv);
        if (cyl2 == null) {
            sx sx2 = this.ra.em(cko2.mv);
            if (sx2 == null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): Could not find subscriberinfo for subscriber " + cko2.mv);
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): Unable to create subscriptions of " + Arrays.toString(cko2.cKp));
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): SubscriptionForInventoryItem=" + cko2.dHI);
                return;
            }
            cyl2 = this.ra.s(sx2.mv, sx2.my);
            if (sx2.OB != null) {
                cyl2.fb(sx2.OB);
            }
        }
        int n2 = cko2.cKp.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            gct2 = this.aFA.cn(cko2.cKp[i2]);
            if (gct2 == null) {
                if (this.aFA.lA(cko2.cKp[i2])) {
                    cvc cvc2 = new cvc();
                    cvc2.mv = cko2.mv;
                    cvc2.bT = cko2.cKp[i2];
                    cvc2.cZT = false;
                    cvc2.Ob = cyl2.egR;
                    cvc2.cZU = null;
                    cvc2.eaD = false;
                    cvc2.dHI = cko2.dHI;
                    if (i2 == cko2.cKp.length - 1) {
                        cvc2.dHH = cko2.dHH;
                    }
                    this.a(cvc2);
                    continue;
                }
                if (cko2.dHI) continue;
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): StateObject " + cko2.cKp[i2] + " was not found.");
                continue;
            }
            this.jLJ.b(cyl2, gct2);
            this.a(gct2, false);
        }
        if (cko2.dHH != null) {
            SFGUID sFGUID = cko2.dHH;
            List list = this.aFA.cr(sFGUID);
            if (list == null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): Could not find any endpoint relations for " + sFGUID);
                return;
            }
            if (list.size() > 1) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionCreateExplicitMessage(): More than one endpoint relations found for " + sFGUID);
                return;
            }
            gct2 = this.aFA.cs((SFGUID)list.get(0));
            this.a(cyl2, gct2, null, true);
        }
    }

    void a(gno gno2) {
        Object object;
        if (gno2.mv == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): SubscriberGUID is null.");
            return;
        }
        if (gno2.cKp == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): ObjectGUIDs array is null.");
            return;
        }
        cyl cyl2 = this.ra.el(gno2.mv);
        if (cyl2 == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): Subscriber " + gno2.mv + " was not found.");
            return;
        }
        SFGUID[] sFGUIDArray = gno2.cKp;
        int n2 = sFGUIDArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            object = cyl2.eZ(sFGUIDArray[i2]);
            if (object == null) {
                if (gno2.dHI) continue;
                dkh.c(5, "SFSubscriptionManagerServer", "handleSubscriptionRemoveExplicitMessage() Subscriber " + cyl2 + " does not subscribe to object " + sFGUIDArray[i2]);
                gct gct2 = this.aFA.cn(sFGUIDArray[i2]);
                if (gct2 == null) continue;
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): " + gct2);
                continue;
            }
            this.c((fxk)object, true);
        }
        if (gno2.hvi != null) {
            SFGUID sFGUID = gno2.hvi;
            List list = this.aFA.cr(sFGUID);
            if (list == null) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): Could not find any endpoint relations for " + sFGUID);
                return;
            }
            if (list.size() > 1) {
                dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveExplicitMessage(): More than one endpoint relations found for " + sFGUID);
                return;
            }
            object = this.aFA.cs((SFGUID)list.get(0));
            if (cyl2.fa(((gct)object).getGUID())) {
                this.h(cyl2, (gct)object, true);
            }
        }
    }

    final void a(fxk fxk2, hmo hmo2, boolean bl2) {
        this.jLS.put(fxk2, fxk2);
        this.jLJ.a(fxk2.gYp, fxk2, hmo2, bl2);
    }

    final void b(fxk fxk2, hmo hmo2, boolean bl2) {
        this.b(fxk2, bl2);
        if (this.jLS.remove(fxk2) == null) {
            this.e(fxk2);
        }
        this.jLJ.b(fxk2.gYp, fxk2, hmo2, bl2);
    }

    public final void h(cyl cyl2, gct gct2, boolean bl2) {
        fxk fxk2 = cyl2.eZ(gct2.getGUID());
        assert (fxk2 != null);
        this.c(fxk2, bl2);
    }

    public final void c(fxk fxk2, boolean bl2) {
        fxk2.gYp.a(fxk2, bl2);
    }

    boolean a(cyl cyl2, gct gct2, hmo hmo2, boolean bl2) {
        return cyl2.a(gct2, hmo2, bl2);
    }

    void a(cyl cyl2, SFGUID sFGUID, hmo hmo2, boolean bl2) {
        assert (cyl2 != null);
        assert (sFGUID != null);
        Map map2 = this.aFA.bYy().co(sFGUID);
        if (map2 == null) {
            return;
        }
        for (gct gct2 : map2.values()) {
            if (!this.jLJ.a(cyl2, gct2, bl2, hmo2)) continue;
            this.a(cyl2, gct2, hmo2, bl2);
        }
    }

    void b(gct gct2, boolean bl2) {
        ArrayList arrayList = kvs.Il(gct2.baW().size());
        arrayList.addAll(gct2.baW().keySet());
        for (cyl cyl2 : arrayList) {
            this.h(cyl2, gct2, bl2);
        }
    }

    boolean Q(SFGUID sFGUID, SFGUID sFGUID2) {
        HashSet hashSet = (HashSet)this.jLQ.get(sFGUID);
        if (hashSet == null) {
            hashSet = (HashSet)kvs.cgA();
            this.jLQ.put(sFGUID, hashSet);
            hashSet.add(sFGUID2);
            return true;
        }
        return hashSet.add(sFGUID2);
    }

    void ll(SFGUID sFGUID) {
        this.jLQ.remove(sFGUID);
    }

    void R(SFGUID sFGUID, SFGUID sFGUID2) {
        HashSet hashSet = (HashSet)this.jLQ.get(sFGUID);
        if (hashSet == null) {
            return;
        }
        if (!hashSet.remove(sFGUID2)) {
            return;
        }
        if (hashSet.isEmpty()) {
            this.jLQ.remove(sFGUID);
        }
    }

    Collection lm(SFGUID sFGUID) {
        return (Collection)this.jLQ.get(sFGUID);
    }

    void a(cyl cyl2, Map map2) {
        for (gib gib2 : map2.values()) {
            if (!(gib2.beM() instanceof hew)) continue;
            SFGUID sFGUID = gib2.beM().getGUID();
            SFGUID sFGUID2 = bvd.i(bvd.cVZ, sFGUID.getNodeID());
            cko cko2 = (cko)this.MessageDelegator.a(21762, this.getGUID(), sFGUID2);
            cko2.mv = cyl2.GUID;
            cko2.cKp = new SFGUID[]{sFGUID};
            cko2.dHH = null;
            cko2.dHI = true;
            this.MessageDelegator.w(cko2);
        }
    }

    void e(cyl cyl2, gct gct2) {
        assert (cyl2.CC() != null);
        ipz ipz2 = (ipz)this.MessageDelegator.a(11787, this.ra.getGUID(), gct2.getGUID());
        ipz2.bxm = 1;
        ipz2.mv = cyl2.GUID;
        ipz2.mu = cyl2.CC();
        this.MessageDelegator.w(ipz2);
        if (cyl2.mU(3)) {
            ipz2 = (ipz)this.MessageDelegator.a(11787, this.ra.getGUID(), cyl2.ry());
            ipz2.bxm = 2;
            ipz2.mv = cyl2.GUID;
            ipz2.mu = cyl2.CC();
            ipz2.UY = gct2.getGUID();
            this.MessageDelegator.w(ipz2);
        }
    }

    private void a(cyl cyl2, SFGUID sFGUID, int n2, int n3, enm[] enmArray) {
        assert (cyl2 != null);
        assert (sFGUID != null);
        assert (n2 > 0);
        brv brv2 = (brv)this.MessageDelegator.a(11033, this.GUID, cyl2.GUID);
        brv2.aGI = 1;
        brv2.ObjectType = n2;
        brv2.aJE = n3;
        brv2.bT = sFGUID;
        if (enmArray != null) {
            brv2.Li = enmArray;
        }
        this.MessageDelegator.d(brv2);
    }

    private void d(SFGUID sFGUID, SFGUID sFGUID2, SFGUID sFGUID3) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        hju hju2 = (hju)this.MessageDelegator.a(11014, this.GUID, sFGUID);
        hju2.bvE = sFGUID2;
        hju2.aHs = sFGUID3;
        this.MessageDelegator.d(hju2);
    }

    void b(cyl cyl2, SFGUID sFGUID) {
        assert (cyl2 != null);
        assert (sFGUID != null);
        Map map2 = this.aFA.bYy().co(sFGUID);
        if (map2 == null) {
            return;
        }
        for (Object object : map2.values()) {
            if (!cyl2.fa(((gct)object).getGUID())) continue;
            this.h(cyl2, (gct)object, false);
        }
        Map map3 = this.aFA.bYy().ct(sFGUID);
        if (map3 == null) {
            return;
        }
        for (lzu lzu2 : map3.values()) {
            if (!cyl2.fa(lzu2.getGUID())) continue;
            this.h(cyl2, lzu2, false);
        }
    }

    private void a(SFGUID sFGUID, int n2, mq mq2) {
        if (jMi == 200) {
            this.bSL();
        }
        jnw.jLW[jnw.jMi] = sFGUID.getGUID();
        jnw.jLX[jnw.jMi] = mq2.vT;
        jnw.jLZ[jnw.jMi] = mq2.vS;
        jnw.jLY[jnw.jMi] = n2;
        jnw.jMa[jnw.jMi] = mq2.vU;
        jnw.jMb[jnw.jMi] = mq2.vV;
        jnw.jMc[jnw.jMi] = mq2.vW;
        jnw.jMd[jnw.jMi] = mq2.vX;
        jnw.jMe[jnw.jMi] = mq2.vY;
        jnw.jMf[jnw.jMi] = mq2.vZ;
        jnw.jMg[jnw.jMi] = mq2.wa;
        ++jMi;
    }

    private void bSL() {
        if (jMi > 0) {
            SFJNStub.sendMCPosUpdates(this.GUID.getGUID(), jMi, jLW, jLX, jLZ, jLY, jMa, jMb, jMc, jMd, jMe, jMf, jMg);
            jMi = 0;
        }
    }

    private void a(SFGUID sFGUID, int n2, SFGUID sFGUID2, enm[] enmArray) {
        assert (enmArray != null);
        assert (enmArray.length > 0);
        jgk jgk2 = (jgk)this.MessageDelegator.a(11051, this.GUID, sFGUID);
        jgk2.ObjectType = n2;
        jgk2.bT = sFGUID2;
        jgk2.Li = enmArray;
        this.MessageDelegator.d(jgk2);
    }

    private void a(SFGUID sFGUID, SFGUID sFGUID2, enm[] enmArray) {
        brv brv2 = (brv)this.MessageDelegator.a(11033, this.GUID, sFGUID);
        brv2.aGI = 4;
        brv2.bT = sFGUID2;
        if (enmArray != null) {
            brv2.Li = enmArray;
        }
        this.MessageDelegator.d(brv2);
    }

    private void a(dqr dqr2) {
        if (dqr2.mv == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionAddListenerMessage(): SubscriberGUID is null.");
            return;
        }
        if (dqr2.bT == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionAddListenerMessage(): ObjectGUID is null.");
            return;
        }
        cyl cyl2 = this.ra.el(dqr2.mv);
        if (cyl2 == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionAddListenerMessage(): Subscriber " + dqr2.mv + " was not found.");
            return;
        }
        cyl2.t(dqr2.bT, dqr2.cC());
    }

    private void a(cox cox2) {
        if (cox2.mv == null) {
            dkh.c(0, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveListenerMessage(): SubscriberGUID is null.");
            return;
        }
        if (cox2.bT == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveListenerMessage(): ObjectGUID is null.");
            return;
        }
        cyl cyl2 = this.ra.el(cox2.mv);
        if (cyl2 == null) {
            dkh.c(5, "SFSubscriptionManagerServerNew", "handleSubscriptionRemoveListenerMessage(): Subscriber " + cox2.mv + " was not found.");
            return;
        }
        cyl2.u(cox2.bT, cox2.cC());
    }

    private void a(ern ern2) {
        if (ern2.FO <= 0) {
            return;
        }
        if (ern2.mv == null) {
            return;
        }
        cyl cyl2 = this.ra.el(ern2.mv);
        if (cyl2 == null) {
            return;
        }
        switch (ern2.FO) {
            case 4: {
                dkh.c(3, "SFSubscriptionManagerServerNew", "handleCommandSystemMessage() #####################################");
                dkh.c(3, "SFSubscriptionManagerServerNew", "handleCommandSystemMessage()            SUBSCRIBER STATE          ");
                dkh.c(3, "SFSubscriptionManagerServerNew", "handleCommandSystemMessage() #####################################");
                cyl2.kV(0);
                dkh.c(3, "SFSubscriptionManagerServerNew", "handleCommandSystemMessage() ########    DUMP FINISHED    ########");
                break;
            }
            case 1: {
                this.apM();
                if (!(cyl2 instanceof lek)) break;
                SFGUID sFGUID = bvd.i(bvd.cVZ, 65534);
                ern2.hD(sFGUID);
                this.MessageDelegator.w(ern2);
                break;
            }
            default: {
                return;
            }
        }
    }
}

