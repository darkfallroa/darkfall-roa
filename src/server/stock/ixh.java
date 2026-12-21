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
import spenefett.util.SFGUID;

public class ixh
extends esw {
    private static final int jlc = 0;
    private static final int TIMESTAMP = 1;
    private jis jld;
    private Map jle;
    private Map jlf;
    private avt gem;
    private Map jlg = kvs.cgz();
    private Map jlh = kvs.cgz();
    private int jli = 0;
    private int jlj = 0;
    private Map jlk = kvs.cgz();
    private Map jll = kvs.cgz();

    public ixh(jis jis2, Map map2, Map map3, avt avt2) {
        this.jld = jis2;
        this.jle = map2;
        this.jlf = map3;
        this.gem = avt2;
        this.jld.bRg().iJ(false);
    }

    public void bLk() {
        int[] nArray = this.jld.bRg().aPJ();
        if (nArray.length > 0) {
            StringBuffer stringBuffer = null;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                int n2 = nArray[i2];
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
                if (sFComplexQuestDefinitionNew == null || !sFComplexQuestDefinitionNew.isAvailableEveryXTime()) continue;
                if (stringBuffer == null) {
                    stringBuffer = new StringBuffer("(");
                }
                stringBuffer.append(n2 + ",");
            }
            if (stringBuffer != null) {
                block7: {
                    if (stringBuffer.toString().endsWith(",")) {
                        try {
                            stringBuffer = stringBuffer.deleteCharAt(stringBuffer.lastIndexOf(","));
                        }
                        catch (StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
                            if (s) break block7;
                            throw new AssertionError();
                        }
                    }
                }
                stringBuffer.append(")");
                String string = "Select QuestID,TimeStamp From player_quest_results  Where GameID=" + hip.bba + " And   WorldID=" + hip.bbb + " And   CharacterID=" + this.jld.getGUID().getObjectSpaceGUID() + " And   QuestID In " + stringBuffer + " And   QuestEndState=" + 1;
                bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
                bck2.dw("Darkfall_Read");
                bck2.dx(string);
                this.MessageDelegator.b(bck2);
                return;
            }
        }
        this.bLl();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            this.bLl();
            assert (false);
            return;
        }
        if (hsy2.getErrorCode() != 0) {
            assert (false);
            this.bLl();
            return;
        }
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray.length == 0) {
            this.bLl();
            return;
        }
        Map map2 = this.jld.bRg().aQg();
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            int n2 = -1;
            long l2 = -1L;
            try {
                block7: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            n2 = Integer.parseInt(cznArray[i3].toString());
                            continue block7;
                        }
                        case 1: {
                            String string = cznArray[i3].toString();
                            Timestamp timestamp = Timestamp.valueOf(string);
                            l2 = timestamp.getTime();
                        }
                    }
                }
                map2.put(n2, l2);
                continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                // empty catch block
            }
        }
        this.bLl();
    }

    private void bLl() {
        if (this.jle.isEmpty()) {
            this.jld.bRg().iJ(true);
            this.bLo();
            return;
        }
        for (Map.Entry entry : this.jle.entrySet()) {
            Integer n2 = (Integer)entry.getKey();
            gms gms2 = (gms)entry.getValue();
            String string = (String)gms2.fGI;
            List list = (List)this.jlg.get(string);
            if (list == null) {
                list = kvs.cgy();
                list.add(n2);
                this.jlg.put(string, list);
                kmd kmd2 = (kmd)this.MessageDelegator.a(11790, this.getGUID(), bvd.cZn);
                kmd2.nm(string);
                kmd2.mP(true);
                kmd2.nS(true);
                this.MessageDelegator.w(kmd2);
                continue;
            }
            list.add(n2);
        }
    }

    private void a(iaf iaf2) {
        SFGUID sFGUID = iaf2.bAs();
        String string = iaf2.aOf();
        assert (sFGUID != null);
        assert (string != null);
        if (sFGUID.equals(bvd.cVR)) {
            dkh.c(5, "SFQuestReactivationManager", "handleInteractionGlobalGUIDResponceMessage() Vendor [" + string + "] is not registered.Removed or Renamed");
            dkh.c(5, "SFQuestReactivationManager", "handleInteractionGlobalGUIDResponceMessage() Quests from this vendor will be removed from player");
            this.jlg.remove(string);
            Iterator iterator = this.jle.keySet().iterator();
            while (iterator.hasNext()) {
                Integer n2 = (Integer)iterator.next();
                gms gms2 = (gms)this.jle.get(n2);
                if (!((String)gms2.fGI).equalsIgnoreCase(string)) continue;
                iterator.remove();
                this.jlf.remove(n2);
                this.gem.reset();
                String string2 = hsj.bwE().qo(n2);
                this.jld.a(string2, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID);
                dkh.c(5, "SFQuestReactivationManager", "handleInteractionGlobalGUIDResponceMessage() Quest ID            [" + n2 + "]\n " + "QuestName           [" + string2 + "]\n " + "From Vendor         [" + string + "]\n " + "Removed From Player [" + this.jld.kQ() + "]");
            }
            if (this.jlg.isEmpty() && this.jlh.isEmpty()) {
                this.jld.bRg().iJ(true);
                this.bLo();
            }
            return;
        }
        this.jlh.put(sFGUID, this.jlg.remove(string));
        if (this.jlg.isEmpty()) {
            this.bLm();
        }
    }

    private void bLm() {
        for (Map.Entry entry : this.jlh.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            List list = (List)entry.getValue();
            int[] nArray = new int[list.size()];
            for (int i2 = 0; i2 < list.size(); ++i2) {
                nArray[i2] = (Integer)list.get(i2);
            }
            fkk fkk2 = (fkk)this.MessageDelegator.a(10261, this.getGUID(), sFGUID);
            fkk2.ctT = nArray;
            this.MessageDelegator.w(fkk2);
            ++this.jli;
        }
        this.jlh.clear();
    }

    private void a(gvh gvh2) {
        SFGUID sFGUID = gvh2.cC();
        SFGUID[] sFGUIDArray = gvh2.hJU;
        int[] nArray = gvh2.ctT;
        assert (sFGUIDArray.length == nArray.length);
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            SFGUID sFGUID2 = sFGUIDArray[i2];
            int n2 = nArray[i2];
            if (!sFGUID2.equals(bvd.cVR)) {
                arrayList.add(sFGUID2);
                arrayList2.add(n2);
                continue;
            }
            String string = "";
            SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n2);
            if (sFComplexQuestDefinitionNew != null) {
                string = sFComplexQuestDefinitionNew.Name;
            }
            dkh.c(5, "SFQuestReactivationManager", "requestComplexQuestGUIDS() Removing Quest " + string + " With ID " + n2 + " For Player " + this.jld.getGUID() + " Vendor " + gvh2.cC());
            this.jle.remove(n2);
            this.jlf.remove(n2);
            if (this.gem.gh(n2)) {
                this.gem.reset();
            }
            this.jld.a(string, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID);
        }
        if (arrayList.isEmpty()) {
            if (this.jlk.isEmpty() && this.jll.isEmpty()) {
                this.jld.bRg().iJ(true);
                this.bLo();
            }
            return;
        }
        ArrayList arrayList3 = kvs.cgy();
        for (int i3 = 0; i3 < arrayList.size(); ++i3) {
            arrayList3.add(new gms(arrayList.get(i3), arrayList2.get(i3)));
        }
        this.jlk.put(sFGUID, arrayList3);
        --this.jli;
        if (this.jli != 0) {
            return;
        }
        for (SFGUID sFGUID3 : this.jlk.keySet()) {
            this.kr(sFGUID3);
        }
        this.bLn();
    }

    private void b(ivx ivx2) {
        SFGUID sFGUID = ivx2.cC();
        if (!this.jll.containsKey(sFGUID)) {
            return;
        }
        if (ivx2.cW == -1) {
            int n2 = ivx2.edd;
            gms gms2 = (gms)this.jle.remove(n2);
            this.jlf.remove(n2);
            if (this.gem.gh(n2)) {
                this.gem.reset();
            }
            String string = "";
            int n3 = -1;
            if (gms2 != null) {
                string = (String)gms2.fGI;
                n3 = (Integer)gms2.fGJ;
            }
        }
        this.jll.remove(sFGUID);
        if (this.jlk.isEmpty() && this.jll.isEmpty()) {
            this.jld.bRg().iJ(true);
            this.bLo();
            return;
        }
        this.kr(sFGUID);
        this.bLn();
    }

    private void kr(SFGUID sFGUID) {
        int[] nArray = null;
        int[] nArray2 = null;
        ArrayList arrayList = null;
        List list = (List)this.jlk.get(sFGUID);
        if (list == null || list.isEmpty()) {
            return;
        }
        gms gms2 = (gms)list.remove(0);
        SFGUID sFGUID2 = (SFGUID)gms2.fGI;
        int n2 = (Integer)gms2.fGJ;
        String string = hsj.bwE().qo(n2);
        if (!this.jle.containsKey(n2)) {
            assert (false);
            return;
        }
        if (sFGUID2.equals(bvd.cVR)) {
            this.jle.remove(n2);
            this.jlf.remove(n2);
            this.jld.a(string, SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_NO_VALID);
            return;
        }
        gms gms3 = (gms)this.jle.get(n2);
        List list2 = (List)this.jlf.get(n2);
        if (list2 != null && list2.size() > 0) {
            arrayList = kvs.cgy();
            for (gms gms4 : list2) {
                gms gms5;
                int n3 = (Integer)gms4.fGI;
                if (n3 <= 0 || arrayList.contains(gms5 = new gms(gms4.fGI, gms4.fGJ))) continue;
                arrayList.add(new gms(gms4.fGI, gms4.fGJ));
            }
            if (arrayList.size() > 0) {
                nArray = new int[arrayList.size()];
                nArray2 = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                    gms gms4;
                    gms4 = (gms)arrayList.get(i2);
                    nArray[i2] = (Integer)gms4.fGI;
                    nArray2[i2] = (Integer)gms4.fGJ;
                }
            }
        }
        ho ho2 = (ho)this.MessageDelegator.a(11785, this.getGUID(), sFGUID);
        ho2.mu = this.jld.cD();
        ho2.mt = sFGUID2;
        ho2.my = this.jld.getGUID();
        ho2.mz = (Integer)gms3.fGJ;
        ho2.mv = this.jld.getGUID();
        ho2.mB = nArray2;
        ho2.mA = nArray;
        ho2.mx = true;
        this.MessageDelegator.w(ho2);
        this.jll.put(sFGUID, n2);
        ++this.jlj;
    }

    private void bLn() {
        Iterator iterator = this.jlk.entrySet().iterator();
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
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                int n3 = lpv2.lqO;
                int n4 = lpv2.aXI;
                int n5 = lpv2.lqP;
                SFGUID sFGUID = lpv2.lqR;
                dkh.c(5, "SFQuestReactivationManager", "receiveMessage() Message Type " + n3 + " With Tag " + n5 + " Failed With Error Type " + n4);
                dkh.c(5, "SFQuestReactivationManager", "receiveMessage() Was Sent To GUID " + sFGUID + " For Player " + this.jld.kQ() + " With GUID " + this.jld.getGUID());
                assert (false);
                break;
            }
            case 11791: {
                this.a((iaf)sFMessageBase);
                break;
            }
            case 10262: {
                this.a((gvh)sFMessageBase);
                break;
            }
            case 11786: {
                this.b((ivx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void bLo() {
        this.jlg = null;
        this.jlh = null;
        this.jlk = null;
        this.jll = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

