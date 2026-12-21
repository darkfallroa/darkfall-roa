// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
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
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class cbv
extends bzs
implements cgj {
    private final cbb odx = new cbb(this);
    private final cam ody = new cam(this);
    private final cas odz = new cas();
    private final cay oea = new cay();
    private final cav oeb = new cav();
    private final cat oec = new cat();
    private final caw oed = new caw(this.oeb);
    private final cax oee = new cax();
    private final Map oef = ner.rzk();
    private final Map oeg = ner.rzk();
    private final Map oeh = ner.rzk();
    private int oei = 0;
    private final List oej = ner.rzo();
    private final Map oek = ner.rzk();
    private final Map oel = ner.rzk();
    private int oem = 0;
    private final Map oen = ner.rzk();
    private final Map oeo = ner.rzk();
    private boolean cdzj = false;
    private final List clpo = ner.rzj();
    private static final int cnkt = 21380;
    private static final SFVector3 cnku = new SFVector3(15521.6f, 214.83762f, -15601.5f);
    private static final float cnkv = 15.0f;

    public cbv() {
        super(true);
    }

    public String fge() {
        if (this.nuz != null) {
            return this.nuz.fge();
        }
        return "";
    }

    public void aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        if (sFComplexQuestDefinitionNew != null) {
            if (this.Initialized) {
                SFGUID sFGUID = sFComplexQuestDefinitionNew.getQuestDefinitionGuid();
                if (sFGUID == null) {
                    nhv.aav(5, "SFInteractionLogicQuestServer", "registerQuest() QUEST DEF GUID IS NULL.Can not happen");
                    assert (false);
                    return;
                }
                this.oef.put(sFGUID, sFComplexQuestDefinitionNew);
            }
            this.oeg.put(sFComplexQuestDefinitionNew.Name, sFComplexQuestDefinitionNew);
            return;
        }
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            super.initialize();
            for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.oeg.values()) {
                SFGUID sFGUID = sFComplexQuestDefinitionNew.getQuestDefinitionGuid();
                if (sFGUID == null) {
                    nhv.aav(5, "SFInteractionLogicQuestServer", "initialize() QUEST GUID IS NULL Can not happen");
                    assert (false) : "Can not happen";
                    continue;
                }
                this.oef.put(sFComplexQuestDefinitionNew.getQuestDefinitionGuid(), sFComplexQuestDefinitionNew);
            }
            this.odx.setGUID(this.MessageDelegator.kbu());
            this.odz.setGUID(this.MessageDelegator.kbu());
            this.ody.setGUID(this.MessageDelegator.kbu());
            this.oeb.setGUID(this.MessageDelegator.kbu());
            this.oed.setGUID(this.MessageDelegator.kbu());
            this.oec.setGUID(this.MessageDelegator.kbu());
            this.oee.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.odx);
            this.MessageDelegator.aaa(this.odz);
            this.MessageDelegator.aaa(this.ody);
            this.MessageDelegator.aaa(this.oeb);
            this.MessageDelegator.aaa(this.oed);
            this.MessageDelegator.aaa(this.oec);
            this.MessageDelegator.aaa(this.oee);
            this.ody.aam(this.oef);
            this.odx.aam(this.oef);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.fjn();
        this.fjo();
        this.fjp();
        this.fjt();
        this.fju();
        this.fjq();
        this.fjr();
        if (this.cdzj) {
            this.cdzj = false;
            if (this.clpo.isEmpty()) {
                this.bre(null);
            } else {
                int n = this.clpo.size();
                for (int i = 0; i < n; ++i) {
                    this.bre((SFGUID)this.clpo.get(i));
                }
                this.clpo.clear();
            }
        }
    }

    private void aab(fuj fuj2) {
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), fuj2.den);
        gdv2.cqr(32);
        gdv2.blt(this.oei);
        this.MessageDelegator.abd(gdv2);
        this.oeh.put(this.oei, fuj2);
        ++this.oei;
    }

    private void aaa(fuj fuj2, SFGUID sFGUID) {
        if (this.oef.isEmpty()) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleQuestAccept() QuestDefinition Map EMPTY!Player : " + String.valueOf(sFGUID) + " Tried to accept quest " + String.valueOf(fuj2.aigf));
            return;
        }
        if (!this.oef.containsKey(fuj2.aigf)) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Vendor doesn't have this quest guid " + String.valueOf(fuj2.aigf));
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleQuestAccept() From Player " + String.valueOf(fuj2.dgh));
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Reactivation " + fuj2.aigh);
            return;
        }
        if (this.ody.abj(sFGUID, fuj2.aigf)) {
            if (fuj2.aigh && this.ody.adr(sFGUID, fuj2.aigf)) {
                nhv.aav(3, "SFInteractionLogicQuestServer", "handleQuestAccept() reactivating quest " + String.valueOf(fuj2.aigf) + " for player " + String.valueOf(sFGUID) + " - dropped this vendor's stale copy from the previous session.");
            } else {
                nhv.aav(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Quest " + String.valueOf(fuj2.aigf) + " is already active for Player " + String.valueOf(sFGUID));
                return;
            }
        }
        if (this.odx.fih().containsKey(sFGUID) || this.odx.fii().containsKey(sFGUID)) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Player " + String.valueOf(sFGUID) + "already getting a quest.");
            fuk fuk2 = (fuk)this.MessageDelegator.aap(11786, this.getGUID(), sFGUID);
            fuk2.agn = SFQuestAcceptVerifyResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
            fuk2.aigi = fuj2.aigf.getObjectGUID();
            this.MessageDelegator.abd(fuk2);
            return;
        }
        if (fuj2.aigh) {
            if (this.odz.aaa(sFGUID, fuj2.den, null, new int[0], null)) {
                this.odx.aaa(sFGUID, fuj2);
                return;
            }
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Already got an questaccept pending for this guid" + String.valueOf(fuj2.den));
            assert (false) : " ONE REACTIVATION PER TIME  PSOGUID " + String.valueOf(sFGUID);
            return;
        }
        int[] nArray = this.fjs();
        ArrayList arrayList = ner.rzj();
        int[] nArray2 = new int[this.oef.size()];
        int n = 0;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.oef.values()) {
            arrayList.add(sFComplexQuestDefinitionNew.SolvedQuestsRequirement);
            nArray2[n] = sFComplexQuestDefinitionNew.ID;
            ++n;
        }
        if (this.odz.aaa(sFGUID, fuj2.den, nArray, nArray2, arrayList)) {
            this.odx.aaa(sFGUID, fuj2);
            return;
        }
        nhv.aav(5, "SFInteractionLogicQuestServer", "handleQuestAccept() Already got an questaccept pending for this guid" + String.valueOf(fuj2.den));
        fuk fuk3 = (fuk)this.MessageDelegator.aap(11786, this.getGUID(), sFGUID);
        fuk3.agn = SFQuestAcceptVerifyResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
        fuk3.aigi = fuj2.aigf.getObjectGUID();
        this.MessageDelegator.abd(fuk3);
    }

    private void fjn() {
        if (this.odx.fih().isEmpty()) {
            return;
        }
        Iterator iterator = this.odx.fih().keySet().iterator();
        while (iterator.hasNext()) {
            Object object;
            SFGUID sFGUID = (SFGUID)iterator.next();
            if (this.odz.ara(sFGUID)) {
                nhv.aav(5, "SFInteractionLogicQuestServer", "checkPendingVerifications() harvestForQuestVerify Has Failed");
                iterator.remove();
                continue;
            }
            if (!this.odz.aqz(sFGUID)) continue;
            cbe cbe2 = this.odz.arb(sFGUID);
            if (cbe2 == null) {
                nhv.aav(5, "SFInteractionLogicQuestServer", "checkPendingVerifications() SOMETHING SERIOUSLY WRONG WITH THE LOGIC HERE.");
                assert (false);
                iterator.remove();
                continue;
            }
            fuh fuh2 = (fuh)this.odx.fih().get(sFGUID);
            if (fuh2 == null) {
                nhv.aav(5, "SFInteractionLogicQuestServer", "checkPendingVerifications() NO PENDING VERIFICATION.");
                assert (false);
                iterator.remove();
                continue;
            }
            ArrayList arrayList = ner.dwb(5);
            ArrayList arrayList2 = ner.dwb(5);
            ArrayList arrayList3 = ner.dwb(5);
            Map map2 = this.odx.aaa(sFGUID, cbe2, !fuh2.aiga);
            for (Map.Entry entry : map2.entrySet()) {
                object = (Integer)entry.getKey();
                nhz nhz2 = (nhz)entry.getValue();
                cbi cbi2 = (cbi)nhz2.bszv;
                Integer n = (Integer)nhz2.bszw;
                if (cbi2 != null) {
                    arrayList.add(cbi2);
                    continue;
                }
                arrayList2.add(object);
                arrayList3.add(n);
            }
            Object object3 = new int[arrayList2.size()];
            int[] object22 = new int[arrayList3.size()];
            assert (((Object)object3).length == object22.length);
            for (int i = 0; i < object22.length; ++i) {
                object3[i] = (Integer)arrayList2.get(i);
                object22[i] = (Integer)arrayList3.get(i);
            }
            object = (fui)this.MessageDelegator.aap(11788, this.getGUID(), fuh2.aej());
            ((fui)object).eeq = fuh2.eeq;
            ((fui)object).den = fuh2.den;
            ((fui)object).aige = arrayList.toArray(new cbi[arrayList.size()]);
            ((fui)object).aigc = (int[])object3;
            ((fui)object).aigd = object22;
            this.MessageDelegator.aab(fuh2, (SFMessageBase)object);
            this.MessageDelegator.abd((SFMessageBase)object);
            iterator.remove();
        }
    }

    private void fjo() {
        if (this.odx.fii().isEmpty()) {
            return;
        }
        Iterator iterator = this.odx.fii().keySet().iterator();
        while (iterator.hasNext()) {
            SFGUID sFGUID = (SFGUID)iterator.next();
            if (this.odz.ard(sFGUID)) {
                nhv.aav(5, "SFInteractionLogicQuestServer", "checkPendingAccepts() QuestAcceptHarvest FAILED FOR THIS PSOGUID: " + String.valueOf(sFGUID));
                this.odz.are(sFGUID);
                iterator.remove();
                continue;
            }
            if (!this.odz.arc(sFGUID)) continue;
            cbe cbe2 = this.odz.are(sFGUID);
            if (cbe2 == null) {
                nhv.aav(5, "SFInteractionLogicQuestServer", "checkPendingAccepts() SOMETHING SERIOUSLY WRONG HERE. The Harvest result was NULL!");
                iterator.remove();
                assert (false);
                continue;
            }
            Iterator iterator2 = this.odx.fii().abp(sFGUID).iterator();
            assert (iterator2 != null);
            while (iterator2.hasNext()) {
                Object object;
                Object object2;
                Object object3;
                fuj fuj2 = (fuj)iterator2.next();
                int n = 0;
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = null;
                if (fuj2.aigh) {
                    n = fuj2.obg;
                    sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(fuj2.aigf);
                    if (sFComplexQuestDefinitionNew == null) {
                        nhv.aav(5, "SFInteractionLogicQuestServer", "checkPendingAccepts() NO ENTRY IN QUEST DEFINITION MAP FOR  " + String.valueOf(fuj2.aigf));
                        iterator2.remove();
                        assert (false) : " CAN NOT HAPPEN.";
                        object3 = (fuk)this.MessageDelegator.aap(11786, this.getGUID(), cbe2.oay);
                        ((fuk)object3).agn = -1;
                        ((fuk)object3).aigi = fuj2.aigf.getObjectGUID();
                        this.MessageDelegator.abd((SFMessageBase)object3);
                        continue;
                    }
                    object3 = sFComplexQuestDefinitionNew.getQuestDefinition(n);
                    if (object3 == null) {
                        nhv.aav(5, "SFInteractionLogicQuestServer", "checkPendingAccepts() INVALID SUB QUEST INDEX [" + n + "] For Quest " + sFComplexQuestDefinitionNew.Name + " From Player " + String.valueOf(fuj2.dgh));
                        iterator2.remove();
                        object2 = (fuk)this.MessageDelegator.aap(11786, this.getGUID(), cbe2.oay);
                        ((fuk)object2).agn = -1;
                        ((fuk)object2).aigi = sFComplexQuestDefinitionNew.ID;
                        this.MessageDelegator.abd((SFMessageBase)object2);
                        continue;
                    }
                    cbe2.obf = true;
                    cbe2.obg = n;
                    switch (((SFSimpleQuestDefinitionNew)object3).Type) {
                        case KILL_QUEST: 
                        case USE_SKILL_ON_OBJECT_QUEST: 
                        case CREATE_OBJECT_QUEST: {
                            cbe2.gcy = fuj2.gcy;
                            cbe2.gcx = fuj2.gcx;
                            break;
                        }
                    }
                } else {
                    object3 = this.odx.aaa(sFGUID, cbe2, fuj2.aigf, false);
                    assert (object3 != null);
                    sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)((nlc)object3).bszv;
                    if (sFComplexQuestDefinitionNew == null) {
                        object2 = SFQuestAcceptVerifyResults.getValueByOrdinal((Integer)((nlc)object3).bszw);
                        switch (cbw.oer[((Enum)object2).ordinal()]) {
                            case 1: {
                                this.oeb.arf(cbe2.aom);
                                break;
                            }
                            case 2: {
                                this.oeb.arg(cbe2.aom);
                                break;
                            }
                            case 3: {
                                this.oeb.arh(cbe2.aom);
                                break;
                            }
                            case 4: {
                                this.oeb.ari(cbe2.aom);
                                break;
                            }
                            case 5: {
                                this.oeb.arj(cbe2.aom);
                                break;
                            }
                            case 6: {
                                this.oeb.ark(cbe2.aom);
                                break;
                            }
                            case 7: 
                            case 8: 
                            case 9: 
                            case 10: 
                            case 11: 
                            case 12: {
                                this.oeb.arl(cbe2.aom);
                                break;
                            }
                            case 13: {
                                this.oeb.arm(cbe2.aom);
                                break;
                            }
                            case 14: {
                                this.oeb.arn(cbe2.aom);
                                break;
                            }
                            case 15: {
                                this.oeb.aro(cbe2.aom);
                                break;
                            }
                            default: {
                                assert (false);
                                break;
                            }
                        }
                        if (fuj2.aigg) {
                            object = (fuk)this.MessageDelegator.aap(11786, this.getGUID(), sFGUID);
                            ((fuk)object).aigi = fuj2.aigf.getObjectGUID();
                            ((fuk)object).agn = (Integer)((nlc)object3).bszw;
                            this.MessageDelegator.abd((SFMessageBase)object);
                        }
                        iterator2.remove();
                        continue;
                    }
                    object2 = (Long)((nlc)object3).bszx;
                    if (object2 != null && (Long)object2 > 0L) {
                        this.oeb.aac(cbe2.aom, (Long)object2);
                        continue;
                    }
                    n = this.aab(sFComplexQuestDefinitionNew.ID, cbe2.oay, false);
                }
                if (this.aaa(sFComplexQuestDefinitionNew, this.oem, n)) {
                    object3 = new cbf();
                    ((cbf)object3).aaa(cbe2);
                    this.odz.aaa(sFGUID, cbe2.aom, this.oem, (cbf)object3);
                    this.oej.add(this.oem);
                    ++this.oem;
                    if (!fuj2.aigh) {
                        Object object4;
                        Object object622;
                        object2 = new Integer[cbe2.oap.size() + 1];
                        System.arraycopy(cbe2.oap.toArray(), 0, object2, 0, cbe2.oap.size());
                        object2[cbe2.oap.size()] = sFComplexQuestDefinitionNew.ID;
                        cbe2.oap.clear();
                        for (Object object622 : object2) {
                            cbe2.oap.add(object622);
                        }
                        object = ner.rzj();
                        ArrayList arrayList = ner.rzj();
                        ArrayList arrayList2 = ner.rzj();
                        object622 = this.odx.aaa(sFGUID, cbe2, false);
                        for (Map.Entry entry : object622.entrySet()) {
                            object4 = (Integer)entry.getKey();
                            nhz nhz2 = (nhz)object622.get(object4);
                            cbi cbi2 = (cbi)nhz2.bszv;
                            Integer n2 = (Integer)nhz2.bszw;
                            if (cbi2 != null) {
                                object.add(cbi2);
                                continue;
                            }
                            arrayList.add(object4);
                            arrayList2.add(n2);
                        }
                        Object object7 = new int[arrayList.size()];
                        int[] object52 = new int[arrayList2.size()];
                        assert (((Object)object7).length == object52.length);
                        for (int i = 0; i < object52.length; ++i) {
                            object7[i] = (Integer)arrayList.get(i);
                            object52[i] = (Integer)arrayList2.get(i);
                        }
                        object4 = (fui)this.MessageDelegator.aap(11788, this.getGUID(), fuj2.aej());
                        ((fui)object4).eeq = fuj2.eeq;
                        ((fui)object4).den = fuj2.den;
                        ((fui)object4).aige = object.toArray(new cbi[object.size()]);
                        ((fui)object4).aigc = (int[])object7;
                        ((fui)object4).aigd = object52;
                        this.MessageDelegator.aab(fuj2, (SFMessageBase)object4);
                        this.MessageDelegator.abd((SFMessageBase)object4);
                    }
                }
                iterator2.remove();
            }
            if (iterator2.hasNext()) continue;
            iterator.remove();
        }
    }

    private void fjp() {
        if (this.oej.isEmpty()) {
            return;
        }
        Iterator iterator = this.oej.iterator();
        while (iterator.hasNext()) {
            boolean bl;
            int n = (Integer)iterator.next();
            if (this.odz.bao(n) || this.odz.bal(n)) {
                this.aaa(n, iterator, null);
                continue;
            }
            if (!this.odz.ban(n) || !this.odz.bak(n)) continue;
            cbf cbf2 = this.odz.bap(n);
            cbc cbc2 = this.odz.bam(n);
            iterator.remove();
            if (cbf2 == null || cbc2 == null) {
                assert (false);
                continue;
            }
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cbc2.fio());
            if (sFComplexQuestDefinitionNew == null) {
                assert (false);
                continue;
            }
            boolean bl2 = cbf2.obf;
            int n2 = cbf2.obg;
            Integer n3 = bl2 ? null : this.aaf(sFComplexQuestDefinitionNew.ID, cbf2.oay, true);
            boolean bl3 = bl = n3 != null;
            int n4 = bl2 ? n2 : (bl ? n3 : 0);
            cae cae2 = this.oec.aaa(sFComplexQuestDefinitionNew, this.getGUID(), cbf2.oay, bl2);
            cae2.aqp(sFComplexQuestDefinitionNew.getQuestDefinitionGuid());
            cae2.azt(n4);
            if (!this.oec.aaa(cae2, cbc2, n4)) {
                assert (false);
                continue;
            }
            cbk cbk2 = this.oea.aaa(sFComplexQuestDefinitionNew, new car(cbf2));
            if (n4 == 0) {
                if (!cbk2.fjj() && !bl2) {
                    this.oeb.aaa(cbk2, cbf2.aom, this.fge());
                }
                this.aaa(cae2, cba.aaa(cbk2));
            } else {
                this.aaa(cae2, 0, 0, cba.aaa(cbk2));
            }
            if (!bl2) {
                cbk cbk3 = this.oea.aaa(sFComplexQuestDefinitionNew, new car(cbf2), n4);
                this.oeb.aab(cbk3, cbf2.aom);
            }
            boolean bl4 = !bl2 ? true : this.aaa(cae2, n4, cbf2, sFComplexQuestDefinitionNew);
            this.oee.aaa(cbf2.cwn(), cbf2.eyr(), this.nuz.fgj(), sFComplexQuestDefinitionNew, cbf2.fit());
            this.ody.aaa(cae2, this.getGUID(), cbf2.aom, this.fge(), bl4, n4);
            if (!bl2 && (n4 == 0 || bl)) {
                this.oed.aaa(cae2, sFComplexQuestDefinitionNew, cbf2.aom, bl, n4);
            }
            this.utp();
            fuk fuk2 = (fuk)this.MessageDelegator.aap(11786, this.getGUID(), cbf2.oay);
            fuk2.agn = SFQuestAcceptVerifyResults.SUCCESSFULL.ordinal();
            fuk2.aigi = sFComplexQuestDefinitionNew.ID;
            this.MessageDelegator.abd(fuk2);
        }
    }

    private boolean aaa(cae cae2, int n, cbf cbf2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew) {
        caj caj2 = cae2.azu(cae2.fgy());
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = SFQuestDefinition$QuestTypes.getValueByOrdinal(caj2.fhk());
        switch (sFQuestDefinition$QuestTypes) {
            case DELIVERY_QUEST: 
            case TALK_QUEST: {
                return false;
            }
        }
        int[] nArray = cbf2.gcx;
        int[] nArray2 = cbf2.gcy;
        if (nArray == null || nArray2 == null || nArray.length == 0 || nArray2.length == 0) {
            return true;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n);
        switch (sFQuestDefinition$QuestTypes) {
            case KILL_QUEST: {
                return this.aaa(nArray, nArray2, caj2, cae2, sFSimpleQuestDefinitionNew, cbf2);
            }
            case USE_SKILL_ON_OBJECT_QUEST: {
                return this.aab(nArray, nArray2, caj2, cae2, sFSimpleQuestDefinitionNew, cbf2);
            }
            case CREATE_OBJECT_QUEST: {
                return this.aac(nArray, nArray2, caj2, cae2, sFSimpleQuestDefinitionNew, cbf2);
            }
            case GATHER_QUEST: {
                return true;
            }
        }
        assert (false) : sFQuestDefinition$QuestTypes;
        return false;
    }

    private boolean aaa(int[] nArray, int[] nArray2, caj caj2, cae cae2, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, cbf cbf2) {
        boolean bl = false;
        cai cai2 = (cai)caj2;
        Map map2 = cai2.fhs();
        for (int i = 0; i < nArray.length; ++i) {
            int n = nArray[i];
            int n2 = nArray2[i];
            if (!map2.containsKey(n)) {
                String string = SFResourceConstants.brt(n);
                cai2.akc(false);
                return true;
            }
            if (cae2.fhg()) {
                map2.put(n, n2);
                cai2.akc(false);
                return true;
            }
            int n3 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n);
            map2.put(n, n2);
            if (n3 <= n2) continue;
            cai2.akc(false);
            bl = true;
        }
        cai2.akc(!bl);
        return bl;
    }

    private boolean aab(int[] nArray, int[] nArray2, caj caj2, cae cae2, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, cbf cbf2) {
        cal cal2 = (cal)caj2;
        int n = cal2.fie();
        int n2 = nArray[0];
        int n3 = nArray2[0];
        if (n2 != n) {
            String string = SFResourceConstants.brt(n2);
            return true;
        }
        int n4 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n2);
        cal2.alx(n3);
        if (n4 > n3) {
            return true;
        }
        cal2.akh(true);
        return false;
    }

    private boolean aac(int[] nArray, int[] nArray2, caj caj2, cae cae2, SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, cbf cbf2) {
        boolean bl = false;
        caf caf2 = (caf)caj2;
        Map map2 = caf2.fhl();
        for (int i = 0; i < nArray.length; ++i) {
            int n = nArray[i];
            int n2 = nArray2[i];
            if (!map2.containsKey(n)) {
                String string = SFResourceConstants.brt(n);
                nhv.aav(5, "SFInteractionLogicQuestServer", "registerCreateTargets() Not Stored Resource Type [" + n + "] With Name [" + string);
                for (Integer n3 : map2.keySet()) {
                    String string2 = SFResourceConstants.brt(n3);
                    String string3 = this.fge();
                    nhv.aav(5, "SFInteractionLogicQuestServer", "registerCreateTargets() Actual Stored Resource Type [" + n3 + "] With Name [" + string2);
                    nhv.aav(5, "SFInteractionLogicQuestServer", "registerCreateTargets() QuestName :" + cae2.fhc() + " Vendor :" + string3 + " SubIndex :" + cae2.fgy());
                    nhv.aav(5, "SFInteractionLogicQuestServer", "registerCreateTargets() Start Quest From The Beginning For Player " + String.valueOf(cae2.fgz()));
                }
                caf2.ajz(false);
                return true;
            }
            int n4 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n);
            map2.put(n, n2);
            if (n4 <= n2) continue;
            caf2.ajz(false);
            bl = true;
        }
        caf2.ajz(!bl);
        return bl;
    }

    private int aab(int n, SFGUID sFGUID, boolean bl) {
        Integer n2 = this.aaf(n, sFGUID, bl);
        return n2 == null ? 0 : n2;
    }

    private Integer aaf(int n, SFGUID sFGUID, boolean bl) {
        Object object;
        Comparable comparable;
        Object object2;
        Object object3;
        Map map2 = this.odx.fik();
        Object object4 = map2.entrySet().iterator();
        while (object4.hasNext()) {
            object3 = object4.next();
            object2 = (SFGUID)object3.getKey();
            comparable = (nhz)object3.getValue();
            object = (Map)((nhz)comparable).shb();
            for (Map.Entry entry : object.entrySet()) {
                int n2 = (Integer)entry.getKey();
                if (n != n2 || !((SFGUID)object2).equals(sFGUID)) continue;
                Integer n3 = (Integer)object.get(n2);
                if (bl) {
                    object4.remove();
                    this.ody.aak(n2, this.getGUID(), sFGUID);
                }
                return n3;
            }
        }
        object4 = this.odx.fij();
        object3 = object4.entrySet().iterator();
        while (object3.hasNext()) {
            object2 = (Map.Entry)object3.next();
            comparable = (SFGUID)object2.getKey();
            object = (nhz)object2.getValue();
            Map map3 = (Map)((nhz)object).shb();
            for (Map.Entry entry : map3.entrySet()) {
                int n4 = (Integer)entry.getKey();
                if (n != n4 || !((SFGUID)comparable).equals(sFGUID)) continue;
                Integer n5 = (Integer)map3.get(n4);
                if (bl) {
                    object3.remove();
                    this.ody.aal(n4, this.getGUID(), sFGUID);
                }
                return n5;
            }
        }
        return null;
    }

    private void fjq() {
        if (this.oek.isEmpty()) {
            return;
        }
        Iterator iterator = this.oek.keySet().iterator();
        block4: while (iterator.hasNext()) {
            Cloneable cloneable;
            Object object;
            Integer n = (Integer)iterator.next();
            SFMessageBase sFMessageBase = (SFMessageBase)this.oek.get(n);
            assert (sFMessageBase != null);
            switch (sFMessageBase.kor()) {
                case 10249: {
                    this.aac(sFMessageBase, n, iterator);
                    continue block4;
                }
                case 10253: {
                    this.aad(sFMessageBase, n, iterator);
                    continue block4;
                }
            }
            if (this.odz.bao(n)) {
                this.odz.bap(n);
                object = (SFMessageBase)this.oek.get(n);
                if (object == null) {
                    assert (false);
                    iterator.remove();
                    if (!(sFMessageBase instanceof gmp)) continue;
                    cloneable = ((gmp)sFMessageBase).fio();
                    this.ody.aqu((SFGUID)cloneable);
                    continue;
                }
                assert (object instanceof gmt);
                cloneable = (gmt)object;
                this.aaa((gmt)cloneable, null);
                iterator.remove();
                continue;
            }
            if (!this.odz.ban(n)) continue;
            object = this.odz.bap(n);
            cloneable = (SFMessageBase)this.oek.get(n);
            if (cloneable == null) {
                assert (false);
                iterator.remove();
                this.ody.aqu(((cbc)object).fio());
                continue;
            }
            assert (cloneable instanceof gmt);
            gmt gmt2 = (gmt)cloneable;
            this.aaa(gmt2, (cbf)object);
            iterator.remove();
        }
    }

    private void fjr() {
        if (this.oel.isEmpty()) {
            return;
        }
        Iterator iterator = this.oel.keySet().iterator();
        while (iterator.hasNext()) {
            Object object;
            Object object2;
            Integer n = (Integer)iterator.next();
            int n2 = n;
            if (this.odz.bal(n2)) {
                object2 = (SFGUID)this.oel.get(n);
                assert (object2 != null);
                object = this.ody.aqx((SFGUID)object2);
                this.aaa(n2, iterator, (cae)object);
                continue;
            }
            if (!this.odz.bak(n2)) continue;
            object2 = this.odz.bam(n2);
            if (object2 == null) {
                assert (false);
                iterator.remove();
                continue;
            }
            object = (SFComplexQuestDefinitionNew)this.oef.get(((cbc)object2).fio());
            if (object == null) {
                assert (false);
                iterator.remove();
                continue;
            }
            SFGUID sFGUID = (SFGUID)this.oel.get(n);
            assert (sFGUID != null);
            cae cae2 = this.ody.aqx(sFGUID);
            if (cae2 == null) {
                return;
            }
            if (!this.oec.aaa(cae2, (cbc)object2, cae2.fgy())) {
                assert (false);
                iterator.remove();
                continue;
            }
            this.ody.aag(cae2);
            iterator.remove();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11787: {
                this.aaa((fuh)sFMessageBase);
                break;
            }
            case 5636: {
                this.aaa((gdw)sFMessageBase);
                break;
            }
            case 11785: {
                this.aac((fuj)sFMessageBase);
                break;
            }
            case 10246: {
                this.aab((gmp)sFMessageBase);
                break;
            }
            case 10249: {
                this.aaa((gmf)sFMessageBase);
                break;
            }
            case 10253: {
                this.aab((gms)sFMessageBase);
                break;
            }
            case 10255: {
                this.aaa((gmb)sFMessageBase);
                break;
            }
            case 10257: {
                this.aaa((glv)sFMessageBase);
                break;
            }
            case 10244: {
                this.aaa((gmk)sFMessageBase);
                break;
            }
            case 10261: {
                this.aaa((gly)sFMessageBase);
                break;
            }
            case 22789: {
                this.aaa((ens)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        int n = gxy2.ahrv;
        int n2 = gxy2.akcj;
        int n3 = gxy2.akci;
        SFGUID sFGUID = gxy2.akcl;
        nhv.aav(5, "SFInteractionLogicQuestServer", "handleSystemMessageSendingErrorMessage() Message Type " + n3 + " Tag " + n2 + " ToGUID " + String.valueOf(sFGUID) + " Failed With Reason " + gxy.cuf(n));
        switch (n3) {
            case 5635: {
                this.oeh.remove(n2);
            }
        }
    }

    private void aaa(fuh fuh2) {
        boolean bl = fuh2.aiga;
        if (!bl) {
            assert (fuh2.eeq != null);
            this.aab(fuh2);
            return;
        }
        this.aab(fuh2.aigb, fuh2);
    }

    private void aab(fuh fuh2) {
        SFGUID sFGUID = fuh2.den;
        if (sFGUID == null) {
            return;
        }
        gdv gdv2 = (gdv)this.MessageDelegator.aap(5635, this.getGUID(), sFGUID);
        gdv2.cqr(32);
        gdv2.blt(this.oei);
        this.MessageDelegator.abd(gdv2);
        this.oeh.put(this.oei, fuh2);
        ++this.oei;
    }

    private void aaa(gdw gdw2) {
        int n = gdw2.hqo();
        SFGUID sFGUID = gdw2.dgh;
        if (n < 0) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        SFMessageBase sFMessageBase = (SFMessageBase)this.oeh.remove(gdw2.hqo());
        if (sFMessageBase == null) {
            assert (false);
            return;
        }
        if (sFMessageBase instanceof fuh) {
            this.aaa((fuh)sFMessageBase, sFGUID);
            return;
        }
        if (sFMessageBase instanceof fuj) {
            this.aaa((fuj)sFMessageBase, sFGUID);
            return;
        }
        assert (false) : "Unknown message type";
    }

    private void aab(SFGUID sFGUID, fuh fuh2) {
        if (this.oef.isEmpty()) {
            assert (false) : "Request to verify a quest came to this interaction quest server but QuestDefinitionMap is empty";
            this.aac(fuh2);
            return;
        }
        ArrayList arrayList = ner.rzj();
        int[] nArray = this.fjs();
        int[] nArray2 = new int[this.oef.size()];
        int n = 0;
        for (Object object : this.oef.values()) {
            int[] nArray3 = ((SFComplexQuestDefinitionNew)object).SolvedQuestsRequirement;
            arrayList.add(nArray3);
            nArray2[n] = ((SFComplexQuestDefinitionNew)object).ID;
            ++n;
        }
        if (this.odz.aab(sFGUID, fuh2.den, nArray, nArray2, arrayList)) {
            this.odx.aaa(sFGUID, fuh2);
        } else {
            Object object;
            object = new int[nArray2.length];
            for (int i = 0; i < ((Object)object).length; ++i) {
                object[i] = SFQuestAcceptVerifyResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
            }
            fui fui2 = (fui)this.MessageDelegator.aap(11788, this.getGUID(), fuh2.aej());
            fui2.eeq = fuh2.eeq;
            fui2.den = fuh2.den;
            fui2.aige = new cbi[0];
            fui2.aigc = nArray2;
            fui2.aigd = (int[])object;
            this.MessageDelegator.aab(fuh2, fui2);
            this.MessageDelegator.abd(fui2);
        }
    }

    private void aac(fuj fuj2) {
        if (fuj2.den == null) {
            return;
        }
        if (fuj2.aigf == null) {
            return;
        }
        if (fuj2.eeq == null) {
            return;
        }
        if (!this.oef.containsKey(fuj2.aigf)) {
            return;
        }
        if (fuj2.aigg && fuj2.dgh == null) {
            return;
        }
        if (fuj2.aigh) {
            if (fuj2.dgh == null) {
                return;
            }
            this.aaa(fuj2, fuj2.dgh);
            return;
        }
        this.aab(fuj2);
    }

    private void aaa(gmk gmk2) {
        int n = gmk2.lla();
        switch (n) {
            case 8: {
                this.aac(gmk2);
                break;
            }
            case 7: {
                this.aab(gmk2);
                break;
            }
            case 3: {
                SFGUID sFGUID = gmk2.llb();
                if (sFGUID == null) {
                    return;
                }
                nhz nhz2 = (nhz)this.ody.fif().get(sFGUID);
                if (nhz2 == null) {
                    return;
                }
                cae cae2 = (cae)nhz2.getFirst();
                SFGUID sFGUID2 = (SFGUID)nhz2.shb();
                caj caj2 = cae2.azu(cae2.fgy());
                if (caj2 == null) {
                    return;
                }
                this.ody.aaa(caj2, cae2, sFGUID2);
                SFGUID sFGUID3 = cae2.fhb();
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(sFGUID3);
                this.oeb.aab(cae2, sFGUID2, sFComplexQuestDefinitionNew.RestartIfCancelled);
                this.aaa(cae2, 3, 0, null);
                this.cdzj = true;
                this.btn(cbv.etf(gmk2.axt()));
                if (gmk2.axt() <= 0 || !(this.nuz instanceof ccb)) break;
                ((ccb)this.nuz).akv(gmk2.axt(), gmk2.bnx());
                break;
            }
            case 9: {
                SFGUID sFGUID = gmk2.llb();
                nhz nhz3 = (nhz)this.ody.fif().get(sFGUID);
                if (nhz3 == null) {
                    return;
                }
                cae cae3 = (cae)nhz3.getFirst();
                SFGUID sFGUID4 = (SFGUID)nhz3.shb();
                caj caj3 = cae3.azu(cae3.fgy());
                this.ody.aaa(caj3, cae3, sFGUID4);
                break;
            }
            default: {
                assert (false) : "Unhandled SetQuestStateMessage Type [" + n + "]";
                break;
            }
        }
    }

    private void aab(gmk gmk2) {
        SFGUID sFGUID = gmk2.llb();
        SFGUID sFGUID2 = gmk2.aej();
        nhz nhz2 = (nhz)this.ody.fif().get(sFGUID);
        cae cae2 = (cae)nhz2.getFirst();
        SFGUID sFGUID3 = (SFGUID)nhz2.shb();
        if (cae2 == null) {
            assert (false) : "Complex Quest is null";
            return;
        }
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2.fib()) {
            this.ody.aad(cae2, caj2.fhv());
        } else {
            this.ody.aqt(cae2.fgw());
        }
        this.oeb.aab(sFGUID3, cae2, cae2.bws());
        this.ody.abl(sFGUID, sFGUID2);
        this.aaa(cae2, 2, 0, null);
    }

    private void aac(gmk gmk2) {
        SFGUID sFGUID = gmk2.llb();
        int n = gmk2.lle();
        Map map2 = this.ody.fif();
        assert (map2.containsKey(sFGUID));
        if (!map2.containsKey(sFGUID)) {
            return;
        }
        nhz nhz2 = (nhz)map2.get(sFGUID);
        cae cae2 = (cae)nhz2.bszv;
        caj caj2 = cae2.azu(n);
        SFGUID sFGUID2 = (SFGUID)nhz2.bszw;
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        this.aaa(cae2, caj2, sFComplexQuestDefinitionNew, sFGUID2);
    }

    private void aaa(cae cae2, caj caj2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID) {
        boolean bl = cae2.fhg();
        if (!bl) {
            this.ody.aaa(caj2, cae2, sFGUID);
            boolean bl2 = sFComplexQuestDefinitionNew.RestartIfFailed || cae2.fgy() == 0;
            this.oeb.aaa(sFGUID, cae2, bl2);
            this.aaa(cae2, 2, 0, null);
            return;
        }
        this.aab(cae2, caj2, sFComplexQuestDefinitionNew, sFGUID);
    }

    private void aab(cae cae2, caj caj2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID) {
        int n;
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        caj caj3 = cae2.azu(cae2.fgy());
        assert (caj3 instanceof cai);
        cai cai2 = (cai)caj3;
        int n2 = cai2.getScore();
        boolean bl = n2 >= (n = sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity());
        boolean bl2 = cai2.isChainQuest();
        cai2.akc(true);
        if (!bl) {
            this.ody.aaa(caj2, cae2, sFGUID);
            this.ody.aac(cae2, this.getGUID());
            this.oeb.aab(cae2, sFGUID, n2);
            this.aaa(cae2, 2, 0, null);
            return;
        }
        gmf gmf2 = (gmf)this.MessageDelegator.aap(10249, cae2.fgz(), this.getGUID());
        gmf2.aam(sFGUID);
        gmf2.arp(cae2.fgw());
        this.oeb.aaa(cae2, sFGUID, cai2.getScore());
        if (!bl2) {
            this.ody.aqt(cae2.fgw());
            this.odz.aaa(cae2.fgz(), sFGUID, this.oem, null);
            this.oek.put(this.oem, gmf2);
            ++this.oem;
            return;
        }
        this.ody.aqt(cae2.fgw());
        this.ody.aqs(cae2.fgw());
        if (!this.aaa((gmt)gmf2, cae2.fhb().getObjectGUID())) {
            this.odz.aaa(cae2.fgz(), sFGUID, this.oem, null);
            this.oek.put(this.oem, gmf2);
            ++this.oem;
        }
    }

    private void aaa(gly gly2) {
        Comparable comparable;
        int n;
        int n2;
        int[] nArray = gly2.aigc;
        if (nArray == null || nArray.length == 0) {
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[nArray.length];
        block0: for (n2 = 0; n2 < nArray.length; ++n2) {
            n = nArray[n2];
            for (Object object : this.oef.keySet()) {
                comparable = (SFComplexQuestDefinitionNew)this.oef.get(object);
                int n3 = comparable.ID;
                assert (comparable.ID == ((SFGUID)object).getObjectGUID()) : "Can not happen.This mean that someone change quest IDS";
                if (n3 != n) continue;
                sFGUIDArray[n2] = object;
                continue block0;
            }
        }
        for (n2 = 0; n2 < sFGUIDArray.length; ++n2) {
            Object object;
            if (sFGUIDArray[n2] != null) continue;
            n = gly2.aigc[n2];
            String string = SFGamelogicInfo.sec().cgf(n);
            object = this.fge();
            comparable = gly2.aej();
            sFGUIDArray[n2] = net.boys;
        }
        glz glz2 = (glz)this.MessageDelegator.aap(10262, this.getGUID(), gly2.aej());
        glz2.aigc = nArray;
        glz2.ajiu = sFGUIDArray;
        this.MessageDelegator.abd(glz2);
    }

    private void aaa(fuh fuh2, SFGUID sFGUID) {
        this.ody.bqy(sFGUID);
        if (this.oef.size() > 0) {
            this.aac(sFGUID, fuh2);
        } else {
            this.aac(fuh2);
        }
    }

    private void aac(fuh fuh2) {
        Object var2_2 = null;
        fui fui2 = (fui)this.MessageDelegator.aap(11788, this.getGUID(), fuh2.aej());
        fui2.aige = var2_2;
        fui2.eeq = fuh2.eeq;
        fui2.den = fuh2.den;
        this.MessageDelegator.aab(fuh2, fui2);
        this.MessageDelegator.abd(fui2);
    }

    private void aac(SFGUID sFGUID, fuh fuh2) {
        if (this.oef.isEmpty()) {
            assert (false) : "Request to verify a quest came to this interaction quest server but QuestDefinitionMap is empty";
            this.aac(fuh2);
            return;
        }
        ArrayList arrayList = ner.rzj();
        int[] nArray = this.fjs();
        int[] nArray2 = new int[this.oef.size()];
        int n = 0;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.oef.values()) {
            int[] nArray3 = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
            arrayList.add(nArray3);
            nArray2[n] = sFComplexQuestDefinitionNew.ID;
            ++n;
        }
        if (!this.odz.aab(sFGUID, fuh2.den, nArray, nArray2, arrayList)) {
            this.aac(fuh2);
            return;
        }
        this.odx.aaa(sFGUID, fuh2);
    }

    private void aaa(ens ens2) {
        this.ody.aqy(ens2.aej());
    }

    private int[] fjs() {
        int[] nArray = null;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.oef.values()) {
            nArray = new int[sFComplexQuestDefinitionNew.SkillRequirement.length];
            int n = 0;
            SFComplexQuestDefinitionNew$SFSkillRequirement[] sFComplexQuestDefinitionNew$SFSkillRequirementArray = sFComplexQuestDefinitionNew.SkillRequirement;
            for (int i = 0; i < sFComplexQuestDefinitionNew$SFSkillRequirementArray.length; ++i) {
                SFComplexQuestDefinitionNew$SFSkillRequirement sFComplexQuestDefinitionNew$SFSkillRequirement = sFComplexQuestDefinitionNew$SFSkillRequirementArray[i];
                String string = sFComplexQuestDefinitionNew$SFSkillRequirement.SkillName;
                int n2 = SFGamelogicInfo.sby().arm(string);
                assert (n2 > 0) : "ResourseType For [" + string + "] was not found";
                if (n2 != -1) {
                    nArray[n] = n2;
                    ++n;
                    continue;
                }
                sFComplexQuestDefinitionNew$SFSkillRequirementArray[i] = null;
            }
        }
        return nArray;
    }

    private void aaa(cae cae2, String string) {
        gtu gtu2 = (gtu)this.MessageDelegator.aap(3593, this.getGUID(), net.bpgk);
        gtu2.ctw(StatsQuestMessageTypes.StoreActiveQuest.ordinal());
        gtu2.aiv(cae2.fgz().getObjectSpaceGUID());
        gtu2.csn(cae2.fhb().getObjectGUID());
        gtu2.ayw(false);
        gtu2.awk(this.fge());
        gtu2.awl(this.alm(string));
        this.MessageDelegator.abd(gtu2);
    }

    public String alm(String string) {
        if (string != null && !string.equals("")) {
            StringBuffer stringBuffer = new StringBuffer();
            char[] cArray = string.toCharArray();
            block3: for (int i = 0; i < cArray.length; ++i) {
                switch (cArray[i]) {
                    case '\'': 
                    case ';': 
                    case '\\': {
                        stringBuffer.append("\\" + cArray[i]);
                        continue block3;
                    }
                    default: {
                        stringBuffer.append(cArray[i]);
                    }
                }
            }
            string = stringBuffer.toString();
            return string.replaceAll("\r\n", "\n");
        }
        return null;
    }

    private void aaa(cae cae2, int n, int n2, String string) {
        gtu gtu2 = (gtu)this.MessageDelegator.aap(3593, this.getGUID(), net.bpgk);
        gtu2.ctw(StatsQuestMessageTypes.UpdateQuestState.ordinal());
        gtu2.aiv(cae2.fgz().getObjectSpaceGUID());
        gtu2.csn(cae2.fhb().getObjectGUID());
        gtu2.ctt(n);
        gtu2.awk(this.fge());
        gtu2.ayw(false);
        if (cae2.fhg()) {
            gtu2.alx(n2);
        }
        if (n == 0) {
            gtu2.awl(this.alm(string));
        }
        if (n == 1) {
            gtu2.ctv(cae2.fgy());
        } else if (cae2.fgy() > 0) {
            gtu2.ctv(cae2.fgy() - 1);
        } else {
            gtu2.ctv(0);
        }
        gtu2.ctu(cae2.fgy());
        this.MessageDelegator.abd(gtu2);
    }

    private void aak(cae cae2) {
        gtu gtu2 = (gtu)this.MessageDelegator.aap(3593, this.getGUID(), net.bpgk);
        gtu2.ctw(StatsQuestMessageTypes.SetActiveCurrentSubQuest.ordinal());
        gtu2.aiv(cae2.fgz().getObjectSpaceGUID());
        gtu2.csn(cae2.fhb().getObjectGUID());
        gtu2.ctu(cae2.fgy());
        gtu2.ayw(false);
        gtu2.awk(this.fge());
        this.MessageDelegator.abd(gtu2);
    }

    private boolean aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n, int n2) {
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(n2);
        if (sFSimpleQuestDefinitionNew == null) {
            assert (false) : "Complex Quest Def Name :" + sFComplexQuestDefinitionNew.Name + " Current SubQuest :" + n2;
            return false;
        }
        if (!this.aaa(sFSimpleQuestDefinitionNew, sFComplexQuestDefinitionNew.Name)) {
            assert (false) : "Target Vendor not set";
            return false;
        }
        String string = sFSimpleQuestDefinitionNew.QuestEndNpcName;
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = sFSimpleQuestDefinitionNew.Type;
        switch (sFQuestDefinition$QuestTypes) {
            case TALK_QUEST: {
                if (!this.aaa(sFSimpleQuestDefinitionNew.Rewards)) {
                    assert (false);
                    return false;
                }
                this.odz.aaa(string, n, sFComplexQuestDefinitionNew.getQuestDefinitionGuid(), false, sFSimpleQuestDefinitionNew.NonAliveTarget);
                return true;
            }
            case KILL_QUEST: 
            case USE_SKILL_ON_OBJECT_QUEST: 
            case CREATE_OBJECT_QUEST: 
            case DELIVERY_QUEST: 
            case GATHER_QUEST: {
                if (!this.aae(sFSimpleQuestDefinitionNew.TargetedResources)) {
                    assert (false);
                    return false;
                }
                if (!this.aaa(sFSimpleQuestDefinitionNew.Rewards)) {
                    assert (false);
                    return false;
                }
                this.odz.aaa(string, n, sFComplexQuestDefinitionNew.getQuestDefinitionGuid(), sFSimpleQuestDefinitionNew.isChainQuest(), sFSimpleQuestDefinitionNew.NonAliveTarget);
                return true;
            }
        }
        assert (false);
        return false;
    }

    private boolean aae(SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray) {
        if (sFQuestDefinition$SFResourceAndQuantityArray == null) {
            return false;
        }
        for (int i = 0; i < sFQuestDefinition$SFResourceAndQuantityArray.length; ++i) {
            SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity = sFQuestDefinition$SFResourceAndQuantityArray[i];
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            int n = sFQuestDefinition$SFResourceAndQuantity.Amount;
            if (SFGamelogicInfo.sby().arm(string) == -1 && SFGamelogicInfo.sbz().arm(string) == -1) {
                return false;
            }
            if (n > 0) continue;
            return false;
        }
        return true;
    }

    private boolean aaa(SFQuestDefinition$SFRewards[] sFQuestDefinition$SFRewardsArray) {
        if (sFQuestDefinition$SFRewardsArray == null) {
            return true;
        }
        for (int i = 0; i < sFQuestDefinition$SFRewardsArray.length; ++i) {
            SFQuestDefinition$SFRewards sFQuestDefinition$SFRewards = sFQuestDefinition$SFRewardsArray[i];
            String string = sFQuestDefinition$SFRewards.ResourceName;
            if (SFGamelogicInfo.sby().arm(string) != -1) continue;
            return false;
        }
        return true;
    }

    private static boolean aab(SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes) {
        return sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.KILL_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.GATHER_QUEST || sFQuestDefinition$QuestTypes == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST;
    }

    private boolean aaa(SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew, String string) {
        String string2 = sFSimpleQuestDefinitionNew.QuestEndNpcName;
        return string2 != null && !string2.trim().equals("") || cbv.aab(sFSimpleQuestDefinitionNew.Type) && sFSimpleQuestDefinitionNew.isChainQuest();
    }

    private void aab(gmp gmp2) {
        if (!this.ody.aaa(gmp2)) {
            return;
        }
        nhz nhz2 = (nhz)this.ody.fif().get(gmp2.fio());
        cae cae2 = (cae)nhz2.getFirst();
        caj caj2 = cae2.azu(cae2.fgy());
        assert (SFQuestDefinition$QuestTypes.isValidOrdinal(caj2.fhk())) : "Can not Happen.Update Code";
        SFQuestDefinition$QuestTypes sFQuestDefinition$QuestTypes = SFQuestDefinition$QuestTypes.getValueByOrdinal(caj2.fhk());
        switch (sFQuestDefinition$QuestTypes) {
            case GATHER_QUEST: {
                cah cah2 = (cah)caj2;
                int[] nArray = new int[cah2.fhq().size()];
                int[] nArray2 = new int[cah2.fhq().size()];
                int n = 0;
                if (cah2.fhm() && cah2.fib() && this.aan(cae2)) {
                    cah2.bwm(false);
                    this.ody.abm(gmp2.fio(), gmp2.llf());
                    this.ody.aaa(cae2, gmp2.aek(), new int[0], new int[0], gmp2);
                    return;
                }
                if (cah2.fhm() && cah2.fib()) {
                    Iterator iterator = cah2.fhq().keySet().iterator();
                    while (iterator.hasNext()) {
                        int n2 = (Integer)iterator.next();
                        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
                        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
                        int n3 = sFSimpleQuestDefinitionNew.getResourceTypeConsumedQuantity(n2);
                        nArray[n] = n2;
                        nArray2[n] = n3;
                        ++n;
                    }
                    cah2.bwm(false);
                    this.ody.aaa(cae2, gmp2.aek(), nArray, nArray2, gmp2);
                    break;
                }
                if (this.aab(cae2, cah2)) {
                    this.ody.abm(gmp2.fio(), gmp2.llf());
                    this.aaa(cae2, cah2, gmp2);
                    return;
                }
                if (cah2.fib()) {
                    this.ody.aad(cae2, cah2.fhv());
                }
                return;
            }
            case CREATE_OBJECT_QUEST: {
                caf caf2 = (caf)caj2;
                int[] nArray = new int[caf2.fhl().size()];
                int[] nArray3 = new int[caf2.fhl().size()];
                int n = 0;
                if (caf2.fhm() && caf2.fib()) {
                    Iterator iterator = caf2.fhl().keySet().iterator();
                    while (iterator.hasNext()) {
                        int n4 = (Integer)iterator.next();
                        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
                        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
                        int n5 = sFSimpleQuestDefinitionNew.getResourceTypeConsumedQuantity(n4);
                        nArray[n] = n4;
                        nArray3[n] = n5;
                        ++n;
                    }
                    this.ody.aab(cae2, gmp2.aek(), nArray, nArray3, gmp2);
                    break;
                }
                if (caf2.fib()) {
                    this.ody.aad(cae2, caf2.fhv());
                }
                return;
            }
            default: {
                if (caj2.fhk() == SFQuestDefinition$QuestTypes.DELIVERY_QUEST.ordinal()) {
                    this.ody.abk(gmp2.fio(), gmp2.aek());
                }
                if (caj2.fib()) {
                    this.ody.aad(cae2, caj2.fhv());
                }
                this.ody.aqt(gmp2.fio());
                this.ody.aqs(gmp2.fio());
                if (this.aaa((gmt)gmp2, cae2.fhb().getObjectGUID())) break;
                this.odz.aaa(gmp2.aej(), gmp2.aek(), this.oem, null);
                this.oek.put(this.oem, gmp2);
                ++this.oem;
            }
        }
        this.ody.abm(gmp2.fio(), gmp2.llf());
    }

    private boolean aaa(gmt gmt2, int n) {
        if (this.ody.aqv(gmt2.fio()) && this.bay(n)) {
            ArrayList arrayList = ner.rzj();
            int[] nArray = this.fjs();
            int[] nArray2 = new int[this.oef.size()];
            int n2 = 0;
            for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : this.oef.values()) {
                int[] nArray3 = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
                arrayList.add(nArray3);
                nArray2[n2] = sFComplexQuestDefinitionNew.ID;
                ++n2;
            }
            this.odz.aaa(gmt2.aej(), gmt2.aek(), this.oem, null, nArray, nArray2, arrayList);
            this.oek.put(this.oem, gmt2);
            ++this.oem;
            return true;
        }
        return false;
    }

    private boolean bay(int n) {
        for (SFGUID sFGUID : this.oef.keySet()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(sFGUID);
            int[] nArray = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
            for (int i = 0; i < nArray.length; ++i) {
                if (nArray[i] != n) continue;
                return true;
            }
        }
        return false;
    }

    private boolean aaf(int n, List list) {
        int n2;
        int[] nArray;
        ArrayList arrayList = ner.rzj();
        for (Object object : this.oef.keySet()) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(object);
            if (list.contains(sFComplexQuestDefinitionNew.ID) || sFComplexQuestDefinitionNew.ID == n) continue;
            nArray = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
            for (n2 = 0; n2 < nArray.length; ++n2) {
                if (nArray[n2] != n) continue;
                arrayList.add(sFComplexQuestDefinitionNew);
            }
        }
        boolean bl = true;
        for (SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew : arrayList) {
            nArray = sFComplexQuestDefinitionNew.SolvedQuestsRequirement;
            if (nArray.length == 1) {
                return true;
            }
            for (n2 = 0; n2 < nArray.length; ++n2) {
                if (nArray[n2] == n || list.contains(nArray[n2])) continue;
                bl = false;
                break;
            }
            if (!bl) continue;
            return true;
        }
        return false;
    }

    private void aaa(gmb gmb2) {
        SFGUID sFGUID = gmb2.aek();
        SFGUID sFGUID2 = gmb2.fio();
        if (sFGUID2 == null) {
            return;
        }
        if (!this.ody.abi(sFGUID2, SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal())) {
            return;
        }
        int n = gmb2.lkv();
        assert (n > 0);
        Map map2 = this.ody.fif();
        nhz nhz2 = (nhz)map2.get(sFGUID2);
        if (nhz2 == null) {
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        assert (cae2 != null);
        caj caj2 = cae2.azu(cae2.fgy());
        assert (caj2 != null);
        if (!(caj2 instanceof cah)) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleGatherQuestVerify() Stale gather verify for quest " + String.valueOf(sFGUID2) + ". Current sub quest [" + cae2.fgy() + "] is type [" + (caj2 == null ? "null" : String.valueOf(caj2.fhk())) + "], not GATHER_QUEST. Ignoring.");
            return;
        }
        cah cah2 = (cah)caj2;
        if (cah2.fhn()) {
            return;
        }
        if (cah2.baa(n)) {
            int[] nArray;
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
            assert (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.GATHER_QUEST);
            int n2 = gmb2.lku();
            int n3 = cah2.bab(n);
            int n4 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n);
            String string = cah2.bac(n);
            if ((n3 < n2 && n3 < n4 || n3 == 0 && n2 == 0) && !cah2.fhm() && !gmb2.lkt()) {
                this.oeb.aab(n2, n4, string, sFGUID, sFSimpleQuestDefinitionNew.UseSkillMessage);
            }
            if (n3 > n2 && n2 < n4 && !gmb2.lkt()) {
                this.oeb.aaa(n2, n4, string, sFGUID, sFComplexQuestDefinitionNew.Name);
            }
            cah2.acr(n, n2);
            if (cah2.fhq().size() != sFSimpleQuestDefinitionNew.TargetedResources.length) {
                return;
            }
            for (int n5 : nArray = sFSimpleQuestDefinitionNew.getTargetedTypes()) {
                int n6;
                n3 = cah2.bab(n5);
                if (n3 >= (n6 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n5))) continue;
                if (sFSimpleQuestDefinitionNew.AcceptShortOrder) {
                    cah2.ajz(false);
                    if (!cah2.fib()) {
                        cah2.akf(true);
                        this.ody.aaa(cae2, cah2.fhv(), true);
                    }
                    return;
                }
                if (cah2.fib()) {
                    cah2.akf(false);
                    cah2.ajz(false);
                    this.ody.aad(cae2, cah2.fhv());
                }
                return;
            }
            if (!cah2.fhm()) {
                this.odz.aaa(gmb2.aej(), sFGUID, this.oem, null);
                this.oen.put(this.oem, gmb2);
                ++this.oem;
            }
            cah2.ajz(true);
        }
    }

    private void utp() {
        this.bre(null);
    }

    private void btn(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        int n = this.clpo.size();
        for (int i = 0; i < n; ++i) {
            if (!sFGUID.equals(this.clpo.get(i))) continue;
            return;
        }
        this.clpo.add(sFGUID);
    }

    private static SFGUID etf(int n) {
        if (n <= 0) {
            return null;
        }
        return new SFGUID(n, net.bpbk.getObjectSpaceGUID(), net.bpbk.getObjectGUID());
    }

    private void bre(SFGUID sFGUID) {
        this.adm(net.boyz, sFGUID);
        if (sFGUID != null) {
            this.adm(net.acu(net.boyz, 65534), sFGUID);
        }
    }

    private void adm(SFGUID sFGUID, SFGUID sFGUID2) {
        fuh fuh2 = (fuh)this.MessageDelegator.aap(11787, this.getGUID(), sFGUID);
        fuh2.aifz = 1;
        fuh2.eeq = sFGUID2;
        fuh2.den = sFGUID2;
        nhv.aav(5, "SFInteractionLogicQuestServer", "quest-icon-refresh sending refresh request FromGUID=" + String.valueOf(this.getGUID()) + " ToGUID=" + String.valueOf(sFGUID) + " ActingClientGUID=" + String.valueOf(sFGUID2));
        this.MessageDelegator.abd(fuh2);
    }

    private void fjt() {
        if (this.oen.isEmpty()) {
            return;
        }
        Iterator iterator = this.oen.keySet().iterator();
        while (iterator.hasNext()) {
            Integer n = (Integer)iterator.next();
            int n2 = n;
            SFMessageBase sFMessageBase = (SFMessageBase)this.oen.get(n);
            assert (sFMessageBase != null);
            assert (sFMessageBase.kor() == 10255);
            this.aaa(sFMessageBase, n2, iterator);
        }
    }

    private void aaa(SFMessageBase sFMessageBase, int n, Iterator iterator) {
        gmb gmb2 = (gmb)sFMessageBase;
        SFGUID sFGUID = gmb2.fio();
        if (sFGUID == null) {
            return;
        }
        nhz nhz2 = (nhz)this.ody.fif().get(gmb2.fio());
        if (nhz2 == null) {
            SFGUID sFGUID2 = gmb2.aej();
            nhv.aav(5, "SFInteractionLogicQuestServer", "gatherSubQuestEndVerifyMethod() There is no active quest with id " + String.valueOf(sFGUID) + " For Player " + String.valueOf(sFGUID2));
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        caj caj2 = cae2.azu(cae2.fgy());
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        assert (sFComplexQuestDefinitionNew != null);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        assert (sFSimpleQuestDefinitionNew != null);
        if (caj2.fhk() == SFQuestDefinition$QuestTypes.GATHER_QUEST.ordinal()) {
            if (this.odz.bao(n)) {
                this.odz.bap(n);
                iterator.remove();
                cah cah2 = (cah)caj2;
                SFGUID sFGUID3 = caj2.fhv();
                if (!cah2.fhm()) {
                    return;
                }
                if (!cah2.fib()) {
                    cah2.akf(true);
                    this.ody.aaa(cae2, sFGUID3, true);
                }
                return;
            }
            if (this.odz.ban(n) && this.odz.bak(n)) {
                cbf cbf2 = this.odz.bap(n);
                cbk cbk2 = this.oea.aab(sFComplexQuestDefinitionNew, new car(cbf2), cae2.fgy());
                if (!gmb2.lkt()) {
                    this.oeb.aac(cbk2, gmb2.aek());
                }
                iterator.remove();
                cah cah3 = (cah)caj2;
                SFGUID sFGUID4 = caj2.fhv();
                if (!cah3.fhm()) {
                    return;
                }
                if (cah3.isChainQuest()) {
                    this.ody.aaa(cae2, cah3);
                    this.ody.aqt(cae2.fgw());
                    this.aaa((gmt)gmb2, cbf2);
                    return;
                }
                if (!cah3.fib()) {
                    cah3.akf(true);
                    this.ody.aaa(cae2, sFGUID4, true);
                }
            }
        }
    }

    private void aaa(glv glv2) {
        SFGUID sFGUID = glv2.aek();
        SFGUID sFGUID2 = glv2.fio();
        if (sFGUID2 == null) {
            SFGUID sFGUID3 = glv2.aej();
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleCreateObjectVerify() Player " + String.valueOf(sFGUID3) + " QUESTGUID IS NULL.");
            return;
        }
        if (!this.ody.abi(sFGUID2, SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal())) {
            return;
        }
        int n = glv2.gsw();
        assert (n > 0);
        Map map2 = this.ody.fif();
        nhz nhz2 = (nhz)map2.get(sFGUID2);
        if (nhz2 == null) {
            SFGUID sFGUID4 = glv2.aej();
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleCreateObjectVerify() There is no active quest with id " + String.valueOf(sFGUID2) + " For Player " + String.valueOf(sFGUID4));
            assert (false);
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        caj caj2 = cae2.azu(cae2.fgy());
        if (!(caj2 instanceof caf)) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleCreateObjectVerify() Stale create object verify for quest " + String.valueOf(sFGUID2) + ". Current sub quest [" + cae2.fgy() + "] is not CREATE_OBJECT_QUEST. Ignoring.");
            return;
        }
        caf caf2 = (caf)caj2;
        if (caf2.fhn()) {
            return;
        }
        if (glv2.lkq() == -1) {
            this.aaa(cae2, caf2, glv2);
            return;
        }
        if (caf2.azx(n)) {
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
            SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
            assert (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST);
            int n2 = glv2.lkq();
            int n3 = caf2.azy(n);
            int n4 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n);
            String string = caf2.azz(n);
            caf2.acq(n, n3 + n2);
            if (!caf2.fhm() && n3 < n4) {
                int[] nArray;
                this.oeb.aab(n3 + n2, n4, string, sFGUID);
                if (caf2.fhl().size() != sFSimpleQuestDefinitionNew.TargetedResources.length) {
                    return;
                }
                for (int n5 : nArray = sFSimpleQuestDefinitionNew.getTargetedTypes()) {
                    int n6;
                    n3 = caf2.azy(n5);
                    if (n3 >= (n6 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n5))) continue;
                    return;
                }
                this.odz.aaa(glv2.aej(), sFGUID, this.oem, null);
                this.oeo.put(this.oem, glv2);
                ++this.oem;
                caf2.ajz(true);
            }
        }
    }

    private void aaa(cae cae2, caf caf2, glv glv2) {
        if (caf2.fhm() || !caf2.isChainQuest()) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        if (sFComplexQuestDefinitionNew == null || !cbv.aad(sFComplexQuestDefinitionNew, cae2.fgy())) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "skipUnmakeableCraftStep() Quest " + cae2.fhc() + " step " + cae2.fgy() + " is not followed by a short order hand-in. Ignoring.");
            return;
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        for (int n : sFSimpleQuestDefinitionNew.getTargetedTypes()) {
            caf2.acq(n, sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n));
        }
        caf2.bwm(true);
        this.odz.aaa(glv2.aej(), glv2.aek(), this.oem, null);
        this.oeo.put(this.oem, glv2);
        ++this.oem;
        caf2.ajz(true);
    }

    private static boolean aad(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, int n) {
        List list = sFComplexQuestDefinitionNew.getSimpleQuestDefinitions();
        for (int i = n + 1; list != null && i < list.size(); ++i) {
            if (list.get(i) == null || !((SFSimpleQuestDefinitionNew)list.get((int)i)).AcceptShortOrder) continue;
            return true;
        }
        return false;
    }

    private boolean aan(cae cae2) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew != null ? sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy()) : null;
        return sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.KeepItemsOnHandIn;
    }

    private boolean aab(cae cae2, cah cah2) {
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew != null ? sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy()) : null;
        return sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.AcceptShortOrder && cah2.fib() && cah2.fhq().size() == sFSimpleQuestDefinitionNew.TargetedResources.length;
    }

    private void aaa(cae cae2, cah cah2, gmp gmp2) {
        int n;
        Object object2;
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = ((SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb())).getQuestDefinition(cae2.fgy());
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (Object object2 : cah2.fhq().keySet()) {
            n = Math.min(cah2.bab((Integer)object2), sFSimpleQuestDefinitionNew.getResourceTypeConsumedQuantity((Integer)object2));
            if (n <= 0) continue;
            arrayList.add(object2);
            arrayList2.add(n);
        }
        Object object3 = new int[arrayList.size()];
        object2 = new int[arrayList.size()];
        for (n = 0; n < ((Object)object3).length; ++n) {
            object3[n] = (Integer)arrayList.get(n);
            object2[n] = (Integer)arrayList2.get(n);
        }
        cah2.bwm(true);
        this.ody.aaa(cae2, gmp2.aek(), (int[])object3, (int[])object2, gmp2);
    }

    private void fju() {
        if (this.oeo.isEmpty()) {
            return;
        }
        Iterator iterator = this.oeo.keySet().iterator();
        while (iterator.hasNext()) {
            Integer n = (Integer)iterator.next();
            int n2 = n;
            SFMessageBase sFMessageBase = (SFMessageBase)this.oeo.get(n);
            assert (sFMessageBase != null);
            assert (sFMessageBase.kor() == 10257);
            this.aab(sFMessageBase, n2, iterator);
        }
    }

    private void aab(SFMessageBase sFMessageBase, int n, Iterator iterator) {
        glv glv2 = (glv)sFMessageBase;
        SFGUID sFGUID = glv2.fio();
        if (sFGUID == null) {
            return;
        }
        nhz nhz2 = (nhz)this.ody.fif().get(glv2.fio());
        if (nhz2 == null) {
            this.ody.aqu(sFGUID);
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        caj caj2 = cae2.azu(cae2.fgy());
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        assert (sFComplexQuestDefinitionNew != null);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        assert (sFSimpleQuestDefinitionNew != null);
        if (caj2.fhk() == SFQuestDefinition$QuestTypes.CREATE_OBJECT_QUEST.ordinal()) {
            if (this.odz.bao(n)) {
                this.odz.bap(n);
                iterator.remove();
                caf caf2 = (caf)caj2;
                SFGUID sFGUID2 = caj2.fhv();
                if (!caf2.fhm()) {
                    return;
                }
                if (!caf2.fib()) {
                    caf2.akf(true);
                    this.ody.aaa(cae2, sFGUID2, true);
                }
                return;
            }
            if (this.odz.ban(n) && this.odz.bak(n)) {
                cbf cbf2 = this.odz.bap(n);
                cbk cbk2 = this.oea.aab(sFComplexQuestDefinitionNew, new car(cbf2), cae2.fgy());
                if (!cbf2.obf && !caj2.wvp()) {
                    this.oeb.aac(cbk2, glv2.aek());
                }
                iterator.remove();
                caf caf3 = (caf)caj2;
                SFGUID sFGUID3 = caj2.fhv();
                if (!caf3.fhm()) {
                    return;
                }
                if (caf3.isChainQuest()) {
                    this.ody.aaa(cae2, caf3);
                    this.ody.aqt(cae2.fgw());
                    this.aaa((gmt)glv2, cbf2);
                    return;
                }
                if (!caf3.fib()) {
                    caf3.akf(true);
                    this.ody.aaa(cae2, sFGUID3, true);
                }
            }
        }
    }

    private void aaa(gmf gmf2) {
        SFQuestDefinition$SFResourceAndQuantity[] sFQuestDefinition$SFResourceAndQuantityArray;
        SFGUID sFGUID = gmf2.aek();
        SFGUID sFGUID2 = gmf2.fio();
        SFGUID sFGUID3 = gmf2.aej();
        if (sFGUID2 == null) {
            return;
        }
        int n = gmf2.getTargetResourceType();
        if (!this.ody.abi(sFGUID2, SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal())) {
            return;
        }
        Map map2 = this.ody.fif();
        nhz nhz2 = (nhz)map2.get(sFGUID2);
        if (nhz2 == null) {
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        caj caj2 = cae2.azu(cae2.fgy());
        boolean bl = cae2.fhg();
        assert (caj2.fhk() == SFQuestDefinition$QuestTypes.KILL_QUEST.ordinal());
        cai cai2 = (cai)caj2;
        if (!cai2.bae(n)) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        assert (sFComplexQuestDefinitionNew != null) : "Definition NULL For GUID " + String.valueOf(cae2.fhb()) + " And Name " + cae2.fhc();
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        assert (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.KILL_QUEST) : " NOT KILL QUEST " + cae2.fgy() + " And Name " + cae2.fhc();
        int n2 = cai2.baf(n);
        int n3 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n);
        if (!cai2.fhu() && (n2 < n3 || sFComplexQuestDefinitionNew.isHighscoreEnabled())) {
            cai2.bad(n);
        }
        if (bl) {
            int n4;
            int n5 = cai2.getScore();
            if (n5 >= (n4 = sFSimpleQuestDefinitionNew.getResourceTypeLeastRequiredQuantity())) {
                if (!cai2.fhu()) {
                    this.oeb.aaa(cae2, sFSimpleQuestDefinitionNew.getParentResourceType(n), sFGUID, n5);
                }
            } else {
                this.oeb.aaa(sFSimpleQuestDefinitionNew.getParentResourceType(n), sFGUID, n5, n4);
            }
            return;
        }
        int n6 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n);
        if (!cai2.fhu() && n2 < n3) {
            this.oeb.aab(cai2.baf(n), n6, sFSimpleQuestDefinitionNew.getParentResourceType(n), sFGUID);
        }
        if (cai2.baf(n) < n6) {
            return;
        }
        gme gme2 = (gme)this.MessageDelegator.aap(10248, this.getGUID(), cae2.fgz());
        gme2.csk(cai2.bag(n));
        gme2.arp(cae2.fgw());
        gme2.bii(cae2.fha());
        gme2.csd(2);
        this.MessageDelegator.abd(gme2);
        for (SFQuestDefinition$SFResourceAndQuantity sFQuestDefinition$SFResourceAndQuantity : sFQuestDefinition$SFResourceAndQuantityArray = sFSimpleQuestDefinitionNew.TargetedResources) {
            String string = sFQuestDefinition$SFResourceAndQuantity.ResourceName;
            int n7 = SFGamelogicInfo.sby().arm(string);
            int n8 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n7);
            if (cai2.baf(n7) >= n8) continue;
            return;
        }
        cai2.akc(true);
        if (!cai2.isChainQuest()) {
            this.ody.aqt(sFGUID2);
            this.odz.aaa(sFGUID3, sFGUID, this.oem, null);
            this.oek.put(this.oem, gmf2);
            ++this.oem;
            return;
        }
        this.ody.aqt(gmf2.fio());
        this.ody.aqs(gmf2.fio());
        if (!this.aaa((gmt)gmf2, cae2.fhb().getObjectGUID())) {
            this.odz.aaa(sFGUID3, sFGUID, this.oem, null);
            this.oek.put(this.oem, gmf2);
            ++this.oem;
        }
    }

    private void aac(SFMessageBase sFMessageBase, int n, Iterator iterator) {
        gmf gmf2 = (gmf)sFMessageBase;
        SFGUID sFGUID = gmf2.fio();
        SFGUID sFGUID2 = gmf2.aej();
        int n2 = gmf2.getTargetResourceType();
        SFGUID sFGUID3 = gmf2.aek();
        if (sFGUID == null) {
            return;
        }
        nhz nhz2 = (nhz)this.ody.fif().get(sFGUID);
        if (nhz2 == null) {
            this.ody.aqu(gmf2.fio());
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        assert (cae2 != null);
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        assert (sFComplexQuestDefinitionNew != null);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        assert (sFSimpleQuestDefinitionNew != null);
        if (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.KILL_QUEST) {
            if (this.odz.bao(n)) {
                this.odz.bap(n);
                iterator.remove();
                if (sFSimpleQuestDefinitionNew.isChainQuest()) {
                    this.ody.aqt(cae2.fgw());
                    this.ody.aac(cae2, this.getGUID());
                    this.ody.abl(cae2.fgw(), cae2.fgz());
                    this.ody.aqu(cae2.fgw());
                } else {
                    cai cai2 = (cai)cae2.azu(cae2.fgy());
                    SFGUID sFGUID4 = cai2.fhv();
                    if (!cai2.fib()) {
                        this.ody.aaa(cae2, sFGUID4, true);
                        cai2.akf(true);
                    }
                }
                return;
            }
            if (this.odz.ban(n) && this.odz.bak(n)) {
                cbf cbf2 = this.odz.bap(n);
                cbk cbk2 = this.oea.aab(sFComplexQuestDefinitionNew, new car(cbf2), cae2.fgy());
                this.oeb.aac(cbk2, sFGUID3);
                iterator.remove();
                if (sFSimpleQuestDefinitionNew.isChainQuest()) {
                    this.aaa((gmt)gmf2, cbf2);
                } else {
                    cai cai3 = (cai)cae2.azu(cae2.fgy());
                    SFGUID sFGUID5 = cai3.fhv();
                    if (!cai3.fib()) {
                        this.ody.aaa(cae2, sFGUID5, true);
                        cai3.akf(true);
                    }
                }
            }
        }
    }

    private void aab(gms gms2) {
        SFGUID sFGUID = gms2.aek();
        SFGUID sFGUID2 = gms2.fio();
        SFGUID sFGUID3 = gms2.aej();
        if (sFGUID2 == null) {
            return;
        }
        int n = gms2.fie();
        int n2 = gms2.getSkillResourceType();
        if (!this.ody.abi(sFGUID2, SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal())) {
            return;
        }
        Map map2 = this.ody.fif();
        nhz nhz2 = (nhz)map2.get(sFGUID2);
        if (nhz2 == null) {
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        caj caj2 = cae2.azu(cae2.fgy());
        if (caj2 == null) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleUseSkillOnObjectQuestVerify() Quest is null");
            return;
        }
        assert (caj2.fhk() == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal());
        if (!(caj2 instanceof cal)) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "handleUseSkillOnObjectQuestVerify() Quest not a use skillon object: " + caj2.getClass().getSimpleName());
            return;
        }
        cal cal2 = (cal)caj2;
        if (!cal2.acs(n2, n)) {
            return;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        assert (sFSimpleQuestDefinitionNew.Type == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST);
        if (!cal2.fid()) {
            cal2.bad(n);
        }
        int n3 = sFSimpleQuestDefinitionNew.getResourceTypeRequiredQuantity(n);
        if (!cal2.fid() && n3 > 1) {
            this.oeb.aaa(cal2.getScore(), n3, n, n2, sFGUID, sFSimpleQuestDefinitionNew.ID);
        }
        if (cal2.getScore() < n3) {
            return;
        }
        gmr gmr2 = (gmr)this.MessageDelegator.aap(10252, this.getGUID(), cae2.fgz());
        gmr2.baj(cal2.fie());
        gmr2.bai(cal2.getSkillResourceType());
        gmr2.arp(cae2.fgw());
        gmr2.bii(cae2.fha());
        gmr2.csd(2);
        this.MessageDelegator.abd(gmr2);
        cal2.akh(true);
        if (!cal2.isChainQuest()) {
            this.ody.aqt(sFGUID2);
            this.odz.aaa(sFGUID3, sFGUID, this.oem, null);
            this.oek.put(this.oem, gms2);
            ++this.oem;
            return;
        }
        this.ody.aqt(gms2.fio());
        this.ody.aqs(gms2.fio());
        if (!this.aaa((gmt)gms2, cae2.fhb().getObjectGUID())) {
            this.odz.aaa(gms2.aej(), sFGUID, this.oem, null);
            this.oek.put(this.oem, gms2);
            ++this.oem;
        }
    }

    private void aad(SFMessageBase sFMessageBase, int n, Iterator iterator) {
        gms gms2 = (gms)sFMessageBase;
        SFGUID sFGUID = gms2.fio();
        if (sFGUID == null) {
            return;
        }
        nhz nhz2 = (nhz)this.ody.fif().get(gms2.fio());
        if (nhz2 == null) {
            this.ody.aqu(sFGUID);
            return;
        }
        cae cae2 = (cae)nhz2.getFirst();
        caj caj2 = cae2.azu(cae2.fgy());
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        assert (sFComplexQuestDefinitionNew != null);
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        assert (sFSimpleQuestDefinitionNew != null);
        if (caj2.fhk() == SFQuestDefinition$QuestTypes.USE_SKILL_ON_OBJECT_QUEST.ordinal()) {
            if (this.odz.bao(n)) {
                this.odz.bap(n);
                iterator.remove();
                if (sFSimpleQuestDefinitionNew.isChainQuest()) {
                    this.ody.aqt(cae2.fgw());
                    this.ody.aac(cae2, this.getGUID());
                    this.ody.abl(cae2.fgw(), cae2.fgz());
                    this.ody.aqu(cae2.fgw());
                } else {
                    cal cal2 = (cal)caj2;
                    SFGUID sFGUID2 = caj2.fhv();
                    if (!cal2.fib()) {
                        cal2.akf(true);
                        this.ody.aaa(cae2, sFGUID2, true);
                    }
                }
                return;
            }
            if (this.odz.ban(n) && this.odz.bak(n)) {
                cbf cbf2 = this.odz.bap(n);
                cbk cbk2 = this.oea.aab(sFComplexQuestDefinitionNew, new car(cbf2), cae2.fgy());
                this.oeb.aac(cbk2, gms2.aek());
                iterator.remove();
                if (sFSimpleQuestDefinitionNew.isChainQuest()) {
                    this.aaa((gmt)gms2, cbf2);
                } else {
                    cal cal3 = (cal)caj2;
                    SFGUID sFGUID3 = caj2.fhv();
                    if (!cal3.fib()) {
                        cal3.akf(true);
                        this.ody.aaa(cae2, sFGUID3, true);
                    }
                }
            }
        }
    }

    public void aaa(cae cae2, gmt gmt2) {
        if (!this.aaa(gmt2, cae2.fhb().getObjectGUID())) {
            this.odz.aaa(gmt2.aej(), gmt2.aek(), this.oem, null);
            this.oek.put(this.oem, gmt2);
            ++this.oem;
        }
    }

    private boolean aaa(gmt gmt2, cbf cbf2) {
        int n;
        caj caj2;
        String string;
        SFGUID sFGUID;
        SFGUID sFGUID2 = gmt2.fio();
        SFGUID sFGUID3 = sFGUID = cbf2 != null ? cbf2.oay : null;
        if (sFGUID2 == null) {
            return false;
        }
        nhz nhz2 = (nhz)this.ody.fif().get(sFGUID2);
        if (nhz2 == null) {
            this.ody.aqu(gmt2.fio());
            return false;
        }
        cae cae2 = (cae)nhz2.getFirst();
        if (cae2 == null) {
            this.ody.aqu(gmt2.fio());
            return false;
        }
        SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = (SFComplexQuestDefinitionNew)this.oef.get(cae2.fhb());
        assert (sFComplexQuestDefinitionNew != null);
        cbk cbk2 = null;
        if (cbf2 == null) {
            cbk2 = new cbk("ERROR Could not Find the text");
            cbf2 = new cbf();
        } else {
            cbk2 = this.oea.aac(sFComplexQuestDefinitionNew, new car(cbf2), cae2.fgy());
            if (cbk2 == null) {
                assert (false);
                cbk2 = new cbk("ERROR Could Not convert endtext");
            }
        }
        SFSimpleQuestDefinitionNew sFSimpleQuestDefinitionNew = sFComplexQuestDefinitionNew.getQuestDefinition(cae2.fgy());
        String string2 = string = sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.QuestEndNpcName != null && !sFSimpleQuestDefinitionNew.NonAliveTarget ? sFSimpleQuestDefinitionNew.QuestEndNpcName : "";
        if (cae2.azu(cae2.fgy()) != null && cae2.azu(cae2.fgy()).wvp()) {
            caj2 = cae2.fgy() > 0 ? cae2.azu(cae2.fgy() - 1) : null;
            n = caj2 != null && caj2.wvp() && !(cae2.azu(cae2.fgy()) instanceof cah) ? 1 : 0;
            boolean bl = sFSimpleQuestDefinitionNew != null && sFSimpleQuestDefinitionNew.ShortOrderText != null && sFSimpleQuestDefinitionNew.ShortOrderText.trim().length() > 0;
            cbk cbk3 = cbk2 = bl && n == 0 ? this.oea.aaa(sFSimpleQuestDefinitionNew.ShortOrderText, new car(cbf2)) : null;
        }
        if (cbk2 != null) {
            this.oeb.aab(cbk2, gmt2.aek(), string);
        }
        caj2 = cae2.azu(cae2.fgy());
        this.oee.aab(cbf2.cwn(), cbf2.eyr(), caj2.fhv(), sFComplexQuestDefinitionNew, cae2.fgy(), cbf2.fit());
        n = 0;
        if (!cae2.fhg()) {
            this.oed.aaa(cae2, sFComplexQuestDefinitionNew, 0, gmt2.aek());
        } else {
            cai cai2 = (cai)caj2;
            n = cai2.getScore();
            this.oed.aaa(cae2, sFComplexQuestDefinitionNew, n, gmt2.aek());
        }
        if (!cae2.fhf()) {
            cae2.aju(true);
        }
        if (this.ody.aqv(cae2.fgw())) {
            Map map2;
            cbk cbk4 = this.oea.aab(sFComplexQuestDefinitionNew, new car(cbf2));
            this.oeb.aaa(cbk4, gmt2.aek());
            this.oeb.aao(gmt2.aek(), cae2.fhc());
            this.oee.aab(cbf2.cwn(), cbf2.eyr(), this.nuz.fgj(), sFComplexQuestDefinitionNew, cbf2.fit());
            this.oed.aab(cae2, sFComplexQuestDefinitionNew);
            this.ody.aaa(cae2, this.getGUID());
            this.cdzj = true;
            this.btn(cbf2.fit());
            this.ody.abl(cae2.fgw(), cbf2.oay);
            this.aaa(cae2, 1, n, null);
            int n2 = cae2.fhb().getObjectGUID();
            if (this.aaf(n2, cbf2.fyq) && !(map2 = this.odx.aaa(cae2.fgz(), cbf2, true)).isEmpty()) {
                String string3 = this.fge();
                this.oeb.aap(gmt2.aek(), string3);
            }
        } else {
            this.aaa(cae2, cbf2, sFComplexQuestDefinitionNew, gmt2.aek());
            this.aak(cae2);
        }
        this.ody.aqu(gmt2.fio());
        return true;
    }

    public void aaa(SFGUID sFGUID, int[] nArray, int[] nArray2, boolean[] blArray) {
        this.oeb.aaa(sFGUID, nArray, nArray2, blArray);
    }

    private void aaa(cae cae2, cbf cbf2, SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, SFGUID sFGUID) {
        caj caj2 = cae2.azu(cae2.fgy());
        this.ody.aqw(cae2.fgw());
        this.ody.aaa(cae2, this.getGUID(), this.ffu(), cbf2.oay);
        cbk cbk2 = this.oea.aaa(sFComplexQuestDefinitionNew, new car(cbf2), cae2.fgy());
        this.oeb.aab(cbk2, sFGUID);
        if (this.aaa(sFComplexQuestDefinitionNew, this.oem, cae2.fgy())) {
            this.oee.aaa(cbf2.cwn(), cbf2.eyr(), caj2.fhv(), sFComplexQuestDefinitionNew, cae2.fgy(), cbf2.fit());
            this.oel.put(this.oem, cae2.fgw());
            ++this.oem;
        }
    }

    private void aaa(int n, Iterator iterator, cae cae2) {
        Comparable comparable;
        cbc cbc2;
        SFGUID sFGUID = null;
        if (cae2 == null) {
            cbc2 = this.odz.bap(n);
            assert (cbc2 != null);
            sFGUID = ((cbf)cbc2).aom;
            comparable = ((cbf)cbc2).cwn();
            if (comparable == null) {
                // empty if block
            }
        }
        cbc2 = (cbd)this.odz.bam(n);
        iterator.remove();
        comparable = (SFComplexQuestDefinitionNew)this.oef.get(cbc2.fio());
        if (comparable == null) {
            return;
        }
        if (!((cbd)cbc2).fis()) {
            if (cae2 != null) {
                nhz nhz2 = (nhz)this.ody.fif().get(cae2.fgw());
                int n2 = cae2.fgy();
                caj caj2 = cae2.azu(n2);
                String string = caj2.fhc();
                int n3 = ((SFComplexQuestDefinitionNew)comparable).getQuestDefinition((int)n2).ID;
                SFGUID sFGUID2 = cae2.fgw();
                SFGUID sFGUID3 = cae2.fgz();
                this.ody.aqt(sFGUID2);
                this.ody.abl(sFGUID2, sFGUID3);
                this.ody.aac(cae2, this.getGUID());
                this.aaa(cae2, 4, 0, null);
                sFGUID = (SFGUID)nhz2.bszw;
            }
            this.oef.remove(cbc2.fio());
            this.oeg.remove(((SFComplexQuestDefinitionNew)comparable).Name);
            SFGamelogicInfo.sec().cgj(((SFComplexQuestDefinitionNew)comparable).ID);
        }
        this.oeb.aaa((SFComplexQuestDefinitionNew)comparable, sFGUID);
    }

    public void aae(SFGUID sFGUID, String string, String string2) {
        this.oeb.aad(sFGUID, string, string2);
    }

    @Override
    public void setScheduledForRemoval() {
        this.MessageDelegator.aoi(this.odx.getGUID());
        this.MessageDelegator.aoi(this.odz.getGUID());
        this.MessageDelegator.aoi(this.ody.getGUID());
        this.MessageDelegator.aoi(this.oeb.getGUID());
        this.MessageDelegator.aoi(this.oed.getGUID());
        this.MessageDelegator.aoi(this.oec.getGUID());
        this.MessageDelegator.aoi(this.oee.getGUID());
        super.setScheduledForRemoval();
    }

    public cay fjv() {
        return this.oea;
    }

    private void aaa(SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew, cbf cbf2) {
        if (sFComplexQuestDefinitionNew == null || sFComplexQuestDefinitionNew.ID != 21380 || cbf2 == null) {
            return;
        }
        SFVector3 sFVector3 = cbf2.eyr();
        SFGUID sFGUID = cbf2.fit();
        if (sFVector3 == null || sFGUID == null) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "launchPlayerOnQuestStart() No player position or client physical GUID; not launching.");
            return;
        }
        SFVector3 sFVector32 = rnm.aad(sFVector3, cnku, 35.0f, 15.0f);
        if (sFVector32 == null) {
            nhv.aav(5, "SFInteractionLogicQuestServer", "launchPlayerOnQuestStart() No arc from " + String.valueOf(sFVector3) + " to " + String.valueOf(cnku) + "; not launching.");
            return;
        }
        this.aab(sFGUID, sFVector3, sFVector32);
    }

    public void aab(SFGUID sFGUID, SFVector3 sFVector3, SFVector3 sFVector32) {
        if (sFGUID == null || sFVector32 == null) {
            return;
        }
        SFGUID sFGUID2 = net.aal(net.bpcl, sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID());
        gqr gqr2 = (gqr)this.MessageDelegator.aap(4623, this.getGUID(), sFGUID2);
        gqr2.ajqx = sFVector32;
        gqr2.aom = sFGUID;
        gqr2.hjk = sFGUID;
        this.MessageDelegator.abd(gqr2);
    }
}

