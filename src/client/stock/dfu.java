// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.UpdateOptions;
import java.lang.invoke.CallSite;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.bson.Document;
import org.bson.conversions.Bson;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.sensor.SFSensorConstants$SensorTypes;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$BankTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;
import spenefett.util.persistencenosql.SFMongoDB;

public class dfu
extends dfs {
    private boolean vpx = false;
    private boolean vpy = false;
    private SFGUID esz = null;
    private SFGUID vpz = null;
    private SFGUID vqa = null;
    private SFGUID dhk = null;
    private static final long vqb = 0x800000000000L;
    private static final long vqc = 0x100000000L;
    private static final long vqd = 0x200000000L;
    private static final long vqe = 140720308486144L;

    public dfu(int n) {
        super(n, true);
    }

    public boolean afg(SFVector3 sFVector3) {
        if (this.vpu == null || sFVector3 == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "isTooFarAway() BankPosition=" + String.valueOf(this.vpu) + " Position=" + String.valueOf(sFVector3));
            assert (false);
            return true;
        }
        float f = Math.abs(this.vpu.distanceLength(sFVector3));
        float f2 = 6.5f;
        dmn dmn2 = null;
        dmn2 = (dmn)SFGamelogicInfo.seg().get(SFResourceConstants.utj);
        if (dmn2 != null) {
            f2 = dmn2.xov;
        }
        return f > f2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4865: {
                this.aaa((gjz)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            case 9989: {
                this.aaa((gud)sFMessageBase);
                break;
            }
            case 9990: {
                this.aaa((gub)sFMessageBase);
                break;
            }
            case 13851: {
                this.aaa((fdj)sFMessageBase);
                break;
            }
            case 13892: {
                this.aaa((eyo)sFMessageBase);
                break;
            }
            case 25864: {
                this.iki().receiveMessage(sFMessageBase);
                break;
            }
            case 514: {
                this.aaa((goz)sFMessageBase);
                break;
            }
            case 518: {
                this.aaa((gpf)sFMessageBase);
                break;
            }
            case 520: {
                this.aaa((gph)sFMessageBase);
                break;
            }
            case 33537: {
                this.aaa((fzs)sFMessageBase);
                break;
            }
            case 33540: {
                this.aaa((fzp)sFMessageBase);
                break;
            }
            case 33544: {
                this.aab((fzm)sFMessageBase);
                break;
            }
            case 33545: {
                this.aaa((fze)sFMessageBase);
                break;
            }
            case 33547: {
                this.aaa((fzg)sFMessageBase);
                break;
            }
            case 33549: {
                this.aaa((fzu)sFMessageBase);
                break;
            }
            case 33551: {
                this.aaa((fzk)sFMessageBase);
                break;
            }
            case 33542: {
                this.aaa((fzi)sFMessageBase);
                break;
            }
            case 36865: {
                this.aaa((qhf)sFMessageBase);
                break;
            }
            case 8017: {
                this.aaa((qhc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void ceg() {
        assert (this.vsf == SFSessionHandler$States.SESSION_STARTED);
        this.iis();
    }

    private void iis() {
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        if (this.vpx) {
            this.bah(this.odh);
        }
        if (this.vpy) {
            this.bah(this.ikl());
        }
        if (this.vpt.isDynamicBank() && this.vpt.isRequireAccessCheck() && this.vpt.isClanBank()) {
            this.iiv();
        }
        if (this.vqa != null && this.dhk != null) {
            this.iiu();
        }
        this.vpt = null;
        this.odh = null;
        this.vpu = null;
        this.esz = null;
        this.vpz = null;
        this.vqa = null;
        this.dhk = null;
        this.ikp();
    }

    private void aaa(eyo eyo2) {
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleClanBankAccessRemoveMessage() Bank session is already stopped.");
            return;
        }
        this.iis();
    }

    private void aaa(fdj fdj2) {
        assert (this.odh == null);
        assert (this.esz != null);
        if (fdj2.agti == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleClanVaultSessionResponse() ClanVaultGUID is null.");
            this.vpt = null;
            this.odh = null;
            this.vpu = null;
            this.esz = null;
            this.ikp();
            return;
        }
        this.odh = fdj2.agti;
        this.aat(this.ikj().getNodeID(), this.ikm());
    }

    private void aaa(gjz gjz2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        this.vpt = SFSessionConstants$BankTypes.getBankType(gjz2.ajgc);
        if (this.vpt == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankTypeOrdinal is invalid.");
            return;
        }
        if (gjz2.vpu == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankPosition is null.");
            return;
        }
        if (this.vpt.isClanBank() || this.vpt.isClanBank2() || this.vpt.isClanBank3() || this.vpt.isClanBank4() || this.vpt.isClanBank5()) {
            if (gjz2.esz == null) {
                nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() ClanGUID is null.");
                return;
            }
            if (this.vpt.isDynamicBank() && gjz2.vpz == null) {
                nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankAccessManagerGUID is null.");
                return;
            }
        } else if (this.vpt.isPersonalBank()) {
            if (gjz2.odh == null) {
                nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankGUID is null.");
                return;
            }
        } else {
            if (gjz2.odh == null) {
                nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankGUID is null.");
                return;
            }
            if (gjz2.vpz == null) {
                nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() BankAccessManagerGUID is null.");
                return;
            }
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        if (nju.cjmg && !nju.cyjy && !this.vpt.isPersonalBank()) {
            nhv.aav(3, "SFBankSessionHandlerServer", "handleSessionBeginBankMessage() persisted container (" + String.valueOf((Object)this.vpt) + ") refused on this instance (InstancePersistItems is off): bank " + String.valueOf(gjz2.odh) + " clan " + String.valueOf(gjz2.esz));
            aiq aiq2 = this.ael();
            if (aiq2 != null) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ACCESS_DENIED);
            }
            this.vpt = null;
            this.odh = null;
            this.vpu = null;
            this.esz = null;
            this.ikp();
            return;
        }
        if (this.vpt.isClanBank() || this.vpt.isClanBank2() || this.vpt.isClanBank3() || this.vpt.isClanBank4() || this.vpt.isClanBank5()) {
            this.odh = null;
            this.vpu = new SFVector3(gjz2.vpu);
            this.esz = gjz2.esz;
            this.vpz = gjz2.vpz;
            int n = 0;
            if (this.vpt.isClanBank()) {
                n = 0;
            } else if (this.vpt.isClanBank2()) {
                n = 1;
            } else if (this.vpt.isClanBank3()) {
                n = 2;
            } else if (this.vpt.isClanBank4()) {
                n = 3;
            } else if (this.vpt.isClanBank5()) {
                n = 4;
            }
            this.bvu(n);
        } else if (this.vpt.isPersonalBank()) {
            this.odh = gjz2.odh;
            this.vpu = new SFVector3(gjz2.vpu);
            this.esz = null;
            this.vpz = null;
            this.aat(this.ikj().getNodeID(), this.ikm());
        } else {
            this.odh = gjz2.odh;
            this.vpu = new SFVector3(gjz2.vpu);
            this.esz = null;
            this.vpz = gjz2.vpz;
            this.vqa = gjz2.vqa;
            this.aat(this.ikj().getNodeID(), this.ikm());
            if (this.vpt.isShipStrongBoxBank()) {
                this.iit();
            }
        }
    }

    private void iit() {
        if (this.vqa == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "sendSensorCreateRequest() BankMeshObjectGUID == NULL");
            assert (false);
            return;
        }
        if (!this.vpt.isShipStrongBoxBank()) {
            nhv.aav(5, "SFBankSessionHandlerServer", "sendSensorCreateRequest() wrong bank type");
            assert (false);
            return;
        }
        goy goy2 = (goy)this.MessageDelegator.aap(513, this.GUID, this.vqa.getOSGUID());
        goy2.ajnd = SFSensorConstants$SensorTypes.POSITION_SENSOR.ordinal();
        goy2.vpn = this.vqa;
        this.MessageDelegator.abd(goy2);
    }

    private void aaa(goz goz2) {
        if (this.dhk != null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() There is already a sensor attached.");
            assert (false);
            return;
        }
        if (!this.vpt.isShipStrongBoxBank()) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() wrong bank type");
            assert (false);
            return;
        }
        if (goz2.ajnd < 0) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() SensorType is invalid.");
            assert (false);
            return;
        }
        if (goz2.vpn == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() ObjectToSenseGUID is null.");
            assert (false);
            return;
        }
        if (goz2.dhk == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorCreateResponse() SensorGUID is null.");
            assert (false);
            return;
        }
        this.dhk = goz2.dhk;
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            this.iiu();
            this.dhk = null;
        }
    }

    private void iiu() {
        if (this.dhk == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "sendSensorRemoveRequest() SensorGUID == NULL.");
            assert (false);
            return;
        }
        if (!this.vpt.isShipStrongBoxBank()) {
            nhv.aav(5, "SFBankSessionHandlerServer", "sendSensorRemoveRequest() wrong bank type");
            assert (false);
            return;
        }
        gpl gpl2 = (gpl)this.MessageDelegator.aap(515, this.GUID, this.dhk);
        gpl2.ajnu = false;
        this.MessageDelegator.abd(gpl2);
    }

    private void aaa(gpf gpf2) {
        if (!this.vpt.isShipStrongBoxBank()) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorObjectPositionTriggeredMessage() wrong bank type");
            assert (false);
            return;
        }
        if (gpf2.Position == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorObjectPositionTriggeredMessage() Position is null.");
            return;
        }
        this.vpu = gpf2.Position;
    }

    private void aaa(gph gph2) {
        if (!this.vpt.isShipStrongBoxBank()) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() wrong bank type");
            assert (false);
            return;
        }
        if (this.dhk == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() SensorGUID is null.");
            return;
        }
        if (!this.dhk.equals(gph2.aej())) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() SensorGUID=" + String.valueOf(this.dhk));
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSensorObjectToSenseRemovedMessage() Message.FromGUID=" + String.valueOf(gph2.aej()));
            return;
        }
    }

    private void aaa(gkp gkp2) {
        SFGUID sFGUID = this.ikl();
        if (!gkp2.aej().equals(sFGUID) && !gkp2.aej().equals(this.odh)) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionEndRequest() Message received from unknown object: " + String.valueOf(gkp2.aej()));
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionEndRequest() ClientSessionHandlerGUID=" + String.valueOf(sFGUID));
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionEndRequest() BankGUID=" + String.valueOf(this.odh));
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleSessionEndRequest() Bank session is already stopped.");
            return;
        }
        this.iis();
    }

    private void aaa(gub gub2) {
        if (this.odh == null) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleStorageObjectAwaitingRemovalMessage() BankGUID is null.");
            return;
        }
        if (!this.odh.equals(gub2.aej())) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleStorageObjectAwaitingRemovalMessage() BankGUID=" + String.valueOf(this.odh) + " Message.FromGUID=" + String.valueOf(gub2.aej()));
            return;
        }
        this.iis();
    }

    private void aaa(gud gud2) {
        assert (this.vpt != null);
        assert (this.odh != null);
        assert (this.vpu != null);
        if (this.vpt.isShipStrongBoxBank()) assert (this.vqa != null);
        assert (!this.vpy);
        if (!gud2.airk) {
            nhv.aav(5, "SFBankSessionHandlerServer", "handleStorageSessionCreateResponse() StorageSession could not be created.");
            this.iis();
            return;
        }
        this.vpy = true;
        gjz gjz2 = (gjz)this.MessageDelegator.aap(4865, this.GUID, this.ikj());
        gjz2.hjo = this.vsd;
        gjz2.ajgc = this.vpt.ordinal();
        gjz2.odh = this.odh;
        gjz2.vpu = this.vpu;
        this.MessageDelegator.abd(gjz2);
    }

    private void iiv() {
        assert (this.vpt != null);
        assert (this.vpt.isClanBank());
        assert (this.vpz != null);
        eyo eyo2 = (eyo)this.MessageDelegator.aap(13892, this.GUID, this.vpz);
        eyo2.dgh = this.ikm();
        this.MessageDelegator.abd(eyo2);
    }

    private void bvu(int n) {
        assert (this.odh == null);
        assert (this.esz != null);
        if (this.ikm() == null) {
            this.vpt = null;
            this.odh = null;
            this.vpu = null;
            this.esz = null;
            this.ikp();
            return;
        }
        fdi fdi2 = (fdi)this.MessageDelegator.aap(13850, this.GUID, this.esz);
        fdi2.dbz = this.ikm();
        fdi2.agth = n;
        this.MessageDelegator.abd(fdi2);
    }

    private void bah(SFGUID sFGUID) {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        assert (sFGUID != null);
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, sFGUID);
        this.MessageDelegator.abd(gko2);
    }

    private void aat(int n, SFGUID sFGUID) {
        assert (this.odh != null);
        assert (n > 0);
        assert (sFGUID != null);
        guc guc2 = (guc)this.MessageDelegator.aap(9988, this.GUID, this.odh);
        guc2.dcl = n;
        guc2.dgh = sFGUID;
        this.MessageDelegator.abd(guc2);
        this.vpx = true;
    }

    private aiq ael() {
        return ((cux)this.iki().gpr()).bes();
    }

    private SFSessionObjectPlayer bxz() {
        return ((cux)this.iki().gpr()).hgs();
    }

    public static String aah(aiq aiq2) {
        return amf.aad(aiq2);
    }

    public static Document aai(aiq aiq2) {
        String string = dfu.aah(aiq2);
        if (string == null) {
            return null;
        }
        try {
            MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_loadouts");
            return (Document)mongoCollection.find((Bson)new Document("_id", (Object)string)).first();
        }
        catch (Exception exception) {
            nhv.aav(5, "SFBankSessionHandlerServer", "getLoadoutMongoDocument() Failed: " + exception.getMessage());
            return null;
        }
    }

    private static Integer aaa(List list, int n, Integer n2) {
        if (list == null || n < 0 || n >= list.size()) {
            return n2;
        }
        Object e = list.get(n);
        return e instanceof Number ? ((Number)e).intValue() : n2.intValue();
    }

    private static Float aaa(List list, int n, Float f) {
        if (list == null || n < 0 || n >= list.size()) {
            return f;
        }
        Object e = list.get(n);
        return Float.valueOf(e instanceof Number ? ((Number)e).floatValue() : f.floatValue());
    }

    public static cer aao(Document document) {
        Object object;
        Object object2;
        Object object3;
        if (document == null) {
            return null;
        }
        cer cer2 = new cer();
        List list = (List)document.get((Object)"resource_types");
        List list2 = (List)document.get((Object)"quantities");
        List list3 = (List)document.get((Object)"material_variants");
        List list4 = (List)document.get((Object)"enchant_type_filters");
        List list5 = (List)document.get((Object)"min_enchant_levels");
        List list6 = (List)document.get((Object)"max_enchant_levels");
        List list7 = (List)document.get((Object)"enchant_type_filters_2");
        List list8 = (List)document.get((Object)"min_enchant_levels_2");
        List list9 = (List)document.get((Object)"max_enchant_levels_2");
        List list10 = (List)document.get((Object)"min_durability_percents");
        List list11 = (List)document.get((Object)"max_durability_percents");
        int n = list != null && list2 != null ? Math.min(list.size(), list2.size()) : 0;
        for (int i = 0; i < n; ++i) {
            object3 = dfu.aaa(list, i, null);
            object2 = dfu.aaa(list2, i, null);
            if (object3 == null || object2 == null) continue;
            int n2 = dfu.aaa(list3, i, 0);
            cet cet2 = new cet((Integer)object3, (Integer)object2, n2);
            cet2.bcw(dfu.aaa(list4, i, -1));
            cet2.aho(dfu.aaa(list5, i, Float.valueOf(0.0f)).floatValue());
            cet2.ahp(dfu.aaa(list6, i, Float.valueOf(0.0f)).floatValue());
            cet2.bcx(dfu.aaa(list7, i, -1));
            cet2.ahq(dfu.aaa(list8, i, Float.valueOf(0.0f)).floatValue());
            cet2.ahr(dfu.aaa(list9, i, Float.valueOf(0.0f)).floatValue());
            cet2.ahs(dfu.aaa(list10, i, Float.valueOf(0.0f)).floatValue());
            cet2.aht(dfu.aaa(list11, i, Float.valueOf(0.0f)).floatValue());
            cer2.aac(cet2);
        }
        Object object4 = document.get((Object)"downgrade_resources");
        if (object4 instanceof Boolean) {
            cer2.alm((Boolean)object4);
        }
        if ((object3 = document.get((Object)"use_any_food_type")) instanceof Boolean) {
            cer2.aln((Boolean)object3);
        }
        if ((object2 = document.get((Object)"keep_aspected_items")) instanceof Boolean) {
            cer2.alo((Boolean)object2);
        }
        if ((object = document.get((Object)"keep_poisoned_weapons")) instanceof Boolean) {
            cer2.alp((Boolean)object);
        }
        return cer2;
    }

    public static Document aab(cer cer2) {
        if (cer2 == null) {
            return null;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        ArrayList<Integer> arrayList4 = new ArrayList<Integer>();
        ArrayList<Double> arrayList5 = new ArrayList<Double>();
        ArrayList<Double> arrayList6 = new ArrayList<Double>();
        ArrayList<Integer> arrayList7 = new ArrayList<Integer>();
        ArrayList<Double> arrayList8 = new ArrayList<Double>();
        ArrayList<Double> arrayList9 = new ArrayList<Double>();
        ArrayList<Double> arrayList10 = new ArrayList<Double>();
        ArrayList<Double> arrayList11 = new ArrayList<Double>();
        for (cet cet2 : cer2.fst()) {
            arrayList.add(cet2.getResourceType());
            arrayList2.add(cet2.byd());
            arrayList3.add(cet2.ftb());
            arrayList4.add(cet2.ftc());
            arrayList5.add(Double.valueOf(cet2.ftd()));
            arrayList6.add(Double.valueOf(cet2.fte()));
            arrayList7.add(cet2.ftf());
            arrayList8.add(Double.valueOf(cet2.ftg()));
            arrayList9.add(Double.valueOf(cet2.fth()));
            arrayList10.add(Double.valueOf(cet2.fti()));
            arrayList11.add(Double.valueOf(cet2.ftj()));
        }
        Document document = new Document();
        document.append("resource_types", arrayList);
        document.append("quantities", arrayList2);
        document.append("material_variants", arrayList3);
        document.append("enchant_type_filters", arrayList4);
        document.append("min_enchant_levels", arrayList5);
        document.append("max_enchant_levels", arrayList6);
        document.append("enchant_type_filters_2", arrayList7);
        document.append("min_enchant_levels_2", arrayList8);
        document.append("max_enchant_levels_2", arrayList9);
        document.append("min_durability_percents", arrayList10);
        document.append("max_durability_percents", arrayList11);
        document.append("downgrade_resources", (Object)cer2.fsw());
        document.append("use_any_food_type", (Object)cer2.fsx());
        document.append("keep_aspected_items", (Object)cer2.fsy());
        document.append("keep_poisoned_weapons", (Object)cer2.fsz());
        return document;
    }

    private void aaa(aiq aiq2, cer cer2, fzp fzp2) {
        if (aiq2 == null || cer2 == null || fzp2 == null) {
            return;
        }
        if (fzp2.aipz || fzp2.aiqa) {
            return;
        }
        fzw[] fzwArray = this.aaj(aiq2);
        if (fzwArray == null) {
            return;
        }
        fzw fzw2 = null;
        for (fzw fzw3 : fzwArray) {
            if (fzw3 == null || fzw3.aipi == null || fzp2.aiqb != null && fzp2.aiqb.length() > 0 && (fzw3.Name == null || !fzp2.aiqb.equalsIgnoreCase(fzw3.Name)) || !dfu.aaa(cer2, fzw3.aipi)) continue;
            if (fzw2 != null && (fzp2.aiqb == null || fzp2.aiqb.length() == 0)) {
                return;
            }
            fzw2 = fzw3;
        }
        if (fzw2 == null) {
            return;
        }
        fzp2.aipz = fzw2.aipz;
        fzp2.aiqa = fzw2.aiqa;
        if (fzp2.aiqb == null || fzp2.aiqb.length() == 0) {
            fzp2.aiqb = fzw2.Name;
        }
    }

    private static boolean aaa(cer cer2, cer cer3) {
        if (cer2 == null || cer3 == null) {
            return false;
        }
        if (cer2.orp != cer3.orp || cer2.orq != cer3.orq || cer2.orr != cer3.orr || cer2.ors != cer3.ors) {
            return false;
        }
        if (cer2.fta() != cer3.fta()) {
            return false;
        }
        for (int i = 0; i < cer2.fta(); ++i) {
            cet cet2 = cer2.oro[i];
            cet cet3 = cer3.oro[i];
            if (cet2 == null || cet3 == null) {
                return false;
            }
            if (cet2.ResourceType != cet3.ResourceType || cet2.gjm != cet3.gjm || cet2.oru != cet3.oru) {
                return false;
            }
            if (cet2.orv != cet3.orv || cet2.ory != cet3.ory) {
                return false;
            }
            if (Float.compare(cet2.orw, cet3.orw) == 0 && Float.compare(cet2.orx, cet3.orx) == 0 && Float.compare(cet2.orz, cet3.orz) == 0 && Float.compare(cet2.osa, cet3.osa) == 0 && Float.compare(cet2.osb, cet3.osb) == 0 && Float.compare(cet2.osc, cet3.osc) == 0) continue;
            return false;
        }
        return true;
    }

    private fzw[] aaj(aiq aiq2) {
        return dfu.aap(dfu.aai(aiq2));
    }

    public static fzw[] aap(Document document) {
        if (document == null) {
            return null;
        }
        try {
            List list = (List)document.get((Object)"loadouts");
            if (list != null && !list.isEmpty()) {
                ArrayList<fzw> arrayList = new ArrayList<fzw>();
                for (Object e : list) {
                    Object object;
                    if (!(e instanceof Document)) continue;
                    Document document2 = (Document)e;
                    String string = document2.getString((Object)"name");
                    cer cer2 = dfu.aao((Document)document2.get((Object)"loadout"));
                    if (string == null || string.length() <= 0 || cer2 == null) continue;
                    fzw fzw2 = new fzw(string, cer2);
                    Object object2 = document2.get((Object)"take_next_best");
                    if (object2 instanceof Boolean) {
                        fzw2.aipz = (Boolean)object2;
                    }
                    if ((object = document2.get((Object)"add_to_bag")) instanceof Boolean) {
                        fzw2.aiqa = (Boolean)object;
                    }
                    arrayList.add(fzw2);
                }
                return arrayList.toArray(new fzw[arrayList.size()]);
            }
            cer cer3 = dfu.aao((Document)document.get((Object)"loadout"));
            if (cer3 != null) {
                return new fzw[]{new fzw("Default", cer3)};
            }
            if (list != null) {
                return new fzw[0];
            }
            return null;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFBankSessionHandlerServer", "parseNamedLoadoutsFromDocument() Failed: " + exception.getMessage());
            return null;
        }
    }

    public static long[] aae(Document document, String string) {
        if (document == null || string == null) {
            return new long[0];
        }
        try {
            Object object = document.get((Object)string);
            if (!(object instanceof List)) {
                return new long[0];
            }
            List list = (List)object;
            long[] lArray = new long[list.size()];
            int n = 0;
            for (Object e : list) {
                if (!(e instanceof Number)) continue;
                lArray[n++] = ((Number)e).longValue();
            }
            if (n == lArray.length) {
                return lArray;
            }
            Object object2 = new long[n];
            System.arraycopy(lArray, 0, object2, 0, n);
            return object2;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFBankSessionHandlerServer", "parseBagTagListFromDocument(" + string + ") Failed: " + exception.getMessage());
            return new long[0];
        }
    }

    private boolean aaa(aiq aiq2, long[] lArray, long[] lArray2) {
        String string = dfu.aah(aiq2);
        if (string == null) {
            return false;
        }
        try {
            Document document = new Document();
            document.append("priority_container_guids", (Object)dfu.aab(lArray));
            document.append("blacklist_container_guids", (Object)dfu.aab(lArray2));
            document.append("updated_at", (Object)System.currentTimeMillis());
            MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_loadouts");
            mongoCollection.updateOne((Bson)new Document("_id", (Object)string), (Bson)new Document("$set", (Object)document), new UpdateOptions().upsert(true));
            return true;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFBankSessionHandlerServer", "writeBagTagsToMongo() Failed: " + exception.getMessage());
            return false;
        }
    }

    private static List aab(long[] lArray) {
        if (lArray == null) {
            return new ArrayList();
        }
        ArrayList<Long> arrayList = new ArrayList<Long>(lArray.length);
        for (long l : lArray) {
            arrayList.add(l);
        }
        return arrayList;
    }

    private boolean aaa(aiq aiq2, fzw[] document, String string, Document document2) {
        String string2 = dfu.aah(aiq2);
        if (string2 == null || document == null) {
            return false;
        }
        try {
            ArrayList<Document> arrayList = new ArrayList<Document>();
            for (fzw fzw2 : document) {
                if (fzw2 == null || fzw2.Name == null || fzw2.Name.length() == 0 || fzw2.aipi == null) continue;
                Document document3 = new Document();
                document3.append("name", (Object)fzw2.Name);
                document3.append("loadout", (Object)dfu.aab(fzw2.aipi));
                document3.append("take_next_best", (Object)fzw2.aipz);
                document3.append("add_to_bag", (Object)fzw2.aiqa);
                arrayList.add(document3);
            }
            Document document4 = new Document();
            document4.append("_id", (Object)string2);
            document4.append("world_id", (Object)SFDarkfallConfig.abkx);
            document4.append("character_id", (Object)aiq2.getGUID().getObjectSpaceGUID());
            document4.append("updated_at", (Object)System.currentTimeMillis());
            document4.append("loadouts", arrayList);
            document4.append("active_loadout_name", (Object)string);
            MongoCollection mongoCollection = SFMongoDB.CONNECTION.getCollection("character_loadouts");
            if (document2 != null && document2.containsKey((Object)"loadout_max_slots")) {
                document4.append("loadout_max_slots", (Object)((Number)document2.get((Object)"loadout_max_slots")).intValue());
            }
            mongoCollection.updateOne((Bson)new Document("_id", (Object)string2), (Bson)new Document("$set", (Object)document4), new UpdateOptions().upsert(true));
            return true;
        }
        catch (Exception exception) {
            nhv.aav(5, "SFBankSessionHandlerServer", "writeNamedLoadoutsToMongo() Failed: " + exception.getMessage());
            return false;
        }
    }

    private boolean iiw() {
        return this.vpt != null && (this.vpt.isPersonalBank() || this.vpt.isPersonalExtensionBank());
    }

    private boolean aaa(aiq aiq2, SFMessageBase sFMessageBase) {
        if (this.iiw()) {
            return false;
        }
        if (aiq2 != null) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslq);
        }
        if (sFMessageBase != null) {
            this.MessageDelegator.abd(sFMessageBase);
        }
        return true;
    }

    private void aaa(aiq aiq2, nlg nlg2) {
        if (aiq2 == null) {
            return;
        }
        aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nmd(nlg2.toString(), new nlg[]{new nls((int)Math.ceil(aiq2.vfi()))}));
    }

    private void aab(fzm fzm2) {
        aiq aiq2 = this.ael();
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        fzn fzn2 = new fzn();
        fzn2.bfa(fzm2.aej());
        fzn2.aal(this.GUID);
        fzn2.aipx = this.GUID;
        Document document = dfu.aai(aiq2);
        fzw[] fzwArray = dfu.aap(document);
        fzn2.aipv = fzwArray != null ? fzwArray : new fzw[]{};
        fzn2.aipy = amf.aaa(document, aiq2.bas());
        fzn2.aipw = null;
        fzn2.aipi = null;
        fzn2.aipp = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "priority_container_guids"));
        fzn2.aipq = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "blacklist_container_guids"));
        nhv.aav(2, "BagTags", "LOAD docId=" + dfu.aah(aiq2) + " priority=" + fzn2.aipp.length + " blacklist=" + fzn2.aipq.length + " docPresent=" + (document != null));
        this.MessageDelegator.abd(fzn2);
    }

    private void aaa(fzg fzg2) {
        aiq aiq2 = this.ael();
        long l = fzg2.aipn & 0xFFFFFFFFFFFFL;
        fzh fzh2 = new fzh();
        fzh2.bfa(fzg2.aej());
        fzh2.aal(this.GUID);
        fzh2.agf = false;
        if (aiq2 == null || l == 0L) {
            this.MessageDelegator.abd(fzh2);
            return;
        }
        if (this.aaa(aiq2, fzh2)) {
            return;
        }
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        long l2 = this.aaa(sFSessionObjectPlayer, l);
        if (l2 == 0L) {
            this.MessageDelegator.abd(fzh2);
            return;
        }
        Document document = dfu.aai(aiq2);
        long[] lArray = dfu.aad(dfu.aae(document, "priority_container_guids"));
        long[] lArray2 = dfu.aad(dfu.aae(document, "blacklist_container_guids"));
        lArray = dfu.aaa(lArray, l2);
        lArray2 = dfu.aaa(lArray2, l2);
        switch (fzg2.aipo) {
            case 1: {
                lArray = dfu.aab(lArray, l2);
                HashSet<Long> hashSet = new HashSet<Long>();
                for (long l3 : lArray) {
                    hashSet.add(l3);
                }
                lArray = amg.aaa(lArray, null);
                lArray2 = amg.aaa(lArray2, hashSet);
                break;
            }
            case 2: {
                lArray2 = dfu.aab(lArray2, l2);
                HashSet<Long> hashSet = new HashSet<Long>();
                for (long l4 : lArray2) {
                    hashSet.add(l4);
                }
                lArray2 = amg.aaa(lArray2, null);
                lArray = amg.aaa(lArray, hashSet);
                break;
            }
            case 0: {
                lArray = amg.aaa(lArray, null);
                lArray2 = amg.aaa(lArray2, null);
                break;
            }
            default: {
                this.MessageDelegator.abd(fzh2);
                return;
            }
        }
        boolean bl = this.aaa(aiq2, lArray, lArray2);
        nhv.aav(2, "BagTags", "SET docId=" + dfu.aah(aiq2) + " bagGUID=0x" + Long.toHexString(l) + " state=" + fzg2.aipo + " -> priority=" + lArray.length + " blacklist=" + lArray2.length + " writeOk=" + bl);
        if (bl) {
            fzh2.agf = true;
            fzh2.aipp = this.aaa(sFSessionObjectPlayer, lArray);
            fzh2.aipq = this.aaa(sFSessionObjectPlayer, lArray2);
        }
        this.MessageDelegator.abd(fzh2);
    }

    public static long[] aac(long[] lArray) {
        if (lArray == null || lArray.length == 0) {
            return new long[0];
        }
        long[] lArray2 = new long[lArray.length];
        for (int i = 0; i < lArray.length; ++i) {
            lArray2[i] = lArray[i] & 0xFFFFFFFFFFFFL;
        }
        return lArray2;
    }

    private static long[] aaa(long[] lArray, long l) {
        if (lArray == null || lArray.length == 0) {
            return new long[0];
        }
        int n = 0;
        for (long l2 : lArray) {
            if (l2 != l) continue;
            ++n;
        }
        if (n == 0) {
            return lArray;
        }
        long[] lArray2 = new long[lArray.length - n];
        int n2 = 0;
        for (long l3 : lArray) {
            if (l3 == l) continue;
            lArray2[n2++] = l3;
        }
        return lArray2;
    }

    private static long[] aab(long[] lArray, long l) {
        if (lArray == null) {
            return new long[]{l};
        }
        long[] lArray2 = new long[lArray.length + 1];
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        lArray2[lArray.length] = l;
        return lArray2;
    }

    private void aaa(fzs fzs2) {
        aiq aiq2 = this.ael();
        fzt fzt2 = new fzt();
        fzt2.bfa(fzs2.aej());
        fzt2.aal(this.GUID);
        if (fzs2.aipv != null) {
            fzw fzw2;
            fzw[] fzwArray = new fzw[fzs2.aipv.length];
            int n = 0;
            for (int i = 0; i < fzs2.aipv.length; ++i) {
                fzw2 = amg.aaa(fzs2.aipv[i]);
                if (fzw2 == null) continue;
                fzwArray[n++] = fzw2;
            }
            fzw[] fzwArray2 = new fzw[n];
            System.arraycopy(fzwArray, 0, fzwArray2, 0, n);
            fzw2 = dfu.aai(aiq2);
            int n2 = amf.aaa((Document)fzw2, aiq2.bas());
            if (n2 < Integer.MAX_VALUE && fzwArray2.length > n2) {
                fzt2.agf = false;
                this.MessageDelegator.abd(fzt2);
                return;
            }
            String string = amg.adw(fzs2.aipw);
            fzt2.agf = this.aaa(aiq2, fzwArray2, string, (Document)fzw2);
        } else if (fzs2.aipi != null) {
            cer cer2 = amg.aaa(fzs2.aipi);
            if (cer2.isEmpty()) {
                fzt2.agf = false;
                this.MessageDelegator.abd(fzt2);
                return;
            }
            Document document = dfu.aai(aiq2);
            int n = amf.aaa(document, aiq2.bas());
            if (n < Integer.MAX_VALUE && n < 1) {
                fzt2.agf = false;
                this.MessageDelegator.abd(fzt2);
                return;
            }
            fzw[] fzwArray = new fzw[]{new fzw("Default", cer2)};
            fzt2.agf = this.aaa(aiq2, fzwArray, null, document);
        } else {
            fzt2.agf = false;
        }
        this.MessageDelegator.abd(fzt2);
    }

    private void aaa(fzp fzp2) {
        cer cer2;
        aiq aiq2 = this.ael();
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        fzp2.aipi = cer2 = amg.aaa(fzp2.aipi);
        fzp2.aiqb = amg.adw(fzp2.aiqb);
        fzq fzq2 = new fzq();
        fzq2.bfa(fzp2.aej());
        fzq2.aal(this.GUID);
        if (this.aaa(aiq2, fzq2)) {
            return;
        }
        if (!cer2.isEmpty()) {
            this.aaa(aiq2, cer2, fzp2);
            Document document = dfu.aai(aiq2);
            long[] lArray = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "priority_container_guids"));
            long[] lArray2 = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "blacklist_container_guids"));
            fzq2.ews = ama.aaa(aiq2, sFSessionObjectPlayer, cer2, fzp2.aipz, fzp2.aiqa, fzp2.aiqb, lArray, lArray2);
            fzq2.agf = true;
            this.aaa(aiq2, fzq2.ews);
        } else {
            fzq2.agf = false;
            if (aiq2 != null && fzp2.aiqb != null) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslr);
            }
        }
        this.MessageDelegator.abd(fzq2);
    }

    private void aaa(fzu fzu2) {
        cer cer2;
        aiq aiq2 = this.ael();
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        fzu2.aipi = cer2 = amg.aaa(fzu2.aipi);
        fzu2.aiqb = amg.adw(fzu2.aiqb);
        fzv fzv2 = new fzv();
        fzv2.bfa(fzu2.aej());
        fzv2.aal(this.GUID);
        if (this.aaa(aiq2, fzv2)) {
            return;
        }
        if (aiq2 != null && aiq2.vfi() > 0.0) {
            fzv2.agf = false;
            this.aaa(aiq2, nfb.cydh);
            this.MessageDelegator.abd(fzv2);
            return;
        }
        if (!cer2.isEmpty()) {
            Document document = dfu.aai(aiq2);
            long[] lArray = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "priority_container_guids"));
            long[] lArray2 = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "blacklist_container_guids"));
            ame ame2 = ama.aaa(aiq2, sFSessionObjectPlayer, cer2, fzu2.aiqb, lArray, lArray2);
            fzv2.ews = ame2.ews;
            fzv2.ewt = ame2.ewt;
            fzv2.agf = true;
            this.aaa(aiq2, fzv2.ews);
            if (ame2.ewt > 0 && aiq2 != null) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslt.aad(new nls(ame2.ewt)));
            }
        } else {
            fzv2.agf = false;
            if (aiq2 != null && fzu2.aiqb != null) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslr);
            }
        }
        this.MessageDelegator.abd(fzv2);
    }

    private void aaa(fzi fzi2) {
        aiq aiq2 = this.ael();
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        fzj fzj2 = new fzj();
        fzj2.bfa(fzi2.aej());
        fzj2.aal(this.GUID);
        fzj2.agf = false;
        if (this.aaa(aiq2, fzj2)) {
            return;
        }
        if (aiq2 != null && aiq2.vfi() > 0.0) {
            this.aaa(aiq2, nfb.cydg);
            this.MessageDelegator.abd(fzj2);
            return;
        }
        Document document = dfu.aai(aiq2);
        long[] lArray = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "priority_container_guids"));
        long[] lArray2 = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "blacklist_container_guids"));
        amd amd2 = ama.aaa(aiq2, sFSessionObjectPlayer, lArray, lArray2);
        fzj2.agf = true;
        fzj2.aipr = amd2.ewq;
        fzj2.ewt = amd2.ewr;
        if (aiq2 != null) {
            if (amd2.ewr > 0) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bsld.aad(new nls(amd2.ewq), new nls(amd2.ewr)));
            } else if (amd2.ewq > 0) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslc.aad(new nls(amd2.ewq)));
            }
        }
        if (aiq2 != null && (amd2.ewq > 0 || amd2.cler > 0) && amd2.clev > 0) {
            aiq2.aaa(SFSkillConstants.vye, amd2.clev, (SFVector3)null);
        }
        this.MessageDelegator.abd(fzj2);
    }

    private void aaa(fzk fzk2) {
        int n;
        aiq aiq2 = this.ael();
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        fzl fzl2 = new fzl();
        fzl2.bfa(fzk2.aej());
        fzl2.aal(this.GUID);
        fzl2.agf = false;
        long l = fzk2.aips & 0xFFFFFFFFFFFFL;
        if (aiq2 == null || sFSessionObjectPlayer == null || l == 0L) {
            this.MessageDelegator.abd(fzl2);
            return;
        }
        if (this.aaa(aiq2, fzl2)) {
            return;
        }
        if (aiq2.vfi() > 0.0) {
            this.aaa(aiq2, nfb.cydj);
            this.MessageDelegator.abd(fzl2);
            return;
        }
        cdi cdi2 = this.aab(sFSessionObjectPlayer, l);
        if (cdi2 == null || !cdi2.fnx()) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslv);
            this.MessageDelegator.abd(fzl2);
            return;
        }
        cet[] cetArray = ama.aae(cdi2);
        if (cetArray == null || cetArray.length == 0) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslw);
            this.MessageDelegator.abd(fzl2);
            return;
        }
        Document document = dfu.aai(aiq2);
        fzw[] fzwArray = dfu.aap(document);
        if (fzwArray == null) {
            fzwArray = new fzw[]{};
        }
        if ((n = amf.aaa(document, aiq2.bas())) < Integer.MAX_VALUE && fzwArray.length >= n) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslx.aad(new nls(n)));
            this.MessageDelegator.abd(fzl2);
            return;
        }
        String string = amg.adw(fzk2.aipt);
        if (string == null) {
            string = amg.adw(this.ack(cdi2));
        }
        if (string == null) {
            string = "Generated";
        }
        String string2 = this.aaa(string, fzwArray);
        cer cer2 = new cer();
        cer2.aaa(cetArray);
        cer2 = amg.aaa(cer2);
        if (cer2.isEmpty()) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bsly);
            this.MessageDelegator.abd(fzl2);
            return;
        }
        fzw fzw2 = new fzw(string2, cer2);
        fzw[] fzwArray2 = new fzw[fzwArray.length + 1];
        System.arraycopy(fzwArray, 0, fzwArray2, 0, fzwArray.length);
        fzwArray2[fzwArray.length] = fzw2;
        if (this.aaa(aiq2, fzwArray2, string2, document)) {
            fzl2.agf = true;
            fzl2.aipu = string2;
            fzl2.aipv = fzwArray2;
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bslz.aad(new nly(string2), new nls(cetArray.length)));
        }
        this.MessageDelegator.abd(fzl2);
    }

    private static boolean abb(long l) {
        return (l & 0x800000000000L) != 0L && (l & 0x7FFC00000000L) == 0L;
    }

    private static long aaa(cdi cdi2, long l) {
        if (cdi2 == null) {
            return 0L;
        }
        int n = cdi2.cbi();
        if (n == 0) {
            return 0L;
        }
        return 0x800000000000L | l | (long)n & 0xFFFFFFFFL;
    }

    private cec aad(SFSessionObjectPlayer sFSessionObjectPlayer) {
        return sFSessionObjectPlayer != null && sFSessionObjectPlayer.bet() != null && sFSessionObjectPlayer.bet().hag() != null ? (cec)sFSessionObjectPlayer.bet().hag().fgb() : null;
    }

    private cec aae(SFSessionObjectPlayer sFSessionObjectPlayer) {
        return sFSessionObjectPlayer != null && sFSessionObjectPlayer.beu() != null && sFSessionObjectPlayer.beu().hag() != null ? (cec)sFSessionObjectPlayer.beu().hag().fgb() : null;
    }

    private long aaa(SFSessionObjectPlayer sFSessionObjectPlayer, long l) {
        cdi cdi2;
        if (sFSessionObjectPlayer == null || l == 0L) {
            return 0L;
        }
        cec cec2 = this.aad(sFSessionObjectPlayer);
        cdi cdi3 = cdi2 = cec2 != null ? this.aaa(cec2.fqg(), l) : null;
        if (cdi2 != null) {
            return dfu.aaa(cdi2, 0x100000000L);
        }
        cec cec3 = this.aae(sFSessionObjectPlayer);
        cdi cdi4 = cdi2 = cec3 != null ? this.aaa(cec3.fqg(), l) : null;
        if (cdi2 != null) {
            return dfu.aaa(cdi2, 0x200000000L);
        }
        return 0L;
    }

    private static long[] aad(long[] lArray) {
        if (lArray == null || lArray.length == 0) {
            return new long[0];
        }
        int n = 0;
        for (long l : lArray) {
            if (!dfu.abb(l)) continue;
            ++n;
        }
        long[] lArray2 = new long[n];
        int n2 = 0;
        for (long l : lArray) {
            if (!dfu.abb(l)) continue;
            lArray2[n2++] = l;
        }
        return lArray2;
    }

    private long[] aaa(SFSessionObjectPlayer sFSessionObjectPlayer, long[] lArray) {
        cec cec2;
        if (sFSessionObjectPlayer == null || lArray == null || lArray.length == 0) {
            return new long[0];
        }
        HashSet<Long> hashSet = new HashSet<Long>();
        for (long l : lArray) {
            if (!dfu.abb(l)) continue;
            hashSet.add(l);
        }
        if (hashSet.isEmpty()) {
            return new long[0];
        }
        Object object = new ArrayList();
        cec cec3 = this.aad(sFSessionObjectPlayer);
        if (cec3 != null) {
            this.aaa(cec3.fqg(), 0x100000000L, hashSet, (List)object);
        }
        if ((cec2 = this.aae(sFSessionObjectPlayer)) != null) {
            this.aaa(cec2.fqg(), 0x200000000L, hashSet, (List)object);
        }
        long[] lArray2 = new long[object.size()];
        for (int i = 0; i < lArray2.length; ++i) {
            lArray2[i] = (Long)object.get(i);
        }
        return lArray2;
    }

    private void aaa(List list, long l, Set set2, List list2) {
        if (list == null) {
            return;
        }
        for (cdi cdi2 : list) {
            List list3;
            Object object;
            if (cdi2 == null || !cdi2.fnx()) continue;
            long l2 = dfu.aaa(cdi2, l);
            if (l2 != 0L && set2.contains(l2) && (object = cdi2.getGUID()) != null) {
                list2.add(((SFGUID)object).getGUID() & 0xFFFFFFFFFFFFL);
            }
            if ((object = cdi2.fqo()) == null || (list3 = ((cem)object).frv()) == null) continue;
            ArrayList<cdi> arrayList = new ArrayList<cdi>();
            for (cem cem2 : list3) {
                if (cem2 == null || !(cem2.frw() instanceof cdi)) continue;
                arrayList.add((cdi)cem2.frw());
            }
            this.aaa(arrayList, l, set2, list2);
        }
    }

    private cdi aab(SFSessionObjectPlayer sFSessionObjectPlayer, long l) {
        cec[] cecArray;
        for (cec cec2 : cecArray = new cec[]{sFSessionObjectPlayer.bet() != null && sFSessionObjectPlayer.bet().hag() != null ? (cec)sFSessionObjectPlayer.bet().hag().fgb() : null, sFSessionObjectPlayer.beu() != null && sFSessionObjectPlayer.beu().hag() != null ? (cec)sFSessionObjectPlayer.beu().hag().fgb() : null}) {
            cdi cdi2;
            if (cec2 == null || (cdi2 = this.aaa(cec2.fqg(), l)) == null) continue;
            return cdi2;
        }
        return null;
    }

    private cdi aaa(List list, long l) {
        if (list == null) {
            return null;
        }
        for (cdi cdi2 : list) {
            List list2;
            cem cem2;
            if (cdi2 == null) continue;
            SFGUID sFGUID = cdi2.getGUID();
            if (sFGUID != null && (sFGUID.getGUID() & 0xFFFFFFFFFFFFL) == l) {
                return cdi2;
            }
            if (!cdi2.fnx() || (cem2 = cdi2.fqo()) == null || (list2 = cem2.frv()) == null) continue;
            ArrayList<cdi> arrayList = new ArrayList<cdi>();
            for (cem cem3 : list2) {
                ceh ceh2;
                if (cem3 == null || !((ceh2 = cem3.frw()) instanceof cdi)) continue;
                arrayList.add((cdi)ceh2);
            }
            cdi cdi3 = this.aaa(arrayList, l);
            if (cdi3 == null) continue;
            return cdi3;
        }
        return null;
    }

    private String ack(cdi cdi2) {
        if (cdi2 == null) {
            return null;
        }
        afm afm2 = cdi2.acx(10368);
        if (!(afm2 instanceof agi)) {
            return null;
        }
        String string = ((agi)afm2).aqc();
        if (string == null) {
            return null;
        }
        return (string = string.trim()).isEmpty() ? null : string;
    }

    private String aaa(String string, fzw[] fzwArray) {
        if (fzwArray == null || fzwArray.length == 0) {
            return string;
        }
        HashSet<String> hashSet = new HashSet<String>();
        for (fzw fzw2 : fzwArray) {
            if (fzw2 == null || fzw2.Name == null) continue;
            hashSet.add(fzw2.Name);
        }
        if (!hashSet.contains(string)) {
            return string;
        }
        for (int i = 2; i < 1000; ++i) {
            String string2 = string + " (" + i + ")";
            if (hashSet.contains(string2)) continue;
            return string2;
        }
        return string + " (" + System.currentTimeMillis() + ")";
    }

    private void aaa(aiq aiq2, fzr[] fzrArray) {
        if (aiq2 == null || fzrArray == null) {
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        boolean bl = false;
        for (fzr fzr2 : fzrArray) {
            if (fzr2.lgf()) continue;
            String string = "Unknown Item";
            if (sFListItemTree != null) {
                ngx ngx2 = sFListItemTree.dxj(fzr2.ResourceType);
                string = ngx2 != null && ngx2.getNameUtterance() != null ? ngx2.getNameUtterance().fjh() : SFResourceConstants.aam(fzr2.ResourceType, sFListItemTree.dww(fzr2.ResourceType));
            }
            int n = fzr2.lge();
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bsma.aad(new nls(n), new nly(string)));
            bl = true;
        }
        if (!bl) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bsmb);
        }
    }

    private void aaa(fze fze2) {
        cer cer2;
        aiq aiq2 = this.ael();
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        fze2.aipi = cer2 = amg.aaa(fze2.aipi);
        fzf fzf2 = new fzf();
        fzf2.bfa(fze2.aej());
        fzf2.aal(this.GUID);
        if (this.aaa(aiq2, fzf2)) {
            return;
        }
        if (!cer2.isEmpty()) {
            long[] lArray;
            Document document = dfu.aai(aiq2);
            long[] lArray2 = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "priority_container_guids"));
            int n = ama.aaa(aiq2, sFSessionObjectPlayer, cer2, lArray2, lArray = this.aaa(sFSessionObjectPlayer, dfu.aae(document, "blacklist_container_guids")));
            if (n == -1) {
                fzf2.agf = false;
                fzf2.aipj = 0;
                if (aiq2 != null) {
                    aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bsmc);
                }
            } else {
                fzf2.agf = true;
                fzf2.aipj = n;
                if (aiq2 != null) {
                    aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, nfb.bsmd.aad(new nls(n)));
                }
            }
        } else {
            fzf2.agf = false;
            fzf2.aipj = 0;
        }
        this.MessageDelegator.abd(fzf2);
    }

    private void aaa(qhc qhc2) {
        cdi cdi2;
        qhd qhd2 = (qhd)this.MessageDelegator.aap(8018, this.GUID, qhc2.aej());
        qhd2.ahup = qhc2.ahup;
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        cdi cdi3 = cdi2 = sFSessionObjectPlayer == null || qhc2.ahup == null ? null : this.aab(sFSessionObjectPlayer, qhc2.ahup.getGUID() & 0xFFFFFFFFFFFFL);
        if (cdi2 == null || !cdi2.fnx()) {
            qhd2.agf = false;
            qhd2.azam = "Container not found.";
        } else {
            qhd2.agf = true;
            qhd2.cewk = cdx.acp(cdi2);
        }
        this.MessageDelegator.abd(qhd2);
    }

    private void aaa(qhf qhf2) {
        Object object;
        Object object322;
        aiq aiq2 = this.ael();
        SFSessionObjectPlayer sFSessionObjectPlayer = this.bxz();
        qhg qhg2 = new qhg();
        qhg2.bfa(qhf2.aej());
        qhg2.aal(this.GUID);
        if (this.aaa(aiq2, qhg2)) {
            return;
        }
        if (sFSessionObjectPlayer == null || qhf2.cewl == null) {
            qhg2.agf = false;
            qhg2.azam = "Invalid request.";
            this.MessageDelegator.abd(qhg2);
            return;
        }
        if (qhf2.cqva > 0) {
            this.aaa(qhf2, aiq2, sFSessionObjectPlayer, qhg2);
            return;
        }
        if (qhf2.cewn && (qhf2.cewm == null || qhf2.cewm.length == 0)) {
            cdi cdi2 = this.aab(sFSessionObjectPlayer, qhf2.cewl.getGUID() & 0xFFFFFFFFFFFFL);
            ArrayList<SFGUID> arrayList = new ArrayList<SFGUID>();
            for (Object object322 : dfu.adb(cdi2)) {
                arrayList.add(((ceh)object322).getGUID());
            }
            if (arrayList.isEmpty()) {
                qhg2.agf = false;
                qhg2.azam = "There are no bags with anything in them inside this bag.";
                this.MessageDelegator.abd(qhg2);
                if (aiq2 != null) {
                    aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(qhg2.azam));
                }
                return;
            }
            qhf2.cewm = arrayList.toArray(new SFGUID[0]);
        }
        if (qhf2.cewm == null || qhf2.cewm.length == 0) {
            qhg2.agf = false;
            qhg2.azam = "No destination bags selected.";
            this.MessageDelegator.abd(qhg2);
            return;
        }
        long l = qhf2.cewl.getGUID() & 0xFFFFFFFFFFFFL;
        cdi cdi3 = this.aab(sFSessionObjectPlayer, l);
        if (cdi3 == null || !cdi3.fnx()) {
            qhg2.agf = false;
            qhg2.azam = "Source bag not found in your bank.";
            this.MessageDelegator.abd(qhg2);
            return;
        }
        object322 = new ArrayList();
        HashSet<SFGUID> hashSet = new HashSet<SFGUID>();
        hashSet.add(cdi3.getGUID());
        for (SFGUID sFGUID : qhf2.cewm) {
            if (sFGUID == null) {
                qhg2.agf = false;
                qhg2.azam = "Invalid destination bag in request.";
                this.MessageDelegator.abd(qhg2);
                return;
            }
            long l2 = sFGUID.getGUID() & 0xFFFFFFFFFFFFL;
            object = this.aab(sFSessionObjectPlayer, l2);
            if (object == null || !((cdi)object).fnx()) {
                qhg2.agf = false;
                qhg2.azam = "A destination bag was not found in your bank.";
                this.MessageDelegator.abd(qhg2);
                return;
            }
            if (!hashSet.add(((ceh)object).getGUID())) {
                qhg2.agf = false;
                qhg2.azam = "The same bag was selected twice, or the source bag was also selected as a destination.";
                this.MessageDelegator.abd(qhg2);
                return;
            }
            object322.add(object);
        }
        cec cec2 = this.aaa(sFSessionObjectPlayer, cdi3);
        ArrayList<cec> arrayList = new ArrayList<cec>();
        Object object2 = object322.iterator();
        while (object2.hasNext()) {
            cdi cdi2 = (cdi)object2.next();
            arrayList.add(this.aaa(sFSessionObjectPlayer, cdi2));
        }
        Object object3 = object2 = qhf2.cewn ? klt.aab(cec2, cdi3, (List)object322, arrayList, this.MessageDelegator) : klt.aaa(cec2, cdi3, (List)object322, arrayList, this.MessageDelegator);
        if (!((kmx)object2).azal) {
            qhg2.agf = false;
            qhg2.azam = ((kmx)object2).azam;
            this.MessageDelegator.abd(qhg2);
            if (qhf2.cewn && aiq2 != null) {
                aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(((kmx)object2).azam));
            }
            return;
        }
        String[] stringArray = new String[((kmx)object2).atye.size()];
        StringBuilder stringBuilder = new StringBuilder(qhf2.cewn ? "Items combined:\n" : "Items split:\n");
        for (int i = 0; i < ((kmx)object2).atye.size(); ++i) {
            String string;
            String string2;
            object = (kmr)((kmx)object2).atye.get(i);
            boolean bl = true;
            Object object4 = ((kmr)object).ayuw.iterator();
            while (object4.hasNext()) {
                int n = (Integer)object4.next();
                if (n == (Integer)((kmr)object).ayuw.get(0)) continue;
                bl = false;
                break;
            }
            object4 = qhf2.cewn ? "from" : "to";
            String string3 = string2 = qhf2.cewn ? "" : ", " + ((kmr)object).azak + " left in original bag";
            if (bl && !((kmr)object).ayuw.isEmpty()) {
                string = String.valueOf(((kmr)object).ayuw.get(0)) + "x " + ((kmr)object).axzb + " " + (String)object4 + " bags (" + String.join((CharSequence)", ", ((kmr)object).axzl) + ")" + string2;
            } else {
                ArrayList<CallSite> arrayList2 = new ArrayList<CallSite>();
                for (int j = 0; j < ((kmr)object).axzl.size(); ++j) {
                    arrayList2.add((CallSite)((Object)(String.valueOf(((kmr)object).ayuw.get(j)) + "x " + (String)object4 + " " + (String)((kmr)object).axzl.get(j))));
                }
                string = ((kmr)object).axzb + ": " + String.join((CharSequence)", ", arrayList2) + string2;
            }
            stringArray[i] = string;
            stringBuilder.append(string).append("\n");
        }
        qhg2.agf = true;
        qhg2.cewo = stringArray;
        this.MessageDelegator.abd(qhg2);
        if (aiq2 != null) {
            aiq2.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new nly(stringBuilder.toString()));
        }
    }

    private void aaa(qhf qhf2, aiq aiq2, SFSessionObjectPlayer sFSessionObjectPlayer, qhg qhg2) {
        cdi n2;
        Object object;
        AbstractCollection abstractCollection;
        List<cdi> list;
        int n = qhf2.cqva;
        if (n > 15) {
            this.aaa(qhg2, "Too many people in the loot log split.");
            return;
        }
        long l = qhf2.cewl.getGUID() & 0xFFFFFFFFFFFFL;
        cdi cdi3 = this.aab(sFSessionObjectPlayer, l);
        if (cdi3 == null || !cdi3.fnx()) {
            this.aaa(qhg2, "Source bag not found in your bank.");
            return;
        }
        if (qhf2.cqvf) {
            this.aaa(sFSessionObjectPlayer, cdi3, n, qhg2);
            return;
        }
        if (!(qhf2.cewm != null && qhf2.cewm.length != 0 || (list = dfu.adb(cdi3)).isEmpty())) {
            abstractCollection = new ArrayList<cec>();
            for (cdi cdi4 : list) {
                abstractCollection.add(this.aaa(sFSessionObjectPlayer, cdi4));
            }
            object = klt.aab(this.aaa(sFSessionObjectPlayer, cdi3), cdi3, list, abstractCollection, this.MessageDelegator);
            if (!((kmx)object).azal) {
                this.aaa(qhg2, "Couldn't empty the bags inside first: " + ((kmx)object).azam);
                return;
            }
        }
        if (qhf2.cewm != null && qhf2.cewm.length > 0) {
            if (qhf2.cewm.length != n) {
                this.aaa(qhg2, "Split loot needs one bag per person (" + n + ").");
                return;
            }
            list = new ArrayList<cdi>();
            abstractCollection = new HashSet();
            for (SFGUID object2 : qhf2.cewm) {
                String i;
                long rcc2 = object2 == null ? 0L : object2.getGUID() & 0xFFFFFFFFFFFFL;
                cdi cdi2 = n2 = object2 == null ? null : this.aab(sFSessionObjectPlayer, rcc2);
                String string = n2 == null ? "One of the bags is no longer in your bank." : (n2 == cdi3 || rcc2 == l ? "The source bag can't also be a destination bag." : (!abstractCollection.add(rcc2) ? "The same bag is used twice." : (i = !dfu.add(n2) ? "Bag '" + dfu.ade(n2) + "' isn't empty any more - empty it or choose another bag." : null)));
                if (i != null) {
                    this.aaa(qhg2, i);
                    return;
                }
                list.add(n2);
            }
        } else {
            list = this.aaa(sFSessionObjectPlayer, cdi3, n);
            if (list.size() < n) {
                this.aaa(qhg2, dfu.aoo(n, list.size()));
                return;
            }
        }
        abstractCollection = new ArrayList();
        for (cdi cdi6 : list) {
            abstractCollection.add(this.aaa(sFSessionObjectPlayer, cdi6));
        }
        object = qhf2.cqvc;
        int[] nArray = qhf2.cqvd;
        int[] nArray2 = qhf2.cqve;
        if (object == null || ((Object)object).length == 0) {
            boolean bl = nArray2 != null && nArray2.length == 1 && nArray2[0] == 1;
            rcc stringArray = qyr.aaa(klt.acu(cdi3), n, bl);
            if (stringArray.clgh.length == 0) {
                this.aaa(qhg2, "There is nothing in the bag to split " + n + " ways.");
                return;
            }
            object = stringArray.clgh;
            nArray = stringArray.clhk;
            nArray2 = stringArray.btpr;
        } else {
            rcc kmx2 = qyr.aaa((String[])object, nArray, nArray2, klt.acu(cdi3), n, qyr.aaa((String[])object, nArray));
            object = kmx2.clgh;
            nArray = kmx2.clhk;
            nArray2 = kmx2.btpr;
        }
        kmx kmx2 = klt.aaa(this.aab(sFSessionObjectPlayer, cdi3), cdi3, list, (List)((Object)abstractCollection), (String[])object, nArray, nArray2, this.MessageDelegator);
        if (!kmx2.azal) {
            this.aaa(qhg2, kmx2.azam);
            return;
        }
        String[] stringArray = new String[n];
        for (int cec2 = 0; cec2 < n; ++cec2) {
            n2 = qhf2.cqvb != null && cec2 < qhf2.cqvb.length ? qhf2.cqvb[cec2] : null;
            stringArray[cec2] = qyr.aex((String)((Object)n2), "Share " + (cec2 + 1));
            if (stringArray[cec2].length() > 40) {
                stringArray[cec2] = stringArray[cec2].substring(0, 40);
            }
            ((cec)abstractCollection.get(cec2)).aaa((cdi)list.get(cec2), stringArray[cec2]);
        }
        cec cec2 = this.aab(sFSessionObjectPlayer, cdi3);
        int n3 = 0;
        for (int arrayList = 0; arrayList < n; ++arrayList) {
            boolean kmr2;
            cdi cdi4 = (cdi)list.get(arrayList);
            boolean bl = kmr2 = cdi4.fqo() != null && cdi3.fqo() != null && cdi3.fqo().equals(cdi4.fqo().fru());
            if (kmr2 || abstractCollection.get(arrayList) == cec2 && cec2.aac(cdi4, cdi3)) continue;
            ++n3;
        }
        ArrayList<CallSite> arrayList = new ArrayList<CallSite>();
        for (kmr kmr2 : kmx2.atye) {
            ArrayList<CallSite> arrayList2 = new ArrayList<CallSite>();
            for (int i = 0; i < kmr2.ayuw.size() && i < n; ++i) {
                if ((Integer)kmr2.ayuw.get(i) <= 0) continue;
                arrayList2.add((CallSite)((Object)(stringArray[i] + " " + String.valueOf(kmr2.ayuw.get(i)))));
            }
            String i = kmr2.axzb + ": " + (arrayList2.isEmpty() ? "none in the bag" : String.join((CharSequence)", ", arrayList2));
            if (kmr2.azak > 0) {
                i = i + " (" + kmr2.azak + " left in the source bag)";
            }
            arrayList.add((CallSite)((Object)i));
        }
        if (n3 > 0) {
            arrayList.add((CallSite)((Object)(n3 + (n3 == 1 ? " bag is" : " bags are") + " in your other bank tab, so " + (n3 == 1 ? "it stayed" : "they stayed") + " there.")));
        }
        qhg2.agf = true;
        qhg2.cewo = arrayList.toArray(new String[0]);
        this.MessageDelegator.abd(qhg2);
    }

    private void aaa(SFSessionObjectPlayer sFSessionObjectPlayer, cdi cdi2, int n, qhg qhg2) {
        List list = this.aaa(sFSessionObjectPlayer, cdi2, n);
        qhg2.cqvg = new SFGUID[list.size()];
        qhg2.cqvh = new String[list.size()];
        qhg2.cqvi = new int[list.size()];
        for (int i = 0; i < list.size(); ++i) {
            qhg2.cqvg[i] = ((cdi)list.get(i)).getGUID();
            qhg2.cqvh[i] = dfu.ade((cdi)list.get(i));
            qhg2.cqvi[i] = ((cdi)list.get(i)).getResourceType();
        }
        qhg2.agf = list.size() >= n;
        qhg2.azam = qhg2.agf ? null : dfu.aoo(n, list.size());
        this.MessageDelegator.abd(qhg2);
    }

    private static String aoo(int n, int n2) {
        if (n2 == 0) {
            return "You have no empty bags in your bank. Put " + n + " empty bags in your bank, then press Split loot again.";
        }
        return "You need " + n + " empty bags in your bank for this split; you have " + n2 + ". Empty a bag or put one in your bank, then drag it into a slot or press Split loot again.";
    }

    private static List adb(cdi cdi2) {
        ArrayList<cdi> arrayList = new ArrayList<cdi>();
        if (cdi2 == null || cdi2.fqo() == null || cdi2.fqo().frv() == null) {
            return arrayList;
        }
        for (cem cem2 : cdi2.fqo().frv()) {
            cdi cdi3 = cem2 == null || !(cem2.frw() instanceof cdi) ? null : (cdi)cem2.frw();
            if (cdi3 == null || !cdi3.fnx() || dfu.adc(cdi3) || cdi3.fqo() == null || !cdi3.fqo().frx()) continue;
            arrayList.add(cdi3);
        }
        return arrayList;
    }

    private static boolean adc(cdi cdi2) {
        return SFResourceConstants.urt != 0 && SFGamelogicInfo.sby() != null && SFGamelogicInfo.sby().adz(cdi2.getResourceType(), SFResourceConstants.urt);
    }

    private static boolean add(cdi cdi2) {
        if (cdi2 == null || !cdi2.fnx() || dfu.adc(cdi2)) {
            return false;
        }
        return cdi2.fqo() == null || !cdi2.fqo().frx();
    }

    private static String ade(cdi cdi2) {
        String string = cdi2.fnv();
        if (string != null && !string.trim().isEmpty()) {
            return string;
        }
        String string2 = SFResourceConstants.brt(cdi2.getResourceType());
        return string2 != null ? string2 : cdi2.getResourceName();
    }

    private void aaa(qhg qhg2, String string) {
        qhg2.agf = false;
        qhg2.azam = string;
        this.MessageDelegator.abd(qhg2);
    }

    private cec aab(SFSessionObjectPlayer sFSessionObjectPlayer, cdi cdi2) {
        return this.aaa(sFSessionObjectPlayer, cdi2);
    }

    private List aaa(SFSessionObjectPlayer sFSessionObjectPlayer, cdi cdi2, int n) {
        cec[] cecArray;
        cec[] cecArray2;
        Object object;
        cem cem22;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        if (cdi2.fqo() != null && cdi2.fqo().frv() != null) {
            for (cem cem22 : cdi2.fqo().frv()) {
                if (arrayList.size() >= n) {
                    return arrayList;
                }
                object = cem22 == null || !(cem22.frw() instanceof cdi) ? null : (cdi)cem22.frw();
                if (!dfu.add((cdi)object)) continue;
                arrayList.add(object);
            }
        }
        Iterator iterator = sFSessionObjectPlayer.bet() != null && sFSessionObjectPlayer.bet().hag() != null ? (cec)sFSessionObjectPlayer.bet().hag().fgb() : null;
        cem22 = sFSessionObjectPlayer.beu() != null && sFSessionObjectPlayer.beu().hag() != null ? (cec)sFSessionObjectPlayer.beu().hag().fgb() : null;
        object = this.aaa(sFSessionObjectPlayer, cdi2);
        if (object == cem22) {
            cec[] cecArray3 = new cec[2];
            cecArray3[0] = cem22;
            cecArray2 = cecArray3;
            cecArray3[1] = iterator;
        } else {
            cec[] cecArray4 = new cec[2];
            cecArray4[0] = iterator;
            cecArray2 = cecArray4;
            cecArray4[1] = cem22;
        }
        for (cec cec2 : cecArray = cecArray2) {
            if (cec2 == null || cec2.fqg() == null) continue;
            for (cdi cdi3 : cec2.fqg()) {
                if (arrayList.size() >= n) {
                    return arrayList;
                }
                if (cdi3 == null || cdi3 == cdi2 || arrayList.contains(cdi3) || !dfu.add(cdi3)) continue;
                arrayList.add(cdi3);
            }
        }
        return arrayList;
    }

    private cec aaa(SFSessionObjectPlayer sFSessionObjectPlayer, cdi cdi2) {
        cec cec2 = (cec)sFSessionObjectPlayer.bet().hag().fgb();
        if (cec2.ase(cdi2.getGUID()) != null || cec2.fqg().contains(cdi2)) {
            return cec2;
        }
        return (cec)sFSessionObjectPlayer.beu().hag().fgb();
    }
}

