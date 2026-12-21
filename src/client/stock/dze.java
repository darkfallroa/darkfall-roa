// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage;
import spenefett.gamelogic.message.character.SFCharacterToClientSQLResultMessage$ResultTypes;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class dze
extends cgf {
    private aiq dxg;
    private Map rqs = ner.rzk();
    private Set rqt = ner.rzl();
    private ngg aara = null;
    private SFGUID aarb = null;
    private int bgu = 1;
    private int aarc = -1;
    private int aard = -1;
    private boolean cqnm = false;
    public noo aare = null;

    public dze(aiq aiq2) {
        this.dxg = aiq2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase.kor() == 12843) {
            int n = ((esr)sFMessageBase).aft;
            switch (n) {
                case 1: {
                    this.kfg();
                    break;
                }
                case 2: {
                    this.cgu(((esr)sFMessageBase).afyv);
                    break;
                }
                case 3: {
                    this.aav(((esr)sFMessageBase).afyv);
                    break;
                }
                default: {
                    super.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (sFMiddlewareMessage.log() == 260) {
            int n = ((man)sFMiddlewareMessage).qqw();
            if (n == this.aarc) {
                this.abl((man)sFMiddlewareMessage);
                this.aarc = -1;
            } else if (n == this.aard) {
                this.abk((man)sFMiddlewareMessage);
                this.aard = -1;
            }
        } else {
            super.receiveMiddlewareMessage(sFMiddlewareMessage);
        }
    }

    private void cgu(int n) {
        List list = (List)this.rqs.get(n);
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator iterator = this.rqt.iterator();
        while (iterator.hasNext()) {
            int n2 = (Integer)iterator.next();
            List list2 = (List)this.rqs.get(n2);
            if (list2 == null || list2.isEmpty() || !this.aaf(list, list2)) continue;
            iterator.remove();
        }
        if (this.rqt.add(n)) {
            this.iss();
        }
    }

    private void aav(Integer n) {
        if (this.rqt.remove(n)) {
            if (this.aare == null) {
                nhv.aav(5, "SFSkinManagerServer", "sendClientUpdate() OwnedSkinsResults is NULL");
                return;
            }
            SFGUID sFGUID = net.aal(net.bpct, this.dxg.axt(), this.dxg.getGUID().getObjectSpaceGUID());
            SFCharacterToClientSQLResultMessage sFCharacterToClientSQLResultMessage = (SFCharacterToClientSQLResultMessage)this.MessageDelegator.aap(12844, this.GUID, sFGUID);
            sFCharacterToClientSQLResultMessage.afzd = this.aare;
            sFCharacterToClientSQLResultMessage.afze = SFCharacterToClientSQLResultMessage$ResultTypes.SKIN_RESULT.ordinal();
            sFCharacterToClientSQLResultMessage.afzf = this.hgc();
            this.MessageDelegator.abd(sFCharacterToClientSQLResultMessage);
            List list = (List)this.rqs.get(n);
            if (list != null) {
                for (nje nje2 : list) {
                    gpx gpx2 = (gpx)this.MessageDelegator.aap(7689, this.dxg.axi().getGUID(), this.GUID);
                    gpx2.setType(gpx.ajoh);
                    gpx2.aou(nje2.fnn().ordinal());
                    gpx2.aaa(nje2);
                    this.aac(gpx2);
                }
            }
        }
    }

    public int[] hgc() {
        if (this.rqt.isEmpty()) {
            return new int[0];
        }
        int[] nArray = new int[this.rqt.size()];
        int n = 0;
        for (Integer n2 : this.rqt) {
            nArray[n] = n2;
            ++n;
        }
        return nArray;
    }

    public void aac(int[] nArray) {
        this.rqt.clear();
        int[] nArray2 = nArray;
        int n = nArray2.length;
        for (int i = 0; i < n; ++i) {
            Integer n2 = nArray2[i];
            this.rqt.add(n2);
        }
    }

    public void kfg() {
        String string = "SELECT\n  skin.*,\n  skin_tier.Tier,\n  skin_resource_type.ResourceName\nFROM skin\n  INNER JOIN skin_tier\n    ON skin.ID = skin_tier.SkinID\n  INNER JOIN skin_resource_type\n    ON skin.ID = skin_resource_type.SkinID\n  INNER JOIN skin_character\n    ON skin.ID = skin_character.SkinID\nWHERE skin_character.AccountID = " + this.dxg.aei();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
        mam2.blh(string);
        mam2.blg("Darkfall");
        mam2.dmf(this.bgu);
        this.MessageDelegator.aab(mam2);
        this.aard = this.bgu++;
    }

    public void bfh(SFGUID sFGUID) {
        Object object;
        Object object2;
        Object object32;
        cdi cdi2 = this.dxg.axi().haj().ase(sFGUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFSkinManagerServer", "activateSkinScroll() item cannot be found");
            return;
        }
        agi agi2 = cdi2.adl(3079);
        if (agi2 == null) {
            nhv.aav(5, "SFSkinManagerServer", "activateSkinScroll() attribute missing");
            return;
        }
        String string = agi2.aqc();
        for (Object object32 : this.rqs.values()) {
            object2 = object32.iterator();
            while (object2.hasNext()) {
                object = (nje)object2.next();
                if (((ngx)object).getName() == null || !((ngx)object).getName().equalsIgnoreCase(string)) continue;
                this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_SKIN_ALREADY_OWNED, new nmc(string));
                return;
            }
        }
        ngg ngg2 = this.dxg.axi().hag().fgb().fmj().ass(cdi2.getGUID());
        if (ngg2 == null) {
            nhv.aav(5, "SFSkinManagerServer", "activateSkinScroll() itemGUID " + String.valueOf(sFGUID) + " could not be locked");
            return;
        }
        this.aara = ngg2;
        this.aarb = cdi2.getGUID();
        object32 = cdi2.adl(3079);
        if (object32 == null) {
            nhv.aav(5, "SFSkinManagerServer", "activateSkinScroll() attribute missing (post-lock)");
            return;
        }
        object2 = "INSERT INTO darkfall.skin_character (SkinID, AccountID) VALUE((SELECT ID FROM skin WHERE Name = \"" + dzm.atb(((agi)object32).aqc()) + "\"), " + this.dxg.aei() + ")";
        object = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        ((mam)object).blg("Darkfall");
        ((mam)object).blh((String)object2);
        ((mam)object).dmf(this.bgu);
        this.MessageDelegator.aab((SFMiddlewareMessage)object);
        this.aarc = this.bgu++;
    }

    private void abk(man man2) {
        this.cqnm = false;
        this.rqs.clear();
        for (int i = 0; i < man2.qrc().sql().length; ++i) {
            noj[] nojArray = man2.qrc().sql()[i].sqn();
            nje nje2 = new nje();
            nje2.aaa(nojArray);
            ArrayList<nje> arrayList = (ArrayList<nje>)this.rqs.get(nje2.eld());
            if (arrayList == null) {
                arrayList = new ArrayList<nje>();
                this.rqs.put(nje2.eld(), arrayList);
            }
            arrayList.add(nje2);
        }
        this.aare = man2.qrc();
        this.iss();
        this.cqnm = dze.aba(man2.qrc());
    }

    public static boolean aba(noo noo2) {
        return noo2 != null && noo2.lrj() == 0 && noo2.sql() != null;
    }

    public Boolean cnt(String string) {
        if (!this.cqnm) {
            return null;
        }
        for (List list : this.rqs.values()) {
            for (nje nje2 : list) {
                if (nje2.getName() == null || !nje2.getName().equalsIgnoreCase(string)) continue;
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public boolean xrd() {
        return this.aard != -1;
    }

    private void abl(man man2) {
        if (this.aarb == null) {
            nhv.aav(5, "SFSkinManagerServer", "handleSkinAddResults() ScrollItemGUID Is NULL");
            return;
        }
        noo noo2 = man2.qrc();
        if (noo2.lrj() != 0) {
            nhv.aav(5, "SFSkinManagerServer", "handleSkinAddResults() ErrorCode: " + noo2.lrj());
            this.dxg.axi().hag().fgb().fmj().aaa(this.aarb, this.aara);
            return;
        }
        cec cec2 = (cec)this.dxg.axi().hag().fgb();
        cec2.atc(this.aarb);
        this.aarb = null;
        this.kfg();
    }

    private void iss() {
        if (this.aare == null) {
            nhv.aav(5, "SFSkinManagerServer", "sendClientUpdate() OwnedSkinsResults is NULL");
            return;
        }
        SFGUID sFGUID = net.aal(net.bpct, this.dxg.axt(), this.dxg.getGUID().getObjectSpaceGUID());
        SFCharacterToClientSQLResultMessage sFCharacterToClientSQLResultMessage = (SFCharacterToClientSQLResultMessage)this.MessageDelegator.aap(12844, this.GUID, sFGUID);
        sFCharacterToClientSQLResultMessage.afzd = this.aare;
        sFCharacterToClientSQLResultMessage.afze = SFCharacterToClientSQLResultMessage$ResultTypes.SKIN_RESULT.ordinal();
        sFCharacterToClientSQLResultMessage.afzf = this.hgc();
        this.MessageDelegator.abd(sFCharacterToClientSQLResultMessage);
        Iterator iterator = this.rqt.iterator();
        while (iterator.hasNext()) {
            int n = (Integer)iterator.next();
            List list = (List)this.rqs.get(n);
            if (list == null) continue;
            for (nje nje2 : list) {
                gpx gpx2 = (gpx)this.MessageDelegator.aap(7689, this.dxg.axi().getGUID(), this.GUID);
                gpx2.setType(gpx.ajog);
                gpx2.aou(nje2.fnn().ordinal());
                gpx2.aaa(nje2);
                this.aac(gpx2);
            }
        }
    }

    private boolean aaf(List list, List list2) {
        for (nje nje2 : list) {
            for (nje nje3 : list2) {
                if (!nje2.getResourceName().equals(nje3.getResourceName()) || !nje2.sjo().equals(nje3.sjo())) continue;
                return true;
            }
        }
        return false;
    }

    private void aac(gpx gpx2) {
        cpx cpx2 = (cpx)this.dxg.axi().hcb();
        if (gpx2.getType() == gpx.ajog) {
            cpx2.aab(gpx2);
        } else if (gpx2.getType() == gpx.ajoh) {
            cpx2.aaa(gpx2);
        }
    }
}

