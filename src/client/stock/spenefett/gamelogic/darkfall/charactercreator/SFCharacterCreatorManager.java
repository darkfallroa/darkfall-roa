// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.darkfall.charactercreator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorBindstoneLocation;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorManager$NameCheckStates;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants$Features;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheet;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheetFeature;
import spenefett.gamelogic.darkfall.charactercreator.SFStartingTownConfig;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;

public class SFCharacterCreatorManager
extends cgf
implements cgj {
    public static final String aph = "DRESS_CLOTHES";
    public static final String api = "DRESS_FEATURES";
    public static final int apj = Integer.MAX_VALUE;
    public static final String apk = "";
    public static final String apl = "zz_charcreator";
    private static final boolean apm = false;
    private static final float apn = 0.5f;
    private static final float apo = 0.5f;
    private String app;
    private SFVector3 apq = null;
    private nir apr = null;
    private SFGUID aps;
    private int apt = 0;
    private int apu = 0;
    private final int apv = 2;
    private Map apw = ner.rzk();
    private float apx = 0.0f;
    private int apy = 0;
    private Map apz;
    private adj aqa;
    private int[] aqb = new int[]{3, 6, 2, 4, 5, 1};
    private int aqc = 0;
    private boolean aqd = false;
    private boolean aqe = false;
    private int aqf = 0;
    private int aqg = 0;
    private boolean aqh = false;
    private int aqi = 1;
    private Map aqj = ner.rzk();
    private boolean aqk = false;
    private final double aql = 6.0;
    private double aqm;

    public SFCharacterCreatorManager() {
        this.apt = 1 + new Random().nextInt(6);
        int n = this.aqb.length;
        for (int i = 0; i < n; ++i) {
            int n2 = this.aqb[i];
            if (n2 != this.apt) continue;
            this.aqc = i;
            break;
        }
        nhv.aav(0, this.getClass().getSimpleName(), "doTick() : ");
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        SFMessageBase sFMessageBase;
        Object object;
        if (this.CurrentObjectState == SFObject$States.INITIALIZED) {
            this.aaa(SFObject$States.READY);
        } else if (this.CurrentObjectState == SFObject$States.READY) {
            this.aaa(SFObject$States.RUNNING);
        }
        if (!this.aqe && this.aqd) {
            ++this.aqg;
            if (this.aqg == 100) {
                this.aqe = true;
                object = SFJNIUtils.getRegistryValue("AutoCreateCharacter");
                if (object != null && ((String)object).equalsIgnoreCase("yes")) {
                    sFMessageBase = (etk)this.MessageDelegator.aap(14341, this.getGUID(), net.bpgp);
                    sFMessageBase.cjw(257);
                    this.MessageDelegator.abg(sFMessageBase);
                    nhv.aav(3, "SFCharacterCreatorManager", "doTick(): Autocreating character");
                }
            }
        }
        if (!this.aqk && this.aqd) {
            if ((double)sFGameTime.TickCount < this.aqm + 6.0) {
                return;
            }
            this.aqk = true;
            this.aeu();
            object = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
            sFMessageBase = (flr)this.MessageDelegator.aap(1805, this.GUID, net.bpfd);
            ((flr)sFMessageBase).ahqw = 0.5f;
            ((flr)sFMessageBase).ahqv = ((adq)object).agr();
            this.MessageDelegator.abd(sFMessageBase);
        }
    }

    private final void aaa(SFObject$States sFObject$States) {
        if (sFObject$States == null) {
            assert (false);
            return;
        }
        switch (sFObject$States) {
            case UNINITIALIZED: {
                break;
            }
            case INITIALIZED: {
                break;
            }
            case READY: {
                this.abd(apl);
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

    @Override
    public void initialize() {
        SFDarkfallConfig.bpix = true;
        ltp ltp2 = new ltp();
        this.apz = null;
        try {
            this.apz = ltp2.qoe();
        }
        catch (acn acn2) {
            acn2.printStackTrace();
            throw new acr(acn2);
        }
        Object object = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        flr flr2 = (flr)this.MessageDelegator.aap(1805, this.GUID, net.bpfd);
        flr2.ahqw = 0.5f;
        flr2.ahqv = ((adq)object).agr();
        this.MessageDelegator.abd(flr2);
        if (SFDarkfallConfig.bplk) {
            object = (flg)this.MessageDelegator.aap(1804, this.GUID, net.bpfd);
            ((flg)object).ahhx = true;
            ((flg)object).ahpc = false;
            this.MessageDelegator.abd((SFMessageBase)object);
        }
        object = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        this.apq = ((adq)object).afl();
        this.apr = new nir(((adq)object).afr());
        this.aps = net.dwm(this.GUID.getNodeID());
        if (this.CurrentObjectState == SFObject$States.UNINITIALIZED) {
            this.app = SFDarkfallConfig.bpks;
            SFDarkfallConfig.bpks = "character_creator";
            this.aaa(SFObject$States.INITIALIZED);
        }
        this.aes();
        super.initialize();
    }

    private void aes() {
        int n;
        int n2;
        nir nir2;
        SFVector3 sFVector3;
        adq adq2;
        int n3;
        int n4;
        this.aqa = new adj(this);
        this.aqa.setGUID(this.MessageDelegator.kbu());
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        int n5 = 0;
        int n6 = this.aqb.length;
        for (n4 = 0; n4 < n6; ++n4) {
            n3 = this.aqb[n4];
            adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(n3));
            sFVector3 = adq2.afl();
            nir2 = new nir(adq2.afr());
            arrayList.add(sFVector3);
            arrayList2.add(nir2);
            arrayList3.add(n5);
            ++n5;
        }
        for (n4 = 0; n4 < n6; ++n4) {
            n3 = this.aqb[n4];
            adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(n3));
            sFVector3 = adq2.afj();
            nir2 = new nir(adq2.afp());
            arrayList.add(sFVector3);
            arrayList2.add(nir2);
            arrayList3.add(n5);
            ++n5;
            sFVector3 = adq2.afh();
            nir2 = new nir(adq2.afn());
            arrayList.add(sFVector3);
            arrayList2.add(nir2);
            arrayList3.add(n5);
            ++n5;
        }
        for (n4 = 0; n4 < n6; ++n4) {
            n3 = this.aqb[n4];
            adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(n3));
            sFVector3 = adq2.afk();
            nir2 = new nir(adq2.afq());
            arrayList.add(sFVector3);
            arrayList2.add(nir2);
            arrayList3.add(n5);
            ++n5;
            sFVector3 = adq2.afi();
            nir2 = new nir(adq2.afo());
            arrayList.add(sFVector3);
            arrayList2.add(nir2);
            arrayList3.add(n5);
            ++n5;
        }
        ArrayList arrayList4 = ner.rzj();
        ArrayList arrayList5 = ner.rzj();
        for (n2 = 0; n2 < n6; ++n2) {
            arrayList4.add(n2);
            if (n2 == n6 - 1) {
                arrayList4.add(0);
                continue;
            }
            arrayList4.add(n2 + 1);
        }
        n2 = n6;
        for (n = 0; n < n6; ++n) {
            int n7 = n + n + n2;
            arrayList4.add(n);
            arrayList4.add(n7);
            arrayList4.add(n);
            arrayList4.add(n7 + 1);
            arrayList4.add(n7);
            arrayList4.add(n7 + 1);
        }
        n2 = n6 * 3;
        for (n = 0; n < n6; ++n) {
            int n8 = n6 + n + n;
            int n9 = n + n + n2;
            arrayList4.add(n8);
            arrayList4.add(n9);
            arrayList4.add(n8 + 1);
            arrayList4.add(n9 + 1);
        }
        for (n = 0; n < arrayList4.size(); ++n) {
            arrayList5.add(Float.valueOf(0.5f));
        }
        this.aqa.aah(arrayList3);
        this.aqa.aaf(arrayList4);
        this.aqa.aag(arrayList5);
        this.aqa.aad(arrayList);
        this.aqa.aae(arrayList2);
        this.MessageDelegator.aaa(this.aqa);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 263: {
                this.aaa((lzq)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aaa(lzq lzq2) {
        SFDarkfallConfig.aom = lzq2.aek();
        gvx gvx2 = (gvx)this.MessageDelegator.aap(11043, this.GUID, net.bpbl);
        this.MessageDelegator.abd(gvx2);
        etl etl2 = (etl)this.MessageDelegator.aap(14342, this.GUID, net.bpct);
        etl2.cjy(3);
        etl2.cju(0);
        etl2.cjx(0);
        this.MessageDelegator.abd(etl2);
        gpp gpp2 = (gpp)this.MessageDelegator.aap(7684, this.GUID, lzq2.aej());
        gpp2.aiv(SFDarkfallConfig.aom.getObjectSpaceGUID());
        this.MessageDelegator.abd(gpp2);
        gya gya2 = (gya)this.MessageDelegator.aap(11072, this.GUID, net.boyw);
        gya2.akcn = true;
        this.MessageDelegator.abd(gya2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 3843: {
                this.aaa((fyp)sFMessageBase);
                break;
            }
            case 14338: {
                this.aaa((etc)sFMessageBase);
                break;
            }
            case 14341: {
                this.aaa((etk)sFMessageBase);
                break;
            }
            case 9475: {
                this.aaa((fdu)sFMessageBase);
                break;
            }
            case 14344: {
                this.aaa((etg)sFMessageBase);
                break;
            }
            case 2566: {
                this.aaa((fpr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fpr fpr2) {
        gya gya2 = (gya)this.MessageDelegator.aap(11072, this.GUID, net.boyw);
        gya2.akcn = false;
        this.MessageDelegator.abd(gya2);
    }

    private void aaa(etg etg2) {
        SFCharacterCreatorManager$NameCheckStates sFCharacterCreatorManager$NameCheckStates = (SFCharacterCreatorManager$NameCheckStates)((Object)this.aqj.remove(etg2.agaa));
        if (sFCharacterCreatorManager$NameCheckStates == null) {
            return;
        }
        if (etg2.krz() == SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
            switch (sFCharacterCreatorManager$NameCheckStates.ordinal()) {
                case 0: {
                    adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
                    if (adq2.ago().Bindstones.size() > 1) {
                        this.abo(5);
                        break;
                    }
                    this.afb();
                    this.aex();
                    break;
                }
                case 1: {
                    this.ceb(nfa.bqcr.fjh());
                    break;
                }
                default: {
                    assert (false) : "Invalid NameCheckState";
                    break;
                }
            }
            return;
        }
        String string = apk;
        switch (etg2.krz()) {
            case AlreadyInUse: {
                string = nfa.bqco.fjh();
                break;
            }
            case ContainsReservedWord: {
                string = nfa.bqcn.fjh();
                break;
            }
            case InvalidCharacters: {
                string = nfa.bqck.fjh();
                break;
            }
            case NotLongEnough: {
                string = nfa.bqcl.fjh();
                break;
            }
            case ServerError: {
                string = nfa.bqcq.fjh();
                break;
            }
            case TooLong: {
                string = nfa.bqcm.fjh();
                break;
            }
            case TooManyDigits: {
                string = nfa.bqcp.fjh();
                break;
            }
            default: {
                assert (false) : "Invalid Name Status";
                return;
            }
        }
        this.ceb(string);
    }

    private void ceb(String string) {
        eth eth2 = (eth)this.MessageDelegator.aap(14345, this.GUID, net.bpct);
        eth2.agac = string;
        this.MessageDelegator.abd(eth2);
    }

    private void aaa(fdu fdu2) {
        SFObject sFObject = fdu2.kwx();
        if (!(sFObject instanceof SFAnimatedMeshObjectClient)) {
            assert (false);
            return;
        }
        this.MessageDelegator.aaa(sFObject);
        SFAnimatedMeshObjectClient sFAnimatedMeshObjectClient = (SFAnimatedMeshObjectClient)sFObject;
        int n = SFResourceConstants.aqe(sFAnimatedMeshObjectClient.gar());
        if (n < 0) {
            return;
        }
        cow cow2 = new cow();
        cow2.aab(sFAnimatedMeshObjectClient);
        SFGUID sFGUID = this.MessageDelegator.kbu();
        cow2.setGUID(sFGUID);
        this.MessageDelegator.aaa(cow2);
        String string = SFDarkfallConstants.aap(n);
        if (string == null) {
            assert (false);
            return;
        }
        adq adq2 = (adq)this.apz.get(string);
        Map map2 = ner.rzk();
        if (SFDarkfallConstants.aat(n)) {
            adq2.aae(map2);
            adq2.aaq(cow2.getGUID());
            this.aab(adq2.afg(), map2);
            this.aaa((List)adq2.afg().get(aph), sFGUID);
            this.aab((List)adq2.afg().get(api), sFGUID);
            this.aaa(adq2.afg(), adq2.afz());
        } else {
            adq2.aad(map2);
            adq2.aap(cow2.getGUID());
            this.aab(adq2.aff(), map2);
            this.aaa((List)adq2.aff().get(aph), sFGUID);
            this.aab((List)adq2.aff().get(api), sFGUID);
            this.aaa(adq2.aff(), adq2.afy());
        }
        ++this.aqf;
        if (this.aqf == 12) {
            nhv.aav(1, this.getClass().getSimpleName(), "handleObjectAddMessage() : All races Loaded");
            this.aqd = true;
            this.aqm = this.MessageDelegator.fcs().TickCount;
        } else if (this.aqf > 12) {
            // empty if block
        }
    }

    private void aaa(Map map2, Map map3) {
        List list = (List)map2.get(api);
        block0: for (String string : list) {
            SFCharacterCreatorStateConstants$Features[] sFCharacterCreatorStateConstants$FeaturesArray = SFCharacterCreatorStateConstants$Features.values();
            for (int i = 0; i < sFCharacterCreatorStateConstants$FeaturesArray.length; ++i) {
                int n;
                SFCharacterCreatorStateConstants$Features sFCharacterCreatorStateConstants$Features = sFCharacterCreatorStateConstants$FeaturesArray[i];
                List list2 = (List)map2.get(sFCharacterCreatorStateConstants$Features.getName());
                if (list2 == null || list2.isEmpty() || (n = list2.indexOf(string)) == -1) continue;
                map3.put(sFCharacterCreatorStateConstants$Features.getName(), n);
                continue block0;
            }
        }
    }

    private void aaa(etk etk2) {
        this.aaa((Object[])etk2.kse());
        int n = etk2.ksd() >> 8;
        switch (n) {
            case 1: {
                this.aab(etk2);
                break;
            }
            case 2: {
                this.aac(etk2);
                break;
            }
            case 3: {
                this.aad(etk2);
                break;
            }
            case 4: {
                this.aae(etk2);
                return;
            }
            case 5: {
                this.aaf(etk2);
                break;
            }
            case 9: {
                this.aag(etk2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void aaa(Object[] objectArray) {
        if (objectArray == null) {
            return;
        }
        for (int i = 0; i < objectArray.length; ++i) {
            Object object = objectArray[i];
            if (object != null && object instanceof adu) {
                this.apw.put(((adu)object).ahk(), object);
                continue;
            }
            if (object != null) continue;
        }
    }

    private void aet() {
        Object var1_1 = null;
        var1_1 = this.apw.remove(SFCharacterCreatorStateConstants.ato);
        var1_1 = this.apw.remove(SFCharacterCreatorStateConstants.atp);
        var1_1 = this.apw.remove(SFCharacterCreatorStateConstants.atw);
        var1_1 = this.apw.remove(SFCharacterCreatorStateConstants.atv);
        var1_1 = this.apw.remove(SFCharacterCreatorStateConstants.atu);
    }

    private void aaa(fyp fyp2) {
        if (this.apq != null) {
            this.aab(this.apq, this.apr);
            this.aev();
        }
    }

    private void aeu() {
        adq adq2;
        etm etm2 = (etm)this.MessageDelegator.aap(14337, this.GUID, net.bpct);
        etm2.agas = adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        this.MessageDelegator.abd(etm2);
    }

    private void aev() {
        if (!SFDarkfallConfig.sag() && !SFDarkfallConfig.sah()) {
            return;
        }
        SFGUID sFGUID = null;
        for (Map.Entry entry : this.apz.entrySet()) {
            adq adq2 = (adq)entry.getValue();
            int n = SFDarkfallConstants.aaq(adq2.afm());
            assert (n != 0);
            sFGUID = this.aaa(n, 2, adq2.afs(), adq2.afv());
            adq2.aan(sFGUID);
            Map map2 = ner.rzk();
            adq2.aad(map2);
            map2 = ner.rzk();
            adq2.aae(map2);
            sFGUID = this.aaa(n, 1, adq2.afu(), adq2.aft());
            adq2.aao(sFGUID);
        }
    }

    private void aew() {
        if (!SFDarkfallConfig.sag()) {
            return;
        }
        for (Map.Entry entry : this.apz.entrySet()) {
            adq adq2 = (adq)entry.getValue();
            int n = SFDarkfallConstants.aaq(adq2.afm());
            assert (n != 0);
            SFGUID sFGUID = adq2.afw();
            this.MessageDelegator.aoi(sFGUID);
            SFGUID sFGUID2 = adq2.afx();
            this.MessageDelegator.aoi(sFGUID2);
        }
    }

    private SFGUID aaa(int n, int n2, SFVector3 sFVector3, SFVector3 sFVector32) {
        int n3 = SFDarkfallConstants.aag(n, n2);
        njb njb2 = (njb)SFGamelogicInfo.sby().dxj(n3);
        if (njb2 == null) {
            return null;
        }
        String string = njb2.kfe();
        SFGUID sFGUID = this.MessageDelegator.kbu();
        fxx fxx2 = (fxx)this.MessageDelegator.aap(11521, this.GUID, net.bowh);
        fxx2.avo("xml-files/object/animation/" + string);
        fxx2.bhv(sFGUID);
        fxx2.setPosition(new SFVector3(sFVector3));
        fxx2.setRotation(new SFVector3(sFVector32));
        fxx2.bhw(this.GUID);
        fxx2.ams(false);
        fxx2.axg(true);
        fxx2.aae(SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        this.MessageDelegator.abd(fxx2);
        return sFGUID;
    }

    private void aaa(etc etc2) {
        if (etc2.kry() == 1) {
            SFDarkfallConfig.bpks = this.app;
            this.apq = null;
            this.aex();
        } else assert (false);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void abd(String string) {
        fyu fyu2 = (fyu)this.MessageDelegator.aap(3842, this.GUID, net.bpgm);
        fyu2.amg(string);
        fyu2.cpq(1);
        fyu2.axl(true);
        this.MessageDelegator.abd(fyu2);
    }

    private void aab(SFVector3 sFVector3, nir nir2) {
        this.aqa.aaa(sFVector3, nir2);
    }

    private void aex() {
        Object object;
        Object object2;
        Object object3;
        if (!this.aqd) {
            return;
        }
        if (this.aqh) {
            return;
        }
        this.aqh = true;
        SFCharacterSheet sFCharacterSheet = new SFCharacterSheet();
        Map map2 = null;
        Map map3 = null;
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        if (this.apu == 2) {
            map2 = adq2.aff();
            map3 = adq2.afy();
        } else {
            map2 = adq2.afg();
            map3 = adq2.afz();
        }
        Integer n = new Integer(this.apt);
        adu adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.atq);
        adu2.aad(n);
        this.apw.put(adu2.ahk(), adu2);
        n = new Integer(this.apu);
        adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.atr);
        adu2.aad(n);
        this.apw.put(adu2.ahk(), adu2);
        float f = 0.0f;
        adu2 = (adu)this.apw.get(SFCharacterCreatorStateConstants.atv);
        if (adu2 != null) {
            f = ((Double)adu2.ahj()).floatValue();
        }
        float f2 = 0.0f;
        Object object4 = (adu)this.apw.get(SFCharacterCreatorStateConstants.atu);
        if (object4 != null) {
            f2 = ((Double)((adu)object4).ahj()).floatValue();
        }
        object4 = null;
        Object object5 = (adu)this.apw.get(SFCharacterCreatorStateConstants.atw);
        if (object5 != null) {
            object4 = (String)((adu)object5).ahj();
        } else assert (false) : "Bindstone name is null!";
        object5 = ner.rzj();
        SFCharacterCreatorStateConstants$Features[] sFCharacterCreatorStateConstants$FeaturesArray = SFCharacterCreatorStateConstants$Features.values();
        for (int i = 0; i < sFCharacterCreatorStateConstants$FeaturesArray.length; ++i) {
            object3 = sFCharacterCreatorStateConstants$FeaturesArray[i];
            object2 = ((SFCharacterCreatorStateConstants$Features)((Object)object3)).getName();
            int n2 = ((SFCharacterCreatorStateConstants$Features)((Object)object3)).getDataType();
            if (map3.get(object2) == null || (Integer)map3.get(object2) == -1 || ((String)(object = this.aaa(map2, map3, (String)object2))).equals(apk)) continue;
            adu adu3 = new adu();
            adu3.aaa(n2);
            adu3.aad(object);
            this.apw.put(adu3.ahk(), adu3);
            SFCharacterSheetFeature sFCharacterSheetFeature = new SFCharacterSheetFeature();
            sFCharacterSheetFeature.setName((String)object);
            object5.add(sFCharacterSheetFeature);
        }
        SFDarkfallConfig.bpks = this.app;
        this.apq = null;
        adl adl2 = new adl();
        sFCharacterSheet.setRace(this.apt);
        sFCharacterSheet.setGender(this.apu);
        sFCharacterSheet.setFirstName((String)((adu)this.apw.get(SFCharacterCreatorStateConstants.ato)).ahj());
        sFCharacterSheet.setLastName((String)((adu)this.apw.get(SFCharacterCreatorStateConstants.atp)).ahj());
        sFCharacterSheet.setFeatures((List)object5);
        sFCharacterSheet.setBindstoneName((String)object4);
        sFCharacterSheet.setHairColorValue(f2);
        sFCharacterSheet.setSkinToneValue(f);
        if (!SFDarkfallConfig.sah()) {
            object3 = (lzp)this.MessageDelegator.aaq(262, this.GUID, this.aps);
            ((lzp)object3).ble(adl.aaa(sFCharacterSheet));
            this.MessageDelegator.aab((SFMiddlewareMessage)object3);
        }
        SFDarkfallConfig.bpix = false;
        this.aew();
        this.MessageDelegator.aoi(this.aqa.getGUID());
        if (SFDarkfallConfig.sah()) {
            object3 = (dxx)((dxg)this.MessageDelegator).kbs().beo(net.bowd);
            assert (object3 != null);
            ((dxx)object3).auy(false);
            object2 = (etl)this.MessageDelegator.aap(14342, this.GUID, net.bpct);
            ((etl)object2).cjy(3);
            ((etl)object2).cju(0);
            ((etl)object2).cjx(0);
            this.MessageDelegator.abd((SFMessageBase)object2);
            gya gya2 = (gya)this.MessageDelegator.aap(11072, this.GUID, net.boyw);
            gya2.akcn = true;
            this.MessageDelegator.abd(gya2);
        }
        if (SFDarkfallConfig.bplk) {
            object3 = (flg)this.MessageDelegator.aap(1804, this.GUID, net.bpfd);
            ((flg)object3).ahhx = true;
            ((flg)object3).ahpc = true;
            this.MessageDelegator.abd((SFMessageBase)object3);
        }
        object3 = new SFEnvironment();
        object2 = "xml-files/object/environment/" + SFDarkfallConfig.bpzs;
        lty lty2 = new lty();
        lty2.aaa((String)object2, (SFEnvironment)object3);
        if (((SFEnvironment)object3).evz() == 0) {
            nhv.aav(4, this.getClass().getSimpleName(), "handeSetEnvironment() : EnvironmentFile not found: " + (String)object2);
            assert (false) : "Environment does not exist";
            return;
        }
        if (SFDarkfallConfig.bplk) {
            object = (flr)this.MessageDelegator.aap(1805, this.GUID, net.bpfd);
            ((flr)object).ahqv = object3;
            ((flr)object).ahqw = 0.5f;
            this.MessageDelegator.abd((SFMessageBase)object);
        }
    }

    private void aaa(int n, int n2, Object[] objectArray) {
        eti eti2 = (eti)this.MessageDelegator.aap(14339, this.GUID, net.bpct);
        eti2.cju(n);
        eti2.cjv(n2);
        eti2.ahf(objectArray);
        this.MessageDelegator.abd(eti2);
        this.apy = n;
    }

    private void aah(int n, int n2) {
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        etl etl2 = (etl)this.MessageDelegator.aap(14342, this.GUID, net.bpct);
        etl2.cjy(1);
        etl2.cju(n);
        etl2.cjx(n2);
        etl2.aaa(adq2);
        this.MessageDelegator.abd(etl2);
    }

    private void aai(int n, int n2) {
        etl etl2 = (etl)this.MessageDelegator.aap(14342, this.GUID, net.bpct);
        etl2.cjy(2);
        etl2.cju(n);
        etl2.cjz(n2);
        this.MessageDelegator.abd(etl2);
    }

    public void aey() {
        etl etl2 = (etl)this.MessageDelegator.aap(14342, this.GUID, net.bpct);
        etl2.cjy(5);
        etl2.cju(this.apy);
        this.MessageDelegator.abd(etl2);
    }

    private void aab(etk etk2) {
        adu adu2;
        int n = etk2.ksd() >> 8;
        if (n != 1) {
            assert (false);
            return;
        }
        niv niv2 = new niv();
        if (this.apt == 0) {
            this.apt = 3;
        }
        if (this.apu == 0) {
            this.apu = 1;
        }
        String string = null;
        String string2 = null;
        adu adu3 = (adu)this.apw.get(SFCharacterCreatorStateConstants.ato);
        if (adu3 != null) {
            string = (String)adu3.ahj();
        }
        if ((adu3 = (adu)this.apw.get(SFCharacterCreatorStateConstants.atp)) != null) {
            string2 = (String)adu3.ahj();
        }
        if (string == null || string.isEmpty()) {
            adu2 = new adu();
            adu2.aaa(SFCharacterCreatorStateConstants.ato);
            adu2.aad(niv2.adb(SFDarkfallConstants.aal(this.apt), SFDarkfallConstants.aau(this.apu)));
            this.apw.put(SFCharacterCreatorStateConstants.ato, adu2);
        }
        if (string2 == null || string2.isEmpty()) {
            adu2 = new adu();
            adu2.aaa(SFCharacterCreatorStateConstants.atp);
            adu2.aad("QuickStart");
            this.apw.put(SFCharacterCreatorStateConstants.atp, adu2);
        }
        adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.atw);
        adu2.aad("DFLauncherBindstone");
        this.apw.put(SFCharacterCreatorStateConstants.atw, adu2);
        this.aex();
    }

    private void aac(etk etk2) {
        int n;
        if (this.apt == 0) {
            this.apt = 3;
        }
        if ((n = etk2.ksd() >> 8) != 2) {
            assert (false);
            return;
        }
        this.aqa.aam(true);
        switch (etk2.ksd() & 0xFF) {
            case 4: {
                if (this.apt == 0) {
                    return;
                }
                if (this.apu == 0) {
                    this.apu = 1;
                }
                this.aaa(3, 2, new Integer[]{this.apu, this.apt});
                adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
                if (this.apu == 2) {
                    this.aab(adq2.afh(), new nir(adq2.afn()));
                    break;
                }
                this.aab(adq2.afj(), new nir(adq2.afp()));
                break;
            }
            case 5: {
                assert (false);
                break;
            }
            case 3: {
                if (this.aqc < this.aqb.length - 1) {
                    ++this.aqc;
                    this.apt = this.aqb[this.aqc];
                } else {
                    this.aqc = 0;
                    this.apt = this.aqb[this.aqc];
                }
                this.aah(n, this.apt);
                adq adq3 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
                this.aab(adq3.afl(), new nir(adq3.afr()));
                if (SFDarkfallConfig.bplk) {
                    flr flr2 = (flr)this.MessageDelegator.aap(1805, this.GUID, net.bpfd);
                    flr2.ahqw = 0.5f;
                    flr2.ahqv = adq3.agr();
                    this.MessageDelegator.abd(flr2);
                }
                this.aet();
                break;
            }
            case 2: {
                if (this.aqc > 0) {
                    --this.aqc;
                    this.apt = this.aqb[this.aqc];
                } else {
                    this.aqc = this.aqb.length - 1;
                    this.apt = this.aqb[this.aqc];
                }
                this.aah(n, this.apt);
                adq adq4 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
                this.aab(adq4.afl(), new nir(adq4.afr()));
                if (SFDarkfallConfig.bplk) {
                    flr flr3 = (flr)this.MessageDelegator.aap(1805, this.GUID, net.bpfd);
                    flr3.ahqw = 0.5f;
                    flr3.ahqv = adq4.agr();
                    this.MessageDelegator.abd(flr3);
                }
                this.aet();
                break;
            }
            default: {
                assert (false);
                adq adq5 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
                this.aab(adq5.afl(), new nir(adq5.afr()));
            }
        }
    }

    public SFVector3 aez() {
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        return adq2.afl();
    }

    private void aad(etk etk2) {
        int n = etk2.ksd() >> 8;
        if (n != 3) {
            assert (false);
            return;
        }
        switch (etk2.ksd() & 0xFF) {
            case 4: {
                this.afa();
                this.abm(3);
                break;
            }
            case 5: {
                this.afa();
                adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
                this.aab(adq2.afl(), new nir(adq2.afr()));
                this.aaa(2, 3, new Object[]{this.apz.get(SFDarkfallConstants.aal(this.apt))});
                break;
            }
            case 3: {
                this.apu = this.apu < 2 ? ++this.apu : 1;
                this.aan(true);
                this.aai(n, this.apu);
                this.aet();
                break;
            }
            case 2: {
                this.apu = this.apu > 1 ? --this.apu : 2;
                this.aan(true);
                this.aai(n, this.apu);
                this.aet();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void aae(etk etk2) {
        SFGUID sFGUID = null;
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        sFGUID = this.apu == 2 ? adq2.agm() : adq2.agn();
        int n = etk2.ksd() >> 8;
        if (n != 4) {
            assert (false);
            return;
        }
        switch (etk2.ksd() & 0xFF) {
            case 4: {
                this.abn(n);
                break;
            }
            case 5: {
                this.afa();
                this.aan(false);
                this.aaa(3, 4, new Integer[]{this.apu, this.apt});
                break;
            }
            case 26: {
                adu[] aduArray = etk2.kse();
                int n2 = 0;
                String string = null;
                if (aduArray != null && aduArray[0] != null) {
                    n2 = aduArray[0].ahk();
                    string = (String)aduArray[0].ahj();
                } else assert (false);
                this.aaa(string, n2, sFGUID);
                break;
            }
            case 27: {
                adu[] aduArray = etk2.kse();
                if (aduArray != null && aduArray[0] != null) {
                    float f = ((Float)aduArray[0].ahj()).floatValue();
                    this.aaa(sFGUID, f);
                    break;
                }
                assert (false);
                break;
            }
            case 30: {
                this.aaa(etk2.kse(), sFGUID);
                break;
            }
            case 29: {
                this.aab(etk2.kse(), sFGUID);
                break;
            }
        }
    }

    private void aaa(adu[] aduArray, SFGUID sFGUID) {
        assert (aduArray.length == 2);
        assert (aduArray[0].ahk().equals(SFCharacterCreatorStateConstants.att));
        assert (aduArray[1].ahk().equals(SFCharacterCreatorStateConstants.ats));
        adu adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.atu);
        adu2.aad((Double)aduArray[1].ahj());
        this.apw.put(adu2.ahk(), adu2);
        gez gez2 = (gez)this.MessageDelegator.aap(20738, this.GUID, sFGUID);
        gez2.Color = (SFColorRGBA)aduArray[0].ahj();
        gez2.afnn = 1;
        this.MessageDelegator.abd(gez2);
    }

    private void aab(adu[] aduArray, SFGUID sFGUID) {
        assert (aduArray.length == 2);
        assert (aduArray[0].ahk().equals(SFCharacterCreatorStateConstants.att));
        assert (aduArray[1].ahk().equals(SFCharacterCreatorStateConstants.ats));
        adu adu2 = new adu();
        adu2.aaa(SFCharacterCreatorStateConstants.atv);
        adu2.aad((Double)aduArray[1].ahj());
        this.apw.put(adu2.ahk(), adu2);
        gez gez2 = (gez)this.MessageDelegator.aap(20738, this.GUID, sFGUID);
        gez2.Color = (SFColorRGBA)aduArray[0].ahj();
        gez2.afnn = 2;
        this.MessageDelegator.abd(gez2);
    }

    private void afa() {
        this.apx = 0.5f;
    }

    private void aaa(SFGUID sFGUID, float f) {
        assert (f >= 0.0f && f <= 2.0f) : "Invalue Rotation Value = " + f;
        float f2 = f - this.apx;
        this.apx = f;
        cow cow2 = (cow)this.MessageDelegator.aad(sFGUID);
        SFGUID sFGUID2 = cow2.gqj().getGUID();
        gdb gdb2 = (gdb)this.MessageDelegator.aap(1039, this.GUID, sFGUID2);
        gdb2.afva = 4;
        gdb2.Rotation = new nir(new SFVector3(0.0, (double)f2 * Math.PI * 2.0, 0.0));
        this.MessageDelegator.abc(gdb2);
    }

    private void aaa(String string, int n, SFGUID sFGUID) {
        List list = null;
        Map map2 = null;
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        if (this.apu == 2) {
            list = (List)adq2.aff().get(string);
            map2 = adq2.afy();
        } else {
            list = (List)adq2.afg().get(string);
            map2 = adq2.afz();
        }
        Integer n2 = (Integer)map2.get(string);
        assert (list != null);
        assert (n2 != null);
        if (n >= list.size() ? !aqn : n < 0 && !aqn) {
            throw new AssertionError();
        }
        String string2 = (String)list.get(n);
        if (string2.equals(apk)) {
            Integer n3 = (Integer)map2.get(string);
            if (n3 < 0 || n3 > list.size()) {
                return;
            }
            string2 = (String)list.get(n3);
            int n4 = SFGamelogicInfo.sby().arm(string2);
            if (n4 <= 0) {
                String string3 = "ResourceType < 0 for ResourceName = " + string2;
                assert (false) : string3;
                return;
            }
            this.aaa(n4, sFGUID, false);
            map2.put(string, n);
            return;
        }
        map2.put(string, n);
        string2 = (String)list.get(n);
        int n5 = SFGamelogicInfo.sby().arm(string2);
        if (n5 <= 0) {
            String string4 = "ResourceType < 0 for ResourceName = " + string2;
            assert (false) : string4;
            return;
        }
        this.aaa(n5, sFGUID, true);
    }

    private String aaa(Map map2, Map map3, String string) {
        List list = (List)map2.get(string);
        Integer n = (Integer)map3.get(string);
        assert (list != null);
        assert (n != null);
        int n2 = n;
        assert (n2 >= 0 || n2 < list.size());
        String string2 = (String)list.get(n2);
        assert (string2 != null);
        return string2;
    }

    private void aaa(int n, SFGUID sFGUID, boolean bl) {
        assert (n > 0) : "ResourceType < 0";
        int n2 = 3;
        if (!bl) {
            n2 = 4;
        }
        gew gew2 = (gew)this.MessageDelegator.aap(20737, this.GUID, sFGUID);
        gew2.ResourceType = n;
        gew2.afnn = n2;
        this.MessageDelegator.abd(gew2);
    }

    private void aab(List list, SFGUID sFGUID) {
        for (String string : list) {
            int n = SFGamelogicInfo.sby().arm(string);
            if (n < 0) {
                String string2 = "ResourceType < 0 for ResourceName = " + string;
                assert (false) : string2;
                return;
            }
            this.aaa(n, sFGUID, true);
        }
    }

    private void aab(Map map2, Map map3) {
        for (String string : map2.keySet()) {
            List list = (List)map2.get(string);
            for (String string2 : list) {
                map3.put(string, -1);
            }
        }
        if (map3.isEmpty()) {
            // empty if block
        }
    }

    private void aaa(List list, SFGUID sFGUID) {
        for (String string : list) {
            Object object;
            int n = SFGamelogicInfo.sby().arm(string);
            if (n <= 0) {
                object = "ResourceType < 0 for ResourceName = " + string;
                assert (false) : object;
                return;
            }
            object = (gew)this.MessageDelegator.aap(20737, this.GUID, sFGUID);
            ((gew)object).ResourceType = n;
            ((gew)object).afnn = 1;
            if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ugx)) {
                ((gew)object).afnn = 5;
            }
            this.MessageDelegator.abd((SFMessageBase)object);
        }
    }

    private void aaf(etk etk2) {
        int n = etk2.ksd() >> 8;
        switch (etk2.ksd() & 0xFF) {
            case 4: {
                if (SFDarkfallConfig.sah()) {
                    this.abo(n);
                    return;
                }
                ++this.aqi;
                this.aqj.put(this.aqi, SFCharacterCreatorManager$NameCheckStates.TO_GO_NEXT_SCREEN);
                etf etf2 = (etf)this.MessageDelegator.aap(14343, this.GUID, net.aagg);
                etf2.agaa = this.aqi;
                String string = (String)((adu)this.apw.get(SFCharacterCreatorStateConstants.ato)).ahj();
                String string2 = (String)((adu)this.apw.get(SFCharacterCreatorStateConstants.atp)).ahj();
                etf2.afzy = string;
                etf2.afzz = string2;
                this.MessageDelegator.abc(etf2);
                break;
            }
            case 6: {
                ++this.aqi;
                this.aqj.put(this.aqi, SFCharacterCreatorManager$NameCheckStates.CHECK_NAME_ONLY);
                etf etf3 = (etf)this.MessageDelegator.aap(14343, this.GUID, net.aagg);
                etf3.agaa = this.aqi;
                String string = (String)((adu)this.apw.get(SFCharacterCreatorStateConstants.ato)).ahj();
                String string3 = (String)((adu)this.apw.get(SFCharacterCreatorStateConstants.atp)).ahj();
                etf3.afzy = string;
                etf3.afzz = string3;
                this.MessageDelegator.abc(etf3);
                break;
            }
            case 5: {
                this.abm(n);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void aag(etk etk2) {
        int n = etk2.ksd() >> 8;
        switch (etk2.ksd() & 0xFF) {
            case 4: {
                this.aaa(etk2.kse());
                this.aex();
                break;
            }
            case 5: {
                this.abn(n);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void afb() {
        adu adu2 = new adu();
        String string = this.afc();
        adu2.aaa(SFCharacterCreatorStateConstants.atw);
        adu2.aad(string);
        if (adu2 != null && adu2.ahk().equals(SFCharacterCreatorStateConstants.atw)) {
            this.apw.put(adu2.ahk(), adu2);
        }
    }

    private String afc() {
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        List list = adq2.ago().Bindstones;
        return ((SFCharacterCreatorBindstoneLocation)list.get(0)).getBindstoneName();
    }

    private void aaa(adu[] aduArray) {
        if (aduArray == null) {
            return;
        }
        for (int i = 0; i < aduArray.length; ++i) {
            adu adu2;
            adu adu3 = aduArray[i];
            if (adu3 == null || !(adu3 instanceof adu) || !(adu2 = adu3).ahk().equals(SFCharacterCreatorStateConstants.atw)) continue;
            this.apw.put(adu2.ahk(), adu2);
        }
    }

    private void aan(boolean bl) {
        if (bl) {
            this.aai(3, this.apu);
        }
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        if (this.apu == 2) {
            this.aab(adq2.afh(), new nir(adq2.afn()));
        } else {
            this.aab(adq2.afj(), new nir(adq2.afp()));
        }
    }

    private void afd() {
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        if (this.apu == 2) {
            this.aab(adq2.afi(), new nir(adq2.afo()));
        } else {
            this.aab(adq2.afk(), new nir(adq2.afq()));
        }
    }

    private void abm(int n) {
        Map map2 = null;
        Map map3 = null;
        ArrayList arrayList = ner.rzj();
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        if (this.apu == 2) {
            map2 = adq2.aff();
            map3 = adq2.afy();
        } else {
            map2 = adq2.afg();
            map3 = adq2.afz();
        }
        for (Object object : SFCharacterCreatorStateConstants$Features.values()) {
            String string = object.getName();
            List list = (List)map2.get(string);
            if (list == null) continue;
            this.aaa(list, arrayList, (SFCharacterCreatorStateConstants$Features)((Object)object), (Integer)map3.get(string));
        }
        Object[] objectArray = new Object[arrayList.size() + 1];
        objectArray[0] = new Integer(this.apt);
        int n2 = 1;
        for (Object object : arrayList) {
            objectArray[n2] = object;
            ++n2;
        }
        if (objectArray.length == 1) {
            // empty if block
        }
        this.afd();
        this.aaa(4, n, objectArray);
    }

    private void aaa(List list, List list2, SFCharacterCreatorStateConstants$Features sFCharacterCreatorStateConstants$Features, Integer n) {
        adr adr2 = null;
        if (list != null && !list.isEmpty() && n != null) {
            if (n < 0) {
                n = 0;
            }
            adr2 = new adr();
            adr2.setDisplayName(sFCharacterCreatorStateConstants$Features.getHumanReadableName());
            adr2.abj(sFCharacterCreatorStateConstants$Features.getName());
            adr2.abv(0);
            adr2.abw(0);
            adr2.aby(n);
            adr2.abx(list.size() - 1);
            list2.add(adr2);
        }
    }

    private void abn(int n) {
        Object[] objectArray = new Object[4];
        adu adu2 = (adu)this.apw.get(SFCharacterCreatorStateConstants.ato);
        if (adu2 == null) {
            adu2 = new adu();
            adu2.aaa(SFCharacterCreatorStateConstants.ato);
            adu2.aad(apk);
        }
        objectArray[0] = adu2;
        adu2 = (adu)this.apw.get(SFCharacterCreatorStateConstants.atp);
        if (adu2 == null) {
            adu2 = new adu();
            adu2.aaa(SFCharacterCreatorStateConstants.atp);
            adu2.aad(apk);
        }
        objectArray[1] = adu2;
        objectArray[2] = new Integer(this.apu);
        objectArray[3] = new Integer(this.apt);
        this.aaa(5, n, objectArray);
    }

    private void abo(int n) {
        Object[] objectArray = null;
        adq adq2 = (adq)this.apz.get(SFDarkfallConstants.aal(this.apt));
        SFStartingTownConfig sFStartingTownConfig = adq2.ago();
        assert (sFStartingTownConfig != null) : "StartingTownConfig == null!";
        objectArray = new Object[2];
        objectArray[0] = sFStartingTownConfig;
        adu adu2 = (adu)this.apw.get(SFCharacterCreatorStateConstants.atw);
        Integer n2 = null;
        String string = null;
        if (adu2 != null) {
            string = (String)adu2.ahj();
        }
        if (string != null) {
            for (SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation : sFStartingTownConfig.Bindstones) {
                if (!sFCharacterCreatorBindstoneLocation.getBindstoneName().equals(string)) continue;
                n2 = sFStartingTownConfig.Bindstones.indexOf(sFCharacterCreatorBindstoneLocation);
            }
        } else {
            n2 = new Integer(0);
        }
        if (n2 == null) {
            n2 = new Integer(0);
        }
        objectArray[1] = n2;
        this.aaa(9, n, objectArray);
    }
}

