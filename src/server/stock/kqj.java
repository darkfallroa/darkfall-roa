// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew$SFSkillRequirement;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$QuestTypes;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFResourceAndQuantity;
import spenefett.gamelogic.framework.quest.definition.SFQuestDefinition$SFRewards;
import spenefett.gamelogic.framework.quest.definition.SFSimpleQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.quest.SFQuestAcceptVerifyResults;
import spenefett.gamelogic.message.stats.StatsQuestMessageTypes;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class kqj
extends fuq
implements lct {
    private final ckg kGM = new ckg(this);
    private final kjr bhJ = new kjr(this);
    private final hcn kGN = new hcn();
    private final bvn kGO = new bvn();
    private final jli hQs = new jli();
    private final lyi kGP = new lyi();
    private final han kGQ = new han(this.hQs);
    private final oo kGR = new oo();
    private final Map dHs = kvs.cgz();
    private final Map kGS = kvs.cgz();
    private final Map kGT = kvs.cgz();
    private int aIR = 0;
    private final List kGU = kvs.cgD();
    private final Map kGV = kvs.cgz();
    private final Map kGW = kvs.cgz();
    private int kGX = 0;
    private final Map kGY = kvs.cgz();
    private final Map kGZ = kvs.cgz();

    public kqj() {
        super(true);
    }

    public String getVendorName() {
        if (this.fZT != null) {
            return this.fZT.getVendorName();
        }
        return "";
    }

    public void b(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        if (sFComplexQuestDefinitionNew != null) {
            if (this.Initialized) {
                SFGUID sFGUID = sFComplexQuestDefinitionNew.getQuestDefinitionGuid();
                if (sFGUID == null) {
                    dkh.c(5, "SFInteractionLogicQuestServer", "registerQuest() QUEST DEF GUID IS NULL.Can not happen");
                    assert (false);
                    return;
                }
                this.dHs.put(sFGUID, sFComplexQuestDefinitionNew);
            }
            this.kGS.put(sFComplexQuestDefinitionNew.Name, sFComplexQuestDefinitionNew);
            return;
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.kGS.values()) {
                SFGUID sFGUID = sFComplexQuestDefinitionNew.getQuestDefinitionGuid();
                if (sFGUID == null) {
                    dkh.c(5, "SFInteractionLogicQuestServer", "initialize() QUEST GUID IS NULL Can not happen");
                    assert (false) : "Can not happen";
                    continue;
                }
                this.dHs.put(sFComplexQuestDefinitionNew.getQuestDefinitionGuid(), sFComplexQuestDefinitionNew);
            }
            this.kGM.setGUID(this.MessageDelegator.DT());
            this.kGN.setGUID(this.MessageDelegator.DT());
            this.bhJ.setGUID(this.MessageDelegator.DT());
            this.hQs.setGUID(this.MessageDelegator.DT());
            this.kGQ.setGUID(this.MessageDelegator.DT());
            this.kGP.setGUID(this.MessageDelegator.DT());
            this.kGR.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.kGM);
            this.MessageDelegator.a(this.kGN);
            this.MessageDelegator.a(this.bhJ);
            this.MessageDelegator.a(this.hQs);
            this.MessageDelegator.a(this.kGQ);
            this.MessageDelegator.a(this.kGP);
            this.MessageDelegator.a(this.kGR);
            this.bhJ.g(this.dHs);
            this.kGM.g(this.dHs);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.ceo();
        this.cep();
        this.ceq();
        this.ceu();
        this.cev();
        this.cer();
        this.ces();
    }

    private void a(ho ho2) {
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), ho2.mu);
        ggn2.wb(32);
        ggn2.j(this.aIR);
        this.MessageDelegator.w(ggn2);
        this.kGT.put(this.aIR, ho2);
        ++this.aIR;
    }

    private void a(ho ho2, SFGUID sFGUID) {
        if (this.dHs.isEmpty()) {
            dkh.c(5, "SFInteractionLogicQuestServer", "handleQuestAccept() QuestDefinition Map EMPTY!Player : " + sFGUID + " Tried to accept quest " + ho2.mt);
            return;
        }
        if (!this.dHs.containsKey(ho2.mt)) {
            dkh.c(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Vendor doesn't have this quest guid " + ho2.mt);
            dkh.c(5, "SFInteractionLogicQuestServer", "handleQuestAccept() From Player " + ho2.my);
            dkh.c(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Reactivation " + ho2.mx);
            return;
        }
        if (this.bhJ.S(sFGUID, ho2.mt)) {
            dkh.c(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Quest " + ho2.mt + " is already active for Player " + sFGUID);
            return;
        }
        if (this.kGM.afK().containsKey(sFGUID) || this.kGM.afL().containsKey(sFGUID)) {
            dkh.c(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Player " + sFGUID + "already getting a quest.");
            ivx ivx2 = (ivx)this.MessageDelegator.a(11786, this.getGUID(), sFGUID);
            ivx2.cW = SFQuestAcceptVerifyResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
            ivx2.edd = ho2.mt.getObjectGUID();
            this.MessageDelegator.w(ivx2);
            return;
        }
        if (ho2.mx) {
            if (this.kGN.c(sFGUID, ho2.mu, null, new int[0], null)) {
                this.kGM.a(sFGUID, ho2);
                return;
            }
            dkh.c(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Already got an questaccept pending for this guid" + ho2.mu);
            assert (false) : " ONE REACTIVATION PER TIME  PSOGUID " + sFGUID;
            return;
        }
        int[] nArray = this.cet();
        ArrayList arrayList = kvs.cgy();
        int[] nArray2 = new int[this.dHs.size()];
        int n2 = 0;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.dHs.values()) {
            arrayList.add(sFComplexQuestDefinitionNew.SolvedQuestsRequirement);
            nArray2[n2] = sFComplexQuestDefinitionNew.ID;
            ++n2;
        }
        if (this.kGN.c(sFGUID, ho2.mu, nArray, nArray2, arrayList)) {
            this.kGM.a(sFGUID, ho2);
            return;
        }
        dkh.c(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Already got an questaccept pending for this guid" + ho2.mu);
        ivx ivx3 = (ivx)this.MessageDelegator.a(11786, this.getGUID(), sFGUID);
        ivx3.cW = SFQuestAcceptVerifyResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
        ivx3.edd = ho2.mt.getObjectGUID();
        this.MessageDelegator.w(ivx3);
    }

    private void ceo() {
        if (this.kGM.afK().isEmpty()) {
            return;
        }
        Iterator iterator = this.kGM.afK().keySet().iterator();
        while (iterator.hasNext()) {
            Object object;
            SFGUID sFGUID = (SFGUID)iterator.next();
            if (this.kGN.iE(sFGUID)) {
                dkh.c(5, "SFInteractionLogicQuestServer", "checkPendingVerifications() harvestForQuestVerify Has Failed");
                iterator.remove();
                continue;
            }
            if (!this.kGN.iD(sFGUID)) continue;
            eew eew2 = this.kGN.iF(sFGUID);
            if (eew2 == null) {
                dkh.c(5, "SFInteractionLogicQuestServer", "checkPendingVerifications() SOMETHING SERIOUSLY WRONG WITH THE LOGIC HERE.");
                assert (false);
                iterator.remove();
                continue;
            }
            ipz ipz2 = (ipz)this.kGM.afK().get(sFGUID);
            if (ipz2 == null) {
                dkh.c(5, "SFInteractionLogicQuestServer", "checkPendingVerifications() NO PENDING VERIFICATION.");
                assert (false);
                iterator.remove();
                continue;
            }
            ArrayList arrayList = kvs.Il(5);
            ArrayList arrayList2 = kvs.Il(5);
            ArrayList arrayList3 = kvs.Il(5);
            Map map2 = this.kGM.a(sFGUID, eew2, !ipz2.jdK);
            for (Map.Entry entry : map2.entrySet()) {
                object = (Integer)entry.getKey();
                gms gms2 = (gms)entry.getValue();
                ffu ffu2 = (ffu)gms2.fGI;
                Integer n2 = (Integer)gms2.fGJ;
                if (ffu2 != null) {
                    arrayList.add(ffu2);
                    continue;
                }
                arrayList2.add(object);
                arrayList3.add(n2);
            }
            Object object3 = new int[arrayList2.size()];
            int[] object22 = new int[arrayList3.size()];
            assert (((Object)object3).length == object22.length);
            for (int i2 = 0; i2 < object22.length; ++i2) {
                object3[i2] = (Integer)arrayList2.get(i2);
                object22[i2] = (Integer)arrayList3.get(i2);
            }
            object = (bif)this.MessageDelegator.a(11788, this.getGUID(), ipz2.cC());
            ((bif)object).mv = ipz2.mv;
            ((bif)object).mu = ipz2.mu;
            ((bif)object).ctV = arrayList.toArray(new ffu[arrayList.size()]);
            ((bif)object).ctT = (int[])object3;
            ((bif)object).ctU = object22;
            this.MessageDelegator.a(ipz2, (SFMessageBase)object);
            this.MessageDelegator.w((SFMessageBase)object);
            iterator.remove();
        }
    }

    private void cep() {
        if (this.kGM.afL().isEmpty()) {
            return;
        }
        Iterator iterator = this.kGM.afL().keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            if (this.kGN.iH(sFGUID)) {
                dkh.c(5, "SFInteractionLogicQuestServer", "checkPendingAccepts() QuestAcceptHarvest FAILED FOR THIS PSOGUID: " + sFGUID);
                this.kGN.iI(sFGUID);
                iterator.remove();
                continue;
            }
            if (!this.kGN.iG(sFGUID)) continue;
            eew eew2 = this.kGN.iI(sFGUID);
            if (eew2 == null) {
                dkh.c(5, "SFInteractionLogicQuestServer", "checkPendingAccepts() SOMETHING SERIOUSLY WRONG HERE. The Harvest result was NULL!");
                iterator.remove();
                assert (false);
                continue;
            }
            Iterator iterator2 = ((Collection)this.kGM.afL().get(sFGUID)).iterator();
            assert (iterator2 != null);
            while (iterator2.hasNext()) {
                Object object;
                Object object2;
                Object object3;
                ho ho2 = (ho)iterator2.next();
                int n2 = 0;
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = null;
                if (ho2.mx) {
                    n2 = ho2.mz;
                    sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(ho2.mt);
                    if (sFComplexQuestDefinitionNew == null) {
                        dkh.c(5, "SFInteractionLogicQuestServer", "checkPendingAccepts() NO ENTRY IN QUEST DEFINITION MAP FOR  " + ho2.mt);
                        iterator2.remove();
                        assert (false) : " CAN NOT HAPPEN.";
                        object3 = (ivx)this.MessageDelegator.a(11786, this.getGUID(), eew2.fhp);
                        ((ivx)object3).cW = -1;
                        ((ivx)object3).edd = ho2.mt.getObjectGUID();
                        this.MessageDelegator.w((SFMessageBase)object3);
                        continue;
                    }
                    object3 = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
                    if (object3 == null) {
                        dkh.c(5, "SFInteractionLogicQuestServer", "checkPendingAccepts() INVALID SUB QUEST INDEX [" + n2 + "] For Quest " + sFComplexQuestDefinitionNew.Name + " From Player " + ho2.my);
                        iterator2.remove();
                        object2 = (ivx)this.MessageDelegator.a(11786, this.getGUID(), eew2.fhp);
                        ((ivx)object2).cW = -1;
                        ((ivx)object2).edd = sFComplexQuestDefinitionNew.ID;
                        this.MessageDelegator.w((SFMessageBase)object2);
                        continue;
                    }
                    eew2.fhv = true;
                    eew2.mz = n2;
                    switch (((SFSimpleQuestDefinitionNew)object3).Type) {
                        case KILL_QUEST: 
                        case USE_SKILL_ON_OBJECT_QUEST: 
                        case CREATE_OBJECT_QUEST: {
                            eew2.mB = ho2.mB;
                            eew2.mA = ho2.mA;
                            break;
                        }
                    }
                } else {
                    object3 = this.kGM.a(sFGUID, eew2, ho2.mt, false);
                    assert (object3 != null);
                    sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)((hir)object3).fGI;
                    if (sFComplexQuestDefinitionNew == null) {
                        object2 = SFQuestAcceptVerifyResults.getValueByOrdinal((Integer)((hir)object3).fGJ);
                        switch (bdv.clV[((Enum)object2).ordinal()]) {
                            case 1: {
                                this.hQs.lb(eew2.gQ);
                                break;
                            }
                            case 2: {
                                this.hQs.lc(eew2.gQ);
                                break;
                            }
                            case 3: {
                                this.hQs.ld(eew2.gQ);
                                break;
                            }
                            case 4: {
                                this.hQs.le(eew2.gQ);
                                break;
                            }
                            case 5: {
                                this.hQs.lf(eew2.gQ);
                                break;
                            }
                            case 6: {
                                this.hQs.lg(eew2.gQ);
                                break;
                            }
                            case 7: 
                            case 8: 
                            case 9: 
                            case 10: 
                            case 11: 
                            case 12: {
                                this.hQs.lh(eew2.gQ);
                                break;
                            }
                            case 13: {
                                this.hQs.li(eew2.gQ);
                                break;
                            }
                            case 14: {
                                this.hQs.lj(eew2.gQ);
                                break;
                            }
                            case 15: {
                                this.hQs.lk(eew2.gQ);
                                break;
                            }
                            default: {
                                assert (false);
                                break;
                            }
                        }
                        if (ho2.mw) {
                            object = (ivx)this.MessageDelegator.a(11786, this.getGUID(), sFGUID);
                            ((ivx)object).edd = ho2.mt.getObjectGUID();
                            ((ivx)object).cW = (Integer)((hir)object3).fGJ;
                            this.MessageDelegator.w((SFMessageBase)object);
                        }
                        iterator2.remove();
                        continue;
                    }
                    object2 = (Long)((hir)object3).fGK;
                    if (object2 != null && (Long)object2 > 0L) {
                        this.hQs.b(eew2.gQ, (Long)object2);
                        continue;
                    }
                    n2 = this.c(sFComplexQuestDefinitionNew.ID, eew2.fhp, false);
                }
                if (this.a(sFComplexQuestDefinitionNew, this.kGX, n2)) {
                    object3 = new aja();
                    ((aja)object3).a(eew2);
                    this.kGN.a(sFGUID, eew2.gQ, this.kGX, (aja)object3);
                    this.kGU.add(this.kGX);
                    ++this.kGX;
                    if (!ho2.mx) {
                        Object object4;
                        Object object622;
                        object2 = new Integer[eew2.fhg.size() + 1];
                        System.arraycopy(eew2.fhg.toArray(), 0, object2, 0, eew2.fhg.size());
                        object2[eew2.fhg.size()] = sFComplexQuestDefinitionNew.ID;
                        eew2.fhg.clear();
                        for (Object object622 : object2) {
                            eew2.fhg.add(object622);
                        }
                        object = kvs.cgy();
                        ArrayList arrayList = kvs.cgy();
                        ArrayList arrayList2 = kvs.cgy();
                        object622 = this.kGM.a(sFGUID, eew2, false);
                        for (Map.Entry entry : object622.entrySet()) {
                            object4 = (Integer)entry.getKey();
                            gms gms2 = (gms)object622.get(object4);
                            ffu ffu2 = (ffu)gms2.fGI;
                            Integer n3 = (Integer)gms2.fGJ;
                            if (ffu2 != null) {
                                object.add(ffu2);
                                continue;
                            }
                            arrayList.add(object4);
                            arrayList2.add(n3);
                        }
                        Object object7 = new int[arrayList.size()];
                        int[] object52 = new int[arrayList2.size()];
                        assert (((Object)object7).length == object52.length);
                        for (int i2 = 0; i2 < object52.length; ++i2) {
                            object7[i2] = (Integer)arrayList.get(i2);
                            object52[i2] = (Integer)arrayList2.get(i2);
                        }
                        object4 = (bif)this.MessageDelegator.a(11788, this.getGUID(), ho2.cC());
                        ((bif)object4).mv = ho2.mv;
                        ((bif)object4).mu = ho2.mu;
                        ((bif)object4).ctV = object.toArray(new ffu[object.size()]);
                        ((bif)object4).ctT = (int[])object7;
                        ((bif)object4).ctU = object52;
                        this.MessageDelegator.a(ho2, (SFMessageBase)object4);
                        this.MessageDelegator.w((SFMessageBase)object4);
                    }
                }
                iterator2.remove();
            }
            if (iterator2.hasNext()) continue;
            iterator.remove();
        }
    }

    private void ceq() {
        if (this.kGU.isEmpty()) {
            return;
        }
        Iterator iterator = this.kGU.iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            if (this.kGN.yJ(n2) || this.kGN.yG(n2)) {
                this.a(n2, iterator, null);
                continue;
            }
            if (!this.kGN.yI(n2) || !this.kGN.yF(n2)) continue;
            aja aja2 = this.kGN.yK(n2);
            ktx ktx2 = this.kGN.yH(n2);
            iterator.remove();
            if (aja2 == null || ktx2 == null) {
                assert (false);
                continue;
            }
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(ktx2.Mh());
            if (sFComplexQuestDefinitionNew == null) {
                assert (false);
                continue;
            }
            boolean bl2 = aja2.fhv;
            int n3 = aja2.mz;
            int n4 = bl2 ? n3 : this.c(sFComplexQuestDefinitionNew.ID, aja2.fhp, true);
            fkx fkx2 = this.kGP.a(sFComplexQuestDefinitionNew, this.getGUID(), aja2.fhp, bl2);
            fkx2.ha(sFComplexQuestDefinitionNew.getQuestDefinitionGuid());
            fkx2.tF(n4);
            if (!this.kGP.a(fkx2, ktx2, n4)) {
                assert (false);
                continue;
            }
            String string = this.kGO.a(sFComplexQuestDefinitionNew, (eew)aja2);
            if (n4 == 0) {
                if (string != null && string.length() > 0 && !bl2) {
                    this.hQs.a(string, aja2.gQ, this.getVendorName());
                }
                this.a(fkx2, string);
            } else {
                this.a(fkx2, 0, 0, string);
            }
            if (!bl2) {
                String string2 = this.kGO.a(sFComplexQuestDefinitionNew, aja2, n4);
                this.hQs.g(string2, aja2.gQ);
            }
            boolean bl3 = !bl2 ? true : this.a(fkx2, n4, aja2, sFComplexQuestDefinitionNew);
            this.kGR.a(aja2.cp(), aja2.xf(), this.fZT.cp(), sFComplexQuestDefinitionNew, aja2.xg());
            this.bhJ.a(fkx2, this.getGUID(), aja2.gQ, this.getVendorName(), bl3, n4);
            ivx ivx2 = (ivx)this.MessageDelegator.a(11786, this.getGUID(), aja2.fhp);
            ivx2.cW = SFQuestAcceptVerifyResults.SUCCESSFULL.ordinal();
            ivx2.edd = sFComplexQuestDefinitionNew.ID;
            this.MessageDelegator.w(ivx2);
        }
    }

    private boolean a(fkx fkx2, int n2, aja aja2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        kss kss2 = fkx2.tG(fkx2.aQC());
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = SFQuestDefinition$QuestTypes.getValueByOrdinal(kss2.IF());
        switch (sFQuestDefinition$QuestTypes) {
            case DELIVERY_QUEST: 
            case TALK_QUEST: {
                return false;
            }
        }
        int[] nArray = aja2.mA;
        int[] nArray2 = aja2.mB;
        if (nArray == null || nArray2 == null || nArray.length == 0 || nArray2.length == 0) {
            return true;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        switch (sFQuestDefinition$QuestTypes) {
            case KILL_QUEST: {
                return this.a(nArray, nArray2, kss2, fkx2, sFSimpleQuestDefinitionNew, aja2);
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                return this.b(nArray, nArray2, kss2, fkx2, sFSimpleQuestDefinitionNew, aja2);
            }
            case CREATE_OBJECT_QUEST: {
                return this.c(nArray, nArray2, kss2, fkx2, sFSimpleQuestDefinitionNew, aja2);
            }
            case GATHER_QUEST: {
                return true;
            }
        }
        assert (false) : sFQuestDefinition$QuestTypes;
        return false;
    }

    private boolean a(int[] nArray, int[] nArray2, kss kss2, fkx fkx2, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, aja aja2) {
        boolean bl2 = false;
        ift ift2 = (ift)kss2;
        Map map2 = ift2.bCH();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n2 = nArray[i2];
            int n3 = nArray2[i2];
            if (!map2.containsKey(n2)) {
                String string = lft.Jn(n2);
                ift2.lS(false);
                return true;
            }
            if (fkx2.aQK()) {
                map2.put(n2, n3);
                ift2.lS(false);
                return true;
            }
            int n4 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2);
            map2.put(n2, n3);
            if (n4 <= n3) continue;
            ift2.lS(false);
            bl2 = true;
        }
        ift2.lS(!bl2);
        return bl2;
    }

    private boolean b(int[] nArray, int[] nArray2, kss kss2, fkx fkx2, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, aja aja2) {
        fvy fvy2 = (fvy)kss2;
        int n2 = fvy2.ir();
        int n3 = nArray[0];
        int n4 = nArray2[0];
        if (n3 != n2) {
            String string = lft.Jn(n3);
            return true;
        }
        int n5 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n3);
        fvy2.hc(n4);
        if (n5 > n4) {
            return true;
        }
        fvy2.jj(true);
        return false;
    }

    private boolean c(int[] nArray, int[] nArray2, kss kss2, fkx fkx2, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, aja aja2) {
        boolean bl2 = false;
        ldc ldc2 = (ldc)kss2;
        Map map2 = ldc2.ckv();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n2 = nArray[i2];
            int n3 = nArray2[i2];
            if (!map2.containsKey(n2)) {
                String string = lft.Jn(n2);
                dkh.c(5, "SFInteractionLogicQuestServer", "registerCreateTargets() Not Stored Resource Type [" + n2 + "] With Name [" + string);
                for (Integer n4 : map2.keySet()) {
                    String string2 = lft.Jn(n4);
                    String string3 = this.getVendorName();
                    dkh.c(5, "SFInteractionLogicQuestServer", "registerCreateTargets() Actual Stored Resource Type [" + n4 + "] With Name [" + string2);
                    dkh.c(5, "SFInteractionLogicQuestServer", "registerCreateTargets() QuestName :" + fkx2.aQG() + " Vendor :" + string3 + " SubIndex :" + fkx2.aQC());
                    dkh.c(5, "SFInteractionLogicQuestServer", "registerCreateTargets() Start Quest From The Beginning For Player " + fkx2.aQD());
                }
                ldc2.hY(false);
                return true;
            }
            int n5 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2);
            map2.put(n2, n3);
            if (n5 <= n3) continue;
            ldc2.hY(false);
            bl2 = true;
        }
        ldc2.hY(!bl2);
        return bl2;
    }

    private int c(int n2, SFGUID sFGUID, boolean bl2) {
        Object object;
        Comparable comparable;
        Object object2;
        Object object3;
        Map map2 = this.kGM.afN();
        Object object4 = map2.entrySet().iterator();
        while (object4.hasNext()) {
            object3 = object4.next();
            object2 = (SFGUID)object3.getKey();
            comparable = (gms)object3.getValue();
            object = (Map)((gms)comparable).bfS();
            for (Map.Entry entry : object.entrySet()) {
                int n3 = (Integer)entry.getKey();
                if (n2 != n3 || !((SFGUID)object2).equals(sFGUID)) continue;
                Integer n4 = (Integer)object.get(n3);
                if (bl2) {
                    object4.remove();
                    this.bhJ.m(n3, this.getGUID(), sFGUID);
                }
                return n4;
            }
        }
        object4 = this.kGM.afM();
        object3 = object4.entrySet().iterator();
        while (object3.hasNext()) {
            object2 = (Map.Entry)object3.next();
            comparable = (SFGUID)object2.getKey();
            object = (gms)object2.getValue();
            Map map3 = (Map)((gms)object).bfS();
            for (Map.Entry entry : map3.entrySet()) {
                int n5 = (Integer)entry.getKey();
                if (n2 != n5 || !((SFGUID)comparable).equals(sFGUID)) continue;
                Integer n6 = (Integer)map3.get(n5);
                if (bl2) {
                    object3.remove();
                    this.bhJ.n(n5, this.getGUID(), sFGUID);
                }
                return n6;
            }
        }
        return 0;
    }

    private void cer() {
        if (this.kGV.isEmpty()) {
            return;
        }
        Iterator iterator = this.kGV.keySet().iterator();
        block4: while (iterator.hasNext()) {
            Cloneable cloneable;
            Object object;
            Integer n2 = (Integer)iterator.next();
            SFMessageBase sFMessageBase = (SFMessageBase)this.kGV.get(n2);
            assert (sFMessageBase != null);
            switch (sFMessageBase.caC()) {
                case 10249: {
                    this.c(sFMessageBase, n2, iterator);
                    continue block4;
                }
                case 10253: {
                    this.d(sFMessageBase, n2, iterator);
                    continue block4;
                }
            }
            if (this.kGN.yJ(n2)) {
                this.kGN.yK(n2);
                object = (SFMessageBase)this.kGV.get(n2);
                if (object == null) {
                    assert (false);
                    iterator.remove();
                    if (!(sFMessageBase instanceof csy)) continue;
                    cloneable = ((csy)sFMessageBase).Mh();
                    this.bhJ.lP((SFGUID)cloneable);
                    continue;
                }
                assert (object instanceof eye);
                cloneable = (eye)object;
                this.a((eye)cloneable, null);
                iterator.remove();
                continue;
            }
            if (!this.kGN.yI(n2)) continue;
            object = this.kGN.yK(n2);
            cloneable = (SFMessageBase)this.kGV.get(n2);
            if (cloneable == null) {
                assert (false);
                iterator.remove();
                this.bhJ.lP(((ktx)object).Mh());
                continue;
            }
            assert (cloneable instanceof eye);
            eye eye2 = (eye)cloneable;
            this.a(eye2, (aja)object);
            iterator.remove();
        }
    }

    private void ces() {
        if (this.kGW.isEmpty()) {
            return;
        }
        Iterator iterator = this.kGW.keySet().iterator();
        while (iterator.hasNext()) {
            Object object;
            Object object2;
            Integer n2 = (Integer)iterator.next();
            int n3 = n2;
            if (this.kGN.yG(n3)) {
                object2 = (SFGUID)this.kGW.get(n2);
                assert (object2 != null);
                object = this.bhJ.lS((SFGUID)object2);
                this.a(n3, iterator, (fkx)object);
                continue;
            }
            if (!this.kGN.yF(n3)) continue;
            object2 = this.kGN.yH(n3);
            if (object2 == null) {
                assert (false);
                iterator.remove();
                continue;
            }
            object = (SFComplexQuestDefinitionNew)this.dHs.get(((ktx)object2).Mh());
            if (object == null) {
                assert (false);
                iterator.remove();
                continue;
            }
            SFGUID sFGUID = (SFGUID)this.kGW.get(n2);
            assert (sFGUID != null);
            fkx fkx2 = this.bhJ.lS(sFGUID);
            if (fkx2 == null) {
                return;
            }
            if (!this.kGP.a(fkx2, (ktx)object2, fkx2.aQC())) {
                assert (false);
                iterator.remove();
                continue;
            }
            this.bhJ.g(fkx2);
            iterator.remove();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11787: {
                this.a((ipz)sFMessageBase);
                break;
            }
            case 5636: {
                this.b((apm)sFMessageBase);
                break;
            }
            case 11785: {
                this.b((ho)sFMessageBase);
                break;
            }
            case 10246: {
                this.b((csy)sFMessageBase);
                break;
            }
            case 10249: {
                this.a((ec)sFMessageBase);
                break;
            }
            case 10253: {
                this.b((mf)sFMessageBase);
                break;
            }
            case 10255: {
                this.a((lfo)sFMessageBase);
                break;
            }
            case 10257: {
                this.a((ftj)sFMessageBase);
                break;
            }
            case 10244: {
                this.a((cuu)sFMessageBase);
                break;
            }
            case 10261: {
                this.a((fkk)sFMessageBase);
                break;
            }
            case 22789: {
                this.a((kgz)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((lpv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        int n2 = lpv2.aXI;
        int n3 = lpv2.lqP;
        int n4 = lpv2.lqO;
        SFGUID sFGUID = lpv2.lqR;
        dkh.c(5, "SFInteractionLogicQuestServer", "handleSystemMessageSendingErrorMessage() Message Type " + n4 + " Tag " + n3 + " ToGUID " + sFGUID + " Failed With Reason " + lpv.LD(n2));
        switch (n4) {
            case 5635: {
                this.kGT.remove(n3);
            }
        }
    }

    private void a(ipz ipz2) {
        boolean bl2 = ipz2.jdK;
        if (!bl2) {
            assert (ipz2.mv != null);
            this.b(ipz2);
            return;
        }
        this.b(ipz2.jdL, ipz2);
    }

    private void b(ipz ipz2) {
        SFGUID sFGUID = ipz2.mu;
        if (sFGUID == null) {
            return;
        }
        ggn ggn2 = (ggn)this.MessageDelegator.a(5635, this.getGUID(), sFGUID);
        ggn2.wb(32);
        ggn2.j(this.aIR);
        this.MessageDelegator.w(ggn2);
        this.kGT.put(this.aIR, ipz2);
        ++this.aIR;
    }

    private void b(apm apm2) {
        int n2 = apm2.ac();
        SFGUID sFGUID = apm2.my;
        if (n2 < 0) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        SFMessageBase sFMessageBase = (SFMessageBase)this.kGT.remove(apm2.ac());
        if (sFMessageBase == null) {
            assert (false);
            return;
        }
        if (sFMessageBase instanceof ipz) {
            this.a((ipz)sFMessageBase, sFGUID);
            return;
        }
        if (sFMessageBase instanceof ho) {
            this.a((ho)sFMessageBase, sFGUID);
            return;
        }
        assert (false) : "Unknown message type";
    }

    private void b(SFGUID sFGUID, ipz ipz2) {
        if (this.dHs.isEmpty()) {
            assert (false) : "Request to verify a quest came to this interaction quest server but QuestDefinitionMap is empty";
            this.c(ipz2);
            return;
        }
        ArrayList arrayList = kvs.cgy();
        int[] nArray = this.cet();
        int[] nArray2 = new int[this.dHs.size()];
        int n2 = 0;
        for (Object object : this.dHs.values()) {
            int[] nArray3 = ((SFComplexQuestDefinitionNew)object).SolvedQuestsRequirement;
            arrayList.add(nArray3);
            nArray2[n2] = ((SFComplexQuestDefinitionNew)object).ID;
            ++n2;
        }
        if (this.kGN.d(sFGUID, ipz2.mu, nArray, nArray2, arrayList)) {
            this.kGM.a(sFGUID, ipz2);
        } else {
            Object object;
            object = new int[nArray2.length];
            for (int i2 = 0; i2 < ((Object)object).length; ++i2) {
                object[i2] = SFQuestAcceptVerifyResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
            }
            bif bif2 = (bif)this.MessageDelegator.a(11788, this.getGUID(), ipz2.cC());
            bif2.mv = ipz2.mv;
            bif2.mu = ipz2.mu;
            bif2.ctV = new ffu[0];
            bif2.ctT = nArray2;
            bif2.ctU = (int[])object;
            this.MessageDelegator.a(ipz2, bif2);
            this.MessageDelegator.w(bif2);
        }
    }

    private void b(ho ho2) {
        if (ho2.mu == null) {
            return;
        }
        if (ho2.mt == null) {
            return;
        }
        if (ho2.mv == null) {
            return;
        }
        if (!this.dHs.containsKey(ho2.mt)) {
            return;
        }
        if (ho2.mw && ho2.my == null) {
            return;
        }
        if (ho2.mx) {
            if (ho2.my == null) {
                return;
            }
            this.a(ho2, ho2.my);
            return;
        }
        this.a(ho2);
    }

    private void a(cuu cuu2) {
        int n2 = cuu2.ajC();
        switch (n2) {
            case 8: {
                this.c(cuu2);
                break;
            }
            case 7: {
                this.b(cuu2);
                break;
            }
            case 3: {
                SFGUID sFGUID = cuu2.ajD();
                if (sFGUID == null) {
                    return;
                }
                gms gms2 = (gms)this.bhJ.ccf().get(sFGUID);
                if (gms2 == null) {
                    return;
                }
                fkx fkx2 = (fkx)gms2.getFirst();
                SFGUID sFGUID2 = (SFGUID)gms2.bfS();
                kss kss2 = fkx2.tG(fkx2.aQC());
                if (kss2 == null) {
                    return;
                }
                this.bhJ.a(kss2, fkx2, sFGUID2);
                SFGUID sFGUID3 = fkx2.aQF();
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(sFGUID3);
                this.hQs.a(fkx2, sFGUID2, sFComplexQuestDefinitionNew.RestartIfCancelled);
                this.a(fkx2, 3, 0, null);
                break;
            }
            case 9: {
                SFGUID sFGUID = cuu2.ajD();
                gms gms3 = (gms)this.bhJ.ccf().get(sFGUID);
                if (gms3 == null) {
                    return;
                }
                fkx fkx3 = (fkx)gms3.getFirst();
                SFGUID sFGUID4 = (SFGUID)gms3.bfS();
                kss kss3 = fkx3.tG(fkx3.aQC());
                this.bhJ.a(kss3, fkx3, sFGUID4);
                break;
            }
            default: {
                assert (false) : "Unhandled SetQuestStateMessage Type [" + n2 + "]";
                break;
            }
        }
    }

    private void b(cuu cuu2) {
        SFGUID sFGUID = cuu2.ajD();
        SFGUID sFGUID2 = cuu2.cC();
        gms gms2 = (gms)this.bhJ.ccf().get(sFGUID);
        fkx fkx2 = (fkx)gms2.getFirst();
        SFGUID sFGUID3 = (SFGUID)gms2.bfS();
        if (fkx2 == null) {
            assert (false) : "Complex Quest is null";
            return;
        }
        kss kss2 = fkx2.tG(fkx2.aQC());
        if (kss2.cfW()) {
            this.bhJ.d(fkx2, kss2.bCK());
        } else {
            this.bhJ.lO(fkx2.aQA());
        }
        this.hQs.b(sFGUID3, fkx2, fkx2.FB());
        this.bhJ.U(sFGUID, sFGUID2);
        this.a(fkx2, 2, 0, null);
    }

    private void c(cuu cuu2) {
        SFGUID sFGUID = cuu2.ajD();
        int n2 = cuu2.ajG();
        Map map2 = this.bhJ.ccf();
        assert (map2.containsKey(sFGUID));
        if (!map2.containsKey(sFGUID)) {
            return;
        }
        gms gms2 = (gms)map2.get(sFGUID);
        fkx fkx2 = (fkx)gms2.fGI;
        kss kss2 = fkx2.tG(n2);
        SFGUID sFGUID2 = (SFGUID)gms2.fGJ;
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
        this.a(fkx2, kss2, sFComplexQuestDefinitionNew, sFGUID2);
    }

    private void a(fkx fkx2, kss kss2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID) {
        boolean bl2 = fkx2.aQK();
        if (!bl2) {
            this.bhJ.a(kss2, fkx2, sFGUID);
            boolean bl3 = sFComplexQuestDefinitionNew.RestartIfFailed || fkx2.aQC() == 0;
            this.hQs.a(sFGUID, fkx2, bl3);
            this.a(fkx2, 2, 0, null);
            return;
        }
        this.b(fkx2, kss2, sFComplexQuestDefinitionNew, sFGUID);
    }

    private void b(fkx fkx2, kss kss2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID) {
        int n2;
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
        kss kss3 = fkx2.tG(fkx2.aQC());
        assert (kss3 instanceof ift);
        ift ift2 = (ift)kss3;
        int n3 = ift2.getScore();
        boolean bl2 = n3 >= (n2 = sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity());
        boolean bl3 = ift2.isChainQuest();
        ift2.lS(true);
        if (!bl2) {
            this.bhJ.a(kss2, fkx2, sFGUID);
            this.bhJ.c(fkx2, this.getGUID());
            this.hQs.b(fkx2, sFGUID, n3);
            this.a(fkx2, 2, 0, null);
            return;
        }
        ec ec2 = (ec)this.MessageDelegator.a(10249, fkx2.aQD(), this.getGUID());
        ec2.m(sFGUID);
        ec2.cP(fkx2.aQA());
        this.hQs.a(fkx2, sFGUID, ift2.getScore());
        if (!bl3) {
            this.bhJ.lO(fkx2.aQA());
            this.kGN.a(fkx2.aQD(), sFGUID, this.kGX, null);
            this.kGV.put(this.kGX, ec2);
            ++this.kGX;
            return;
        }
        this.bhJ.lO(fkx2.aQA());
        this.bhJ.lN(fkx2.aQA());
        if (!this.a((eye)ec2, fkx2.aQF().getObjectGUID())) {
            this.kGN.a(fkx2.aQD(), sFGUID, this.kGX, null);
            this.kGV.put(this.kGX, ec2);
            ++this.kGX;
        }
    }

    private void a(fkk fkk2) {
        Comparable comparable;
        int n2;
        int n3;
        int[] nArray = fkk2.ctT;
        if (nArray == null || nArray.length == 0) {
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[nArray.length];
        block0: for (n3 = 0; n3 < nArray.length; ++n3) {
            n2 = nArray[n3];
            for (Object object : this.dHs.keySet()) {
                comparable = (SFComplexQuestDefinitionNew)this.dHs.get(object);
                int n4 = comparable.ID;
                assert (comparable.ID == ((SFGUID)object).getObjectGUID()) : "Can not happen.This mean that someone change quest IDS";
                if (n4 != n2) continue;
                sFGUIDArray[n3] = object;
                continue block0;
            }
        }
        for (n3 = 0; n3 < sFGUIDArray.length; ++n3) {
            Object object;
            if (sFGUIDArray[n3] != null) continue;
            n2 = fkk2.ctT[n3];
            String string = hsj.bwE().qo(n2);
            object = this.getVendorName();
            comparable = fkk2.cC();
            sFGUIDArray[n3] = bvd.cVR;
        }
        gvh gvh2 = (gvh)this.MessageDelegator.a(10262, this.getGUID(), fkk2.cC());
        gvh2.ctT = nArray;
        gvh2.hJU = sFGUIDArray;
        this.MessageDelegator.w(gvh2);
    }

    private void a(ipz ipz2, SFGUID sFGUID) {
        if (this.dHs.size() > 0) {
            this.c(sFGUID, ipz2);
        } else {
            this.c(ipz2);
        }
    }

    private void c(ipz ipz2) {
        Object var2_2 = null;
        bif bif2 = (bif)this.MessageDelegator.a(11788, this.getGUID(), ipz2.cC());
        bif2.ctV = var2_2;
        bif2.mv = ipz2.mv;
        bif2.mu = ipz2.mu;
        this.MessageDelegator.a(ipz2, bif2);
        this.MessageDelegator.w(bif2);
    }

    private void c(SFGUID sFGUID, ipz ipz2) {
        if (this.dHs.isEmpty()) {
            assert (false) : "Request to verify a quest came to this interaction quest server but QuestDefinitionMap is empty";
            this.c(ipz2);
            return;
        }
        ArrayList arrayList = kvs.cgy();
        int[] nArray = this.cet();
        int[] nArray2 = new int[this.dHs.size()];
        int n2 = 0;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.dHs.values()) {
            int[] nArray3 = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
            arrayList.add(nArray3);
            nArray2[n2] = sFComplexQuestDefinitionNew.ID;
            ++n2;
        }
        if (!this.kGN.d(sFGUID, ipz2.mu, nArray, nArray2, arrayList)) {
            this.c(ipz2);
            return;
        }
        this.kGM.a(sFGUID, ipz2);
    }

    private void a(kgz kgz2) {
        this.bhJ.lT(kgz2.cC());
    }

    private int[] cet() {
        int[] nArray = null;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.dHs.values()) {
            nArray = new int[sFComplexQuestDefinitionNew.SkillRequirement.length];
            int n2 = 0;
            SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
            for (int i2 = 0; i2 < sFComplexQuestDefinitionNew$SFSkillRequirementArray.length; ++i2) {
                SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = sFComplexQuestDefinitionNew$SFSkillRequirementArray[i2];
                String string = sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName;
                int n3 = hsj.bvJ().getType(string);
                assert (n3 > 0) : "ResourseType For [" + string + "] was not found";
                if (n3 != -1) {
                    nArray[n2] = n3;
                    ++n2;
                    continue;
                }
                sFComplexQuestDefinitionNew$SFSkillRequirementArray[i2] = null;
            }
        }
        return nArray;
    }

    private void a(fkx fkx2, String string) {
        bcg bcg2 = (bcg)this.MessageDelegator.a(3593, this.getGUID(), bvd.cZm);
        bcg2.setMessageType(StatsQuestMessageTypes.StoreActiveQuest.ordinal());
        bcg2.gW(fkx2.aQD().getObjectSpaceGUID());
        bcg2.gX(fkx2.aQF().getObjectGUID());
        bcg2.cf(false);
        bcg2.du(this.getVendorName());
        bcg2.dv(this.qC(string));
        this.MessageDelegator.w(bcg2);
    }

    public String qC(String string) {
        if (string != null && !string.equals("")) {
            StringBuffer stringBuffer = new StringBuffer();
            char[] cArray = string.toCharArray();
            block3: for (int i2 = 0; i2 < cArray.length; ++i2) {
                switch (cArray[i2]) {
                    case '\'': 
                    case ';': 
                    case '\\': {
                        stringBuffer.append("\\" + cArray[i2]);
                        continue block3;
                    }
                    default: {
                        stringBuffer.append(cArray[i2]);
                    }
                }
            }
            string = stringBuffer.toString();
            return string.replaceAll("\r\n", "\n");
        }
        return null;
    }

    private void a(fkx fkx2, int n2, int n3, String string) {
        bcg bcg2 = (bcg)this.MessageDelegator.a(3593, this.getGUID(), bvd.cZm);
        bcg2.setMessageType(StatsQuestMessageTypes.UpdateQuestState.ordinal());
        bcg2.gW(fkx2.aQD().getObjectSpaceGUID());
        bcg2.gX(fkx2.aQF().getObjectGUID());
        bcg2.gY(n2);
        bcg2.cf(false);
        if (fkx2.aQK()) {
            bcg2.hc(n3);
        }
        if (n2 == 0) {
            bcg2.dv(this.qC(string));
        }
        if (n2 == 1) {
            bcg2.ha(fkx2.aQC());
        } else if (fkx2.aQC() > 0) {
            bcg2.ha(fkx2.aQC() - 1);
        } else {
            bcg2.ha(0);
        }
        bcg2.gZ(fkx2.aQC());
        this.MessageDelegator.w(bcg2);
    }

    private void k(fkx fkx2) {
        bcg bcg2 = (bcg)this.MessageDelegator.a(3593, this.getGUID(), bvd.cZm);
        bcg2.setMessageType(StatsQuestMessageTypes.SetActiveCurrentSubQuest.ordinal());
        bcg2.gW(fkx2.aQD().getObjectSpaceGUID());
        bcg2.gX(fkx2.aQF().getObjectGUID());
        bcg2.gZ(fkx2.aQC());
        bcg2.cf(false);
        this.MessageDelegator.w(bcg2);
    }

    private boolean a(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n2, int n3) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n3);
        if (sFSimpleQuestDefinitionNew == null) {
            assert (false) : "Complex Quest Def Name :" + sFComplexQuestDefinitionNew.Name + " Current SubQuest :" + n3;
            return false;
        }
        if (!this.a(sFSimpleQuestDefinitionNew, sFComplexQuestDefinitionNew.Name)) {
            assert (false) : "Target Vendor not set";
            return false;
        }
        String string = sFSimpleQuestDefinitionNew.QuestEndNpcName;
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = sFSimpleQuestDefinitionNew.Type;
        switch (sFQuestDefinition$QuestTypes) {
            case TALK_QUEST: {
                if (!this.a(sFSimpleQuestDefinitionNew.Rewards)) {
                    assert (false);
                    return false;
                }
                this.kGN.a(string, n2, sFComplexQuestDefinitionNew.getQuestDefinitionGuid(), false, sFSimpleQuestDefinitionNew.NonAliveTarget);
                return true;
            }
            case KILL_QUEST: 
            case USE_SKILL_ON_OBJECT_QUEST: 
            case CREATE_OBJECT_QUEST: 
            case DELIVERY_QUEST: 
            case GATHER_QUEST: {
                if (!this.d(sFSimpleQuestDefinitionNew.TargetedResources)) {
                    assert (false);
                    return false;
                }
                if (!this.a(sFSimpleQuestDefinitionNew.Rewards)) {
                    assert (false);
                    return false;
                }
                this.kGN.a(string, n2, sFComplexQuestDefinitionNew.getQuestDefinitionGuid(), sFSimpleQuestDefinitionNew.isChainQuest(), sFSimpleQuestDefinitionNew.NonAliveTarget);
                return true;
            }
        }
        assert (false);
        return false;
    }

    private boolean d(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        if (sFQuestDefinition$SFResourceAndQuantityArray == null) {
            return false;
        }
        for (int i2 = 0; i2 < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i2) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i2];
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            int n2 = sFQuestDefinition$SFResourceAndQuantity.Amount;
            if (hsj.bvJ().getType(string) == -1 && hsj.bvK().getType(string) == -1) {
                return false;
            }
            if (n2 > 0) continue;
            return false;
        }
        return true;
    }

    private boolean a(SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray) {
        if (sFQuestDefinition$SFRewardsArray == null) {
            return true;
        }
        for (int i2 = 0; i2 < sFQuestDefinition$SFRewardsArray.length; ++i2) {
            SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFQuestDefinition$SFRewardsArray[i2];
            String string = sFQuestDefinition$SFRewards.ResourceName;
            if (hsj.bvJ().getType(string) != -1) continue;
            return false;
        }
        return true;
    }

    private boolean a(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, String string) {
        String string2 = sFSimpleQuestDefinitionNew.QuestEndNpcName;
        return string2 != null && !string2.trim().equals("") || (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST || sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.KILL_QUEST) && sFSimpleQuestDefinitionNew.isChainQuest();
    }

    private void b(csy csy2) {
        if (!this.bhJ.a(csy2)) {
            return;
        }
        gms gms2 = (gms)this.bhJ.ccf().get(csy2.Mh());
        fkx fkx2 = (fkx)gms2.getFirst();
        kss kss2 = fkx2.tG(fkx2.aQC());
        assert (SFQuestDefinition$QuestTypes.isValidOrdinal(kss2.IF())) : "Can not Happen.Update Code";
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = SFQuestDefinition$QuestTypes.getValueByOrdinal(kss2.IF());
        switch (sFQuestDefinition$QuestTypes) {
            case GATHER_QUEST: {
                fac fac2 = (fac)kss2;
                int[] nArray = new int[fac2.aLy().size()];
                int[] nArray2 = new int[fac2.aLy().size()];
                int n2 = 0;
                if (fac2.aLx() && fac2.cfW()) {
                    Iterator iterator = fac2.aLy().keySet().iterator();
                    while (iterator.hasNext()) {
                        int n3 = (Integer)iterator.next();
                        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
                        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
                        int n4 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n3);
                        nArray[n2] = n3;
                        nArray2[n2] = n4;
                        ++n2;
                    }
                    this.bhJ.b(fkx2, csy2.cD(), nArray, nArray2, csy2);
                    break;
                }
                if (fac2.cfW()) {
                    this.bhJ.d(fkx2, fac2.bCK());
                }
                return;
            }
            case CREATE_OBJECT_QUEST: {
                ldc ldc2 = (ldc)kss2;
                int[] nArray = new int[ldc2.ckv().size()];
                int[] nArray3 = new int[ldc2.ckv().size()];
                int n5 = 0;
                if (ldc2.aLx() && ldc2.cfW()) {
                    Iterator iterator = ldc2.ckv().keySet().iterator();
                    while (iterator.hasNext()) {
                        int n6 = (Integer)iterator.next();
                        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
                        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
                        int n7 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n6);
                        nArray[n5] = n6;
                        nArray3[n5] = n7;
                        ++n5;
                    }
                    this.bhJ.c(fkx2, csy2.cD(), nArray, nArray3, csy2);
                    break;
                }
                if (ldc2.cfW()) {
                    this.bhJ.d(fkx2, ldc2.bCK());
                }
                return;
            }
            default: {
                if (kss2.IF() == SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()) {
                    this.bhJ.T(csy2.Mh(), csy2.cD());
                }
                if (kss2.cfW()) {
                    this.bhJ.d(fkx2, kss2.bCK());
                }
                this.bhJ.lO(csy2.Mh());
                this.bhJ.lN(csy2.Mh());
                if (this.a((eye)csy2, fkx2.aQF().getObjectGUID())) break;
                this.kGN.a(csy2.cC(), csy2.cD(), this.kGX, null);
                this.kGV.put(this.kGX, csy2);
                ++this.kGX;
            }
        }
        this.bhJ.V(csy2.Mh(), csy2.ajv());
    }

    private boolean a(eye eye2, int n2) {
        if (this.bhJ.lQ(eye2.Mh()) && this.HL(n2)) {
            ArrayList arrayList = kvs.cgy();
            int[] nArray = this.cet();
            int[] nArray2 = new int[this.dHs.size()];
            int n3 = 0;
            for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.dHs.values()) {
                int[] nArray3 = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
                arrayList.add(nArray3);
                nArray2[n3] = sFComplexQuestDefinitionNew.ID;
                ++n3;
            }
            this.kGN.a(eye2.cC(), eye2.cD(), this.kGX, null, nArray, nArray2, arrayList);
            this.kGV.put(this.kGX, eye2);
            ++this.kGX;
            return true;
        }
        return false;
    }

    private boolean HL(int n2) {
        for (SFGUID sFGUID : this.dHs.keySet()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(sFGUID);
            int[] nArray = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                if (nArray[i2] != n2) continue;
                return true;
            }
        }
        return false;
    }

    private boolean h(int n2, List list) {
        int n3;
        int[] nArray;
        ArrayList arrayList = kvs.cgy();
        for (Object object : this.dHs.keySet()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(object);
            if (list.contains(sFComplexQuestDefinitionNew.ID) || sFComplexQuestDefinitionNew.ID == n2) continue;
            nArray = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
            for (n3 = 0; n3 < nArray.length; ++n3) {
                if (nArray[n3] != n2) continue;
                arrayList.add(sFComplexQuestDefinitionNew);
            }
        }
        boolean bl2 = true;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : arrayList) {
            nArray = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
            if (nArray.length == 1) {
                return true;
            }
            for (n3 = 0; n3 < nArray.length; ++n3) {
                if (nArray[n3] == n2 || list.contains(nArray[n3])) continue;
                bl2 = false;
                break;
            }
            if (!bl2) continue;
            return true;
        }
        return false;
    }

    private void a(lfo lfo2) {
        SFGUID sFGUID = lfo2.cD();
        SFGUID sFGUID2 = lfo2.Mh();
        if (sFGUID2 == null) {
            return;
        }
        if (!this.bhJ.R(sFGUID2, SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal())) {
            return;
        }
        int n2 = lfo2.cle();
        assert (n2 > 0);
        Map map2 = this.bhJ.ccf();
        gms gms2 = (gms)map2.get(sFGUID2);
        if (gms2 == null) {
            return;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        assert (fkx2 != null);
        kss kss2 = fkx2.tG(fkx2.aQC());
        assert (kss2 != null);
        assert (kss2.IF() == SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()) : "Can not happen";
        fac fac2 = (fac)kss2;
        if (fac2.aLz()) {
            return;
        }
        if (fac2.sh(n2)) {
            int[] nArray;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
            assert (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.GATHER_QUEST);
            int n3 = lfo2.cld();
            int n4 = fac2.si(n2);
            int n5 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2);
            String string = fac2.sj(n2);
            if ((n4 < n3 && n4 < n5 || n4 == 0 && n3 == 0) && !fac2.aLx() && !lfo2.cjB()) {
                this.hQs.a(n3, n5, string, sFGUID);
            }
            if (n4 > n3 && n3 < n5 && !lfo2.cjB()) {
                this.hQs.a(n3, n5, string, sFGUID, sFComplexQuestDefinitionNew.Name);
            }
            fac2.aS(n2, n3);
            if (fac2.aLy().size() != sFSimpleQuestDefinitionNew.TargetedResources.length) {
                return;
            }
            for (int n6 : nArray = sFSimpleQuestDefinitionNew.getTargetedTypes()) {
                int n7;
                n4 = fac2.si(n6);
                if (n4 >= (n7 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n6))) continue;
                if (fac2.cfW()) {
                    fac2.of(false);
                    fac2.hY(false);
                    this.bhJ.d(fkx2, fac2.bCK());
                }
                return;
            }
            if (!fac2.aLx()) {
                this.kGN.a(lfo2.cC(), sFGUID, this.kGX, null);
                this.kGY.put(this.kGX, lfo2);
                ++this.kGX;
            }
            fac2.hY(true);
        }
    }

    private void ceu() {
        if (this.kGY.isEmpty()) {
            return;
        }
        Iterator iterator = this.kGY.keySet().iterator();
        while (iterator.hasNext()) {
            Integer n2 = (Integer)iterator.next();
            int n3 = n2;
            SFMessageBase sFMessageBase = (SFMessageBase)this.kGY.get(n2);
            assert (sFMessageBase != null);
            assert (sFMessageBase.caC() == 10255);
            this.a(sFMessageBase, n3, iterator);
        }
    }

    private void a(SFMessageBase sFMessageBase, int n2, Iterator iterator) {
        lfo lfo2 = (lfo)sFMessageBase;
        SFGUID sFGUID = lfo2.Mh();
        if (sFGUID == null) {
            return;
        }
        gms gms2 = (gms)this.bhJ.ccf().get(lfo2.Mh());
        if (gms2 == null) {
            SFGUID sFGUID2 = lfo2.cC();
            dkh.c(5, "SFInteractionLogicQuestServer", "gatherSubQuestEndVerifyMethod() There is no active quest with id " + sFGUID + " For Player " + sFGUID2);
            return;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        kss kss2 = fkx2.tG(fkx2.aQC());
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
        assert (sFComplexQuestDefinitionNew != null);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
        assert (sFSimpleQuestDefinitionNew != null);
        if (kss2.IF() == SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()) {
            if (this.kGN.yJ(n2)) {
                this.kGN.yK(n2);
                iterator.remove();
                fac fac2 = (fac)kss2;
                SFGUID sFGUID3 = kss2.bCK();
                if (!fac2.aLx()) {
                    return;
                }
                if (!fac2.cfW()) {
                    fac2.of(true);
                    this.bhJ.b(fkx2, sFGUID3, true);
                }
                return;
            }
            if (this.kGN.yI(n2) && this.kGN.yF(n2)) {
                aja aja2 = this.kGN.yK(n2);
                String string = this.kGO.b(sFComplexQuestDefinitionNew, aja2, fkx2.aQC());
                if (!lfo2.cjB()) {
                    this.hQs.h(string, lfo2.cD());
                }
                iterator.remove();
                fac fac3 = (fac)kss2;
                SFGUID sFGUID4 = kss2.bCK();
                if (!fac3.aLx()) {
                    return;
                }
                if (!fac3.cfW()) {
                    fac3.of(true);
                    this.bhJ.b(fkx2, sFGUID4, true);
                }
            }
        }
    }

    private void a(ftj ftj2) {
        SFGUID sFGUID = ftj2.cD();
        SFGUID sFGUID2 = ftj2.Mh();
        if (sFGUID2 == null) {
            SFGUID sFGUID3 = ftj2.cC();
            dkh.c(5, "SFInteractionLogicQuestServer", "handleCreateObjectVerify() Player " + sFGUID3 + " QUESTGUID IS NULL.");
            return;
        }
        if (!this.bhJ.R(sFGUID2, SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal())) {
            return;
        }
        int n2 = ftj2.ajt();
        assert (n2 > 0);
        Map map2 = this.bhJ.ccf();
        gms gms2 = (gms)map2.get(sFGUID2);
        if (gms2 == null) {
            SFGUID sFGUID4 = ftj2.cC();
            dkh.c(5, "SFInteractionLogicQuestServer", "handleCreateObjectVerify() There is no active quest with id " + sFGUID2 + " For Player " + sFGUID4);
            assert (false);
            return;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        kss kss2 = fkx2.tG(fkx2.aQC());
        assert (kss2.IF() == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()) : "Can not happen";
        ldc ldc2 = (ldc)kss2;
        if (ldc2.aLz()) {
            return;
        }
        if (ldc2.IQ(n2)) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
            assert (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST);
            int n3 = ftj2.aWw();
            int n4 = ldc2.IR(n2);
            int n5 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2);
            String string = ldc2.IS(n2);
            ldc2.ca(n2, n4 + n3);
            if (!ldc2.aLx() && n4 < n5) {
                int[] nArray;
                this.hQs.b(n4 + n3, n5, string, sFGUID);
                if (ldc2.ckv().size() != sFSimpleQuestDefinitionNew.TargetedResources.length) {
                    return;
                }
                for (int n6 : nArray = sFSimpleQuestDefinitionNew.getTargetedTypes()) {
                    int n7;
                    n4 = ldc2.IR(n6);
                    if (n4 >= (n7 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n6))) continue;
                    return;
                }
                this.kGN.a(ftj2.cC(), sFGUID, this.kGX, null);
                this.kGZ.put(this.kGX, ftj2);
                ++this.kGX;
                ldc2.hY(true);
            }
        }
    }

    private void cev() {
        if (this.kGZ.isEmpty()) {
            return;
        }
        Iterator iterator = this.kGZ.keySet().iterator();
        while (iterator.hasNext()) {
            Integer n2 = (Integer)iterator.next();
            int n3 = n2;
            SFMessageBase sFMessageBase = (SFMessageBase)this.kGZ.get(n2);
            assert (sFMessageBase != null);
            assert (sFMessageBase.caC() == 10257);
            this.b(sFMessageBase, n3, iterator);
        }
    }

    private void b(SFMessageBase sFMessageBase, int n2, Iterator iterator) {
        ftj ftj2 = (ftj)sFMessageBase;
        SFGUID sFGUID = ftj2.Mh();
        if (sFGUID == null) {
            return;
        }
        gms gms2 = (gms)this.bhJ.ccf().get(ftj2.Mh());
        if (gms2 == null) {
            this.bhJ.lP(sFGUID);
            return;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        kss kss2 = fkx2.tG(fkx2.aQC());
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
        assert (sFComplexQuestDefinitionNew != null);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
        assert (sFSimpleQuestDefinitionNew != null);
        if (kss2.IF() == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()) {
            if (this.kGN.yJ(n2)) {
                this.kGN.yK(n2);
                iterator.remove();
                ldc ldc2 = (ldc)kss2;
                SFGUID sFGUID2 = kss2.bCK();
                if (!ldc2.aLx()) {
                    return;
                }
                if (!ldc2.cfW()) {
                    ldc2.of(true);
                    this.bhJ.b(fkx2, sFGUID2, true);
                }
                return;
            }
            if (this.kGN.yI(n2) && this.kGN.yF(n2)) {
                aja aja2 = this.kGN.yK(n2);
                String string = this.kGO.b(sFComplexQuestDefinitionNew, aja2, fkx2.aQC());
                if (!aja2.fhv) {
                    this.hQs.h(string, ftj2.cD());
                }
                iterator.remove();
                ldc ldc3 = (ldc)kss2;
                SFGUID sFGUID3 = kss2.bCK();
                if (!ldc3.aLx()) {
                    return;
                }
                if (!ldc3.cfW()) {
                    ldc3.of(true);
                    this.bhJ.b(fkx2, sFGUID3, true);
                }
            }
        }
    }

    private void a(ec ec2) {
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray;
        SFGUID sFGUID = ec2.cD();
        SFGUID sFGUID2 = ec2.Mh();
        SFGUID sFGUID3 = ec2.cC();
        if (sFGUID2 == null) {
            return;
        }
        int n2 = ec2.getTargetResourceType();
        if (!this.bhJ.R(sFGUID2, SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal())) {
            return;
        }
        Map map2 = this.bhJ.ccf();
        gms gms2 = (gms)map2.get(sFGUID2);
        if (gms2 == null) {
            return;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        kss kss2 = fkx2.tG(fkx2.aQC());
        boolean bl2 = fkx2.aQK();
        assert (kss2.IF() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal());
        ift ift2 = (ift)kss2;
        if (!ift2.BT(n2)) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
        assert (sFComplexQuestDefinitionNew != null) : "Definition NULL For GUID " + fkx2.aQF() + " And Name " + fkx2.aQG();
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
        assert (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.KILL_QUEST) : " NOT KILL QUEST " + fkx2.aQC() + " And Name " + fkx2.aQG();
        int n3 = ift2.BU(n2);
        int n4 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2);
        if (!ift2.bCJ() && (n3 < n4 || sFComplexQuestDefinitionNew.isHighscoreEnabled())) {
            ift2.uE(n2);
        }
        if (bl2) {
            int n5;
            int n6 = ift2.getScore();
            if (n6 >= (n5 = sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity())) {
                if (!ift2.bCJ()) {
                    this.hQs.a(fkx2, sFSimpleQuestDefinitionNew.getParentResourceType(n2), sFGUID, n6);
                }
            } else {
                this.hQs.c(sFSimpleQuestDefinitionNew.getParentResourceType(n2), sFGUID, n6, n5);
            }
            return;
        }
        int n7 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2);
        if (!ift2.bCJ() && n3 < n4) {
            this.hQs.a(ift2.BU(n2), n7, sFSimpleQuestDefinitionNew.getParentResourceType(n2), sFGUID);
        }
        if (ift2.BU(n2) < n7) {
            return;
        }
        bhn bhn2 = (bhn)this.MessageDelegator.a(10248, this.getGUID(), fkx2.aQD());
        bhn2.K(ift2.BV(n2));
        bhn2.cP(fkx2.aQA());
        bhn2.cQ(fkx2.aQE());
        bhn2.hH(2);
        this.MessageDelegator.w(bhn2);
        for (SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity : sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources) {
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            int n8 = hsj.bvJ().getType(string);
            int n9 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n8);
            if (ift2.BU(n8) >= n9) continue;
            return;
        }
        ift2.lS(true);
        if (!ift2.isChainQuest()) {
            this.bhJ.lO(sFGUID2);
            this.kGN.a(sFGUID3, sFGUID, this.kGX, null);
            this.kGV.put(this.kGX, ec2);
            ++this.kGX;
            return;
        }
        this.bhJ.lO(ec2.Mh());
        this.bhJ.lN(ec2.Mh());
        if (!this.a((eye)ec2, fkx2.aQF().getObjectGUID())) {
            this.kGN.a(sFGUID3, sFGUID, this.kGX, null);
            this.kGV.put(this.kGX, ec2);
            ++this.kGX;
        }
    }

    private void c(SFMessageBase sFMessageBase, int n2, Iterator iterator) {
        ec ec2 = (ec)sFMessageBase;
        SFGUID sFGUID = ec2.Mh();
        SFGUID sFGUID2 = ec2.cC();
        int n3 = ec2.getTargetResourceType();
        SFGUID sFGUID3 = ec2.cD();
        if (sFGUID == null) {
            return;
        }
        gms gms2 = (gms)this.bhJ.ccf().get(sFGUID);
        if (gms2 == null) {
            this.bhJ.lP(ec2.Mh());
            return;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        assert (fkx2 != null);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
        assert (sFComplexQuestDefinitionNew != null);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
        assert (sFSimpleQuestDefinitionNew != null);
        if (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.KILL_QUEST) {
            if (this.kGN.yJ(n2)) {
                this.kGN.yK(n2);
                iterator.remove();
                if (sFSimpleQuestDefinitionNew.isChainQuest()) {
                    this.bhJ.lO(fkx2.aQA());
                    this.bhJ.c(fkx2, this.getGUID());
                    this.bhJ.U(fkx2.aQA(), fkx2.aQD());
                    this.bhJ.lP(fkx2.aQA());
                } else {
                    ift ift2 = (ift)fkx2.tG(fkx2.aQC());
                    SFGUID sFGUID4 = ift2.bCK();
                    if (!ift2.cfW()) {
                        this.bhJ.b(fkx2, sFGUID4, true);
                        ift2.of(true);
                    }
                }
                return;
            }
            if (this.kGN.yI(n2) && this.kGN.yF(n2)) {
                aja aja2 = this.kGN.yK(n2);
                String string = this.kGO.b(sFComplexQuestDefinitionNew, aja2, fkx2.aQC());
                this.hQs.h(string, sFGUID3);
                iterator.remove();
                if (sFSimpleQuestDefinitionNew.isChainQuest()) {
                    this.a((eye)ec2, aja2);
                } else {
                    ift ift3 = (ift)fkx2.tG(fkx2.aQC());
                    SFGUID sFGUID5 = ift3.bCK();
                    if (!ift3.cfW()) {
                        this.bhJ.b(fkx2, sFGUID5, true);
                        ift3.of(true);
                    }
                }
            }
        }
    }

    private void b(mf mf2) {
        SFGUID sFGUID = mf2.cD();
        SFGUID sFGUID2 = mf2.Mh();
        SFGUID sFGUID3 = mf2.cC();
        if (sFGUID2 == null) {
            return;
        }
        int n2 = mf2.ir();
        int n3 = mf2.getSkillResourceType();
        if (!this.bhJ.R(sFGUID2, SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal())) {
            return;
        }
        Map map2 = this.bhJ.ccf();
        gms gms2 = (gms)map2.get(sFGUID2);
        if (gms2 == null) {
            return;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        kss kss2 = fkx2.tG(fkx2.aQC());
        if (kss2 == null) {
            dkh.c(5, "SFInteractionLogicQuestServer", "handleUseSkillOnObjectQuestVerify() Quest is null");
            return;
        }
        assert (kss2.IF() == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal());
        if (!(kss2 instanceof fvy)) {
            dkh.c(5, "SFInteractionLogicQuestServer", "handleUseSkillOnObjectQuestVerify() Quest not a use skillon object: " + kss2.getClass().getSimpleName());
            return;
        }
        fvy fvy2 = (fvy)kss2;
        if (!fvy2.be(n3, n2)) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
        assert (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST);
        if (!fvy2.aWZ()) {
            fvy2.uE(n2);
        }
        int n4 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2);
        if (!fvy2.aWZ() && n4 > 1) {
            this.hQs.a(fvy2.getScore(), n2, n3, sFGUID, sFSimpleQuestDefinitionNew.ID);
        }
        if (fvy2.getScore() < n4) {
            return;
        }
        kvo kvo2 = (kvo)this.MessageDelegator.a(10252, this.getGUID(), fkx2.aQD());
        kvo2.aS(fvy2.ir());
        kvo2.aR(fvy2.getSkillResourceType());
        kvo2.cP(fkx2.aQA());
        kvo2.cQ(fkx2.aQE());
        kvo2.hH(2);
        this.MessageDelegator.w(kvo2);
        fvy2.jj(true);
        if (!fvy2.isChainQuest()) {
            this.bhJ.lO(sFGUID2);
            this.kGN.a(sFGUID3, sFGUID, this.kGX, null);
            this.kGV.put(this.kGX, mf2);
            ++this.kGX;
            return;
        }
        this.bhJ.lO(mf2.Mh());
        this.bhJ.lN(mf2.Mh());
        if (!this.a((eye)mf2, fkx2.aQF().getObjectGUID())) {
            this.kGN.a(mf2.cC(), sFGUID, this.kGX, null);
            this.kGV.put(this.kGX, mf2);
            ++this.kGX;
        }
    }

    private void d(SFMessageBase sFMessageBase, int n2, Iterator iterator) {
        mf mf2 = (mf)sFMessageBase;
        SFGUID sFGUID = mf2.Mh();
        if (sFGUID == null) {
            return;
        }
        gms gms2 = (gms)this.bhJ.ccf().get(mf2.Mh());
        if (gms2 == null) {
            this.bhJ.lP(sFGUID);
            return;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        kss kss2 = fkx2.tG(fkx2.aQC());
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
        assert (sFComplexQuestDefinitionNew != null);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
        assert (sFSimpleQuestDefinitionNew != null);
        if (kss2.IF() == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()) {
            if (this.kGN.yJ(n2)) {
                this.kGN.yK(n2);
                iterator.remove();
                if (sFSimpleQuestDefinitionNew.isChainQuest()) {
                    this.bhJ.lO(fkx2.aQA());
                    this.bhJ.c(fkx2, this.getGUID());
                    this.bhJ.U(fkx2.aQA(), fkx2.aQD());
                    this.bhJ.lP(fkx2.aQA());
                } else {
                    fvy fvy2 = (fvy)kss2;
                    SFGUID sFGUID2 = kss2.bCK();
                    if (!fvy2.cfW()) {
                        fvy2.of(true);
                        this.bhJ.b(fkx2, sFGUID2, true);
                    }
                }
                return;
            }
            if (this.kGN.yI(n2) && this.kGN.yF(n2)) {
                aja aja2 = this.kGN.yK(n2);
                String string = this.kGO.b(sFComplexQuestDefinitionNew, aja2, fkx2.aQC());
                this.hQs.h(string, mf2.cD());
                iterator.remove();
                if (sFSimpleQuestDefinitionNew.isChainQuest()) {
                    this.a((eye)mf2, aja2);
                } else {
                    fvy fvy3 = (fvy)kss2;
                    SFGUID sFGUID3 = kss2.bCK();
                    if (!fvy3.cfW()) {
                        fvy3.of(true);
                        this.bhJ.b(fkx2, sFGUID3, true);
                    }
                }
            }
        }
    }

    public void a(fkx fkx2, eye eye2) {
        if (!this.a(eye2, fkx2.aQF().getObjectGUID())) {
            this.kGN.a(eye2.cC(), eye2.cD(), this.kGX, null);
            this.kGV.put(this.kGX, eye2);
            ++this.kGX;
        }
    }

    private boolean a(eye eye2, aja aja2) {
        Object object;
        SFGUID sFGUID;
        SFGUID sFGUID2 = eye2.Mh();
        SFGUID sFGUID3 = sFGUID = aja2 != null ? aja2.fhp : null;
        if (sFGUID2 == null) {
            return false;
        }
        gms gms2 = (gms)this.bhJ.ccf().get(sFGUID2);
        if (gms2 == null) {
            this.bhJ.lP(eye2.Mh());
            return false;
        }
        fkx fkx2 = (fkx)gms2.getFirst();
        if (fkx2 == null) {
            this.bhJ.lP(eye2.Mh());
            return false;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.dHs.get(fkx2.aQF());
        assert (sFComplexQuestDefinitionNew != null);
        String string = null;
        if (aja2 == null) {
            string = "ERROR Could not Find the text";
            aja2 = new aja();
        } else {
            string = this.kGO.c(sFComplexQuestDefinitionNew, aja2, fkx2.aQC());
            if (string == null) {
                assert (false);
                string = "ERROR Could Not convert endtext";
            }
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(fkx2.aQC());
        String string2 = sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.QuestEndNpcName != null && !sFSimpleQuestDefinitionNew.NonAliveTarget ? sFSimpleQuestDefinitionNew.QuestEndNpcName : "";
        this.hQs.b(string, eye2.cD(), string2);
        kss kss2 = fkx2.tG(fkx2.aQC());
        this.kGR.b(aja2.cp(), aja2.xf(), kss2.bCK(), sFComplexQuestDefinitionNew, fkx2.aQC(), aja2.xg());
        int n2 = 0;
        if (!fkx2.aQK()) {
            this.kGQ.a(fkx2, sFComplexQuestDefinitionNew, 0, eye2.cD());
        } else {
            object = (ift)kss2;
            n2 = ((ift)object).getScore();
            this.kGQ.a(fkx2, sFComplexQuestDefinitionNew, n2, eye2.cD());
        }
        if (!fkx2.aQJ()) {
            fkx2.iM(true);
        }
        if (this.bhJ.lQ(fkx2.aQA())) {
            Map map2;
            object = this.kGO.a(sFComplexQuestDefinitionNew, aja2);
            if (object != null && ((String)object).length() > 0) {
                this.hQs.f((String)object, eye2.cD());
            }
            this.hQs.l(eye2.cD(), fkx2.aQG());
            this.kGR.b(aja2.cp(), aja2.xf(), this.fZT.cp(), sFComplexQuestDefinitionNew, aja2.xg());
            this.kGQ.a(fkx2, sFComplexQuestDefinitionNew);
            this.bhJ.a(fkx2, this.getGUID());
            this.bhJ.U(fkx2.aQA(), aja2.fhp);
            this.a(fkx2, 1, n2, null);
            int n3 = fkx2.aQF().getObjectGUID();
            if (this.h(n3, aja2.fhf) && !(map2 = this.kGM.a(fkx2.aQD(), aja2, true)).isEmpty()) {
                String string3 = this.getVendorName();
                this.hQs.m(eye2.cD(), string3);
            }
        } else {
            this.a(fkx2, aja2, sFComplexQuestDefinitionNew, eye2.cD());
            this.k(fkx2);
        }
        this.bhJ.lP(eye2.Mh());
        return true;
    }

    public void a(SFGUID sFGUID, int[] nArray, int[] nArray2, boolean[] blArray) {
        this.hQs.a(sFGUID, nArray, nArray2, blArray);
    }

    private void a(fkx fkx2, aja aja2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID) {
        kss kss2 = fkx2.tG(fkx2.aQC());
        this.bhJ.lR(fkx2.aQA());
        this.bhJ.a(fkx2, this.getGUID(), this.aOf(), aja2.fhp);
        String string = this.kGO.a(sFComplexQuestDefinitionNew, aja2, fkx2.aQC());
        this.hQs.g(string, sFGUID);
        if (this.a(sFComplexQuestDefinitionNew, this.kGX, fkx2.aQC())) {
            this.kGR.a(aja2.cp(), aja2.xf(), kss2.bCK(), sFComplexQuestDefinitionNew, fkx2.aQC(), aja2.xg());
            this.kGW.put(this.kGX, fkx2.aQA());
            ++this.kGX;
        }
    }

    private void a(int n2, Iterator iterator, fkx fkx2) {
        Comparable comparable;
        ktx ktx2;
        SFGUID sFGUID = null;
        if (fkx2 == null) {
            ktx2 = this.kGN.yK(n2);
            assert (ktx2 != null);
            sFGUID = ((aja)ktx2).gQ;
            comparable = ((aja)ktx2).cp();
            if (comparable == null) {
                // empty if block
            }
        }
        ktx2 = (jcr)this.kGN.yH(n2);
        iterator.remove();
        comparable = (SFComplexQuestDefinitionNew)this.dHs.get(ktx2.Mh());
        if (comparable == null) {
            return;
        }
        if (!((jcr)ktx2).bOB()) {
            if (fkx2 != null) {
                gms gms2 = (gms)this.bhJ.ccf().get(fkx2.aQA());
                int n3 = fkx2.aQC();
                kss kss2 = fkx2.tG(n3);
                String string = kss2.aQG();
                int n4 = ((SFComplexQuestDefinitionNew)comparable).getQuestDefinition((int)n3).ID;
                SFGUID sFGUID2 = fkx2.aQA();
                SFGUID sFGUID3 = fkx2.aQD();
                this.bhJ.lO(sFGUID2);
                this.bhJ.U(sFGUID2, sFGUID3);
                this.bhJ.c(fkx2, this.getGUID());
                this.a(fkx2, 4, 0, null);
                sFGUID = (SFGUID)gms2.fGJ;
            }
            this.dHs.remove(ktx2.Mh());
            this.kGS.remove(((SFComplexQuestDefinitionNew)comparable).Name);
            hsj.bwE().qs(((SFComplexQuestDefinitionNew)comparable).ID);
        }
        this.hQs.a((SFComplexQuestDefinitionNew)comparable, sFGUID);
    }

    public void g(SFGUID sFGUID, String string, String string2) {
        this.hQs.f(sFGUID, string, string2);
    }

    @Override
    public void setScheduledForRemoval() {
        this.MessageDelegator.bv(this.kGM.getGUID());
        this.MessageDelegator.bv(this.kGN.getGUID());
        this.MessageDelegator.bv(this.bhJ.getGUID());
        this.MessageDelegator.bv(this.hQs.getGUID());
        this.MessageDelegator.bv(this.kGQ.getGUID());
        this.MessageDelegator.bv(this.kGP.getGUID());
        this.MessageDelegator.bv(this.kGR.getGUID());
        super.setScheduledForRemoval();
    }

    public bvn cew() {
        return this.kGO;
    }
}

