// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorBindstoneLocation;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorManager$NameCheckStates;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorStateConstants$Features;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterCreatorUtility$SFNameCheckResult;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheet;
import spenefett.gamelogic.darkfall.charactercreator.SFCharacterSheetFeature;
import spenefett.gamelogic.darkfall.charactercreator.SFStartingTownConfig;
import spenefett.gamelogic.framework.object.SFObject$States;
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;
import spenefett.util.jni.SFJNIUtils;

public class ewh
extends esw
implements lct {
    public static final String fEh = "DRESS_CLOTHES";
    public static final String fEi = "DRESS_FEATURES";
    public static final int fEj = Integer.MAX_VALUE;
    public static final String fEk = "";
    public static final String fEl = "zz_charcreator";
    private static final boolean bX = false;
    private static final float fEm = 2.5f;
    private String fEn;
    private SFVector3 ajg = null;
    private jei fEo = null;
    private SFGUID fEp;
    private int cxa = 0;
    private int cxb = 0;
    private final int fEq = 2;
    private Map fEr = kvs.cgz();
    private float fEs = 0.0f;
    private int fEt = 0;
    private Map fEu;
    private lxu fEv;
    private int[] fEw = new int[]{3, 6, 2, 4, 5, 1};
    private int fEx = 0;
    private boolean fEy = false;
    private boolean fEz = false;
    private int fEA = 0;
    private int fEB = 0;
    private boolean fEC = false;
    private int fED = 1;
    private Map fEE = kvs.cgz();
    private boolean fEF = false;
    private final double fEG = 6.0;
    private double fEH;

    public ewh() {
        this.cxa = 1 + new Random().nextInt(6);
        int n2 = this.fEw.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = this.fEw[i2];
            if (n3 != this.cxa) continue;
            this.fEx = i2;
            break;
        }
        dkh.c(0, this.getClass().getSimpleName(), "doTick() : ");
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        SFMessageBase sFMessageBase;
        Object object;
        if (this.CurrentObjectState == SFObject$States.INITIALIZED) {
            this.a(SFObject$States.READY);
        } else if (this.CurrentObjectState == SFObject$States.READY) {
            this.a(SFObject$States.RUNNING);
        }
        if (!this.fEz && this.fEy) {
            ++this.fEB;
            if (this.fEB == 100) {
                this.fEz = true;
                object = SFJNIUtils.getRegistryValue("AutoCreateCharacter");
                if (object != null && ((String)object).equalsIgnoreCase("yes")) {
                    sFMessageBase = (bdg)this.MessageDelegator.a(14341, this.getGUID(), bvd.cZq);
                    sFMessageBase.he(257);
                    this.MessageDelegator.y(sFMessageBase);
                    dkh.c(3, "SFCharacterCreatorManager", "doTick(): Autocreating character");
                }
            }
        }
        if (!this.fEF && this.fEy) {
            if ((double)sFGameTime.TickCount < this.fEH + 6.0) {
                return;
            }
            this.fEF = true;
            this.aJp();
            object = (gcz)this.fEu.get(igs.Cq(this.cxa));
            sFMessageBase = (kod)this.MessageDelegator.a(1805, this.GUID, bvd.cYI);
            ((kod)sFMessageBase).kFl = 2.5f;
            ((kod)sFMessageBase).kFk = ((gcz)object).bbZ();
            this.MessageDelegator.w(sFMessageBase);
        }
    }

    private final void a(SFObject$States sFObject$States) {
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
                this.iy(fEl);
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
        hip.idh = true;
        dqn dqn2 = new dqn();
        this.fEu = null;
        try {
            this.fEu = dqn2.asN();
        }
        catch (kfc kfc2) {
            kfc2.printStackTrace();
            throw new haf(kfc2);
        }
        Object object = (gcz)this.fEu.get(igs.Cq(this.cxa));
        kod kod2 = (kod)this.MessageDelegator.a(1805, this.GUID, bvd.cYI);
        kod2.kFl = 2.5f;
        kod2.kFk = ((gcz)object).bbZ();
        this.MessageDelegator.w(kod2);
        if (hip.ier) {
            object = (kcz)this.MessageDelegator.a(1804, this.GUID, bvd.cYI);
            ((kcz)object).ioR = true;
            ((kcz)object).kkj = false;
            this.MessageDelegator.w((SFMessageBase)object);
        }
        object = (gcz)this.fEu.get(igs.Cq(this.cxa));
        this.ajg = ((gcz)object).bbt();
        this.fEo = new jei(((gcz)object).bbz());
        this.fEp = bvd.jG(this.GUID.getNodeID());
        if (this.CurrentObjectState == SFObject$States.UNINITIALIZED) {
            this.fEn = hip.idZ;
            hip.idZ = "character_creator";
            this.a(SFObject$States.INITIALIZED);
        }
        this.aJn();
        super.initialize();
    }

    private void aJn() {
        int n2;
        int n3;
        int n4;
        jei jei2;
        SFVector3 sFVector3;
        gcz gcz2;
        int n5;
        int n6;
        this.fEv = new lxu(this);
        this.fEv.setGUID(this.MessageDelegator.DT());
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        int n7 = 0;
        int n8 = this.fEw.length;
        for (n6 = 0; n6 < n8; ++n6) {
            n5 = this.fEw[n6];
            gcz2 = (gcz)this.fEu.get(igs.Cq(n5));
            sFVector3 = gcz2.bbt();
            jei2 = new jei(gcz2.bbz());
            arrayList.add(sFVector3);
            arrayList2.add(jei2);
            arrayList3.add(n7);
            ++n7;
        }
        for (n6 = 0; n6 < n8; ++n6) {
            n5 = this.fEw[n6];
            gcz2 = (gcz)this.fEu.get(igs.Cq(n5));
            sFVector3 = gcz2.bbr();
            jei2 = new jei(gcz2.bbx());
            arrayList.add(sFVector3);
            arrayList2.add(jei2);
            arrayList3.add(n7);
            ++n7;
            sFVector3 = gcz2.bbp();
            jei2 = new jei(gcz2.bbv());
            arrayList.add(sFVector3);
            arrayList2.add(jei2);
            arrayList3.add(n7);
            ++n7;
        }
        for (n6 = 0; n6 < n8; ++n6) {
            n5 = this.fEw[n6];
            gcz2 = (gcz)this.fEu.get(igs.Cq(n5));
            sFVector3 = gcz2.bbs();
            jei2 = new jei(gcz2.bby());
            arrayList.add(sFVector3);
            arrayList2.add(jei2);
            arrayList3.add(n7);
            ++n7;
            sFVector3 = gcz2.bbq();
            jei2 = new jei(gcz2.bbw());
            arrayList.add(sFVector3);
            arrayList2.add(jei2);
            arrayList3.add(n7);
            ++n7;
        }
        ArrayList arrayList4 = kvs.cgy();
        ArrayList arrayList5 = kvs.cgy();
        float f2 = 4.0f;
        for (n4 = 0; n4 < n8; ++n4) {
            arrayList4.add(n4);
            if (n4 == n8 - 1) {
                arrayList4.add(0);
                continue;
            }
            arrayList4.add(n4 + 1);
        }
        n4 = n8;
        for (n3 = 0; n3 < n8; ++n3) {
            n2 = n3 + n3 + n4;
            arrayList4.add(n3);
            arrayList4.add(n2);
            arrayList4.add(n3);
            arrayList4.add(n2 + 1);
            arrayList4.add(n2);
            arrayList4.add(n2 + 1);
        }
        n4 = n8 * 3;
        for (n3 = 0; n3 < n8; ++n3) {
            n2 = n8 + n3 + n3;
            int n9 = n3 + n3 + n4;
            arrayList4.add(n2);
            arrayList4.add(n9);
            arrayList4.add(n2 + 1);
            arrayList4.add(n9 + 1);
        }
        for (n3 = 0; n3 < arrayList4.size(); ++n3) {
            arrayList5.add(Float.valueOf(4.0f));
        }
        this.fEv.bu(arrayList3);
        this.fEv.bs(arrayList4);
        this.fEv.bt(arrayList5);
        this.fEv.j(arrayList);
        this.fEv.br(arrayList2);
        this.MessageDelegator.a(this.fEv);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 263: {
                this.a((akj)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(akj akj2) {
        hip.gQ = akj2.cD();
        eov eov2 = (eov)this.MessageDelegator.a(11043, this.GUID, bvd.cXb);
        this.MessageDelegator.w(eov2);
        aif aif2 = (aif)this.MessageDelegator.a(14342, this.GUID, bvd.cXH);
        aif2.dU(3);
        aif2.dT(0);
        aif2.dS(0);
        this.MessageDelegator.w(aif2);
        khi khi2 = (khi)this.MessageDelegator.a(7684, this.GUID, akj2.cC());
        khi2.gW(hip.gQ.getObjectSpaceGUID());
        this.MessageDelegator.w(khi2);
        ebo ebo2 = (ebo)this.MessageDelegator.a(11072, this.GUID, bvd.cVW);
        ebo2.fdC = true;
        this.MessageDelegator.w(ebo2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 3843: {
                this.b((lgw)sFMessageBase);
                break;
            }
            case 14338: {
                this.a((igr)sFMessageBase);
                break;
            }
            case 14341: {
                this.a((bdg)sFMessageBase);
                break;
            }
            case 9475: {
                this.a((khn)sFMessageBase);
                break;
            }
            case 14344: {
                this.a((gam)sFMessageBase);
                break;
            }
            case 2566: {
                this.a((fdi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(fdi fdi2) {
        ebo ebo2 = (ebo)this.MessageDelegator.a(11072, this.GUID, bvd.cVW);
        ebo2.fdC = false;
        this.MessageDelegator.w(ebo2);
    }

    private void a(gam gam2) {
        SFCharacterCreatorManager$NameCheckStates sFCharacterCreatorManager$NameCheckStates = (SFCharacterCreatorManager$NameCheckStates)((Object)this.fEE.remove(gam2.bxN));
        if (sFCharacterCreatorManager$NameCheckStates == null) {
            return;
        }
        if (gam2.aZZ() == SFCharacterCreatorUtility$SFNameCheckResult.NameOK) {
            switch (sFCharacterCreatorManager$NameCheckStates) {
                case TO_GO_NEXT_SCREEN: {
                    this.rM(5);
                    break;
                }
                default: {
                    assert (false) : "Invalid NameCheckState";
                    break;
                }
            }
            return;
        }
        czx czx2 = (czx)this.MessageDelegator.a(14345, this.GUID, bvd.cXH);
        String string = fEk;
        switch (gam2.aZZ()) {
            case AlreadyInUse: {
                string = imk.iWY.h();
                break;
            }
            case ContainsReservedWord: {
                string = imk.iWX.h();
                break;
            }
            case InvalidCharacters: {
                string = imk.iWU.h();
                break;
            }
            case NotLongEnough: {
                string = imk.iWV.h();
                break;
            }
            case ServerError: {
                string = imk.iXa.h();
                break;
            }
            case TooLong: {
                string = imk.iWW.h();
                break;
            }
            case TooManyDigits: {
                string = imk.iWZ.h();
                break;
            }
            default: {
                assert (false) : "Invalid Name Status";
                return;
            }
        }
        czx2.eiW = string;
        this.MessageDelegator.w(czx2);
    }

    private void a(khn khn2) {
        kof kof2 = khn2.caZ();
        if (!(kof2 instanceof igg)) {
            assert (false);
            return;
        }
        this.MessageDelegator.a(kof2);
        igg igg2 = (igg)kof2;
        int n2 = lft.rz(igg2.dX());
        if (n2 < 0) {
            return;
        }
        cs cs2 = new cs();
        cs2.a(igg2);
        SFGUID sFGUID = this.MessageDelegator.DT();
        cs2.setGUID(sFGUID);
        this.MessageDelegator.a(cs2);
        String string = igs.Ct(n2);
        if (string == null) {
            assert (false);
            return;
        }
        gcz gcz2 = (gcz)this.fEu.get(string);
        Map map2 = kvs.cgz();
        if (igs.Cx(n2)) {
            gcz2.r(map2);
            gcz2.hM(cs2.getGUID());
            this.b(gcz2.bbo(), map2);
            this.b((List)gcz2.bbo().get(fEh), sFGUID);
            this.a((List)gcz2.bbo().get(fEi), sFGUID);
            this.a(gcz2.bbo(), gcz2.bbH());
        } else {
            gcz2.q(map2);
            gcz2.hL(cs2.getGUID());
            this.b(gcz2.bbn(), map2);
            this.b((List)gcz2.bbn().get(fEh), sFGUID);
            this.a((List)gcz2.bbn().get(fEi), sFGUID);
            this.a(gcz2.bbn(), gcz2.bbG());
        }
        ++this.fEA;
        if (this.fEA == 12) {
            dkh.c(1, this.getClass().getSimpleName(), "handleObjectAddMessage() : All races Loaded");
            this.fEy = true;
            this.fEH = this.MessageDelegator.yx().TickCount;
        } else if (this.fEA > 12) {
            // empty if block
        }
    }

    private void a(Map map2, Map map3) {
        List list = (List)map2.get(fEi);
        block0: for (String string : list) {
            SFCharacterCreatorStateConstants$Features[] sFCharacterCreatorStateConstants$FeaturesArray = SFCharacterCreatorStateConstants$Features.values();
            for (int i2 = 0; i2 < sFCharacterCreatorStateConstants$FeaturesArray.length; ++i2) {
                int n2;
                SFCharacterCreatorStateConstants$Features sFCharacterCreatorStateConstants$Features = sFCharacterCreatorStateConstants$FeaturesArray[i2];
                List list2 = (List)map2.get(sFCharacterCreatorStateConstants$Features.getName());
                if (list2 == null || list2.isEmpty() || (n2 = list2.indexOf(string)) == -1) continue;
                map3.put(sFCharacterCreatorStateConstants$Features.getName(), n2);
                continue block0;
            }
        }
    }

    private void a(bdg bdg2) {
        this.W(bdg2.JF());
        int n2 = bdg2.getNewState() >> 8;
        switch (n2) {
            case 1: {
                this.b(bdg2);
                break;
            }
            case 2: {
                this.c(bdg2);
                break;
            }
            case 3: {
                this.d(bdg2);
                break;
            }
            case 4: {
                this.e(bdg2);
                return;
            }
            case 5: {
                this.f(bdg2);
                break;
            }
            case 9: {
                this.g(bdg2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void W(Object[] objectArray) {
        if (objectArray == null) {
            return;
        }
        for (int i2 = 0; i2 < objectArray.length; ++i2) {
            Object object = objectArray[i2];
            if (object != null && object instanceof hcb) {
                this.fEr.put(((hcb)object).bod(), object);
                continue;
            }
            if (object != null) continue;
        }
    }

    private void aJo() {
        Object var1_1 = null;
        var1_1 = this.fEr.remove(dyd.eKy);
        var1_1 = this.fEr.remove(dyd.eKz);
        var1_1 = this.fEr.remove(dyd.eKG);
        var1_1 = this.fEr.remove(dyd.eKF);
        var1_1 = this.fEr.remove(dyd.eKE);
    }

    private void b(lgw lgw2) {
        if (this.ajg != null) {
            this.o(this.ajg, this.fEo);
            this.aJq();
        }
    }

    private void aJp() {
        gcz gcz2;
        fuh fuh2 = (fuh)this.MessageDelegator.a(14337, this.GUID, bvd.cXH);
        fuh2.gUn = gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        this.MessageDelegator.w(fuh2);
    }

    private void aJq() {
        if (!hip.bqz() && !hip.bqA()) {
            return;
        }
        SFGUID sFGUID = null;
        for (Map.Entry entry : this.fEu.entrySet()) {
            gcz gcz2 = (gcz)entry.getValue();
            int n2 = igs.nz(gcz2.bbu());
            assert (n2 != 0);
            sFGUID = this.a(n2, 2, gcz2.bbA(), gcz2.bbD());
            gcz2.hJ(sFGUID);
            Map map2 = kvs.cgz();
            gcz2.q(map2);
            map2 = kvs.cgz();
            gcz2.r(map2);
            sFGUID = this.a(n2, 1, gcz2.bbC(), gcz2.bbB());
            gcz2.hK(sFGUID);
        }
    }

    private void aJr() {
        if (!hip.bqz()) {
            return;
        }
        for (Map.Entry entry : this.fEu.entrySet()) {
            gcz gcz2 = (gcz)entry.getValue();
            int n2 = igs.nz(gcz2.bbu());
            assert (n2 != 0);
            SFGUID sFGUID = gcz2.bbE();
            this.MessageDelegator.bv(sFGUID);
            SFGUID sFGUID2 = gcz2.bbF();
            this.MessageDelegator.bv(sFGUID2);
        }
    }

    private SFGUID a(int n2, int n3, SFVector3 sFVector3, SFVector3 sFVector32) {
        int n4 = igs.bD(n2, n3);
        cex cex2 = (cex)hsj.bvJ().pi(n4);
        if (cex2 == null) {
            return null;
        }
        String string = cex2.bv();
        SFGUID sFGUID = this.MessageDelegator.DT();
        iqx iqx2 = (iqx)this.MessageDelegator.a(11521, this.GUID, bvd.cUQ);
        iqx2.aL("xml-files/object/animation/" + string);
        iqx2.aH(sFGUID);
        iqx2.setPosition(new SFVector3(sFVector3));
        iqx2.setRotation(new SFVector3(sFVector32));
        iqx2.kh(this.GUID);
        iqx2.setServerObject(false);
        iqx2.mo(true);
        iqx2.d(SFMeshObjectConstants$MeshTypes.GENERIC_ANIMATED_MESH);
        this.MessageDelegator.w(iqx2);
        return sFGUID;
    }

    private void a(igr igr2) {
        if (igr2.bEx() == 1) {
            hip.idZ = this.fEn;
            this.ajg = null;
            this.aJs();
        } else assert (false);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    private void iy(String string) {
        hao hao2 = (hao)this.MessageDelegator.a(3842, this.GUID, bvd.cZo);
        hao2.kd(string);
        hao2.yz(1);
        hao2.W(true);
        this.MessageDelegator.w(hao2);
    }

    private void o(SFVector3 sFVector3, jei jei2) {
        this.fEv.w(sFVector3, jei2);
    }

    private void aJs() {
        Object object;
        Object object2;
        Object object3;
        if (!this.fEy) {
            return;
        }
        if (this.fEC) {
            return;
        }
        this.fEC = true;
        SFCharacterSheet sFCharacterSheet = new SFCharacterSheet();
        Map map2 = null;
        Map map3 = null;
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        if (this.cxb == 2) {
            map2 = gcz2.bbn();
            map3 = gcz2.bbG();
        } else {
            map2 = gcz2.bbo();
            map3 = gcz2.bbH();
        }
        Integer n2 = new Integer(this.cxa);
        hcb hcb2 = new hcb();
        hcb2.h(dyd.eKA);
        hcb2.ai(n2);
        this.fEr.put(hcb2.bod(), hcb2);
        n2 = new Integer(this.cxb);
        hcb2 = new hcb();
        hcb2.h(dyd.eKB);
        hcb2.ai(n2);
        this.fEr.put(hcb2.bod(), hcb2);
        float f2 = 0.0f;
        hcb2 = (hcb)this.fEr.get(dyd.eKF);
        if (hcb2 != null) {
            f2 = ((Double)hcb2.boc()).floatValue();
        }
        float f3 = 0.0f;
        Object object4 = (hcb)this.fEr.get(dyd.eKE);
        if (object4 != null) {
            f3 = ((Double)((hcb)object4).boc()).floatValue();
        }
        object4 = null;
        Object object5 = (hcb)this.fEr.get(dyd.eKG);
        if (object5 != null) {
            object4 = (String)((hcb)object5).boc();
        } else assert (false) : "Bindstone name is null!";
        object5 = kvs.cgy();
        SFCharacterCreatorStateConstants$Features[] sFCharacterCreatorStateConstants$FeaturesArray = SFCharacterCreatorStateConstants$Features.values();
        for (int i2 = 0; i2 < sFCharacterCreatorStateConstants$FeaturesArray.length; ++i2) {
            object3 = sFCharacterCreatorStateConstants$FeaturesArray[i2];
            object2 = ((SFCharacterCreatorStateConstants$Features)((Object)object3)).getName();
            int n3 = ((SFCharacterCreatorStateConstants$Features)((Object)object3)).getDataType();
            if (map3.get(object2) == null || (Integer)map3.get(object2) == -1 || ((String)(object = this.a(map2, map3, (String)object2))).equals(fEk)) continue;
            hcb hcb3 = new hcb();
            hcb3.h(n3);
            hcb3.ai(object);
            this.fEr.put(hcb3.bod(), hcb3);
            SFCharacterSheetFeature sFCharacterSheetFeature = new SFCharacterSheetFeature();
            sFCharacterSheetFeature.setName((String)object);
            object5.add(sFCharacterSheetFeature);
        }
        hip.idZ = this.fEn;
        this.ajg = null;
        jcl jcl2 = new jcl();
        sFCharacterSheet.setRace(this.cxa);
        sFCharacterSheet.setGender(this.cxb);
        sFCharacterSheet.setFirstName((String)((hcb)this.fEr.get(dyd.eKy)).boc());
        sFCharacterSheet.setLastName((String)((hcb)this.fEr.get(dyd.eKz)).boc());
        sFCharacterSheet.setFeatures((List)object5);
        sFCharacterSheet.setBindstoneName((String)object4);
        sFCharacterSheet.setHairColorValue(f3);
        sFCharacterSheet.setSkinToneValue(f2);
        if (!hip.bqA()) {
            object3 = (evo)this.MessageDelegator.b(262, this.GUID, this.fEp);
            ((evo)object3).ix(jcl.a(sFCharacterSheet));
            this.MessageDelegator.b((SFMiddlewareMessage)object3);
        }
        hip.idh = false;
        this.aJr();
        this.MessageDelegator.bv(this.fEv.getGUID());
        if (hip.bqA()) {
            object3 = (cgk)((guv)this.MessageDelegator).bkz().bu(bvd.cUM);
            assert (object3 != null);
            ((cgk)object3).et(false);
            object2 = (aif)this.MessageDelegator.a(14342, this.GUID, bvd.cXH);
            ((aif)object2).dU(3);
            ((aif)object2).dT(0);
            ((aif)object2).dS(0);
            this.MessageDelegator.w((SFMessageBase)object2);
            ebo ebo2 = (ebo)this.MessageDelegator.a(11072, this.GUID, bvd.cVW);
            ebo2.fdC = true;
            this.MessageDelegator.w(ebo2);
        }
        if (hip.ier) {
            object3 = (kcz)this.MessageDelegator.a(1804, this.GUID, bvd.cYI);
            ((kcz)object3).ioR = true;
            ((kcz)object3).kkj = true;
            this.MessageDelegator.w((SFMessageBase)object3);
        }
        object3 = new fvx();
        object2 = "xml-files/object/environment/" + hip.ikO;
        btu btu2 = new btu();
        btu2.a((String)object2, (fvx)object3);
        if (((fvx)object3).aWP() == 0) {
            dkh.c(4, this.getClass().getSimpleName(), "handeSetEnvironment() : EnvironmentFile not found: " + (String)object2);
            assert (false) : "Environment does not exist";
            return;
        }
        if (hip.ier) {
            object = (kod)this.MessageDelegator.a(1805, this.GUID, bvd.cYI);
            ((kod)object).kFk = object3;
            ((kod)object).kFl = 2.5f;
            this.MessageDelegator.w((SFMessageBase)object);
        }
    }

    private void a(int n2, int n3, Object[] objectArray) {
        cvs cvs2 = (cvs)this.MessageDelegator.a(14339, this.GUID, bvd.cXH);
        cvs2.dT(n2);
        cvs2.my(n3);
        cvs2.B(objectArray);
        this.MessageDelegator.w(cvs2);
        this.fEt = n2;
    }

    private void aO(int n2, int n3) {
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        aif aif2 = (aif)this.MessageDelegator.a(14342, this.GUID, bvd.cXH);
        aif2.dU(1);
        aif2.dT(n2);
        aif2.dS(n3);
        aif2.a(gcz2);
        this.MessageDelegator.w(aif2);
    }

    private void aP(int n2, int n3) {
        aif aif2 = (aif)this.MessageDelegator.a(14342, this.GUID, bvd.cXH);
        aif2.dU(2);
        aif2.dT(n2);
        aif2.dV(n3);
        this.MessageDelegator.w(aif2);
    }

    public void aJt() {
        aif aif2 = (aif)this.MessageDelegator.a(14342, this.GUID, bvd.cXH);
        aif2.dU(5);
        aif2.dT(this.fEt);
        this.MessageDelegator.w(aif2);
    }

    private void b(bdg bdg2) {
        hcb hcb2;
        int n2 = bdg2.getNewState() >> 8;
        if (n2 != 1) {
            assert (false);
            return;
        }
        jvn jvn2 = new jvn();
        if (this.cxa == 0) {
            this.cxa = 3;
        }
        if (this.cxb == 0) {
            this.cxb = 1;
        }
        String string = null;
        String string2 = null;
        hcb hcb3 = (hcb)this.fEr.get(dyd.eKy);
        if (hcb3 != null) {
            string = (String)hcb3.boc();
        }
        if ((hcb3 = (hcb)this.fEr.get(dyd.eKz)) != null) {
            string2 = (String)hcb3.boc();
        }
        if (string == null || string.isEmpty()) {
            hcb2 = new hcb();
            hcb2.h(dyd.eKy);
            hcb2.ai(jvn2.aa(igs.Cq(this.cxa), igs.Cy(this.cxb)));
            this.fEr.put(dyd.eKy, hcb2);
        }
        if (string2 == null || string2.isEmpty()) {
            hcb2 = new hcb();
            hcb2.h(dyd.eKz);
            hcb2.ai("QuickStart");
            this.fEr.put(dyd.eKz, hcb2);
        }
        hcb2 = new hcb();
        hcb2.h(dyd.eKG);
        hcb2.ai("DFLauncherBindstone");
        this.fEr.put(dyd.eKG, hcb2);
        this.aJs();
    }

    private void c(bdg bdg2) {
        int n2;
        if (this.cxa == 0) {
            this.cxa = 3;
        }
        if ((n2 = bdg2.getNewState() >> 8) != 2) {
            assert (false);
            return;
        }
        this.fEv.px(true);
        switch (bdg2.getNewState() & 0xFF) {
            case 4: {
                if (this.cxa == 0) {
                    return;
                }
                if (this.cxb == 0) {
                    this.cxb = 1;
                }
                this.a(3, 2, new Integer[]{this.cxb, this.cxa});
                gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
                if (this.cxb == 2) {
                    this.o(gcz2.bbp(), new jei(gcz2.bbv()));
                    break;
                }
                this.o(gcz2.bbr(), new jei(gcz2.bbx()));
                break;
            }
            case 5: {
                assert (false);
                break;
            }
            case 3: {
                if (this.fEx < this.fEw.length - 1) {
                    ++this.fEx;
                    this.cxa = this.fEw[this.fEx];
                } else {
                    this.fEx = 0;
                    this.cxa = this.fEw[this.fEx];
                }
                this.aO(n2, this.cxa);
                gcz gcz3 = (gcz)this.fEu.get(igs.Cq(this.cxa));
                this.o(gcz3.bbt(), new jei(gcz3.bbz()));
                if (hip.ier) {
                    kod kod2 = (kod)this.MessageDelegator.a(1805, this.GUID, bvd.cYI);
                    kod2.kFl = 2.5f;
                    kod2.kFk = gcz3.bbZ();
                    this.MessageDelegator.w(kod2);
                }
                this.aJo();
                break;
            }
            case 2: {
                if (this.fEx > 0) {
                    --this.fEx;
                    this.cxa = this.fEw[this.fEx];
                } else {
                    this.fEx = this.fEw.length - 1;
                    this.cxa = this.fEw[this.fEx];
                }
                this.aO(n2, this.cxa);
                gcz gcz4 = (gcz)this.fEu.get(igs.Cq(this.cxa));
                this.o(gcz4.bbt(), new jei(gcz4.bbz()));
                if (hip.ier) {
                    kod kod3 = (kod)this.MessageDelegator.a(1805, this.GUID, bvd.cYI);
                    kod3.kFl = 2.5f;
                    kod3.kFk = gcz4.bbZ();
                    this.MessageDelegator.w(kod3);
                }
                this.aJo();
                break;
            }
            default: {
                assert (false);
                gcz gcz5 = (gcz)this.fEu.get(igs.Cq(this.cxa));
                this.o(gcz5.bbt(), new jei(gcz5.bbz()));
            }
        }
    }

    public SFVector3 aJu() {
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        return gcz2.bbt();
    }

    private void d(bdg bdg2) {
        int n2 = bdg2.getNewState() >> 8;
        if (n2 != 3) {
            assert (false);
            return;
        }
        switch (bdg2.getNewState() & 0xFF) {
            case 4: {
                this.aJv();
                this.rK(3);
                break;
            }
            case 5: {
                this.aJv();
                gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
                this.o(gcz2.bbt(), new jei(gcz2.bbz()));
                this.a(2, 3, new Object[]{this.fEu.get(igs.Cq(this.cxa))});
                break;
            }
            case 3: {
                this.cxb = this.cxb < 2 ? ++this.cxb : 1;
                this.hI(true);
                this.aP(n2, this.cxb);
                this.aJo();
                break;
            }
            case 2: {
                this.cxb = this.cxb > 1 ? --this.cxb : 2;
                this.hI(true);
                this.aP(n2, this.cxb);
                this.aJo();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void e(bdg bdg2) {
        SFGUID sFGUID = null;
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        sFGUID = this.cxb == 2 ? gcz2.bbU() : gcz2.bbV();
        int n2 = bdg2.getNewState() >> 8;
        if (n2 != 4) {
            assert (false);
            return;
        }
        switch (bdg2.getNewState() & 0xFF) {
            case 4: {
                this.rL(n2);
                break;
            }
            case 5: {
                this.aJv();
                this.hI(false);
                this.a(3, 4, new Integer[]{this.cxb, this.cxa});
                break;
            }
            case 26: {
                hcb[] hcbArray = bdg2.JF();
                int n3 = 0;
                String string = null;
                if (hcbArray != null && hcbArray[0] != null) {
                    n3 = hcbArray[0].bod();
                    string = (String)hcbArray[0].boc();
                } else assert (false);
                this.a(string, n3, sFGUID);
                break;
            }
            case 27: {
                hcb[] hcbArray = bdg2.JF();
                if (hcbArray != null && hcbArray[0] != null) {
                    float f2 = ((Float)hcbArray[0].boc()).floatValue();
                    this.d(sFGUID, f2);
                    break;
                }
                assert (false);
                break;
            }
            case 30: {
                this.a(bdg2.JF(), sFGUID);
                break;
            }
            case 29: {
                this.b(bdg2.JF(), sFGUID);
                break;
            }
        }
    }

    private void a(hcb[] hcbArray, SFGUID sFGUID) {
        assert (hcbArray.length == 2);
        assert (hcbArray[0].bod().equals(dyd.eKD));
        assert (hcbArray[1].bod().equals(dyd.eKC));
        hcb hcb2 = new hcb();
        hcb2.h(dyd.eKE);
        hcb2.ai((Double)hcbArray[1].boc());
        this.fEr.put(hcb2.bod(), hcb2);
        hwk hwk2 = (hwk)this.MessageDelegator.a(20738, this.GUID, sFGUID);
        hwk2.Color = (SFColorRGBA)hcbArray[0].boc();
        hwk2.RV = 1;
        this.MessageDelegator.w(hwk2);
    }

    private void b(hcb[] hcbArray, SFGUID sFGUID) {
        assert (hcbArray.length == 2);
        assert (hcbArray[0].bod().equals(dyd.eKD));
        assert (hcbArray[1].bod().equals(dyd.eKC));
        hcb hcb2 = new hcb();
        hcb2.h(dyd.eKF);
        hcb2.ai((Double)hcbArray[1].boc());
        this.fEr.put(hcb2.bod(), hcb2);
        hwk hwk2 = (hwk)this.MessageDelegator.a(20738, this.GUID, sFGUID);
        hwk2.Color = (SFColorRGBA)hcbArray[0].boc();
        hwk2.RV = 2;
        this.MessageDelegator.w(hwk2);
    }

    private void aJv() {
        this.fEs = 0.5f;
    }

    private void d(SFGUID sFGUID, float f2) {
        assert (f2 >= 0.0f && f2 <= 2.0f) : "Invalue Rotation Value = " + f2;
        float f3 = f2 - this.fEs;
        this.fEs = f2;
        cs cs2 = (cs)this.MessageDelegator.br(sFGUID);
        SFGUID sFGUID2 = cs2.bq().getGUID();
        bmi bmi2 = (bmi)this.MessageDelegator.a(1039, this.GUID, sFGUID2);
        bmi2.aDQ = 4;
        bmi2.Rotation = new jei(new SFVector3(0.0, (double)f3 * Math.PI * 2.0, 0.0));
        this.MessageDelegator.d(bmi2);
    }

    private void a(String string, int n2, SFGUID sFGUID) {
        List list = null;
        Map map2 = null;
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        if (this.cxb == 2) {
            list = (List)gcz2.bbn().get(string);
            map2 = gcz2.bbG();
        } else {
            list = (List)gcz2.bbo().get(string);
            map2 = gcz2.bbH();
        }
        Integer n3 = (Integer)map2.get(string);
        assert (list != null);
        assert (n3 != null);
        if (n2 >= list.size() ? !s : n2 < 0 && !s) {
            throw new AssertionError();
        }
        String string2 = (String)list.get(n2);
        if (string2.equals(fEk)) {
            Integer n4 = (Integer)map2.get(string);
            if (n4 < 0 || n4 > list.size()) {
                return;
            }
            string2 = (String)list.get(n4);
            int n5 = hsj.bvJ().getType(string2);
            if (n5 <= 0) {
                String string3 = "ResourceType < 0 for ResourceName = " + string2;
                assert (false) : string3;
                return;
            }
            this.b(n5, sFGUID, false);
            map2.put(string, n2);
            return;
        }
        map2.put(string, n2);
        string2 = (String)list.get(n2);
        int n6 = hsj.bvJ().getType(string2);
        if (n6 <= 0) {
            String string4 = "ResourceType < 0 for ResourceName = " + string2;
            assert (false) : string4;
            return;
        }
        this.b(n6, sFGUID, true);
    }

    private String a(Map map2, Map map3, String string) {
        List list = (List)map2.get(string);
        Integer n2 = (Integer)map3.get(string);
        assert (list != null);
        assert (n2 != null);
        int n3 = n2;
        assert (n3 >= 0 || n3 < list.size());
        String string2 = (String)list.get(n3);
        assert (string2 != null);
        return string2;
    }

    private void b(int n2, SFGUID sFGUID, boolean bl2) {
        assert (n2 > 0) : "ResourceType < 0";
        int n3 = 3;
        if (!bl2) {
            n3 = 4;
        }
        jyo jyo2 = (jyo)this.MessageDelegator.a(20737, this.GUID, sFGUID);
        jyo2.ResourceType = n2;
        jyo2.RV = n3;
        this.MessageDelegator.w(jyo2);
    }

    private void a(List list, SFGUID sFGUID) {
        for (String string : list) {
            int n2 = hsj.bvJ().getType(string);
            if (n2 < 0) {
                String string2 = "ResourceType < 0 for ResourceName = " + string;
                assert (false) : string2;
                return;
            }
            this.b(n2, sFGUID, true);
        }
    }

    private void b(Map map2, Map map3) {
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

    private void b(List list, SFGUID sFGUID) {
        for (String string : list) {
            Object object;
            int n2 = hsj.bvJ().getType(string);
            if (n2 <= 0) {
                object = "ResourceType < 0 for ResourceName = " + string;
                assert (false) : object;
                return;
            }
            object = (jyo)this.MessageDelegator.a(20737, this.GUID, sFGUID);
            ((jyo)object).ResourceType = n2;
            ((jyo)object).RV = 1;
            this.MessageDelegator.w((SFMessageBase)object);
        }
    }

    private void f(bdg bdg2) {
        int n2 = bdg2.getNewState() >> 8;
        switch (bdg2.getNewState() & 0xFF) {
            case 4: {
                if (hip.bqA()) {
                    this.rM(n2);
                    return;
                }
                ++this.fED;
                this.fEE.put(this.fED, SFCharacterCreatorManager$NameCheckStates.TO_GO_NEXT_SCREEN);
                dib dib2 = (dib)this.MessageDelegator.a(14343, this.GUID, bvd.cWf);
                dib2.bxN = this.fED;
                String string = (String)((hcb)this.fEr.get(dyd.eKy)).boc();
                String string2 = (String)((hcb)this.fEr.get(dyd.eKz)).boc();
                dib2.esh = string;
                dib2.esi = string2;
                this.MessageDelegator.d(dib2);
                break;
            }
            case 5: {
                this.rK(n2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void g(bdg bdg2) {
        int n2 = bdg2.getNewState() >> 8;
        switch (bdg2.getNewState() & 0xFF) {
            case 4: {
                this.b(bdg2.JF());
                this.aJs();
                break;
            }
            case 5: {
                this.rL(n2);
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
    }

    private void b(hcb[] hcbArray) {
        if (hcbArray == null) {
            return;
        }
        for (int i2 = 0; i2 < hcbArray.length; ++i2) {
            hcb hcb2;
            hcb hcb3 = hcbArray[i2];
            if (hcb3 == null || !(hcb3 instanceof hcb) || !(hcb2 = hcb3).bod().equals(dyd.eKG)) continue;
            this.fEr.put(hcb2.bod(), hcb2);
        }
    }

    private void hI(boolean bl2) {
        if (bl2) {
            this.aP(3, this.cxb);
        }
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        if (this.cxb == 2) {
            this.o(gcz2.bbp(), new jei(gcz2.bbv()));
        } else {
            this.o(gcz2.bbr(), new jei(gcz2.bbx()));
        }
    }

    private void aJw() {
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        if (this.cxb == 2) {
            this.o(gcz2.bbq(), new jei(gcz2.bbw()));
        } else {
            this.o(gcz2.bbs(), new jei(gcz2.bby()));
        }
    }

    private void rK(int n2) {
        Map map2 = null;
        Map map3 = null;
        ArrayList arrayList = kvs.cgy();
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        if (this.cxb == 2) {
            map2 = gcz2.bbn();
            map3 = gcz2.bbG();
        } else {
            map2 = gcz2.bbo();
            map3 = gcz2.bbH();
        }
        for (Object object : SFCharacterCreatorStateConstants$Features.values()) {
            String string = object.getName();
            List list = (List)map2.get(string);
            if (list == null) continue;
            this.a(list, arrayList, (SFCharacterCreatorStateConstants$Features)((Object)object), (Integer)map3.get(string));
        }
        Object[] objectArray = new Object[arrayList.size() + 1];
        objectArray[0] = new Integer(this.cxa);
        int n3 = 1;
        for (Object object : arrayList) {
            objectArray[n3] = object;
            ++n3;
        }
        if (objectArray.length == 1) {
            // empty if block
        }
        this.aJw();
        this.a(4, n2, objectArray);
    }

    private void a(List list, List list2, SFCharacterCreatorStateConstants$Features sFCharacterCreatorStateConstants$Features, Integer n2) {
        ach ach2 = null;
        if (list != null && !list.isEmpty() && n2 != null) {
            if (n2 < 0) {
                n2 = 0;
            }
            ach2 = new ach();
            ach2.setDisplayName(sFCharacterCreatorStateConstants$Features.getHumanReadableName());
            ach2.bs(sFCharacterCreatorStateConstants$Features.getName());
            ach2.cX(0);
            ach2.cY(0);
            ach2.da(n2);
            ach2.cZ(list.size() - 1);
            list2.add(ach2);
        }
    }

    private void rL(int n2) {
        Object[] objectArray = new Object[4];
        hcb hcb2 = (hcb)this.fEr.get(dyd.eKy);
        if (hcb2 == null) {
            hcb2 = new hcb();
            hcb2.h(dyd.eKy);
            hcb2.ai(fEk);
        }
        objectArray[0] = hcb2;
        hcb2 = (hcb)this.fEr.get(dyd.eKz);
        if (hcb2 == null) {
            hcb2 = new hcb();
            hcb2.h(dyd.eKz);
            hcb2.ai(fEk);
        }
        objectArray[1] = hcb2;
        objectArray[2] = new Integer(this.cxb);
        objectArray[3] = new Integer(this.cxa);
        this.a(5, n2, objectArray);
    }

    private void rM(int n2) {
        Object[] objectArray = null;
        gcz gcz2 = (gcz)this.fEu.get(igs.Cq(this.cxa));
        SFStartingTownConfig sFStartingTownConfig = gcz2.bbW();
        assert (sFStartingTownConfig != null) : "StartingTownConfig == null!";
        objectArray = new Object[2];
        objectArray[0] = sFStartingTownConfig;
        hcb hcb2 = (hcb)this.fEr.get(dyd.eKG);
        Integer n3 = null;
        String string = null;
        if (hcb2 != null) {
            string = (String)hcb2.boc();
        }
        if (string != null) {
            for (SFCharacterCreatorBindstoneLocation sFCharacterCreatorBindstoneLocation : sFStartingTownConfig.Bindstones) {
                if (!sFCharacterCreatorBindstoneLocation.getBindstoneName().equals(string)) continue;
                n3 = sFStartingTownConfig.Bindstones.indexOf(sFCharacterCreatorBindstoneLocation);
            }
        } else {
            int n4 = sFStartingTownConfig.Bindstones.size();
            int n5 = new Random().nextInt(n4);
            n3 = new Integer(n5);
        }
        assert (n3 != null);
        objectArray[1] = n3;
        this.a(9, n2, objectArray);
    }
}

