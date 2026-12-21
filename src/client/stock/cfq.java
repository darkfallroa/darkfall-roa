// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.framework.object.level.SFLevelMapMarker;
import spenefett.gamelogic.framework.object.level.SFLevelObject;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.level.SFLevelRemoveDynamicObjectsMessage;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNStub;

public class cfq
extends cgf
implements cgj {
    private final boolean otg = true;
    private Map oth = ner.rzk();
    private Map oti = ner.rzk();
    private int dah = 1;
    private Map otj = ner.rzk();
    private Map otk = ner.rzk();
    private Map cnlj = ner.rzk();
    private Map cnlk = ner.rzk();
    private SFGUID otl = null;
    private SFGUID azd;
    private final int otm = 120;
    private boolean otn = false;
    private double oto = 0.0;
    private int otp = 0;
    private int otq = 0;
    private int otr = 0;
    private int ots = 500;
    private long chun = 0L;
    private static final long chuo = 10000L;
    private boolean ott = false;
    private cgc otu = null;
    private boolean cgus = false;
    private boolean cgut = false;
    private static volatile boolean cnll = false;
    private static volatile boolean cnlm = false;
    private long cnln = 0L;
    private int cnlo = 0;
    private int cnlp = 0;
    private static final long cnlq = 10000000000L;
    private static final long cnlr = 300000000L;
    private cgb otv = null;
    private boolean otw = false;
    private boolean otx;
    private boolean clbw = false;
    private boolean oty;
    private int otz = 0;
    private final int oua = 28;
    private static final boolean oub = false;
    public static boolean ouc;
    private List oud = ner.rzj();

    public cfq() {
        this.setGUID(net.bpgm);
        if (SFDarkfallConfig.sal() || SFDarkfallConfig.sam()) {
            this.ott = true;
        }
        if (SFDarkfallConfig.sag()) {
            SFDarkfallConfig.bpks = null;
        }
    }

    @Override
    public void initialize() {
        assert (SFDarkfallConfig.bpkq) : "Dynamic loading must be set!";
        this.fuf();
        this.aac(SFObject$States.INITIALIZED);
        super.initialize();
    }

    private void fuf() {
        this.otu = new cgc();
        this.MessageDelegator.aaa(this.otu);
    }

    public static boolean wwh() {
        return cnll || cnlm;
    }

    private void wwi() {
        diz diz2;
        dxb dxb2;
        if (this.MessageDelegator == null || this.MessageDelegator.kbw() == null || this.MessageDelegator.kbw().kbs() == null) {
            return;
        }
        SFObjectSpaceManager sFObjectSpaceManager = this.MessageDelegator.kbw().kbs();
        dxg dxg2 = sFObjectSpaceManager.beo(net.bowd);
        dxb dxb3 = dxb2 = dxg2 instanceof SFSystemObjectSpace ? ((SFSystemObjectSpace)dxg2).kdm() : null;
        if (dxb2 == null || dxb2.aadx == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "[#478] reconnect finished but there is no local character to reset skills on");
            return;
        }
        SFObject sFObject = sFObjectSpaceManager.aad(dxb2.aadx);
        diz diz3 = diz2 = sFObject instanceof css ? ((css)sFObject).had() : null;
        if (diz2 == null) {
            nhv.aav(4, this.getClass().getSimpleName(), "[#478] reconnect finished but local character " + String.valueOf(dxb2.aadx) + " has no skillmanager - skills not reset");
            return;
        }
        diz2.xgl();
    }

    private void wwj() {
        long l = System.nanoTime();
        long l2 = (l - this.cnln) / 1000000L;
        int n = SFSystemObjectSpace.xqz() - this.cnlo;
        int n2 = SFSystemObjectSpace.xra() - this.cnlp;
        Object object = null;
        boolean bl = false;
        if (this.otx || this.clbw) {
            object = "handed to the level loader";
        } else if (!this.otu.isEnabled()) {
            object = "already lowered by someone else";
        } else if (n > 0 && !SFSystemObjectSpace.fkm(this.cnlo) && l - SFSystemObjectSpace.xrb() >= 300000000L) {
            object = "lowered - world resync complete (" + n + " envelope(s) opened and closed) " + l2 + " ms after the reconnect";
            bl = true;
        } else if (l - this.cnln >= 10000000000L) {
            object = "lowered - gave up waiting for the world resync after " + l2 + " ms (" + n + " envelope(s) opened, " + n2 + " closed)";
            bl = true;
        }
        if (object == null) {
            return;
        }
        this.otu.cds(null);
        if (bl) {
            this.otu.cqy();
        }
        cnlm = false;
        this.cgut = false;
        nhv.aav(2, this.getClass().getSimpleName(), "[#478] resync hold over - loading screen " + (String)object);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if ((SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) && this.otu != null) {
            boolean bl;
            cnll = bl = SFJNStub.isReconnecting();
            if (bl != this.cgus) {
                this.cgus = bl;
                if (bl) {
                    this.cgut = cnlm || !this.otu.isEnabled();
                    cnlm = false;
                    this.cnlo = SFSystemObjectSpace.xqz();
                    this.cnlp = SFSystemObjectSpace.xra();
                    if (this.cgut) {
                        this.otu.cds("RECONNECTING");
                        if (!this.otu.isEnabled()) {
                            this.otu.cqz();
                        }
                    }
                    nhv.aav(2, this.getClass().getSimpleName(), "[#328] reconnecting - loading screen " + (this.cgut ? "raised" : "already up, left alone"));
                } else {
                    try {
                        this.wwi();
                    }
                    catch (RuntimeException runtimeException) {
                        nhv.aav(4, this.getClass().getSimpleName(), "[#478] resetting the local player's skills after the reconnect failed: " + String.valueOf(runtimeException));
                    }
                    boolean bl2 = this.otx;
                    if (this.cgut && this.otu.isEnabled() && !bl2) {
                        cnlm = true;
                        this.cnln = System.nanoTime();
                        nhv.aav(2, this.getClass().getSimpleName(), "[#328] reconnect finished - loading screen held until the world resync lands");
                    } else {
                        this.otu.cds(null);
                        nhv.aav(2, this.getClass().getSimpleName(), "[#328] reconnect finished - loading screen " + (!this.cgut ? "left as it was" : (bl2 ? "handed to the level loader" : "already lowered by someone else")));
                        this.cgut = false;
                    }
                }
            } else if (!bl && cnlm) {
                this.wwj();
            } else if (bl && this.cgut && !this.otu.isEnabled()) {
                this.otu.cds("RECONNECTING");
                this.otu.cqz();
            }
        }
        if (ouc) {
            if (this.otu.isEnabled()) {
                this.otu.cqy();
            } else {
                this.otu.cqz();
            }
            ouc = false;
        }
        if (!this.otw) {
            if (SFDarkfallConfig.saf()) {
                if (SFDarkfallConfig.bpjx == 4 || SFDarkfallConfig.bpjx == 5 || SFDarkfallConfig.bpjx == 6) {
                    this.aaa((cgb)ahe.dhd.get(SFDarkfallConfig.bpks));
                    this.otw = true;
                }
            } else if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
                this.alr(true);
                this.otw = true;
            }
        }
        if (this.CurrentObjectState == SFObject$States.RUNNING) {
            if (this.otx && !this.otu.isEnabled()) {
                this.otx = false;
            }
            if (!this.otu.isEnabled()) {
                this.clbw = false;
            }
            if (this.otx) {
                if (this.clbw && this.otu.isEnabled() && dxx.weg()) {
                    this.otu.cqy();
                    this.otx = false;
                    this.clbw = false;
                    nhv.aav(3, "SFLevelManager", "doTick() area loaded and the character is present - lowering the loading screen raised for an already-loaded zone.");
                    return;
                }
                if (sFGameTime.TotalTime < this.oto) {
                    return;
                }
                if (this.otu.isEnabled()) {
                    this.otu.cqy();
                }
                this.otx = false;
            }
            if (this.otn) {
                // empty if block
            }
        } else if (this.CurrentObjectState == SFObject$States.INITIALIZED) {
            this.aac(SFObject$States.READY);
        } else if (this.CurrentObjectState == SFObject$States.READY) {
            this.aac(SFObject$States.RUNNING);
        }
    }

    private void fug() {
        assert (this.otl != null);
        fyp fyp2 = (fyp)this.MessageDelegator.aap(3843, this.GUID, this.otl);
        fyp2.axk(true);
        fyp2.cpn(this.otp);
        fyp2.cpo(this.otq);
        this.MessageDelegator.abd(fyp2);
        this.otl = null;
        SFDarkfallConfig.bpiv = true;
    }

    private final void aac(SFObject$States sFObject$States) {
        if (sFObject$States == null) {
            assert (false);
            return;
        }
        switch (sFObject$States) {
            case UNINITIALIZED: {
                return;
            }
            case INITIALIZED: {
                break;
            }
            case READY: {
                break;
            }
            case RUNNING: {
                break;
            }
            case PREPARE_FOR_CLEANUP: {
                this.ScheduledForRemoval = true;
                break;
            }
            case CLEANUP: {
                break;
            }
            default: {
                assert (false) : "Unknown state type!";
                break;
            }
        }
        this.CurrentObjectState = sFObject$States;
    }

    private void alr(boolean bl) {
        mmw mmw2 = (mmw)this.MessageDelegator.aae(522);
        mmw2.bml(this.GUID);
        mmw2.blu(this.GUID);
        mmw2.bll(this.MessageDelegator.kbu());
        if (bl) {
            mmw2.dsz(1);
        } else {
            mmw2.dsz(2);
        }
        this.MessageDelegator.aaa(mmw2);
    }

    private void aaa(cgb cgb2) {
        String string = "000";
        String string2 = "Agon";
        this.aaa(cgb2, string, string2, false);
    }

    private void aaa(cgb cgb2, String string, String string2, boolean bl) {
        if (cgb2 == null) {
            assert (false);
            return;
        }
        if (cgb2.fuy() == null) {
            return;
        }
        List list = cgb2.fux();
        if (list == null) {
            assert (false);
            return;
        }
        if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
            this.otu.aaa(string, string2, bl);
        }
        for (cfp cfp2 : list) {
            int n;
            if (cfp2 == null) continue;
            mph mph2 = (mph)this.MessageDelegator.aag(16);
            mph2.bmn(cfp2.fuc());
            mph2.blu(this.GUID);
            mph2.bnt(this.ott);
            this.cnlj.put(cfp2.fud(), cfp2.fuc());
            if (SFDarkfallConfig.sag() && (n = rio.cke(lqq.bfj(cfp2.fuc()))) > 0 && n != cfp2.fud()) {
                this.cnlj.put(n, cfp2.fuc());
                this.cnlk.put(n, cfp2.fud());
            }
            this.MessageDelegator.aaa(mph2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13059: {
                this.aab((gse)sFMessageBase);
                break;
            }
            case 3842: {
                this.aaa((fyu)sFMessageBase);
                break;
            }
            case 3844: {
                this.aaa((SFLevelRemoveDynamicObjectsMessage)sFMessageBase);
                break;
            }
            case 3845: {
                this.aaa((fyq)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fyq fyq2) {
        if (!SFDarkfallConfig.saf() || !SFDarkfallConfig.bpku) {
            assert (false) : "loadDyanmicObjectsFromMessage is only supported on AI nodes.";
            return;
        }
        cgb cgb2 = (cgb)ahe.dhd.get(SFDarkfallConfig.bpks);
        if (cgb2 == null) {
            assert (false);
            return;
        }
        if (cgb2.fuy() == null) {
            return;
        }
        List list = cgb2.fux();
        if (list == null) {
            assert (false);
            return;
        }
        for (cfp cfp2 : list) {
            if (cfp2 == null || !SFDarkfallConfig.saf()) continue;
            this.aas(cfp2.fud());
        }
    }

    private void aaa(SFLevelRemoveDynamicObjectsMessage sFLevelRemoveDynamicObjectsMessage) {
        Map map2 = (Map)((HashMap)this.oth).clone();
        Set set2 = map2.keySet();
        for (SFGUID sFGUID : set2) {
            this.aty(sFGUID);
        }
    }

    private void aaa(fyu fyu2) {
        cgb cgb2;
        assert (fyu2.fuy() != null) : "ZoneName is null!";
        if (cnlm) {
            this.otu.cds(null);
            cnlm = false;
            this.cgut = false;
            nhv.aav(2, this.getClass().getSimpleName(), "[#478] resync hold over - loading screen handed to a zone load");
        }
        if ((cgb2 = (cgb)ahe.dhd.get(fyu2.fuy())) == null) {
            String string = "Zone [" + fyu2.fuy() + "] not found in ZoneMap. Missing config for zone [" + fyu2.fuy() + "] in 'zones.xml' file probably!";
            assert (false) : string;
            return;
        }
        if (cgb2.dme()) {
            nhv.aav(0, this.getClass().getSimpleName(), "handleLevelZoneLoadMessage() : Zone [" + fyu2.fuy() + "] already loaded.  Setting up AreaLoadSensor. Got msg from: " + String.valueOf(fyu2.aej()));
            this.otl = fyu2.aej();
            this.aad(true, false);
            if (SFDarkfallConfig.sag() || SFDarkfallConfig.sah()) {
                this.otu.aaa(fyu2.getTileID(), fyu2.gxm(), fyu2.lfy());
                this.clbw = true;
            }
            return;
        }
        for (cgb cgb3 : ahe.dhd.values()) {
            if (!cgb3.dme()) continue;
            this.aab(cgb3);
        }
        this.otv = cgb2;
        this.otv.als(true);
        this.aaa(this.otv, fyu2.getTileID(), fyu2.gxm(), fyu2.lfy());
        this.otl = fyu2.aej();
        this.aad(true, false);
    }

    private void aad(boolean bl, boolean bl2) {
        int n = 1;
        if (!bl2 && this.azd != null) {
            nhv.aav(4, this.getClass().getSimpleName(), "sendAreaLoadSensorRequest() : a sensor is still held (" + String.valueOf(this.azd) + ") while adding a new one - retiring the stale one first.");
            this.aad(bl, true);
        }
        if (this.azd == null) {
            if (bl2) {
                return;
            }
            this.azd = this.MessageDelegator.kbu();
            this.otn = false;
            this.otx = false;
            this.otr = 0;
            this.chun = 0L;
        } else {
            if (!bl2) assert (false) : "Can't add when sensor isn't null!";
            n = 2;
        }
        mly mly2 = (mly)this.MessageDelegator.aae(524);
        mly2.dsr(n);
        mly2.blu(this.GUID);
        mly2.setPosition(new SFVector3());
        mly2.setRadius(100.0f);
        mly2.bll(this.azd);
        mly2.ayg(false);
        mly2.axl(bl);
        this.MessageDelegator.aaa(mly2);
        if (n == 2) {
            this.azd = null;
        }
    }

    private void aab(cgb cgb2) {
        if (!cgb2.dme()) {
            assert (false);
            return;
        }
        List list = cgb2.fux();
        for (cfp cfp2 : list) {
            miv miv2 = (miv)this.MessageDelegator.aae(1036);
            miv2.dqh(1);
            miv2.ahm(SFGUID.DUMMY_GUID);
            miv2.blx(cfp2.fuc());
            miv2.blu(this.GUID);
            this.MessageDelegator.aaa(miv2);
            SFGUID sFGUID = (SFGUID)this.otk.get(cfp2.fud());
            if (sFGUID == null) continue;
            this.aty(sFGUID);
        }
        cgb2.als(false);
        cgb2.alt(false);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 521: {
                this.aaa((mtd)sFResponseBase);
                break;
            }
            case 524: {
                this.aaa((msp)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    private void aaa(msp msp2) {
        if (msp2.hvo()) {
            if (msp2.lft() == 0 && msp2.dsx() == 0) {
                long l = System.currentTimeMillis();
                if (this.chun == 0L) {
                    this.chun = l;
                }
                if (l - this.chun < 10000L) {
                    return;
                }
            } else {
                this.chun = 0L;
            }
            if (!this.otn) {
                this.otn = true;
                this.otx = true;
                this.oto = this.MessageDelegator.fcs().TotalTime + 120.0;
                this.otp = msp2.lft();
                this.otq = msp2.dsx();
                if (this.otv != null) {
                    this.otv.alt(true);
                    this.otv = null;
                }
                this.fug();
                this.aad(true, true);
                this.otn = false;
                this.otp = 0;
                this.otr = 0;
                this.chun = 0L;
                this.fuh();
            } else {
                this.otp = msp2.lft();
                this.otq = msp2.dsx();
            }
        } else if (this.otn && this.otr != this.ots) {
            this.otn = false;
            this.oto = this.MessageDelegator.fcs().TotalTime + 120.0;
        }
    }

    private void aaa(mtd mtd2) {
        SFGUID sFGUID = mtd2.gau();
        if (mtd2.rpf()) {
            this.atv(sFGUID);
        } else {
            this.aty(sFGUID);
        }
    }

    private void aab(gse gse2) {
        SFGUID sFGUID = this.aau(gse2);
        if (sFGUID == null) {
            assert (false);
            return;
        }
        List list = (List)this.oth.get(sFGUID);
        if (list == null) {
            list = ner.rzj();
            this.oth.put(sFGUID, list);
        }
        list.add(gse2.hjp);
    }

    private SFGUID aau(SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof ekp) {
            Integer n = new Integer(((ekp)((Object)sFMessageBase)).hqo());
            SFGUID sFGUID = (SFGUID)this.otj.remove(n);
            if (sFGUID == null) {
                assert (false);
                return null;
            }
            return sFGUID;
        }
        return null;
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            case 8: {
                this.aaa((mqi)sFResourceResponseBase);
                break;
            }
            case 6: {
                this.aaa((mqf)sFResourceResponseBase);
                break;
            }
            default: {
                super.receiveResourceResponse(sFResourceResponseBase);
            }
        }
    }

    private void aaa(mqf mqf2) {
        if (mqf2.kph() != 0) {
            nhv.aav(5, this.getClass().getName(), "handleResourceAudioAssembleResponse() : error assembling audio resource " + String.valueOf(mqf2.bsf()));
        }
    }

    private void aaa(mqi mqi2) {
        if (mqi2.rnr() != 0) assert (false);
    }

    public String amc(String string) {
        String string2;
        Object object = string;
        int n = ((String)object).lastIndexOf(46);
        if (n != -1) {
            object = ((String)object).substring(0, n);
        }
        if (((String)(object = ((String)object).toLowerCase())).endsWith(string2 = "_empty")) {
            object = ((String)object).substring(0, ((String)object).indexOf(string2));
        }
        object = (String)object + ".lvl";
        return object;
    }

    private void atv(SFGUID sFGUID) {
        int n = sFGUID.getObjectSpaceGUID();
        if (this.otk.containsKey(n)) {
            return;
        }
        this.atx(sFGUID);
        this.aas(n);
        this.aal(n);
        this.aan(n);
        this.aao(n);
        this.aap(n);
        this.aaq(n);
        this.aak(n);
        this.atw(sFGUID);
        this.aam(n);
        this.aar(n);
        this.otk.put(n, sFGUID);
        if (SFDarkfallConfig.sag() && this.cnlj.containsKey(n)) {
            rio.ckd(lqq.bfj((String)this.cnlj.get(n)));
        }
    }

    private void aak(Integer n) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
    }

    private void aal(Integer n) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        List list = (List)ahe.dgw.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            SFLevelObject sFLevelObject = (SFLevelObject)list.get(i);
            this.aaa((cfv)sFLevelObject);
        }
    }

    private Integer aag(Integer n) {
        if (n == null || aia.dnb.containsKey(n)) {
            return n;
        }
        Integer n2 = (Integer)this.cnlk.get(n);
        return n2 != null ? n2 : n;
    }

    private void aam(Integer n) {
        List list = (List)aia.dnb.get(n = this.aag(n));
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = aia.dnb;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n);
        if (list2 == null) {
            return;
        }
        for (SFLevelMapMarker sFLevelMapMarker : list2) {
            assert (sFLevelMapMarker != null);
            cgz.aab(sFLevelMapMarker);
        }
    }

    private void aan(Integer n) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        List list = (List)ahe.dhc.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = ahe.dhc;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n);
        if (list2 == null) {
            return;
        }
        for (SFLevelObject sFLevelObject : list2) {
            assert (sFLevelObject instanceof cfw);
            cfw cfw2 = (cfw)sFLevelObject;
            SFGUID sFGUID = net.dob;
            fjt fjt2 = (fjt)this.MessageDelegator.aap(22282, this.GUID, sFGUID);
            fjt2.gql = cfw2.dxa();
            fjt2.Position = cfw2.getPosition();
            this.MessageDelegator.abd(fjt2);
        }
    }

    private void aao(Integer n) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        List list = (List)ahe.dgx.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = ahe.dgx;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n);
        if (list2 == null) {
            return;
        }
        for (SFLevelObject sFLevelObject : list2) {
            assert (sFLevelObject instanceof cfs);
            cfs cfs2 = (cfs)sFLevelObject;
            SFGUID sFGUID = net.dob;
            fjo fjo2 = (fjo)this.MessageDelegator.aap(22275, this.GUID, sFGUID);
            fjo2.Filename = cfs2.getResourceName();
            fjo2.Name = cfs2.getName();
            fjo2.Position = cfs2.getPosition();
            fjo2.Rotation = cfs2.getRotation();
            this.MessageDelegator.abd(fjo2);
        }
    }

    private void aap(Integer n) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        List list = (List)ahe.dgz.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = ahe.dgz;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n);
        if (list2 == null) {
            return;
        }
        for (SFLevelObject sFLevelObject : list2) {
            assert (sFLevelObject instanceof cfu);
            cfu cfu2 = (cfu)sFLevelObject;
            SFGUID sFGUID = net.dob;
            fjs fjs2 = (fjs)this.MessageDelegator.aap(22276, this.GUID, sFGUID);
            fjs2.Filename = cfu2.getResourceName();
            fjs2.Position = cfu2.getPosition();
            fjs2.Rotation = cfu2.getRotation();
            this.MessageDelegator.abd(fjs2);
        }
    }

    private void aaq(Integer n) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        List list = (List)ahe.dha.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = ahe.dha;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n);
        if (list2 == null) {
            return;
        }
        for (SFLevelObject sFLevelObject : list2) {
            assert (sFLevelObject instanceof cfx);
            cfx cfx2 = (cfx)sFLevelObject;
            SFGUID sFGUID = net.dob;
            fjw fjw2 = (fjw)this.MessageDelegator.aap(22277, this.GUID, sFGUID);
            fjw2.ResourceName = cfx2.ResourceName;
            fjw2.Position = cfx2.Position;
            fjw2.Rotation = cfx2.Rotation;
            fjw2.oun = cfx2.oun;
            fjw2.ouo = cfx2.ouo;
            fjw2.oup = cfx2.oup;
            fjw2.DisplayName = cfx2.DisplayName;
            this.MessageDelegator.abd(fjw2);
        }
    }

    private void aar(Integer n) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        List list = (List)ahe.dgy.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = ahe.dgy;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n);
        if (list2 == null) {
            return;
        }
        for (SFLevelObject sFLevelObject : list2) {
            assert (sFLevelObject instanceof cfx);
            cft cft2 = (cft)sFLevelObject;
            SFGUID sFGUID = net.dob;
            fjr fjr2 = (fjr)this.MessageDelegator.aap(22283, this.GUID, sFGUID);
            fjr2.ResourceName = cft2.ResourceName;
            fjr2.Position = cft2.Position;
            fjr2.Rotation = cft2.Rotation;
            fjr2.DisplayName = cft2.DisplayName;
            this.MessageDelegator.abd(fjr2);
        }
    }

    private void atw(SFGUID sFGUID) {
        if (!(SFDarkfallConfig.sah() || SFDarkfallConfig.sag() || SFDarkfallConfig.sam())) {
            return;
        }
    }

    private void fuh() {
        for (SFGUID sFGUID : this.oud) {
            dxg dxg2 = this.MessageDelegator.kbw().kbs().beo(sFGUID);
            int n = sFGUID.getObjectSpaceGUID();
            List list = (List)ahe.dhb.get(n);
            if (list == null || list.isEmpty()) {
                return;
            }
            List list2 = (List)this.oti.get(n);
            if (list2 == null) {
                list2 = ner.rzj();
                this.oti.put(sFGUID, list2);
            }
            for (SFLevelObject sFLevelObject : list) {
                cfy cfy2 = (cfy)sFLevelObject;
                SFGUID sFGUID2 = this.MessageDelegator.kbu();
                list2.add(sFGUID2);
                mpf mpf2 = new mpf();
                mpf2.blu(this.GUID);
                mpf2.dud(1);
                mpf2.due(2);
                mpf2.bnr(true);
                mpf2.ahm(sFGUID2);
                mpf2.bmk(cfy2.fur());
                mpf2.bns(true);
                mpf2.axr(true);
                mpf2.setMaxDistance(cfy2.getMaxRadius());
                mpf2.setMinDistance(cfy2.fus());
                mpf2.setPosition(cfy2.getPosition());
                mpf2.setInsideConeAngle(cfy2.fun());
                mpf2.setOutsideConeAngle(cfy2.fup());
                mpf2.setConeOrientation(cfy2.fuo());
                mpf2.setConeOutsideVolume(cfy2.getConeOutsideVolume());
                mpf2.setVelocity(new SFVector3(0.0f, 0.0f, 0.0f));
                mpf2.setMode(0);
                mpf2.setRollOffType(cfy2.getRollOffType());
                this.MessageDelegator.aaa(mpf2);
            }
        }
        this.oud.clear();
    }

    private void atx(SFGUID sFGUID) {
        if (!(SFDarkfallConfig.sah() || SFDarkfallConfig.sag() || SFDarkfallConfig.sam())) {
            return;
        }
        int n = sFGUID.getObjectSpaceGUID();
        List list = (List)ahe.dgu.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            SFLevelObject sFLevelObject = (SFLevelObject)list.get(i);
            this.aaa(sFGUID, (cga)sFLevelObject);
        }
    }

    private void aas(Integer n) {
        if (SFDarkfallConfig.sah() && !SFDarkfallConfig.bpku) {
            return;
        }
        if (!(SFDarkfallConfig.sah() && SFDarkfallConfig.bpkz || SFDarkfallConfig.saf() && SFDarkfallConfig.bpku)) {
            return;
        }
        List list = (List)ahe.dgv.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        int n2 = list.size();
        for (int i = 0; i < n2; ++i) {
            SFLevelObject sFLevelObject = (SFLevelObject)list.get(i);
            this.aaa((cfz)sFLevelObject);
        }
    }

    private void aty(SFGUID sFGUID) {
        List list;
        Integer n = sFGUID.getObjectSpaceGUID();
        if (!this.otk.containsKey(n)) {
            return;
        }
        this.otk.remove(n);
        if (SFDarkfallConfig.sag() && this.cnlj.containsKey(n)) {
            rio.ckf(lqq.bfj((String)this.cnlj.get(n)));
        }
        if ((list = (List)this.oti.remove(n)) != null) {
            for (SFGUID sFGUID2 : list) {
                mgp mgp2 = (mgp)this.MessageDelegator.aae(1287);
                mgp2.bme(sFGUID2);
                mgp2.dov(1);
                mgp2.blu(this.GUID);
                mgp2.bjk(false);
                this.MessageDelegator.aaa(mgp2);
            }
        }
        this.aat(n);
        List list2 = (List)this.oth.remove(sFGUID);
        if (list2 == null) {
            return;
        }
        int n2 = list2.size();
        for (int i = 0; i < n2; ++i) {
            this.atz((SFGUID)list2.get(i));
        }
        list2.clear();
    }

    private void aat(Integer n) {
        List list = (List)aia.dnb.get(n = this.aag(n));
        if (list == null || list.isEmpty()) {
            return;
        }
        Map map2 = aia.dnb;
        if (map2.isEmpty()) {
            return;
        }
        List list2 = (List)map2.get(n);
        if (list2 == null) {
            return;
        }
        for (SFLevelMapMarker sFLevelMapMarker : list2) {
            assert (sFLevelMapMarker != null);
            cgz.aaa(sFLevelMapMarker);
        }
    }

    private void atz(SFGUID sFGUID) {
        if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.sah()) {
            return;
        }
        gsm gsm2 = (gsm)this.MessageDelegator.aap(13058, this.GUID, net.bpfw);
        gsm2.hjp = sFGUID;
        gsm2.ajtn = 1;
        this.MessageDelegator.abd(gsm2);
    }

    private void aaa(SFLevelMapMarker sFLevelMapMarker, int n) {
        if (sFLevelMapMarker == null) {
            return;
        }
        eor eor2 = (eor)this.MessageDelegator.aap(17412, this.getGUID(), net.bpcb);
        eor2.blt(n);
        eor2.alr(sFLevelMapMarker.getGUID());
        this.MessageDelegator.abd(eor2);
    }

    private boolean adk(SFVector3 sFVector3) {
        float f;
        float f2 = 300.0f;
        SFVector3 sFVector32 = SFManagerForCharacter.cbw();
        float f3 = sFVector3.getX();
        float f4 = sFVector3.getZ();
        float f5 = sFVector32.getX();
        float f6 = sFVector32.getZ();
        float f7 = f5 - f3;
        f7 *= f7;
        float f8 = f6 - f4;
        return (f = (float)Math.sqrt(f7 + (f8 *= f8))) < f2;
    }

    private void aaa(SFGUID sFGUID, cga cga2) {
        int n = cga2.fuu();
        SFVector3 sFVector3 = cga2.fuv();
        SFVector3 sFVector32 = cga2.fuw();
        if (n <= 0) {
            assert (false);
            return;
        }
        SFGUID sFGUID2 = null;
        sFGUID2 = net.bpfw != null ? net.bpfw : net.bpfx;
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.GUID, sFGUID2);
        gsk2.setDuration(-2.0);
        gsk2.adm(sFVector32);
        int n2 = 8;
        if (sFVector3 != null) {
            gsk2.adl(sFVector3);
            n2 |= 2;
        }
        gsk2.ctm(n2);
        gsk2.setSpecialEffectType(n);
        gsk2.ayt(true);
        this.aae(sFGUID, gsk2);
        this.MessageDelegator.abd(gsk2);
    }

    private void aaa(cfv cfv2) {
        hex hex2 = (hex)this.MessageDelegator.aap(20225, this.GUID, net.bpak);
        hex2.aws(cfv2.fum());
        hex2.setPosition(cfv2.getPosition());
        hex2.setRotation(new nir(cfv2.getRotation()));
        hex2.azk(true);
        this.MessageDelegator.abd(hex2);
    }

    private void aaa(cfz cfz2) {
        SFGUID sFGUID = ngb.sbn().dwy(net.boxm.getObjectSpaceGUID()).kbu();
        if (SFDarkfallConfig.sah()) {
            sFGUID = ngb.sbn().ajt(7000, net.boxm.getObjectSpaceGUID()).kbu();
            assert (sFGUID.getNodeID() == 7000);
            ngb.sbn().ajt(7000, sFGUID.getObjectSpaceGUID()).azw(sFGUID);
        } else {
            ngb.sbn().dwy(sFGUID.getObjectSpaceGUID()).azw(sFGUID);
        }
        String string = "xml-files/object/spawnpoint/";
        fxx fxx2 = (fxx)this.MessageDelegator.aap(11521, this.GUID, net.bowh);
        fxx2.avo(string + cfz2.fum());
        fxx2.setPosition(cfz2.getPosition());
        fxx2.bhv(sFGUID);
        fxx2.axg(false);
        fxx2.axh(false);
        fxx2.ams(false);
        this.MessageDelegator.abd(fxx2);
    }

    private void aae(SFGUID sFGUID, SFMessageBase sFMessageBase) {
        if (sFMessageBase instanceof ekp) {
            ((ekp)((Object)sFMessageBase)).blt(this.dah);
            this.otj.put(new Integer(this.dah), sFGUID);
            ++this.dah;
            if (this.dah == Integer.MAX_VALUE) {
                this.dah = 0;
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

