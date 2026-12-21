// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ebe
extends ebj {
    private static final int clqt = -1;
    private static final int clqu = -2;
    private static final int aayf = 0;
    private static final int aayg = 1;
    private static final int aayh = 2;
    private static final int aayi = 3;
    private static final int aayj = 4;
    private int aayk = 10;
    private Map aayl = ner.rzk();
    private Map oyk = ner.rzk();
    private Map aaym = ner.rzk();
    private Map aayn = new HashMap();
    private Map aayo = new HashMap();
    private Map aayp = new HashMap();
    private int aayq = 0;
    private static final int azgr = 1;
    private final Map azgs = new HashMap();
    private boolean azgt = false;
    private boolean azgu = false;
    private int lfo = 0;
    private String aayr = null;
    private String lfs = null;
    private String lft = null;
    private int lfq = 0;
    private int lfu = 0;
    private int lfv = 0;

    public ebe(fcr fcr2) {
        super(fcr2);
        this.lfo = fcr2.kwa();
        this.aayk = fcr2.kvz();
        this.lfq = this.lfo * this.aayk - this.aayk;
        if (this.lfq < 0) {
            this.lfq = 0;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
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
        SFGUID sFGUID = (SFGUID)this.aaym.remove(gxy2.lpc());
        if (sFGUID != null) {
            if (this.aaym.isEmpty()) {
                this.kiz();
            }
            return;
        }
        fah fah2 = (fah)this.oyk.remove(gxy2.lpe());
        if (fah2 != null && this.oyk.isEmpty()) {
            this.fdo();
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                if (((man)sFMiddlewareMessage).qqw() == 1) {
                    this.ach((man)sFMiddlewareMessage);
                    break;
                }
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                lzy lzy2 = (lzy)sFMiddlewareMessage;
                this.aab(lzy2);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aab(lzy lzy2) {
    }

    @Override
    public void eck() {
        CharSequence charSequence;
        Object object;
        Object object2;
        this.aayr = this.abad.kku();
        this.lfs = this.abad.kkr();
        this.lft = this.abad.kks();
        Object object3 = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object2 = and.aee(this.aayr);
            object3 = " AND ClanName LIKE '%" + (String)object2 + "%'";
        }
        object2 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object2 = " Order By " + (String)object + " " + SFDarkfallConfig.cfn(this.lfs);
        }
        object = " LIMIT " + this.lfq + "," + this.aayk;
        String string = this.abad.kpy() == null ? "" : " AND ClanGUID Not In(" + this.abad.kpy().getGUID() + ")";
        Object object4 = "";
        int[] nArray = this.abad.uxc();
        if (nArray != null && nArray.length > 0) {
            charSequence = new StringBuilder();
            for (int n : nArray) {
                if (!SFClanTag.isValidOrdinal(n)) continue;
                if (((StringBuilder)charSequence).length() > 0) {
                    ((StringBuilder)charSequence).append(",");
                }
                ((StringBuilder)charSequence).append(n);
            }
            if (((StringBuilder)charSequence).length() > 0) {
                object4 = " AND ClanGUID IN (SELECT DISTINCT ClanGUID FROM clan_tag WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND TagID IN (" + ((StringBuilder)charSequence).toString() + "))";
            }
        }
        charSequence = "";
        int[] nArray2 = this.abad.uxc();
        if (nArray2 != null && nArray2.length > 0) {
            int n = 0;
            int n2 = 0;
            for (int n3 : nArray2) {
                if (n3 == -1) {
                    n = 1;
                }
                if (n3 != -2) continue;
                n2 = 1;
            }
            String stringBuilder = "(AllowedAlignments NOT LIKE '%:%' AND AllowedAlignments LIKE '-%')";
            if (n2 != 0 && n == 0) {
                charSequence = " AND (AllowedAlignments NOT LIKE '%:%' AND AllowedAlignments LIKE '-%')";
            } else if (n != 0 && n2 == 0) {
                charSequence = " AND NOT (AllowedAlignments NOT LIKE '%:%' AND AllowedAlignments LIKE '-%')";
            }
        }
        Object object6 = "";
        int[] nArray3 = this.abad.vvx();
        if (nArray3 != null && nArray3.length > 0) {
            StringBuilder string2 = new StringBuilder();
            for (int n : nArray3) {
                if (!SFDarkfallConstants.aak(n)) continue;
                if (string2.length() > 0) {
                    string2.append(" OR ");
                }
                string2.append("AllowedRaces='").append(n).append("'").append(" OR AllowedRaces LIKE '").append(n).append(":%'").append(" OR AllowedRaces LIKE '%:").append(n).append("'").append(" OR AllowedRaces LIKE '%:").append(n).append(":%'");
            }
            if (string2.length() > 0) {
                object6 = " AND (" + string2.toString() + ")";
            }
        }
        String string2 = "SELECT ClanGUID, ClanMotto, AllowedRaces, AcceptMembers,(SELECT COUNT(*) FROM clan_info WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + string + " AND ScheduledForRemoval=0 AND Counter>0" + (String)object3 + (String)object4 + (String)object6 + (String)charSequence + ") AS `ROWS` FROM clan_info WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + string + " AND ScheduledForRemoval=0 AND Counter>0" + (String)object3 + (String)object4 + (String)object6 + (String)charSequence + (String)object2 + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        Object object3;
        Object object2;
        int n;
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray == null) {
            this.kjc();
            this.ecm();
            return;
        }
        this.lfu = nopArray.length;
        ArrayList arrayList = ner.rzj();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        ArrayList<String> arrayList3 = new ArrayList<String>();
        ArrayList<Integer> arrayList4 = new ArrayList<Integer>();
        block10: for (n = 0; n < nopArray.length; ++n) {
            object2 = nopArray[n].sqn();
            assert (nohArray.length == ((Object)object2).length);
            for (int i = 0; i < ((Object)object2).length; ++i) {
                object3 = new nhz();
                try {
                    switch (i) {
                        case 0: {
                            String string = object2[i].toString();
                            if (string == null) break;
                            SFGUID sFGUID = SFGUID.fromLong(Long.parseLong(string));
                            arrayList.add(sFGUID);
                            break;
                        }
                        case 1: {
                            arrayList2.add(object2[i].toString());
                            break;
                        }
                        case 2: {
                            arrayList3.add(object2[i].toString());
                            break;
                        }
                        case 3: {
                            arrayList4.add(Integer.parseInt(object2[i].toString()));
                            break;
                        }
                        case 4: {
                            this.lfv = Integer.parseInt(object2[i].toString());
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    continue block10;
                }
                catch (NullPointerException nullPointerException) {
                    continue block10;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            n = 0;
            for (SFGUID sFGUID : arrayList) {
                object3 = (fag)this.MessageDelegator.aap(13825, this.getGUID(), sFGUID);
                ((fag)object3).acom = true;
                ((fag)object3).nhn = this.aayq;
                this.MessageDelegator.abd((SFMessageBase)object3);
                this.aaym.put(this.aayq, sFGUID);
                this.aayn.put(this.aayq, (String)arrayList2.get(n));
                this.aayo.put(this.aayq, (String)arrayList3.get(n));
                this.aayp.put(this.aayq, (Integer)arrayList4.get(n));
                ++this.aayq;
                ++n;
            }
            object2 = new StringBuilder();
            for (Object object3 : arrayList) {
                if (((StringBuilder)object2).length() > 0) {
                    ((StringBuilder)object2).append(",");
                }
                ((StringBuilder)object2).append(((SFGUID)object3).getGUID());
            }
            String string = "SELECT ClanGUID, TagID FROM clan_tag WHERE GameID=" + SFDarkfallConfig.abkw + " AND WorldID=" + SFDarkfallConfig.abkx + " AND ClanGUID IN (" + ((StringBuilder)object2).toString() + ")";
            object3 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
            ((mam)object3).blg("Darkfall_Read");
            ((mam)object3).blh(string);
            ((mam)object3).dmf(1);
            this.azgt = true;
            this.MessageDelegator.aab((SFMiddlewareMessage)object3);
            arrayList.clear();
        } else {
            this.kjc();
            this.ecm();
        }
    }

    private void ach(man man2) {
        nop[] nopArray;
        this.azgt = false;
        noo noo2 = man2.qrc();
        if (noo2 != null && noo2.lrj() == 0 && (nopArray = noo2.sql()) != null) {
            for (int i = 0; i < nopArray.length; ++i) {
                noj[] nojArray = nopArray[i].sqn();
                if (nojArray == null || nojArray.length < 2) continue;
                try {
                    SFGUID sFGUID = SFGUID.fromLong(Long.parseLong(nojArray[0].toString()));
                    int n = Integer.parseInt(nojArray[1].toString());
                    Integer n2 = (Integer)this.azgs.get(sFGUID);
                    int n3 = (n2 != null ? n2 : 0) | 1 << n;
                    this.azgs.put(sFGUID, n3);
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        this.uwy();
    }

    private void uwy() {
        if (this.azgu && !this.azgt) {
            this.fdo();
        }
    }

    private void aab(fah fah2) {
        int n = fah2.hqo();
        SFGUID sFGUID = (SFGUID)this.aaym.remove(n);
        fah2.agoc = (String)this.aayn.get(n);
        String[] stringArray = ((String)this.aayo.get(n)).split(":");
        int[] nArray = new int[stringArray.length];
        for (int i = 0; i < stringArray.length; ++i) {
            try {
                nArray[i] = Integer.parseInt(stringArray[i]);
                continue;
            }
            catch (NumberFormatException numberFormatException) {
                nArray[i] = 0;
                nhv.acz("SFClanDataHarvester", "Failed to parse race: " + stringArray[i]);
            }
        }
        fah2.abe(nArray);
        fah2.agod = (Integer)this.aayp.get(n);
        if (sFGUID == null) {
            return;
        }
        this.oyk.put(fah2.ees(), fah2);
        if (this.aaym.isEmpty()) {
            this.kiz();
        }
    }

    private void kiz() {
        if (this.oyk.isEmpty()) {
            this.kjc();
            this.ecm();
            return;
        }
        for (Map.Entry entry : this.oyk.entrySet()) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), (SFGUID)entry.getKey());
            ery2.avf(true);
            this.MessageDelegator.abd(ery2);
        }
    }

    private void aaa(erz erz2) {
        fah fah2 = (fah)this.oyk.remove(erz2.aej());
        if (fah2 == null) {
            assert (false);
            return;
        }
        this.aayl.put(erz2, fah2);
        if (this.oyk.isEmpty()) {
            this.azgu = true;
            this.uwy();
        }
    }

    private void fdo() {
        this.abae = new SFGUID[this.aayl.size()];
        this.abaf = new String[this.aayl.size()];
        this.abah = new int[this.aayl.size()];
        this.abag = new String[this.aayl.size()];
        this.abai = new int[this.aayl.size()];
        this.abaj = new String[this.aayl.size()];
        this.abak = new int[this.aayl.size()];
        this.azgw = new int[this.aayl.size()];
        this.abam = new int[this.aayl.size()];
        this.abal = this.lfv;
        int n = 0;
        for (Map.Entry entry : this.aayl.entrySet()) {
            erz erz2 = (erz)entry.getKey();
            fah fah2 = (fah)entry.getValue();
            this.abae[n] = fah2.auz();
            this.abaf[n] = fah2.awc();
            this.abah[n] = fah2.kus();
            int[] nArray = fah2.ehk();
            int n2 = 0;
            for (int n3 : nArray) {
                n2 |= 1 << n3;
            }
            this.abai[n] = n2;
            this.abag[n] = erz2.avw() + " " + erz2.avy();
            this.abaj[n] = fah2.agoc;
            this.abak[n] = fah2.agod;
            Object object = (Integer)this.azgs.get(fah2.auz());
            this.azgw[n] = object != null ? (Integer)object : 0;
            this.abam[n] = fah2.isLawful() ? 1 : 0;
            ++n;
        }
        this.kjc();
        this.aayl.clear();
        this.ecm();
    }

    @Override
    protected void ecm() {
        this.oyk = null;
        this.aaym = null;
        this.aayl = null;
        this.abad = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

