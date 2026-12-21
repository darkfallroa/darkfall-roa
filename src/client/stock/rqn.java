// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class rqn {
    private static final String cpyp = "SFRuneConquestNotices";
    public static final SFChatConstants$ChatNotificationType[] cpyq = new SFChatConstants$ChatNotificationType[]{SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_DECLARED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_BATTLE_STARTED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_ALTAR_CAPTURED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_GLYPH_VULNERABLE, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_DRAIN_ACCELERATED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_CONNECTION_DISRUPTED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_NEARING_COMPLETION, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_OVERTIME, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_CONQUERED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_DEFENDED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_VOIDED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_BATTLE_RUNNING, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_PROTECTED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_WINDOW_CLOSED, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_NOT_ENOUGH_PLAYERS, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_UNAVAILABLE};
    public static final String cpyr = "Unknown clan";
    private final SFGUID cpys;
    private ekm MessageDelegator;

    public rqn(SFGUID sFGUID) {
        this(sFGUID, null);
    }

    public rqn(SFGUID sFGUID, ekm ekm2) {
        this.cpys = sFGUID;
        this.MessageDelegator = ekm2;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public static List aaa(rqe rqe2, boolean bl, rrq rrq2, rrq rrq3) {
        ArrayList<rrj> arrayList = new ArrayList<rrj>();
        if (rqe2 == null) {
            return arrayList;
        }
        switch (rqe2.getType()) {
            case 1: {
                rqn.aaa(arrayList, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_BATTLE_STARTED);
                break;
            }
            case 8: {
                rqn.aaa(arrayList, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_OVERTIME);
                break;
            }
            case 11: {
                rqn.aaa(arrayList, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_VOIDED, bl, rqn.aaa(rqe2.xlq(), rrq2), rqn.aaa(rqe2.xlp(), rrq3));
                break;
            }
            case 10: {
                rqn.aaa(arrayList, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_DEFENDED, bl, rqn.aaa(rqe2.xlp(), rrq2), rqn.aaa(rqe2.xlq(), rrq3));
                break;
            }
            case 2: {
                if (rqe2.xlp() == null) break;
                arrayList.add(new rrj(SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_ALTAR_CAPTURED, 1, null, rqe2.xlp(), "{side}", rqn.fiz(rqe2.xlo()), "{glyph}"));
                break;
            }
            case 4: {
                rqn.aaa(arrayList, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_GLYPH_VULNERABLE, rqe2.xlp());
                break;
            }
            case 5: {
                rqn.aaa(arrayList, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_DRAIN_ACCELERATED, rqe2.xlp());
                break;
            }
            case 7: {
                rqn.aaa(arrayList, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_NEARING_COMPLETION, rqe2.xlp());
                break;
            }
            case 6: {
                rqn.aaa(arrayList, SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_CONNECTION_DISRUPTED);
                break;
            }
            case 9: {
                rrq rrq4 = rqe2.xlp();
                if (rrq4 == null) break;
                rrq rrq5 = rqn.aaa(rqe2.xlq(), rrq2);
                SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_CONQUERED;
                arrayList.add(new rrj(sFChatConstants$ChatNotificationType, 1, null, rrq4, "{side}", "{glyph}"));
                if (rqn.aaa(rrq5, bl) && !rrq5.equals(rrq4)) {
                    arrayList.add(new rrj(sFChatConstants$ChatNotificationType, 2, rrq5, rrq4, "{side}", "{glyph}"));
                }
                if (!rqn.aaa(rrq4, bl)) break;
                arrayList.add(new rrj(sFChatConstants$ChatNotificationType, 2, rrq4, rrq4, "{side}", "{glyph}"));
                break;
            }
        }
        return arrayList;
    }

    public static List aaa(boolean bl, rrq rrq2, rrq rrq3, long l) {
        ArrayList<rrj> arrayList = new ArrayList<rrj>();
        if (rrq3 == null) {
            return arrayList;
        }
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_DECLARED;
        String string = Integer.toString(rqn.ady(l));
        arrayList.add(new rrj(sFChatConstants$ChatNotificationType, 1, null, rrq3, "{side}", "{glyph}", string));
        if (rqn.aaa(rrq2, bl) && !rrq2.equals(rrq3)) {
            arrayList.add(new rrj(sFChatConstants$ChatNotificationType, 2, rrq2, rrq3, "{side}", "{glyph}", string));
        }
        if (rqn.aaa(rrq3, bl)) {
            arrayList.add(new rrj(sFChatConstants$ChatNotificationType, 2, rrq3, rrq3, "{side}", "{glyph}", string));
        }
        return arrayList;
    }

    public static rrj aaa(int n, long l, int n2, int n3) {
        switch (n) {
            case 1: 
            case 10: {
                return rqn.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_UNAVAILABLE, "{glyph}");
            }
            case 2: 
            case 4: {
                return rqn.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_BATTLE_RUNNING, "{glyph}");
            }
            case 3: {
                return rqn.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_PROTECTED, "{glyph}", Integer.toString(Math.max(1, rqn.ady(l))));
            }
            case 5: {
                return rqn.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_WINDOW_CLOSED, "{glyph}");
            }
            case 9: {
                return rqn.aad(SFChatConstants$ChatNotificationType.NOTIFICATION_RUNE_REFUSED_NOT_ENOUGH_PLAYERS, Integer.toString(Math.max(0, n2)), Integer.toString(Math.max(0, n3)));
            }
        }
        return null;
    }

    public static int ady(long l) {
        if (l <= 0L) {
            return 0;
        }
        long l2 = (l + 59999L) / 60000L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static String fiz(int n) {
        if (n < 0 || n >= 3) {
            return "?";
        }
        return String.valueOf((char)(65 + n));
    }

    public static boolean aaa(rrq rrq2, boolean bl) {
        if (rrq2 == null) {
            return false;
        }
        return bl ? !rrq2.isClan() : rrq2.isClan();
    }

    public static List aaa(List list, Set set2) {
        if (list == null || set2 == null || set2.isEmpty()) {
            return list;
        }
        ArrayList<rrj> arrayList = new ArrayList<rrj>(list.size());
        for (int i = 0; i < list.size(); ++i) {
            rrj rrj2 = (rrj)list.get(i);
            if (rrj2.xpu() == 2 && rrj2.xlp() != null && set2.contains(rrj2.xlp().xqg())) continue;
            arrayList.add(rrj2);
        }
        return arrayList;
    }

    private static void aaa(List list, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, boolean bl, rrq rrq2, rrq rrq3) {
        list.add(new rrj(sFChatConstants$ChatNotificationType, 1, null, null, "{glyph}"));
        if (rqn.aaa(rrq2, bl)) {
            list.add(new rrj(sFChatConstants$ChatNotificationType, 2, rrq2, null, "{glyph}"));
        }
        if (rqn.aaa(rrq3, bl) && !rrq3.equals(rrq2)) {
            list.add(new rrj(sFChatConstants$ChatNotificationType, 2, rrq3, null, "{glyph}"));
        }
    }

    private static void aaa(List list, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        list.add(new rrj(sFChatConstants$ChatNotificationType, 1, null, null, "{glyph}"));
    }

    private static void aaa(List list, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, rrq rrq2) {
        if (rrq2 == null) {
            return;
        }
        list.add(new rrj(sFChatConstants$ChatNotificationType, 1, null, rrq2, "{side}", "{glyph}"));
    }

    private static rrj aad(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, String ... stringArray) {
        return new rrj(sFChatConstants$ChatNotificationType, 3, null, null, stringArray);
    }

    private static rrq aaa(rrq rrq2, rrq rrq3) {
        return rrq2 != null ? rrq2 : rrq3;
    }

    public static nlg[] aaa(rrj rrj2, String string) {
        if (rrj2 == null) {
            return new nlg[0];
        }
        String[] stringArray = rrj2.xpw();
        nlg[] nlgArray = new nlg[stringArray.length];
        for (int i = 0; i < stringArray.length; ++i) {
            nlgArray[i] = "{glyph}".equals(stringArray[i]) ? rqn.cnj(string) : ("{side}".equals(stringArray[i]) ? rqn.aaj(rrj2.xpv()) : new nly(stringArray[i]));
        }
        return nlgArray;
    }

    public static nlg cnj(String string) {
        return new nmc(string == null ? "" : string.trim());
    }

    public static nlg aaj(rrq rrq2) {
        if (rrq2 == null) {
            return SFRaceAlliance.UNKNOWN.getDisplayUtterance();
        }
        if (rrq2.isClan()) {
            String string = rrq2.getDisplayName().trim();
            return new nly(string.isEmpty() ? cpyr : string);
        }
        SFRaceAlliance sFRaceAlliance = rqn.aal(rrq2);
        return (sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN : sFRaceAlliance).getDisplayUtterance();
    }

    public static SFGUID aak(rrq rrq2) {
        if (rrq2 == null || !rrq2.isClan()) {
            return null;
        }
        try {
            return SFGUID.fromLong(Long.parseLong(rrq2.xqf()));
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    public static SFRaceAlliance aal(rrq rrq2) {
        if (rrq2 == null || rrq2.isClan()) {
            return null;
        }
        int n = rrq2.xqe();
        SFRaceAlliance[] sFRaceAllianceArray = SFRaceAlliance.values();
        if (n < 0 || n >= sFRaceAllianceArray.length) {
            return null;
        }
        return sFRaceAllianceArray[n];
    }

    public void aaa(List list, SFVector3 sFVector3, String string) {
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.size(); ++i) {
            this.aaa((rrj)list.get(i), sFVector3, string);
        }
    }

    public void aaa(rrj rrj2, SFVector3 sFVector3, String string) {
        if (rrj2 == null) {
            return;
        }
        nlg[] nlgArray = rqn.aaa(rrj2, string);
        switch (rrj2.xpu()) {
            case 1: {
                this.aab(rrj2.xpt(), sFVector3, nlgArray);
                break;
            }
            case 2: {
                this.aaa(rrj2.xlp(), rrj2.xpt(), nlgArray);
                break;
            }
            default: {
                nhv.aav(5, cpyp, "send() " + String.valueOf(rrj2) + " is not an area or side notice; use sendToPlayer()");
            }
        }
    }

    public void aaa(rrj rrj2, SFGUID sFGUID, String string) {
        if (rrj2 == null) {
            return;
        }
        this.aao(sFGUID, rrj2.xpt(), rqn.aaa(rrj2, string));
    }

    public void aao(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        if (sFGUID == null || sFChatConstants$ChatNotificationType == null || !this.cnk("sendDirect")) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.cpys, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray == null ? new nlg[]{} : nlgArray;
        this.MessageDelegator.abd(euj2);
    }

    private void aab(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, SFVector3 sFVector3, nlg[] nlgArray) {
        if (!this.cnk("sendArea")) {
            return;
        }
        if (sFVector3 == null || net.bozb == null) {
            nhv.aav(5, cpyp, "sendArea() " + String.valueOf((Object)sFChatConstants$ChatNotificationType) + " dropped: " + (sFVector3 == null ? "no stone position" : "no chat manager GUID on this node"));
            return;
        }
        eud eud2 = (eud)this.MessageDelegator.aap(2347, this.cpys, net.bozb);
        eud2.aaf(sFChatConstants$ChatNotificationType);
        eud2.agbk = new SFVector3(sFVector3);
        eud2.SphereRadius = 500.0f;
        eud2.agbe = nlgArray;
        this.MessageDelegator.abd(eud2);
    }

    private void aaa(rrq rrq2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        SFGUID sFGUID;
        if (rrq2 == null || !this.cnk("sendSide")) {
            return;
        }
        if (rrq2.isClan()) {
            SFGUID sFGUID2 = rqn.aak(rrq2);
            if (sFGUID2 == null || sFGUID2.equals(SFGUID.DUMMY_GUID)) {
                nhv.aav(5, cpyp, "sendSide() " + String.valueOf((Object)sFChatConstants$ChatNotificationType) + " dropped: side " + rrq2.xqg() + " has no clan GUID");
                return;
            }
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.cpys, sFGUID2);
            euj2.aaf(sFChatConstants$ChatNotificationType);
            euj2.agbe = nlgArray;
            this.MessageDelegator.abd(euj2);
            if (net.bpgk == null) {
                return;
            }
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.cpys, sFGUID2);
            euj3.aaf(sFChatConstants$ChatNotificationType);
            euj3.agbe = nlgArray;
            gsz gsz2 = (gsz)this.MessageDelegator.aap(3599, this.cpys, net.bpgk);
            gsz2.ajud = euj3;
            gsz2.esz = sFGUID2;
            this.MessageDelegator.abd(gsz2);
            return;
        }
        SFRaceAlliance sFRaceAlliance = rqn.aal(rrq2);
        SFGUID sFGUID3 = sFGUID = sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN ? null : (SFGUID)net.bpav.get((Object)sFRaceAlliance);
        if (sFGUID == null) {
            nhv.aav(5, cpyp, "sendSide() " + String.valueOf((Object)sFChatConstants$ChatNotificationType) + " dropped: no race alliance object for side " + rrq2.xqg());
            return;
        }
        euj euj4 = (euj)this.MessageDelegator.aap(2305, this.cpys, sFGUID);
        euj4.aaf(sFChatConstants$ChatNotificationType);
        euj4.agbe = nlgArray;
        this.MessageDelegator.abd(euj4);
    }

    private boolean cnk(String string) {
        if (this.MessageDelegator != null && this.cpys != null) {
            return true;
        }
        nhv.aav(5, cpyp, string + "() dropped: " + (this.cpys == null ? "no stone GUID" : "no message delegator"));
        return false;
    }
}

