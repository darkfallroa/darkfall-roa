// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$TitleOwnerType;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$TitleType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class eaz
extends eay {
    private Map aaxe = ner.rzk();
    private final Set cqoy = ner.rzl();
    private int aaxg = -1;
    private int aaxh = -1;
    private int cqoz = -1;
    private int cqpa = -1;
    private int cqpb = -1;
    private String cqpc = null;
    private boolean cqpd = false;
    private boolean cqpe = false;
    private boolean cqnm = false;
    private int cqpf = -1;
    private int[] cqpg = null;
    private long cqph = 0L;
    private final aiq aaxi;
    private int bgu = 1;
    private SFGUID aaxj;
    private ngg aara = null;
    private SFGUID aarb = null;

    public eaz(aiq aiq2) {
        super(true);
        this.aaxi = aiq2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12839: {
                this.aaa((esu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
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

    public void chh(int n) {
        this.aad(n, this.chi(n), false);
    }

    private void aad(int n, String string, boolean bl) {
        String string2 = "INSERT INTO darkfall.title_character (TitleID, AccountID) VALUE(" + n + ", " + this.aaxi.aei() + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        mam2.dmf(this.bgu);
        this.MessageDelegator.aab(mam2);
        this.cqpb = n;
        this.cqpc = string != null ? string : "";
        this.cqpd = bl;
        this.cqpa = this.bgu++;
    }

    public void kir() {
        if (this.aaxg > 0) {
            return;
        }
        String string = "SELECT * FROM darkfall.player_titles";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh("SELECT * FROM darkfall.player_titles");
        mam2.dmf(this.bgu);
        this.MessageDelegator.aab(mam2);
        this.aaxg = this.bgu++;
    }

    public void xrh() {
        String string = "SELECT pt.* FROM darkfall.player_titles pt INNER JOIN darkfall.title_character tc ON pt.ID = tc.TitleID WHERE tc.AccountID = " + this.aaxi.aei();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(this.bgu);
        this.MessageDelegator.aab(mam2);
        this.cqoz = this.bgu++;
    }

    public boolean dme() {
        return this.cqpe && this.cqnm;
    }

    public Set xri() {
        Set set2 = ner.rzl();
        for (Integer n : this.cqoy) {
            adg adg2 = (adg)this.aaxe.get(n);
            if (adg2 == null || adg2.Name == null) continue;
            set2.add(adg2.Name.trim().toLowerCase(Locale.ROOT));
        }
        return set2;
    }

    public boolean aeh(int[] nArray) {
        String string;
        if (this.cqpf > 0) {
            if (!rsg.aaj(this.cqph, System.currentTimeMillis())) {
                return false;
            }
            nhv.aav(5, "SFTitleManagerServer", "rank title grant for account " + this.aaxi.aei() + " had no reply after " + (System.currentTimeMillis() - this.cqph) + " ms, sending again");
            this.cqpf = -1;
            this.cqpg = null;
        }
        if ((string = rsg.aal(nArray, this.aaxi.aei())) == null) {
            return false;
        }
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(this.bgu);
        this.MessageDelegator.aab(mam2);
        this.cqpf = this.bgu++;
        this.cqpg = (int[])nArray.clone();
        this.cqph = System.currentTimeMillis();
        return true;
    }

    public boolean fkp(int n) {
        return this.cqoy.contains(n);
    }

    public int atg(String string) {
        for (Map.Entry entry : this.aaxe.entrySet()) {
            int n = (Integer)entry.getKey();
            adg adg2 = (adg)entry.getValue();
            if (!string.equalsIgnoreCase(adg2.Name)) continue;
            return n;
        }
        return 0;
    }

    public String chi(int n) {
        if (this.aaxe.get(n) == null) {
            return "";
        }
        return ((adg)this.aaxe.get((Object)Integer.valueOf((int)n))).Name;
    }

    public int chj(int n) {
        if (this.aaxe == null) {
            return 0;
        }
        if (this.aaxe.get(n) == null) {
            return 0;
        }
        if (((adg)this.aaxe.get((Object)Integer.valueOf((int)n))).amv == null) {
            return 0;
        }
        return ((adg)this.aaxe.get((Object)Integer.valueOf((int)n))).amv.ordinal();
    }

    public int ath(String string) {
        for (Map.Entry entry : this.aaxe.entrySet()) {
            if (!((adg)entry.getValue()).Name.equalsIgnoreCase(string.toLowerCase())) continue;
            return (Integer)entry.getKey();
        }
        return 0;
    }

    public void bfo(SFGUID sFGUID) {
        cdi cdi2 = this.aaxi.axi().haj().ase(sFGUID);
        if (cdi2 == null) {
            return;
        }
        agi agi2 = cdi2.adl(3079);
        if (agi2 == null) {
            nhv.aav(5, "SFTitleManager", "activateTitleScroll() attribute missing");
            return;
        }
        String string = agi2.aqc();
        int n = this.atg(string);
        if (n != 0 && this.cqoy.contains(n)) {
            this.aaxi.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TITLE_ALREADY_OWNED, new nmc(string));
            return;
        }
        ngg ngg2 = this.aaxi.axi().hag().fgb().fmj().ass(cdi2.getGUID());
        if (ngg2 == null) {
            nhv.aav(5, "SFTitleManager", "activateTitleScroll() itemGUID " + String.valueOf(sFGUID) + " could not be locked");
            return;
        }
        this.aara = ngg2;
        this.aarb = cdi2.getGUID();
        String string2 = "SELECT * FROM darkfall.player_titles WHERE UPPER(Name) = UPPER(\"" + dzm.atb(string) + "\")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string2);
        mam2.dmf(this.bgu);
        this.MessageDelegator.aab(mam2);
        this.aaxh = this.bgu++;
    }

    private void aak(noo noo2) {
        if (this.aara == null) {
            nhv.aav(5, "SFTitleManagerServer", "handleTitleScrollRequest() no lock id found");
            return;
        }
        if (noo2.sql().length == 0) {
            this.aaxi.aaa("Title does not exist!", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            this.xrk();
            return;
        }
        noj[] nojArray = noo2.sql()[0].sqn();
        int n = ((nom)nojArray[0]).getValue();
        String string = ((noq)nojArray[1]).exk();
        SFDarkfallConstants$TitleType sFDarkfallConstants$TitleType = SFDarkfallConstants$TitleType.valueOf(((noq)nojArray[2]).exk().toUpperCase());
        int n2 = ((nom)nojArray[3]).getValue();
        SFDarkfallConstants$TitleOwnerType sFDarkfallConstants$TitleOwnerType = SFDarkfallConstants$TitleOwnerType.valueOf(((noq)nojArray[4]).exk().toUpperCase());
        switch (sFDarkfallConstants$TitleOwnerType) {
            case SINGLE_PERMANENT: {
                if (n2 > 0 && n2 != this.aaxi.aei()) {
                    this.aaxi.aaa("Title belongs to a different account ID: " + n2, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                    this.xrk();
                    return;
                }
                this.aad(n, string, true);
                break;
            }
            case SINGLE_CHANGEABLE: {
                this.aaxi.aaa("Title cannot be added at this time.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                this.xrk();
                break;
            }
            default: {
                this.aad(n, string, false);
            }
        }
    }

    private void aaa(esu esu2) {
        if (esu2.aej() == null) {
            return;
        }
        cux cux2 = this.aaxi.axi();
        if (cux2 == null) {
            return;
        }
        this.aaxj = esu2.aej();
        this.xrh();
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        if (noo2.lrj() != 0) {
            int n = man2.qqw();
            if (n == this.cqpf) {
                nhv.aav(5, "SFTitleManagerServer", "rank title grant failed for account " + this.aaxi.aei() + ": error " + noo2.lrj());
                this.cqpf = -1;
                this.cqpg = null;
                this.aaxi.uxq().wuf();
                return;
            }
            if (n == this.cqpa) {
                this.cqpa = -1;
                this.cqpb = -1;
                this.cqpc = null;
                this.cqpd = false;
                this.xrk();
            } else if (n == this.aaxh) {
                this.aaxh = -1;
                this.xrk();
            }
            return;
        }
        int n = man2.qqw();
        if (n == this.aaxg) {
            this.aal(man2.qrc());
            this.aaxg = -1;
            return;
        }
        if (n == this.cqoz) {
            this.abe(man2.qrc());
            this.cqoz = -1;
            return;
        }
        if (n == this.aaxh) {
            this.aak(man2.qrc());
            this.aaxh = -1;
            return;
        }
        if (n == this.cqpa) {
            this.xrj();
            this.cqpa = -1;
            return;
        }
        if (n == this.cqpf) {
            int[] nArray = this.cqpg;
            this.cqpf = -1;
            this.cqpg = null;
            this.xrh();
            this.aaxi.uxq().adt(nArray);
            return;
        }
    }

    private void aal(noo noo2) {
        nop[] nopArray = noo2.sql();
        this.aaxe.put(0, new adg(0, "", SFDarkfallConstants$TitleType.NONE, 0, SFDarkfallConstants$TitleOwnerType.ANY));
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            int n = -1;
            String string = null;
            SFDarkfallConstants$TitleType sFDarkfallConstants$TitleType = null;
            int n2 = -1;
            SFDarkfallConstants$TitleOwnerType sFDarkfallConstants$TitleOwnerType = null;
            block8: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        n = ((nom)nojArray[j]).getValue();
                        continue block8;
                    }
                    case 1: {
                        string = ((noq)nojArray[j]).exk();
                        continue block8;
                    }
                    case 2: {
                        sFDarkfallConstants$TitleType = SFDarkfallConstants$TitleType.valueOf(((noq)nojArray[j]).exk().toUpperCase());
                        continue block8;
                    }
                    case 3: {
                        n2 = ((nom)nojArray[j]).getValue();
                        continue block8;
                    }
                    case 4: {
                        sFDarkfallConstants$TitleOwnerType = SFDarkfallConstants$TitleOwnerType.valueOf(((noq)nojArray[j]).exk().toUpperCase());
                    }
                }
            }
            if (n <= -1) continue;
            adg adg2 = new adg(n, string, sFDarkfallConstants$TitleType, n2, sFDarkfallConstants$TitleOwnerType);
            this.aaxe.put(n, adg2);
        }
        this.cqpe = true;
    }

    private void abe(noo noo2) {
        this.cqoy.clear();
        nop[] nopArray = noo2.sql();
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            int n = ((nom)nojArray[0]).getValue();
            if (!this.aaxe.containsKey(n)) {
                String string = ((noq)nojArray[1]).exk();
                SFDarkfallConstants$TitleType sFDarkfallConstants$TitleType = SFDarkfallConstants$TitleType.valueOf(((noq)nojArray[2]).exk().toUpperCase());
                int n2 = ((nom)nojArray[3]).getValue();
                SFDarkfallConstants$TitleOwnerType sFDarkfallConstants$TitleOwnerType = SFDarkfallConstants$TitleOwnerType.valueOf(((noq)nojArray[4]).exk().toUpperCase());
                this.aaxe.put(n, new adg(n, string, sFDarkfallConstants$TitleType, n2, sFDarkfallConstants$TitleOwnerType));
            }
            this.cqoy.add(n);
        }
        this.cqnm = true;
        if (this.aaxj != null) {
            this.xrl();
        }
    }

    private void xrj() {
        Object object;
        int n = this.cqpb;
        String string = this.cqpc;
        boolean bl = this.cqpd;
        this.cqpb = -1;
        this.cqpc = null;
        this.cqpd = false;
        if (bl) {
            object = "UPDATE darkfall.player_titles SET OwnerID = " + this.aaxi.aei() + " WHERE ID = " + n;
            mam mam2 = (mam)this.MessageDelegator.aaq(259, this.GUID, ebq.abdb);
            mam2.blg("Darkfall");
            mam2.blh((String)object);
            this.MessageDelegator.aab(mam2);
        }
        if (this.aarb != null) {
            object = (cec)this.aaxi.axi().hag().fgb();
            ((cec)object).atc(this.aarb);
            this.xrk();
        }
        object = string != null && !string.isEmpty() ? string : this.chi(n);
        this.aaxi.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TITLE_ADDED, new nmc((String)object));
        this.xrh();
    }

    private void xrk() {
        if (this.aarb != null && this.aara != null) {
            this.aaxi.axi().hag().fgb().fmj().aaa(this.aarb, this.aara);
        }
        this.aarb = null;
        this.aara = null;
    }

    private void xrl() {
        if (this.aaxj == null) {
            nhv.aav(5, "SFTitleManagerServer", "sendCharacterTitlesAvailableResponse() RequestedGUID is null");
            return;
        }
        if (this.aaxe.isEmpty()) {
            return;
        }
        int[] nArray = new int[this.cqoy.size()];
        String[] stringArray = new String[this.cqoy.size()];
        int[] nArray2 = new int[this.cqoy.size()];
        int n = 0;
        for (Integer n2 : this.cqoy) {
            adg adg2 = (adg)this.aaxe.get(n2);
            nArray[n] = n2;
            stringArray[n] = adg2 != null ? adg2.Name : "";
            nArray2[n] = adg2 != null && adg2.amv != null ? adg2.amv.ordinal() : 0;
            ++n;
        }
        esv esv2 = (esv)this.MessageDelegator.aap(12840, this.getGUID(), this.aaxj);
        esv2.afyx = nArray;
        esv2.afyy = stringArray;
        esv2.afyz = nArray2;
        esv2.drc = this.aaxi.awd();
        esv2.drd = this.aaxi.awq();
        this.MessageDelegator.abd(esv2);
    }
}

