// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;

public class aqy
extends cgf {
    private static final int fzr = 0;
    private static final int fzs = 1;
    private aiq fzt;
    private Map fzu;
    private Map fzv;
    private arb fyu;
    private Map fzw = ner.rzk();
    private Map fzx = ner.rzk();
    private int fzy = 0;
    private int fzz = 0;
    private Map gaa = ner.rzk();
    private Map gab = ner.rzk();

    public aqy(aiq aiq2, Map map2, Map map3, arb arb2) {
        this.fzt = aiq2;
        this.fzu = map2;
        this.fzv = map3;
        this.fyu = arb2;
        this.fzt.ayo().aeo(false);
    }

    public void bux() {
        int[] nArray = this.fzt.ayo().btz();
        if (nArray.length > 0) {
            StringBuffer stringBuffer = null;
            for (int i = 0; i < nArray.length; ++i) {
                int n = nArray[i];
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
                if (sFComplexQuestDefinitionNew == null || !sFComplexQuestDefinitionNew.isAvailableEveryXTime()) continue;
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer("(");
                }
                stringBuffer.append(n + ",");
            }
            if (stringBuffer != null) {
                block7: {
                    if (stringBuffer.toString().endsWith(",")) {
                        try {
                            stringBuffer = stringBuffer.deleteCharAt(stringBuffer.lastIndexOf(","));
                        }
                        catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
                            if (gac) break block7;
                            throw new AssertionError();
                        }
                    }
                }
                stringBuffer.append(")");
                String string = "Select QuestID,TimeStamp From player_quest_results  Where GameID=" + SFDarkfallConfig.abkw + " And   WorldID=" + SFDarkfallConfig.abkx + " And   CharacterID=" + this.fzt.getGUID().getObjectSpaceGUID() + " And   QuestID In " + String.valueOf(stringBuffer) + " And   QuestEndState=1";
                mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
                mam2.blg("Darkfall_Read");
                mam2.blh(string);
                this.MessageDelegator.aab(mam2);
                return;
            }
        }
        this.buy();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            this.buy();
            assert (false);
            return;
        }
        if (noo2.lrj() != 0) {
            assert (false);
            this.buy();
            return;
        }
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray.length == 0) {
            this.buy();
            return;
        }
        Map map2 = this.fzt.ayo().buw();
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            int n = -1;
            long l = -1L;
            try {
                block7: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            n = Integer.parseInt(nojArray[j].toString());
                            continue block7;
                        }
                        case 1: {
                            String string = nojArray[j].toString();
                            Timestamp timestamp = Timestamp.valueOf(string);
                            l = timestamp.getTime();
                        }
                    }
                }
                map2.put(n, l);
                continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        this.buy();
    }

    private void buy() {
        if (this.fzu.isEmpty()) {
            this.fzt.ayo().wme();
            this.bvb();
            return;
        }
        for (Map.Entry entry : this.fzu.entrySet()) {
            Integer n = (Integer)entry.getKey();
            nhz nhz2 = (nhz)entry.getValue();
            String string = (String)nhz2.bszv;
            List list = (List)this.fzw.get(string);
            if (list == null) {
                list = ner.rzj();
                list.add(n);
                this.fzw.put(string, list);
                ftm ftm2 = (ftm)this.MessageDelegator.aap(11790, this.getGUID(), net.bpgl);
                ftm2.avk(string);
                ftm2.avf(true);
                ftm2.axf(true);
                this.MessageDelegator.abd(ftm2);
                continue;
            }
            list.add(n);
        }
    }

    private void aaa(ftn ftn2) {
        SFGUID sFGUID = ftn2.lei();
        String string = ftn2.leh();
        assert (sFGUID != null);
        assert (string != null);
        if (sFGUID.equals(net.boys)) {
            nhv.aav(5, "SFQuestReactivationManager", "handleInteractionGlobalGUIDResponceMessage() Vendor [" + string + "] is not registered.Removed or Renamed");
            nhv.aav(5, "SFQuestReactivationManager", "handleInteractionGlobalGUIDResponceMessage() Quests from this vendor will be removed from player");
            this.fzw.remove(string);
            Iterator iterator = this.fzu.keySet().iterator();
            while (iterator.hasNext()) {
                Integer n = (Integer)iterator.next();
                nhz nhz2 = (nhz)this.fzu.get(n);
                if (!((String)nhz2.bszv).equalsIgnoreCase(string)) continue;
                iterator.remove();
                this.fzv.remove(n);
                this.fyu.reset();
                String string2 = SFGamelogicInfo.sec().cgf(n);
                this.fzt.aaa(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID);
                nhv.aav(5, "SFQuestReactivationManager", "handleInteractionGlobalGUIDResponceMessage() Quest ID            [" + n + "]\n QuestName           [" + string2 + "]\n From Vendor         [" + string + "]\n Removed From Player [" + this.fzt.awb() + "]");
            }
            if (this.fzw.isEmpty() && this.fzx.isEmpty()) {
                this.fzt.ayo().wme();
                this.bvb();
            }
            return;
        }
        this.fzx.put(sFGUID, (List)this.fzw.remove(string));
        if (this.fzw.isEmpty()) {
            this.buz();
        }
    }

    private void buz() {
        for (Map.Entry entry : this.fzx.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            List list = (List)entry.getValue();
            int[] nArray = new int[list.size()];
            for (int i = 0; i < list.size(); ++i) {
                nArray[i] = (Integer)list.get(i);
            }
            gly gly2 = (gly)this.MessageDelegator.aap(10261, this.getGUID(), sFGUID);
            gly2.aigc = nArray;
            this.MessageDelegator.abd(gly2);
            ++this.fzy;
        }
        this.fzx.clear();
    }

    private void aaa(glz glz2) {
        SFGUID sFGUID = glz2.aej();
        SFGUID[] sFGUIDArray = glz2.ajiu;
        int[] nArray = glz2.aigc;
        assert (sFGUIDArray.length == nArray.length);
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFGUID sFGUID2 = sFGUIDArray[i];
            int n = nArray[i];
            if (!sFGUID2.equals(net.boys)) {
                arrayList.add(sFGUID2);
                arrayList2.add(n);
                continue;
            }
            String string = "";
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n);
            if (sFComplexQuestDefinitionNew != null) {
                string = sFComplexQuestDefinitionNew.Name;
            }
            nhv.aav(5, "SFQuestReactivationManager", "requestComplexQuestGUIDS() Removing Quest " + string + " With ID " + n + " For Player " + String.valueOf(this.fzt.getGUID()) + " Vendor " + String.valueOf(glz2.aej()));
            this.fzu.remove(n);
            this.fzv.remove(n);
            if (this.fyu.akc(n)) {
                this.fyu.reset();
            }
            this.fzt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID, new nmc(string));
        }
        if (arrayList.isEmpty()) {
            if (this.gaa.isEmpty() && this.gab.isEmpty()) {
                this.fzt.ayo().wme();
                this.bvb();
            }
            return;
        }
        ArrayList arrayList3 = ner.rzj();
        for (int i = 0; i < arrayList.size(); ++i) {
            arrayList3.add(new nhz((SFGUID)arrayList.get(i), (Integer)arrayList2.get(i)));
        }
        if (sFGUID == null || arrayList3 == null || this.gaa == null) {
            return;
        }
        this.gaa.put(sFGUID, arrayList3);
        --this.fzy;
        if (this.fzy != 0) {
            return;
        }
        for (SFGUID sFGUID3 : this.gaa.keySet()) {
            this.ahs(sFGUID3);
        }
        this.bva();
    }

    private void aab(fuk fuk2) {
        SFGUID sFGUID = fuk2.aej();
        if (!this.gab.containsKey(sFGUID)) {
            return;
        }
        if (fuk2.agn == -1) {
            int n = fuk2.aigi;
            nhz nhz2 = (nhz)this.fzu.remove(n);
            this.fzv.remove(n);
            if (this.fyu.akc(n)) {
                this.fyu.reset();
            }
            String string = "";
            int n2 = -1;
            if (nhz2 != null) {
                string = (String)nhz2.bszv;
                n2 = (Integer)nhz2.bszw;
            }
        }
        this.gab.remove(sFGUID);
        if (this.gaa.isEmpty() && this.gab.isEmpty()) {
            this.fzt.ayo().wme();
            this.bvb();
            return;
        }
        this.ahs(sFGUID);
        this.bva();
    }

    private void ahs(SFGUID sFGUID) {
        int[] nArray = null;
        int[] nArray2 = null;
        ArrayList arrayList = null;
        List list = (List)this.gaa.get(sFGUID);
        if (list == null || list.isEmpty()) {
            return;
        }
        nhz nhz2 = (nhz)list.remove(0);
        SFGUID sFGUID2 = (SFGUID)nhz2.bszv;
        int n = (Integer)nhz2.bszw;
        String string = SFGamelogicInfo.sec().cgf(n);
        if (!this.fzu.containsKey(n)) {
            assert (false);
            return;
        }
        if (sFGUID2.equals(net.boys)) {
            this.fzu.remove(n);
            this.fzv.remove(n);
            this.fzt.aaa(string, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID);
            return;
        }
        nhz nhz3 = (nhz)this.fzu.get(n);
        List list2 = (List)this.fzv.get(n);
        if (list2 != null && list2.size() > 0) {
            arrayList = ner.rzj();
            for (nhz nhz4 : list2) {
                nhz nhz5;
                int n2 = (Integer)nhz4.bszv;
                if (n2 <= 0 || arrayList.contains(nhz5 = new nhz((Integer)nhz4.bszv, (Integer)nhz4.bszw))) continue;
                arrayList.add(new nhz((Integer)nhz4.bszv, (Integer)nhz4.bszw));
            }
            if (arrayList.size() > 0) {
                nArray = new int[arrayList.size()];
                nArray2 = new int[arrayList.size()];
                for (int i = 0; i < arrayList.size(); ++i) {
                    nhz nhz4;
                    nhz4 = (nhz)arrayList.get(i);
                    nArray[i] = (Integer)nhz4.bszv;
                    nArray2[i] = (Integer)nhz4.bszw;
                }
            }
        }
        fuj fuj2 = (fuj)this.MessageDelegator.aap(11785, this.getGUID(), sFGUID);
        fuj2.den = this.fzt.aek();
        fuj2.aigf = sFGUID2;
        fuj2.dgh = this.fzt.getGUID();
        fuj2.obg = (Integer)nhz3.bszw;
        fuj2.eeq = this.fzt.getGUID();
        fuj2.gcy = nArray2;
        fuj2.gcx = nArray;
        fuj2.aigh = true;
        this.MessageDelegator.abd(fuj2);
        this.gab.put(sFGUID, n);
        ++this.fzz;
    }

    private void bva() {
        Iterator iterator = this.gaa.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            SFGUID sFGUID = (SFGUID)entry.getKey();
            List list = (List)entry.getValue();
            if (!list.isEmpty()) continue;
            iterator.remove();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                int n2 = gxy2.akci;
                int n3 = gxy2.ahrv;
                int n4 = gxy2.akcj;
                SFGUID sFGUID = gxy2.akcl;
                nhv.aav(5, "SFQuestReactivationManager", "receiveMessage() Message Type " + n2 + " With Tag " + n4 + " Failed With Error Type " + n3);
                nhv.aav(5, "SFQuestReactivationManager", "receiveMessage() Was Sent To GUID " + String.valueOf(sFGUID) + " For Player " + this.fzt.awb() + " With GUID " + String.valueOf(this.fzt.getGUID()));
                assert (false);
                break;
            }
            case 11791: {
                this.aaa((ftn)sFMessageBase);
                break;
            }
            case 10262: {
                this.aaa((glz)sFMessageBase);
                break;
            }
            case 11786: {
                this.aab((fuk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void bvb() {
        this.fzw = null;
        this.fzx = null;
        this.gaa = null;
        this.gab = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

