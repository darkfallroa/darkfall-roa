// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus;
import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus$States;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class ahz
extends cgf
implements cgj {
    private static final boolean dmt = false;
    private static final String dmu = "clientobject.xml";
    private Map dmv = ner.rzk();
    private Map dmw = ner.rzk();
    private Map ciyz = new HashMap();
    private int ciza = 0;
    private static final long cizb = 10000L;
    private static final long cizc = 1000L;
    private long cizd = 0L;
    private List cize = ner.rzj();
    private static final long cizf = 30000L;
    private Map cizg = new HashMap();
    private static final Set cfmg = ner.rzl();
    private ako dmx = null;
    private ajq dmy = null;
    private boolean dmz = false;
    private final List cjqm = ner.rzj();
    private static final long cjqn = 15000L;
    public static final String cizh = "INSTANCE_REDIRECT|";
    public static final String cfmh = "The tutorial island is not available right now. Please try again in a few minutes.";
    private long alwi = 0L;
    private static ahz cfmi = null;
    private boolean cfmj = false;
    private final long cfpp = System.currentTimeMillis();
    private final Map arhe = new HashMap();
    private static final int cjqj = 1900;
    private static final int cjqo = 40;
    private long cfqg = 0L;
    private int cjeg = 0;
    private qwk[] cjeh = null;

    public ahz() {
        cfmi = this;
        if (SFDarkfallConfig.sah()) {
            this.dmz = true;
        }
    }

    @Override
    public boolean isReadyToRun() {
        return this.dmz;
    }

    public void aaa(ako ako2) {
        this.dmx = ako2;
    }

    public void aaa(ajq ajq2) {
        this.dmy = ajq2;
    }

    public ahb adf(SFGUID sFGUID) {
        return (ahb)this.dmw.get(sFGUID);
    }

    @Override
    public void initialize() {
        super.initialize();
        qbs qbs2 = new qbs();
        qbs2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(qbs2);
        qun.aae(this.MessageDelegator);
        qum.aaa(this.MessageDelegator, ngb.sbn().sbr());
    }

    public void adg(SFGUID sFGUID) {
        this.dmv.remove(sFGUID.getNodeID());
        this.dmx.ekv.afd(sFGUID);
        ahb ahb2 = (ahb)this.dmw.remove(sFGUID);
        gxu gxu2 = (gxu)this.MessageDelegator.aap(11024, this.GUID, sFGUID);
        gxu2.aza(true);
        this.MessageDelegator.abc(gxu2);
    }

    public void adg(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null || sFGUID2 == null) {
            return;
        }
        ahb ahb2 = (ahb)this.dmw.get(sFGUID);
        if (ahb2 == null || !sFGUID2.equals(ahb2.ari())) {
            return;
        }
        this.adg(sFGUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11021: {
                assert (false);
                break;
            }
            case 11023: {
                this.aaa((gxt)sFMessageBase);
                break;
            }
            case 11059: {
                this.aaa((gwe)sFMessageBase);
                break;
            }
            case 11125: {
                this.aaa((qou)sFMessageBase);
                break;
            }
            case 13337: 
            case 13338: {
                qbu.aaa(sFMessageBase, this.MessageDelegator);
                break;
            }
            case 11523: {
                this.aaa((fxt)sFMessageBase);
                break;
            }
            case 11530: {
                this.aaa((fxw)sFMessageBase);
                break;
            }
            case 11083: {
                this.aaa((gxi)sFMessageBase);
                break;
            }
            case 7229: {
                this.aaa((qvu)sFMessageBase);
                break;
            }
            case 7237: {
                this.aaa((qvs)sFMessageBase);
                break;
            }
            case 7233: {
                this.aaa((qvw)sFMessageBase);
                break;
            }
            case 11090: {
                this.atw();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
                return;
            }
        }
    }

    private void atw() {
        this.dmz = true;
        SFGamelogicServerStatus.atr().aaa(SFGamelogicServerStatus$States.PERSISTENCE_LOADED);
    }

    private void aaa(gxi gxi2) {
        SFObjectSpaceManager sFObjectSpaceManager = ((dxg)this.MessageDelegator).kbs();
        int n = 0;
        assert (sFObjectSpaceManager != null);
        Map map2 = sFObjectSpaceManager.aby();
        for (dxg dxg2 : map2.values()) {
            gxj gxj2 = (gxj)this.MessageDelegator.aap(11084, this.GUID, gxi2.aej());
            gxj2.akay = dxg2.getGUID().toString();
            gxj2.aaob = dxg2.getClass().getSimpleName();
            gxj2.ajcn = "---- OS ----";
            this.MessageDelegator.abc(gxj2);
            Collection collection = dxg2.kbr();
            for (SFObject sFObject : collection) {
                gxj2 = (gxj)this.MessageDelegator.aap(11084, this.GUID, gxi2.aej());
                gxj2.akay = sFObject.getGUID().toString();
                gxj2.aaob = sFObject.getClass().getSimpleName();
                gxj2.ajcn = sFObject.toString();
                this.MessageDelegator.abc(gxj2);
                ++n;
            }
        }
        gxj gxj3 = (gxj)this.MessageDelegator.aap(11084, this.GUID, gxi2.aej());
        gxj3.akay = "--- END OF LIST";
        gxj3.aaob = "ObjectCount = " + n;
        gxj3.ajcn = "-----------------------------";
        gxj3.akax = true;
        this.MessageDelegator.abc(gxj3);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 258: {
                assert (false);
                break;
            }
            case 270: {
                break;
            }
            case 260: {
                jib.acj((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    public agw afw(int n) {
        agw agw2 = (agw)this.dmv.get(n);
        if (agw2 == null) {
            // empty if block
        }
        return agw2;
    }

    private void aaa(gxt gxt2) {
        if (gxt2.lox() == null) {
            return;
        }
        this.aae(gxt2.lox(), gxt2.lon());
    }

    private void aaa(qou qou2) {
        nhv.aav(2, this.getClass().getSimpleName(), "[#328] resync requested for char " + qou2.dfe);
        if (this.dmx == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "handleSystemClientResumeMessage() SubscriptionManager not set; cannot resync char " + qou2.dfe);
            return;
        }
        akh akh2 = null;
        SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), qou2.dfe);
        aiq aiq2 = (aiq)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (aiq2 != null && !aiq2.err(qou2.NodeID)) {
            return;
        }
        if (aiq2 != null && aiq2.axi() != null) {
            nhv.aav(2, this.getClass().getSimpleName(), "[#328] resume graft: stopping in-flight skills/actions for char " + qou2.dfe);
            aiq2.axi().wgw();
            aiq2.axi().had().itl();
        }
        if (qou2.NodeID != 0) {
            akh2 = this.dmx.ekv.ejw(qou2.NodeID);
            if (akh2 != null && akh2.bdz() != null && akh2.bdz().getObjectSpaceGUID() != qou2.dfe) {
                nhv.aav(4, this.getClass().getSimpleName(), "handleSystemClientResumeMessage() [#328] client NodeID " + qou2.NodeID + " now belongs to character " + akh2.bdz().getObjectSpaceGUID() + ", not " + qou2.dfe + " - ignoring stale resync");
                return;
            }
        } else {
            nhv.aav(4, this.getClass().getSimpleName(), "handleSystemClientResumeMessage() [#328] resume for char " + qou2.dfe + " carries NO client NodeID - degraded PSO/character lookup. Check that dfserver.jar and SFProxyServer.dll were deployed together.");
            if (aiq2 != null && aiq2.asi() != null) {
                akh2 = this.dmx.ekv.afb(aiq2.asi());
            }
            if (akh2 == null) {
                akh2 = this.dmx.ekv.ejx(qou2.dfe);
            }
        }
        if (aiq2 != null && aiq2.axi() != null) {
            aiq2.umh();
        }
        if (akh2 == null) {
            if (aiq2 != null) {
                nhv.aav(4, this.getClass().getSimpleName(), "handleSystemClientResumeMessage() [#328] char " + qou2.dfe + " has its PSO on THIS node but no resolvable subscriber - world will stay stale for this client");
            }
            return;
        }
        this.dmx.aad(akh2);
        if (aiq2 != null) {
            gyh gyh2 = (gyh)this.MessageDelegator.aap(11098, aiq2.getGUID(), net.bpgu);
            gyh2.dbz = aiq2.getGUID();
            gyh2.NodeID = aiq2.axt();
            gyh2.agoz = 1;
            this.MessageDelegator.abd(gyh2);
            nhv.aav(2, this.getClass().getSimpleName(), "[#328] map-marker snapshot re-push requested for char " + qou2.dfe);
        }
    }

    private void aaa(gwe gwe2) {
        agw agw2 = gwe2.ajzh;
        if (agw2.NodeID <= 0) {
            if (gwe2.ajzi) {
                this.acs("Invalid NodeID");
            }
            return;
        }
        if (agw2.aol < 0) {
            if (gwe2.ajzi) {
                this.acs("Invalid AccountID");
            }
            return;
        }
        if (agw2.dfe < 0) {
            if (gwe2.ajzi) {
                this.acs("Invalid CharacterID");
            }
            return;
        }
        if (agw2.aoo == null || agw2.aoo.trim().equals("")) {
            if (gwe2.ajzi) {
                this.acs("Invalid AccountName");
            }
            return;
        }
        if (agw2.dfj == -1) {
            if (gwe2.ajzi) {
                this.acs("Invalid AccessLevel");
            }
            return;
        }
        if (agw2.aol == 0 && agw2.dfe == 0 && agw2.aoo.equals("AI")) {
            this.aaa(agw2, gwe2.ajzi);
            return;
        }
        int n = agw2.NodeID;
        if (gwe2.ajzi) {
            this.aaf(agw2);
            return;
        }
        this.ent(n);
        for (SFGUID sFGUID : this.dmw.keySet()) {
            if (sFGUID.getNodeID() != n) continue;
            this.adh(sFGUID);
            return;
        }
        nhv.aav(5, this.getClass().getSimpleName(), "handleSystemClientConnectMessage() : Disconnect from an unknown NodeID [" + n + "]. Not good at all.");
    }

    private void acs(String string) {
        gwf gwf2 = (gwf)this.MessageDelegator.aap(11071, this.GUID, net.aagg);
        gwf2.ajzj = false;
        gwf2.fte = string;
        this.MessageDelegator.abc(gwf2);
    }

    private void aaa(agw agw2, boolean bl) {
        assert (agw2.NodeID > 0);
        assert (agw2.aol == 0);
        assert (agw2.dfe == 0);
        int n = agw2.NodeID;
        SFGUID sFGUID = net.aal(net.bowd, n, net.bowd.getObjectSpaceGUID());
        if (bl) {
            qbu.aby(sFGUID, true);
            gxf gxf2 = (gxf)this.MessageDelegator.aap(11018, sFGUID, net.bozn);
            gxf2.eeq = sFGUID;
            gxf2.eeu = true;
            this.MessageDelegator.abc(gxf2);
        } else {
            qbu.bpg(sFGUID);
            this.dmy.ahl(n);
            this.dmx.ekv.afd(sFGUID);
        }
    }

    private void aaf(agw agw2) {
        if (!nju.cjmj) {
            if (this.aah(agw2)) {
                return;
            }
            this.aae(agw2);
            return;
        }
        this.vna();
        int n = ++this.ciza;
        quo quo2 = new quo();
        quo2.ajzh = agw2;
        quo2.cizi = System.currentTimeMillis() + 10000L;
        this.ciyz.put(new Integer(n), quo2);
        qvt qvt2 = (qvt)this.MessageDelegator.aap(7228, this.GUID, net.tzr);
        qvt2.dfe = agw2.dfe;
        qvt2.nhn = n;
        this.MessageDelegator.abd(qvt2);
    }

    private void aaa(qvu qvu2) {
        String string;
        boolean bl;
        quo quo2 = (quo)this.ciyz.remove(new Integer(qvu2.nhn));
        if (quo2 == null) {
            return;
        }
        agw agw2 = quo2.ajzh;
        if (!qvu2.agf) {
            nhv.aav(5, "SFLoginManager", "handleLoadLeaseResponse() lease lookup failed for character " + agw2.dfe + " - allowing the login (fail open).");
            this.aaj(agw2);
            return;
        }
        if (!qvu2.cjjg || qvu2.cjjh == null) {
            if (this.aak(agw2)) {
                return;
            }
            SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
            if (this.MessageDelegator.kbw().kbs().aad(sFGUID) == null && this.aai(agw2)) {
                nhv.aav(3, "SFLoginManager", "handleLoadLeaseResponse() no-lease login for character " + agw2.dfe + " with no PSO on this node - materialising on demand.");
                this.aab(agw2, null);
                return;
            }
            if (this.aah(agw2)) {
                return;
            }
            this.aae(agw2);
            return;
        }
        qwj qwj2 = qvu2.cjjh;
        if (nju.cjmg) {
            if (!qwj2.vti()) {
                nhv.aav(4, "SFLoginManager", "handleLoadLeaseResponse() character " + agw2.dfe + " reached this satellite with a lease that no longer holds it " + String.valueOf(qwj2) + " - logging in WITHOUT opening an arena.");
                this.aae(agw2);
                return;
            }
            nhv.aav(3, "SFLoginManager", "handleLoadLeaseResponse() satellite admitting leased character " + agw2.dfe + " " + String.valueOf(qwj2));
            SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
            aiq aiq2 = (aiq)this.MessageDelegator.kbw().kbs().aad(sFGUID);
            if (aiq2 == null) {
                this.aab(agw2, qwj2);
                return;
            }
            aiq2.aab(qwj2);
            this.aae(agw2);
            boolean bl2 = jtc.chq(qwj2.cjlq);
            jib.aaa(aiq2, qwj2);
            if ("ENTERING".equals(qwj2.acio)) {
                this.aaa(qwj2);
            }
            if (!bl2) {
                this.aaa(agw2, qwj2);
            }
            return;
        }
        this.eqc(agw2.dfe);
        boolean bl3 = bl = qwj2.cjlv <= 0L || System.currentTimeMillis() - qwj2.cjlv > nju.cjmk;
        if (!qwj2.vti() || bl) {
            nhv.aav(3, "SFLoginManager", "handleLoadLeaseResponse() recoverable lease for character " + agw2.dfe + " (stale=" + bl + ") " + String.valueOf(qwj2) + " - allowing the login.");
            SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
            if (this.MessageDelegator.kbw().kbs().aad(sFGUID) == null && this.aai(agw2)) {
                this.aab(agw2, qwj2);
                return;
            }
            this.aac(agw2, qwj2);
            return;
        }
        SFGUID sFGUID = net.aal(net.bowd, agw2.NodeID, agw2.dfe);
        String string2 = string = qwj2.cjlp != null ? qwj2.cjlp.trim() : "";
        if (!string.equals("")) {
            String string3 = this.aag(agw2);
            nhv.aav(3, "SFLoginManager", "handleLoadLeaseResponse() redirecting character " + agw2.dfe + " back to its instance at " + string + " " + String.valueOf(qwj2));
            this.aac(sFGUID.getNodeID(), cizh + string + "|" + string3);
            return;
        }
        nhv.aav(3, "SFLoginManager", "handleLoadLeaseResponse() refusing login for character " + agw2.dfe + ": held by instance " + String.valueOf(qwj2) + " (no satellite address to redirect to)");
        this.aac(sFGUID.getNodeID(), "Character is inside an instance.");
    }

    private void aac(agw agw2, qwj qwj2) {
        this.aaa(agw2.dfe, qwj2);
        if (qwj2.cjlq != null && qwj2.cjlq.startsWith("TUTORIAL_GRADUATION:")) {
            String string = qwj2.cjlq.substring("TUTORIAL_GRADUATION:".length()).trim();
            SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
            SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
            if (!string.equals("") && sFObject instanceof aiq && ((aiq)sFObject).ayl() != null) {
                ((aiq)sFObject).ayl().cfj(string);
                ((aiq)sFObject).ayl().vtn();
                nhv.aav(3, "SFLoginManager", "completeLiveReturn() applied tutorial graduation for character " + agw2.dfe + " (capital " + string + ") to this cluster PSO before login.");
                if (this.aaa(agw2, sFGUID)) {
                    this.ens(agw2.dfe);
                    return;
                }
            } else {
                nhv.aav(4, "SFLoginManager", "completeLiveReturn() tutorial graduation lease for character " + agw2.dfe + " but no usable PSO on this node - login proceeds with existing state.");
            }
        }
        jib.aaa(this.bts(net.ajp(this.GUID.getNodeID(), agw2.dfe)), qwj2);
        this.aae(agw2);
        this.ens(agw2.dfe);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.alwi = System.currentTimeMillis() - (long)(sFGameTime.TotalTime * 1000.0);
        this.vtm();
        if (!this.cfmj || jib.maq()) {
            this.cfmj = jib.aab(this);
        }
        if (this.ciyz.isEmpty() && this.cize.isEmpty() && this.cizg.isEmpty() && this.cjqm.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l < this.cizd) {
            return;
        }
        this.cizd = l + 1000L;
        this.vna();
        this.vua();
        this.vmz();
    }

    private void aaa(agw agw2, qwj qwj2) {
        SFGUID sFGUID = net.acu(net.ajp(this.GUID.getNodeID(), agw2.dfe), this.GUID.getNodeID());
        qvk qvk2 = (qvk)this.MessageDelegator.aap(37128, this.GUID, net.cjmc);
        qvk2.dqd = sFGUID;
        qvk2.mvx = net.ajp(this.GUID.getNodeID(), agw2.dfe);
        qvk2.cjby = qwj2 != null ? qwj2.cjby : -1;
        qvk2.cjim = 0;
        this.MessageDelegator.abc(qvk2);
        nhv.aav(3, "SFLoginManager", "admitToInstanceArena() asked the BTR manager to open slot " + qvk2.cjby + " for character " + agw2.dfe);
    }

    private void aab(agw agw2, qwj qwj2) {
        int n = ++this.ciza;
        quo quo2 = new quo();
        quo2.ajzh = agw2;
        quo2.cizj = qwj2;
        quo2.cizi = System.currentTimeMillis() + 10000L;
        this.cizg.put(new Integer(n), quo2);
        cfmg.add(agw2.dfe);
        qvv qvv2 = (qvv)this.MessageDelegator.aap(7232, this.GUID, net.tzr);
        qvv2.dfe = agw2.dfe;
        qvv2.nhn = n;
        this.MessageDelegator.abd(qvv2);
        nhv.aav(3, "SFLoginManager", "requestOnDemandPSO() character " + agw2.dfe + " has no PSO on this node - materialising it from storage, tag " + n);
    }

    public static boolean enu(int n) {
        return cfmg.contains(n);
    }

    private boolean aai(agw agw2) {
        if (nju.cjmg) {
            return true;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.tzr);
        if (sFObject instanceof amp && ((amp)sFObject).euu(agw2.dfe)) {
            return true;
        }
        nhv.aav(5, "SFLoginManager", "mayMaterialiseOnDemand() mis-routed login: character " + agw2.dfe + " is not in this node's range - not materialising it here.");
        return false;
    }

    private void aaj(agw agw2) {
        SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
        if (this.MessageDelegator.kbw().kbs().aad(sFGUID) == null && this.aai(agw2)) {
            this.aab(agw2, null);
            return;
        }
        this.aae(agw2);
    }

    private void aaa(qvw qvw2) {
        quo quo2 = (quo)this.cizg.remove(new Integer(qvw2.nhn));
        if (quo2 == null) {
            return;
        }
        agw agw2 = quo2.ajzh;
        if (!qvw2.agf) {
            cfmg.remove(agw2.dfe);
            nhv.aav(5, "SFLoginManager", "handleOnDemandPSOLoaded() could not materialise character " + agw2.dfe + " on this node - refusing the login.");
            this.aac(net.aal(net.bowd, agw2.NodeID, agw2.dfe).getNodeID(), "Could not load your character on this instance.");
            return;
        }
        SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
        aiq aiq2 = (aiq)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (aiq2 != null && quo2.cizj != null) {
            aiq2.aab(quo2.cizj);
        }
        quo2.cizi = System.currentTimeMillis() + 30000L;
        this.cize.add(quo2);
        this.vmz();
    }

    private void vmz() {
        if (this.cize.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        Iterator iterator = this.cize.iterator();
        while (iterator.hasNext()) {
            quo quo2 = (quo)iterator.next();
            agw agw2 = quo2.ajzh;
            SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
            aiq aiq2 = (aiq)this.MessageDelegator.kbw().kbs().aad(sFGUID);
            if (aiq2 != null && aiq2.isReadyToRun()) {
                boolean bl;
                iterator.remove();
                cfmg.remove(agw2.dfe);
                if (!nju.cjmg) {
                    bl = false;
                    if (quo2.cizj != null) {
                        this.aac(agw2, quo2.cizj);
                    } else if (this.aah(agw2)) {
                        bl = true;
                    } else {
                        this.aae(agw2);
                    }
                    nhv.aav(3, "SFLoginManager", "completeReadyArrivals() character " + agw2.dfe + " materialised on live - " + (bl ? "redirected to the tutorial island." : "login completed."));
                    continue;
                }
                this.aae(agw2);
                bl = quo2.cizj != null && jtc.chq(quo2.cizj.cjlq);
                jib.aaa(aiq2, quo2.cizj);
                if (quo2.cizj != null && "ENTERING".equals(quo2.cizj.acio)) {
                    this.aaa(quo2.cizj);
                }
                if (quo2.cizj != null && !bl) {
                    this.aaa(agw2, quo2.cizj);
                }
                nhv.aav(3, "SFLoginManager", "completeReadyArrivals() character " + agw2.dfe + " PSO is ready - arrival completed.");
                continue;
            }
            if (l <= quo2.cizi) continue;
            iterator.remove();
            cfmg.remove(agw2.dfe);
            nhv.aav(5, "SFLoginManager", "completeReadyArrivals() character " + agw2.dfe + " PSO never became ready - refusing the login rather than leaving the client on a black screen.");
            this.aac(net.aal(net.bowd, agw2.NodeID, agw2.dfe).getNodeID(), "Could not load your character on this instance.");
        }
    }

    private void aaa(qwj qwj2) {
        qwj2.acio = "INSIDE";
        qwj2.cjlv = System.currentTimeMillis();
        qvz qvz2 = (qvz)this.MessageDelegator.aap(7230, this.GUID, net.tzr);
        qvz2.dfe = qwj2.dfe;
        qvz2.cjji = false;
        qvz2.cjjh = qwj2;
        this.MessageDelegator.abd(qvz2);
        nhv.aav(3, "SFLoginManager", "markLeaseInside() character " + qwj2.dfe + " is now INSIDE instance " + qwj2.cjak + " (match " + qwj2.cjlq + ")");
    }

    private void ens(int n) {
        qvz qvz2 = (qvz)this.MessageDelegator.aap(7230, this.GUID, net.tzr);
        qvz2.dfe = n;
        qvz2.cjji = true;
        qvz2.cjjh = null;
        this.MessageDelegator.abd(qvz2);
        nhv.aav(3, "SFLoginManager", "clearLease() released the instance lease for character " + n);
    }

    private void ent(int n) {
        Object object;
        int n2 = 0;
        Iterator iterator = this.ciyz.entrySet().iterator();
        while (iterator.hasNext()) {
            if (((quo)iterator.next().getValue()).ajzh.NodeID != n) continue;
            iterator.remove();
            ++n2;
        }
        Iterator iterator2 = this.cizg.entrySet().iterator();
        while (iterator2.hasNext()) {
            object = ((quo)iterator2.next().getValue()).ajzh;
            if (((agw)object).NodeID != n) continue;
            iterator2.remove();
            cfmg.remove(((agw)object).dfe);
            ++n2;
        }
        object = this.cize.iterator();
        while (object.hasNext()) {
            agw agw2 = ((quo)object.next()).ajzh;
            if (agw2.NodeID != n) continue;
            object.remove();
            cfmg.remove(agw2.dfe);
            ++n2;
        }
        if (n2 > 0) {
            nhv.aav(3, "SFLoginManager", "cancelPendingLoginsForNode() client node " + n + " disconnected with " + n2 + " login step(s) still pending - cancelled, the login will not complete.");
        }
    }

    private void vna() {
        quo quo2;
        Object object;
        long l = System.currentTimeMillis();
        Iterator iterator = this.ciyz.entrySet().iterator();
        while (iterator.hasNext()) {
            object = iterator.next();
            quo2 = (quo)object.getValue();
            if (l < quo2.cizi) continue;
            iterator.remove();
            nhv.aav(5, "SFLoginManager", "sweepStalePendingLeaseLogins() lease lookup timed out for character " + quo2.ajzh.dfe + " - allowing the login (fail open).");
            this.aaj(quo2.ajzh);
        }
        object = this.cizg.entrySet().iterator();
        while (object.hasNext()) {
            quo2 = (quo)((Map.Entry)object.next()).getValue();
            if (l < quo2.cizi) continue;
            object.remove();
            cfmg.remove(quo2.ajzh.dfe);
            nhv.aav(5, "SFLoginManager", "sweepStalePendingLeaseLogins() on-demand PSO load timed out for character " + quo2.ajzh.dfe + " - abandoning the parked login (client must reconnect).");
            this.aac(net.aal(net.bowd, quo2.ajzh.NodeID, quo2.ajzh.dfe).getNodeID(), "Could not load your character on this instance.");
        }
    }

    private void aaa(int n, qwj qwj2) {
        if (qwj2 == null) {
            return;
        }
        SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), n);
        aiq aiq2 = (aiq)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (aiq2 == null) {
            nhv.aav(4, "SFLoginManager", "applyReturnPositionBeforeLogin() no PSO yet for character " + n + " - leaving the character where the satellite saved it.");
            return;
        }
        SFVector3 sFVector3 = new SFVector3(qwj2.cjlr, qwj2.cjls, qwj2.cjlt);
        if (!aiq2.alr(sFVector3)) {
            nhv.aav(4, "SFLoginManager", "applyReturnPositionBeforeLogin() lease for character " + n + " has no usable return position - leaving the character where it loaded.");
        }
    }

    private boolean aaa(agw agw2, SFGUID sFGUID) {
        if (this.bry(sFGUID)) {
            return false;
        }
        qwr qwr2 = new qwr();
        qwr2.ajzh = agw2;
        qwr2.dbz = sFGUID;
        qwr2.cizi = System.currentTimeMillis() + 15000L;
        this.cjqm.add(qwr2);
        nhv.aav(3, "SFLoginManager", "parkGraduationLoginUntilCapitalResolves() holding the login for character " + agw2.dfe + " until its capital bindstone position resolves.");
        return true;
    }

    private boolean bry(SFGUID sFGUID) {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (!(sFObject instanceof aiq)) {
            return true;
        }
        aqz aqz2 = ((aiq)sFObject).ayl();
        if (aqz2 == null) {
            return true;
        }
        if (!aqz2.bvw()) {
            return false;
        }
        SFVector3 sFVector3 = aqz2.bvy();
        return sFVector3 != null && (sFVector3.x != 0.0f || sFVector3.y != 0.0f || sFVector3.z != 0.0f);
    }

    private void vua() {
        if (this.cjqm.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        for (int i = this.cjqm.size() - 1; i >= 0; --i) {
            boolean bl;
            qwr qwr2 = (qwr)this.cjqm.get(i);
            boolean bl2 = this.bry(qwr2.dbz);
            boolean bl3 = bl = l >= qwr2.cizi;
            if (!bl2 && !bl) continue;
            this.cjqm.remove(i);
            if (bl2) {
                nhv.aav(3, "SFLoginManager", "sweepPendingGraduationLogins() capital position resolved for character " + qwr2.ajzh.dfe + " - completing the login.");
            } else {
                nhv.aav(5, "SFLoginManager", "sweepPendingGraduationLogins() capital position did not resolve for character " + qwr2.ajzh.dfe + " within 15s - logging in anyway (fail open); the client may need one relog.");
            }
            this.aae(qwr2.ajzh);
        }
    }

    private void aae(agw agw2) {
        assert (agw2 != null) : "AccountInfo == null";
        assert (agw2.NodeID > 0);
        assert (agw2.aol > 0);
        assert (agw2.dfe > 0);
        int n = agw2.NodeID;
        SFGUID sFGUID = net.aal(net.bowd, n, agw2.dfe);
        SFGUID sFGUID2 = net.ajp(this.GUID.getNodeID(), agw2.dfe);
        Integer n2 = new Integer(sFGUID.getNodeID());
        if (this.dmw.containsKey(sFGUID)) {
            ahb ahb2 = (ahb)this.dmw.get(sFGUID);
            nhv.aav(4, "SFLoginManager", "loginClient() SystemOSGUID already in Map. Already Logged in with SystemOSGUID=" + String.valueOf(ahb2.asi()) + " and AccountID = " + ahb2.aei() + ". New SystemOSGUID = " + String.valueOf(sFGUID) + ", and AccountID = " + agw2.aol);
            this.aac(sFGUID.getNodeID(), "Already logged in. Reason: #1");
            return;
        }
        if (SFDarkfallConfig.sah()) {
            this.dmv.put(n2, agw2);
            this.aaa(sFGUID, SFDarkfallConfig.aom.getObjectSpaceGUID(), agw2.aoo, dmu);
            return;
        }
        ahb ahb3 = this.aaa(sFGUID2, sFGUID, agw2);
        if (ahb3 == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "loginClient() : ClientObject == null. Client already logged in, or PSO does not exist. PSO GUID =" + String.valueOf(sFGUID2) + ", SystemOSGUID = " + String.valueOf(sFGUID));
            this.aac(sFGUID.getNodeID(), "Already Logged in. Reason: #2");
            return;
        }
        this.dmv.put(n2, agw2);
        ahb3.abk(agw2.aol);
        ahb3.aaa(agw2.asc());
        this.dmw.put(sFGUID, ahb3);
    }

    public ahb aaa(SFGUID sFGUID, SFGUID sFGUID2, agw agw2) {
        aiq aiq2 = (aiq)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (aiq2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "setupPSOAndGetClientObject() PSO does not exist, for PSOGUID = " + String.valueOf(sFGUID));
            return null;
        }
        if (!aiq2.aww()) {
            nhv.aav(2, this.getClass().getSimpleName(), "setupPSOAndGetClientObject() PSO exists, but character is not logged out. PSO CharConnectionState = " + String.valueOf((Object)aiq2.awx()));
            return null;
        }
        aiq2.avl();
        aiq2.aac(agw2.asc());
        aiq2.adb(agw2.dfh);
        aiq2.aaa(agw2.aoo, agw2.aol);
        aiq2.chz(agw2.cezp);
        aiq2.agk(agw2.NodeID);
        aiq2.acs(sFGUID2);
        aiq2.bao();
        if (agw2.dff > 0) {
            aiq2.aah((double)agw2.dff);
        }
        return new ahb(aiq2, sFGUID2);
    }

    private void adh(SFGUID sFGUID) {
        this.aae(sFGUID, false);
    }

    private void aae(SFGUID sFGUID, boolean bl) {
        assert (sFGUID != null);
        ahb ahb2 = (ahb)this.dmw.get(sFGUID);
        if (ahb2 == null) {
            return;
        }
        agw agw2 = this.afw(sFGUID.getNodeID());
        if (agw2 == null) {
            return;
        }
        gwj gwj2 = (gwj)this.MessageDelegator.aap(11082, this.GUID, ahb2.ari());
        gwj2.ayy(bl);
        this.MessageDelegator.abd(gwj2);
    }

    public long mra() {
        return this.cfpp;
    }

    public amp mxk() {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.tzr);
        return sFObject instanceof amp ? (amp)sFObject : null;
    }

    public void mxl() {
        if (nju.cjmg) {
            return;
        }
        qvr qvr2 = (qvr)this.MessageDelegator.aap(7236, this.GUID, net.tzr);
        qvr2.nhn = ++this.cjeg;
        this.MessageDelegator.abd(qvr2);
    }

    public static ahz mxm() {
        return cfmi;
    }

    public qwk[] nhc() {
        return this.cjeh;
    }

    public long peq() {
        return this.alwi;
    }

    public aiq bts(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        return sFObject instanceof aiq ? (aiq)sFObject : null;
    }

    public void acl(String string, int n) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    public feg adn(SFGUID sFGUID, SFGUID sFGUID2) {
        return (feg)this.MessageDelegator.aap(16645, sFGUID, sFGUID2);
    }

    public void ach(SFMessageBase sFMessageBase) {
        this.MessageDelegator.abd(sFMessageBase);
    }

    private boolean aah(agw agw2) {
        String string;
        String string2 = string = nju.cjqh != null ? nju.cjqh.trim() : "";
        if (string.equals("") || nju.cjmg) {
            return false;
        }
        if (agw2 == null) {
            return false;
        }
        if (agw2.dfi) {
            nhv.aav(3, "SFLoginManager", "redirectTutorialEntrant() skipping character " + agw2.dfe + ": chargen session (redirects on the next normal login).");
            return false;
        }
        SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (!(sFObject instanceof aiq)) {
            nhv.aav(3, "SFLoginManager", "redirectTutorialEntrant() skipping character " + agw2.dfe + ": no PSO on this node (" + this.GUID.getNodeID() + ") - fail-open to normal login.");
            return false;
        }
        aiq aiq2 = (aiq)sFObject;
        if (aiq2.ayl() == null || aiq2.ayo() == null) {
            nhv.aav(3, "SFLoginManager", "redirectTutorialEntrant() skipping character " + agw2.dfe + ": persistence info not loaded - fail-open to normal login.");
            return false;
        }
        if (!ahz.aap(aiq2)) {
            return false;
        }
        return this.aaa(agw2, aiq2, string);
    }

    private boolean aak(agw agw2) {
        boolean bl;
        if (agw2 == null) {
            return false;
        }
        amp amp2 = this.per();
        boolean bl2 = amp2 != null && amp2.euw(agw2.dfe);
        SFGUID sFGUID = net.ajp(this.GUID.getNodeID(), agw2.dfe);
        boolean bl3 = bl = this.MessageDelegator.kbw().kbs().aad(sFGUID) != null;
        if (!rej.aaa(nju.cjmg, ahz.pes(), agw2.dfi, bl2, bl, false)) {
            return false;
        }
        nhv.aav(3, "SFLoginManager", "redirectReleasedTutorialEntrant() character " + agw2.dfe + " is a tutorial entrant this node released - redirecting without materialising it.");
        return this.aaa(agw2, null, nju.cjqh.trim());
    }

    private amp per() {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.tzr);
        return sFObject instanceof amp ? (amp)sFObject : null;
    }

    private void eqc(int n) {
        amp amp2 = this.per();
        if (amp2 != null) {
            amp2.eux(n);
        }
    }

    private boolean aaa(agw agw2, aiq aiq2, String string) {
        SFObject sFObject;
        String string2 = this.cfg(string);
        if (string2 == null || string2.trim().equals("")) {
            nhv.aav(3, "SFLoginManager", "redirectTutorialEntrant() refusing character " + agw2.dfe + ": no usable tutorial host in the registry, and live has no island.");
            SFGUID sFGUID = net.aal(net.bowd, agw2.NodeID, agw2.dfe);
            this.aac(sFGUID.getNodeID(), cfmh);
            return true;
        }
        string = string2;
        String string3 = this.aag(agw2);
        SFGUID sFGUID = net.aal(net.bowd, agw2.NodeID, agw2.dfe);
        nhv.aav(3, "SFLoginManager", "redirectTutorialEntrant() character " + agw2.dfe + " is a tutorial entrant - redirecting to the tutorial satellite at " + string + " (" + nju.cjqi + ")");
        if (aiq2 != null) {
            aiq2.pri();
        }
        if ((sFObject = this.MessageDelegator.kbw().kbs().aad(net.tzr)) instanceof amp) {
            ((amp)sFObject).eut(agw2.dfe);
        }
        this.aac(sFGUID.getNodeID(), cizh + string + "|" + string3);
        return true;
    }

    public static boolean pes() {
        return nju.cjqh != null && !nju.cjqh.trim().equals("");
    }

    public static boolean aap(aiq aiq2) {
        if (aiq2 == null || aiq2.ayl() == null || aiq2.ayo() == null) {
            return false;
        }
        boolean bl = "Dawnshore".equals(aiq2.ayl().bvv());
        boolean bl2 = aiq2.ayo().bug().contains(21039);
        return bl && !bl2;
    }

    private void vtm() {
        if (nju.cjmg) {
            return;
        }
        if (nju.cjqh == null || nju.cjqh.trim().equals("")) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l < this.cfqg) {
            return;
        }
        long l2 = nju.cjmr;
        if (l2 < 15000L) {
            l2 = 15000L;
        }
        this.cfqg = l + l2;
        qvr qvr2 = (qvr)this.MessageDelegator.aap(7236, this.GUID, net.tzr);
        qvr2.nhn = ++this.cjeg;
        this.MessageDelegator.abd(qvr2);
    }

    private void aaa(qvs qvs2) {
        if (qvs2.nhn != this.cjeg) {
            return;
        }
        if (!qvs2.agf) {
            return;
        }
        this.cjeh = qvs2.cjal;
        this.aaa(qvs2.cjal);
    }

    private void aaa(qwk[] qwkArray) {
        if (qwkArray == null) {
            return;
        }
        long l = System.currentTimeMillis();
        for (int i = 0; i < qwkArray.length; ++i) {
            String string;
            boolean bl;
            String string2;
            qwk qwk2 = qwkArray[i];
            if (qwk2 == null || qwk2.cjak == null || (string2 = ((bl = qwk2.aah(this.alwi, nju.ckjl)) ? "same-clock" : "OTHER-CLOCK") + (qwk2.aag(l, nju.cjms) ? "/usable" : "/stale-or-not-ready")).equals(string = (String)this.arhe.get(qwk2.cjak))) continue;
            this.arhe.put(qwk2.cjak, string2);
            nhv.aav(3, "SFLoginManager", "registry host " + qwk2.cjak + " (" + qwk2.eyr + " at " + qwk2.cjlp + ") clockEpoch=" + qwk2.ckhm + " ours=" + this.alwi + " -> " + string2);
        }
    }

    private String cfg(String string) {
        qwk[] qwkArray = this.cjeh;
        if (qwkArray == null) {
            return string;
        }
        long l = System.currentTimeMillis();
        qwk qwk2 = null;
        String string2 = null;
        for (int i = 0; i < qwkArray.length; ++i) {
            boolean bl;
            String string3;
            String string4;
            qwk qwk3 = qwkArray[i];
            if (qwk3 == null || !qwk3.aag(l, nju.cjms) || qwk3.vtj() <= 0) continue;
            if (!qwk3.aah(this.alwi, nju.ckjl)) {
                nhv.aav(3, "SFLoginManager", "selectTutorialHostAddress() skipping " + qwk3.cjak + ": its clock epoch " + qwk3.ckhm + " is not ours (" + this.alwi + ") - a transfer there would step the client. Recycle it.");
                continue;
            }
            String string5 = string4 = qwk3.eyr != null ? qwk3.eyr.trim() : "";
            if (!string4.equalsIgnoreCase("ff32")) continue;
            String string6 = string3 = qwk3.cjlp != null ? qwk3.cjlp.trim() : "";
            if (string3.equals("")) {
                string3 = string;
            }
            if (string3 == null || string3.trim().equals("")) continue;
            String string7 = qwk3.cjak != null ? qwk3.cjak : "";
            String string8 = qwk2 != null && qwk2.cjak != null ? qwk2.cjak : "";
            boolean bl2 = bl = qwk2 == null || qwk3.cjly < qwk2.cjly || qwk3.cjly == qwk2.cjly && string7.compareTo(string8) < 0;
            if (!bl) continue;
            qwk2 = qwk3;
            string2 = string3.trim();
        }
        if (qwk2 == null) {
            return null;
        }
        nhv.aav(3, "SFLoginManager", "selectTutorialHostAddress() picked tutorial host " + qwk2.cjak + " at " + string2 + " (occupancy " + qwk2.cjly + "/" + qwk2.cjlz + ") from " + qwkArray.length + " registry records.");
        return string2;
    }

    private String aag(agw agw2) {
        String string = "inst-" + agw2.dfe + "-" + System.currentTimeMillis();
        String string2 = "-n" + agw2.NodeID;
        StringBuilder stringBuilder = new StringBuilder(string);
        while (stringBuilder.length() + string2.length() < 40) {
            stringBuilder.append('0');
        }
        String string3 = stringBuilder.toString() + string2;
        String string4 = "REPLACE INTO login_tokens (GameID,WorldID,AccountID,State,Start,Expiry,clientIP,Token,HWID) VALUES(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + agw2.aol + ",0,UNIX_TIMESTAMP(),UNIX_TIMESTAMP()+1900,'','" + string3 + "','" + (agw2.cezp.matches("[0-9a-fA-F]+") ? agw2.cezp : "") + "')";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string4);
        this.MessageDelegator.aab(mam2);
        return string3;
    }

    private void aac(int n, String string) {
        SFGUID sFGUID = new SFGUID(n, 1800, 1);
        lzs lzs2 = (lzs)this.MessageDelegator.aaq(265, this.getGUID(), sFGUID);
        lzs2.fte = string;
        this.MessageDelegator.aab(lzs2);
    }

    private void aaa(SFGUID sFGUID, int n, String string, String string2) {
        fxt fxt2 = (fxt)this.MessageDelegator.aap(11523, this.GUID, net.bowh);
        fxt2.avo(string2);
        fxt2.acs(sFGUID);
        fxt2.cpi(n);
        fxt2.adh(string);
        this.MessageDelegator.abd(fxt2);
    }

    private void aaa(fxt fxt2) {
        assert (SFDarkfallConfig.sah());
        ahb ahb2 = fxt2.leo();
        assert (ahb2 != null) : "Returned ClientObject is null!";
        this.dmw.put(ahb2.asi(), ahb2);
        agw agw2 = this.afw(ahb2.asi().getNodeID());
        if (agw2 == null) {
            this.aac(ahb2.asi().getNodeID(), "Client already logged in. Reason: #3");
            return;
        }
        this.dmy.aej(ahb2.asi());
    }

    private void aaa(fxw fxw2) {
        this.aac(fxw2.let().getNodeID(), "IO Failure from server. Reason: #4");
    }
}

