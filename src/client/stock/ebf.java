// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ebf
extends cgf {
    private final ewl aayt;
    private SFClanAccessLevelType aayu;
    private SFClanClearanceLevel aayv;
    private SFGUID aayw = null;
    private ewm aayx;
    private static final String[] aayy = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "AA", "BB", "CC", "DD", "EE", "FF"};
    private List aayz = ner.rzj();
    private int aaza = 0;
    private Map aazb = ner.rzk();
    private Map aazc = ner.rzk();
    private nea aazd = ner.rzp();
    private Map aaze = ner.rzk();
    private boolean aazf = false;
    private boolean aazg = false;
    private boolean aazh = false;
    private boolean aazi = false;
    private boolean aazj = false;
    private boolean aazk = false;
    private boolean aazl = false;
    private int lfu = 100;
    private EnumSet fyj;

    public ebf(ewl ewl2) {
        this.aayt = ewl2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            case 18703: {
                this.aac((ewm)sFMessageBase);
                break;
            }
            case 18721: {
                this.aac((ewx)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void eck() {
        this.aayw = this.aayt.hnr;
        this.fyj = SFClanRole.decode(this.aayt.aghb, SFClanRole.class);
        this.aayz.addAll(Arrays.asList(aayy));
        ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.getGUID(), this.aayt.hnr);
        ewl2.gql = this.aayt.gql;
        ewl2.afxe = this.aayt.afxe;
        ewl2.afxf = this.aayt.afxf;
        ewl2.ablp = this.aayt.ablp;
        ewl2.aggz = this.aayt.aggz;
        this.MessageDelegator.abd(ewl2);
    }

    private void aac(ewm ewm2) {
        int n;
        this.aayx = ewm2;
        SFGUID[] sFGUIDArray = ewm2.aghe;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.ecl();
            return;
        }
        this.aayx.aghn = new String[this.aayx.aghc.length];
        for (n = 0; n < this.aayx.aghc.length; ++n) {
            this.aayx.aghn[n] = " - ";
        }
        this.aazf = this.fyj.contains((Object)SFClanRole.AUDITOR);
        if (!this.aazf) {
            this.ecl();
            return;
        }
        this.aazg = this.fyj.contains((Object)SFClanRole.CITY_MANAGER);
        for (n = 0; n < sFGUIDArray.length; ++n) {
            SFGUID sFGUID = sFGUIDArray[n];
            eww eww2 = (eww)this.MessageDelegator.aap(18720, this.getGUID(), sFGUID);
            eww2.aft = 2;
            eww2.blt(this.aaza);
            eww2.acom = true;
            this.MessageDelegator.abd(eww2);
            this.aazb.put(this.aaza, sFGUID);
            ++this.aaza;
        }
    }

    private void aac(ewx ewx2) {
        int n = ewx2.hqo();
        if (!this.aazb.containsKey(n)) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.aazb.remove(n);
        SFGUID sFGUID2 = ewx2.kzm;
        if (sFGUID2 != null && !this.aazc.containsValue(sFGUID2)) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID2);
            ery2.nhn = this.aaza;
            ery2.acom = true;
            this.MessageDelegator.abd(ery2);
            this.aazc.put(this.aaza, sFGUID2);
            ++this.aaza;
        }
        this.aazd.put(sFGUID2, sFGUID);
        if (this.aazb.isEmpty() && this.aazc.isEmpty()) {
            this.ecl();
        }
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        if (!this.aazc.containsKey(n)) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.aazc.remove(n);
        ArrayList arrayList = this.aazd.abp(sFGUID);
        for (SFGUID sFGUID2 : arrayList) {
            for (int i = 0; i < this.aayx.aghe.length; ++i) {
                if (!sFGUID2.equals(this.aayx.aghe[i])) continue;
                this.aayx.aghn[i] = ebf.aai(erz2);
            }
        }
        if (this.aazb.isEmpty() && this.aazc.isEmpty()) {
            this.ecl();
        }
    }

    private static String aai(erz erz2) {
        String string = erz2.avw();
        String string2 = erz2.avy();
        String string3 = ((string == null ? "" : string) + " " + (string2 == null ? "" : string2)).trim();
        return string3.isEmpty() ? " - " : string3;
    }

    private static void aac(String[] stringArray, String string) {
        if (stringArray == null) {
            return;
        }
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i] != null) continue;
            stringArray[i] = string;
        }
    }

    private void aac(gxy gxy2) {
        nhv.aav(5, "SFClanHoldingsHarvester", "handleSystemMessageSendErrorMessage() Something failed..");
        this.ecl();
    }

    private void ecl() {
        if (this.aayx != null) {
            ebf.aac(this.aayx.aghc, "");
            ebf.aac(this.aayx.aghd, "");
            ebf.aac(this.aayx.aghn, " - ");
            this.aayx.bfa(this.aayt.aej());
            this.aayx.aal(this.getGUID());
            this.MessageDelegator.abc(this.aayx);
        }
        this.kiy();
    }

    private void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

