// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.territory.SFTerritoryGlyphDef;
import spenefett.gamelogic.framework.object.territory.SFTerritoryMapConfig;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;

public class bpb
extends cgf {
    public static final int lyr = 1;
    public static int lys = 2;
    public static int lyt = 3;
    public static int cdhg = 4;
    public static int clmf = 5;
    public static int lyu = 0;
    public static final int cmxd = 6;
    public static final int cmxe = 10;
    public static final int cmxf = 7311000;
    public static final int cmxg = 1000000;
    public static final double cmxh = 10.0;
    private static final double cdhh = 10.0;
    private static final double lyz = 10.0;
    private bnl lyv;
    private bow lyw;
    private Map lyx = new HashMap();
    private final Map rcj = new HashMap();
    private final Map cdhi = new HashMap();
    private int cdhj = 0;
    private final Map cmxi = new HashMap();
    private int cmxj = 0;

    public static boolean exd(int n) {
        return n >= 7311000 && n < 8311000;
    }

    public static int exe(int n) {
        return 7311000 + Math.floorMod(n, 1000000);
    }

    public bpb(bnl bnl2, bow bow2) {
        this.lyv = bnl2;
        this.lyw = bow2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17416: {
                if (this.acj(sFMessageBase)) {
                    this.aad((eon)sFMessageBase);
                    break;
                }
                this.aab((eon)sFMessageBase);
                break;
            }
            case 19969: {
                fgo fgo2 = (fgo)sFMessageBase;
                if (fgo2.hqo() == 0x7FFFFFFD) {
                    this.aac(fgo2);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            case 5634: {
                this.aab((gdr)sFMessageBase);
                break;
            }
            case 13826: {
                this.aab((fah)sFMessageBase);
                break;
            }
            case 13952: {
                if (bpb.exd(((fbq)sFMessageBase).hqo())) {
                    this.aae((fbq)sFMessageBase);
                    break;
                }
                super.receiveMessage(sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(gdr gdr2) {
        fgo fgo2 = (fgo)this.lyx.get(gdr2.aej());
        if (fgo2 == null) {
            nhv.acy("SFClanGlyphConquestManager", "handleAttributeResponseMessage() could not find challenge message for this glyph");
            return;
        }
        if (gdr2.caq == null) {
            nhv.acy("SFClanGlyphConquestManager", "handleAttributeResponseMessage() attributes are null");
            this.lyx.remove(gdr2.aej());
            this.aab(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR);
            return;
        }
        int n = 0;
        boolean bl = false;
        int n2 = SFRaceAlliance.UNKNOWN.ordinal();
        for (afm afm2 : gdr2.caq) {
            if (afm2 == null) continue;
            if (afm2.getType() == 9879) {
                n = ((afx)afm2).aop();
                bl = true;
                continue;
            }
            if (afm2.getType() != 9882) continue;
            n2 = ((afx)afm2).aop();
        }
        if (!bl) {
            nhv.acy("SFClanGlyphConquestManager", "handleAttributeResponseMessage() GLYPH_CHALLENGE_STATE attribute absent, not a challengeable glyph");
            this.lyx.remove(gdr2.aej());
            this.aab(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR);
            return;
        }
        if (n == 2) {
            this.lyx.remove(gdr2.aej());
            this.aab(fgo2, SFClanConquestOperationsResult.GLYPH_IMMUNE);
            return;
        }
        if (n == 1 && !bpb.aaa(n2, fgo2)) {
            this.lyx.remove(gdr2.aej());
            this.aab(fgo2, SFClanConquestOperationsResult.GLYPH_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN);
            return;
        }
        this.ano(fgo2.ehs());
    }

    private static boolean aaa(int n, fgo fgo2) {
        if (fgo2 == null) {
            return false;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(n);
        SFRaceAlliance sFRaceAlliance2 = SFRaceAlliance.getRaceAllianceFromOrdinal(fgo2.usd());
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        if (sFRaceAlliance2 == null || sFRaceAlliance2 == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        return sFRaceAlliance != sFRaceAlliance2;
    }

    private void aac(fgo fgo2) {
        if (fgo2.ehs() == null || fgo2.eyp() == null) {
            this.aab(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR);
            return;
        }
        bnv bnv2 = this.lyv.aks(fgo2.eyp());
        if (bnv2 == null) {
            this.aab(fgo2, SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER_GLYPH);
            return;
        }
        if (this.lyx.containsKey(fgo2.ehs())) {
            this.aab(fgo2, SFClanConquestOperationsResult.GLYPH_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN);
            return;
        }
        this.lyx.put(fgo2.ehs(), fgo2);
        gdq gdq2 = (gdq)this.MessageDelegator.aap(5633, this.GUID, fgo2.ehs());
        gdq2.nok = new int[]{9879, 9882};
        gdq2.aiwd = 2;
        this.MessageDelegator.abd(gdq2);
    }

    private void ano(SFGUID sFGUID) {
        eom eom2 = (eom)this.MessageDelegator.aap(17415, this.GUID, sFGUID);
        eom2.blt(1);
        eom2.acom = true;
        this.MessageDelegator.abd(eom2);
    }

    private void aab(eon eon2) {
        if (!eon2.kqb()) {
            nhv.aav(5, "SFClanGlyphConquestManager", "handleBindstoneClanOwnerResponseMessage() message.isResultOK() == false.");
            this.lyx.remove(eon2.aej());
            return;
        }
        fgo fgo2 = (fgo)this.lyx.remove(eon2.aej());
        if (fgo2 == null) {
            nhv.aav(5, "SFClanGlyphConquestManager", "handleBindstoneClanOwnerResponseMessage() message/challenge does not exist.");
            return;
        }
        if (bpb.abi(eon2.isLawful(), this.lyv.eca())) {
            nhv.acv("SFClanGlyphConquestManager", "handleBindstoneClanOwnerResponseMessage() refused on lawless glyph " + eon2.erb() + ": challenging clan " + this.lyv.awc() + " is in its protected window");
            this.aab(fgo2, SFClanConquestOperationsResult.ATTACKER_CLAN_IS_PROTECTED);
            return;
        }
        boolean bl = bpb.cjq(eon2.usa());
        if (eon2.auz() != null && !eon2.auz().equals(SFGUID.DUMMY_GUID)) {
            if (eon2.auz().equals(this.lyv.getGUID())) {
                this.aab(fgo2, SFClanConquestOperationsResult.CLAN_ALREADY_CONTROLS_GLYPH);
                return;
            }
            fag fag2 = (fag)this.MessageDelegator.aap(13825, this.GUID, eon2.auz());
            fag2.nhn = lyu++;
            this.rcj.put(fag2.nhn, new qbq(eon2.erb(), fgo2, null, this.MessageDelegator.fcs().TotalTime + 10.0, bl));
            this.MessageDelegator.abd(fag2);
            return;
        }
        if (eon2.isLawful()) {
            SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(fgo2.usd());
            SFRaceAlliance sFRaceAlliance2 = eon2.eae();
            if (sFRaceAlliance != SFRaceAlliance.UNKNOWN && sFRaceAlliance == sFRaceAlliance2) {
                this.aab(fgo2, SFClanConquestOperationsResult.RACE_ALLIANCE_ALREADY_CONTROLS_GLYPH);
                return;
            }
        }
        if (eon2.isLawful() && SFRaceAlliance.getRaceAllianceFromOrdinal(fgo2.usd()) == SFRaceAlliance.UNKNOWN) {
            nhv.acy("SFClanGlyphConquestManager", "handleBindstoneClanOwnerResponseMessage() refused on lawful glyph " + eon2.erb() + ": challenger race alliance could not be resolved");
            this.aab(fgo2, SFClanConquestOperationsResult.GLYPH_CHALLENGE_RACE_UNKNOWN);
            return;
        }
        this.aaa(eon2.erb(), fgo2, null, bl);
    }

    public static boolean abi(boolean bl, boolean bl2) {
        return !bl && bl2;
    }

    public static boolean aaf(SFGUID sFGUID, SFGUID[] sFGUIDArray) {
        if (sFGUID == null || sFGUIDArray == null) {
            return false;
        }
        for (SFGUID sFGUID2 : sFGUIDArray) {
            if (sFGUID2 == null || !sFGUID2.equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    private void aab(fah fah2) {
        String string;
        qbq qbq2 = (qbq)this.rcj.remove(fah2.hqo());
        fgo fgo2 = qbq2 == null ? null : qbq2.cdhk;
        String string2 = string = qbq2 == null ? null : qbq2.lzu;
        if (fgo2 == null) {
            nhv.acz("SFClanGlyphConquestManager", "Received a clan info response for a request that doesn't exist!");
            return;
        }
        if (bnl.acd(fah2.efj(), fah2.efk())) {
            this.aab(fgo2, SFClanConquestOperationsResult.CLAN_IS_INVULNERABLE);
            return;
        }
        if (bpb.aaf(this.lyv.getGUID(), fah2.usc())) {
            this.aab(fgo2, SFClanConquestOperationsResult.GLYPH_OWNED_BY_ALLIED_CLAN);
            return;
        }
        this.aaa(string, fgo2, fah2.usc(), qbq2.cmxk);
    }

    private boolean acj(SFMessageBase sFMessageBase) {
        return net.cdvn != null && net.cdvn.equals(sFMessageBase.aej());
    }

    private void aaa(String string, fgo fgo2, SFGUID[] sFGUIDArray, boolean bl) {
        if (fgo2 == null) {
            return;
        }
        if (net.cdvn == null) {
            nhv.acy("SFClanGlyphConquestManager", "beginGlyphChallengeStart() no territory control manager GUID... failing OPEN, challenge allowed");
            this.aab(string, fgo2, sFGUIDArray, bl);
            return;
        }
        SFGUID sFGUID = fgo2.ehs();
        if (sFGUID == null) {
            nhv.acy("SFClanGlyphConquestManager", "beginGlyphChallengeStart() challenge carries no bind stone GUID... failing OPEN, challenge allowed");
            this.aab(string, fgo2, sFGUIDArray, bl);
            return;
        }
        this.cdhj = (this.cdhj + 1) % 1000000;
        int n = 6211000 + this.cdhj;
        double d = this.MessageDelegator.fcs().TotalTime + 10.0;
        this.cdhi.put(n, new qbq(string, fgo2, sFGUIDArray, d, bl));
        ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.GUID, net.cdvn);
        ewl2.acom = true;
        ewl2.lms = sFGUID;
        ewl2.hnr = this.lyv.getGUID();
        ewl2.agha = false;
        ewl2.blt(n);
        this.MessageDelegator.abd(ewl2);
    }

    private void aad(eon eon2) {
        qbq qbq2 = (qbq)this.cdhi.remove(eon2.hqo());
        if (qbq2 == null) {
            nhv.acy("SFClanGlyphConquestManager", "handleSiegeLockQueryResponseMessage() no challenge waiting on tag " + eon2.hqo() + "... ignoring it");
            return;
        }
        if (eon2.kqb()) {
            this.aab(qbq2.lzu, qbq2.cdhk, qbq2.cdhl, qbq2.cmxk);
            return;
        }
        nhv.acy("SFClanGlyphConquestManager", "handleSiegeLockQueryResponseMessage() glyph " + eon2.usa() + " is locked by the live siege of '" + eon2.dxa() + "'... refusing the challenge");
        this.aab(qbq2.cdhk, SFClanConquestOperationsResult.GLYPH_LOCKED_BY_SIEGE);
    }

    private void adg(SFGameTime sFGameTime) {
        if (this.rcj.isEmpty()) {
            return;
        }
        Iterator iterator = this.rcj.entrySet().iterator();
        ArrayList<qbq> arrayList = null;
        while (iterator.hasNext()) {
            qbq qbq2 = (qbq)iterator.next().getValue();
            if (qbq2 == null || sFGameTime.TotalTime < qbq2.cdhm) continue;
            iterator.remove();
            if (arrayList == null) {
                arrayList = new ArrayList<qbq>();
            }
            arrayList.add(qbq2);
        }
        if (arrayList == null) {
            return;
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            qbq qbq3 = (qbq)arrayList.get(i);
            nhv.acy("SFClanGlyphConquestManager", "expireClanInfoWaits() owning clan did not answer the invulnerability query within 10.0s for glyph '" + qbq3.lzu + "' (owning clan disbanded?)... failing OPEN, challenge allowed");
            this.aaa(qbq3.lzu, qbq3.cdhk, null, qbq3.cmxk);
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        qbq qbq2;
        this.adg(sFGameTime);
        this.adl(sFGameTime);
        if (this.cdhi.isEmpty()) {
            return;
        }
        Iterator iterator = this.cdhi.entrySet().iterator();
        ArrayList<qbq> arrayList = null;
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            qbq2 = (qbq)entry.getValue();
            if (qbq2 == null || sFGameTime.TotalTime < qbq2.cdhm) continue;
            iterator.remove();
            if (arrayList == null) {
                arrayList = new ArrayList<qbq>();
            }
            arrayList.add(qbq2);
        }
        if (arrayList == null) {
            return;
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            qbq2 = (qbq)arrayList.get(i);
            nhv.acy("SFClanGlyphConquestManager", "doTick() siege-lock pre-check timed out after 10.0s for glyph '" + qbq2.lzu + "'... failing OPEN, challenge allowed");
            this.aab(qbq2.lzu, qbq2.cdhk, qbq2.cdhl, qbq2.cmxk);
        }
    }

    private void aab(String string, fgo fgo2, SFGUID[] sFGUIDArray, boolean bl) {
        if (bl) {
            this.aaa(string, fgo2, sFGUIDArray);
            return;
        }
        fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.GUID, fgo2.ehs());
        fbq2.blt(lys);
        fbq2.ahp(fgo2.ehs());
        fbq2.ahp(this.lyv.getGUID());
        fbq2.bgu(fgo2.kzf());
        fbq2.egv(fgo2.usd());
        fbq2.cbh(fgo2.awb());
        fbq2.abf(sFGUIDArray);
        this.MessageDelegator.abd(fbq2);
        this.aab(fgo2, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL);
    }

    private static boolean cjq(String string) {
        if (string == null) {
            return false;
        }
        SFTerritoryMapConfig sFTerritoryMapConfig = SFGamelogicInfo.utf();
        if (sFTerritoryMapConfig == null) {
            return false;
        }
        SFTerritoryGlyphDef sFTerritoryGlyphDef = sFTerritoryMapConfig.getGlyphByTileCode(string);
        return sFTerritoryGlyphDef != null && sFTerritoryGlyphDef.isRuneConquest();
    }

    private void aaa(String string, fgo fgo2, SFGUID[] sFGUIDArray) {
        SFGUID sFGUID;
        SFGUID sFGUID2 = fgo2.ehs();
        SFGUID sFGUID3 = sFGUID = fgo2.kzf() != null ? fgo2.kzf() : fgo2.eyp();
        if (sFGUID2 == null || sFGUID == null || this.lyv.getGUID() == null) {
            nhv.aav(5, "SFClanGlyphConquestManager", "sendRuneDeclare() no stone, declarer or clan GUID for glyph '" + string + "'... refusing");
            this.aab(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR);
            return;
        }
        this.cmxj = (this.cmxj + 1) % 1000000;
        int n = bpb.exe(this.cmxj);
        double d = this.MessageDelegator.fcs().TotalTime + 10.0;
        this.cmxi.put(n, new qbq(string, fgo2, sFGUIDArray, d, true));
        fbq fbq2 = (fbq)this.MessageDelegator.aap(13952, this.GUID, sFGUID2);
        fbq2.acom = true;
        fbq2.blt(n);
        fbq2.ahp(this.lyv.getGUID());
        fbq2.bgu(sFGUID);
        fbq2.egv(fgo2.usd());
        fbq2.cbh(fgo2.awb());
        fbq2.abf(bpb.abk(sFGUIDArray));
        this.MessageDelegator.abd(fbq2);
    }

    private static SFGUID[] abk(SFGUID[] sFGUIDArray) {
        if (sFGUIDArray == null) {
            return null;
        }
        int n = 0;
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (sFGUIDArray[i] == null) continue;
            ++n;
        }
        if (n == sFGUIDArray.length) {
            return sFGUIDArray;
        }
        SFGUID[] sFGUIDArray2 = new SFGUID[n];
        int n2 = 0;
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            if (sFGUIDArray[i] == null) continue;
            sFGUIDArray2[n2++] = sFGUIDArray[i];
        }
        return sFGUIDArray2;
    }

    private void aae(fbq fbq2) {
        Integer n = fbq2.hqo();
        SFClanConquestOperationsResult sFClanConquestOperationsResult = SFClanConquestOperationsResult.getValueByOrdinal(fbq2.usd());
        qbq qbq2 = (qbq)this.cmxi.get(n);
        if (qbq2 == null) {
            boolean bl = sFClanConquestOperationsResult == SFClanConquestOperationsResult.OPERATION_SUCCESSFULL;
            nhv.aav(bl ? 5 : 4, "SFClanGlyphConquestManager", "handleRuneDeclareResult() late or duplicate answer " + String.valueOf((Object)sFClanConquestOperationsResult) + " on tag " + n + " from " + String.valueOf(fbq2.aej()) + (bl ? "... the stone ACCEPTED after the timeout: a rune battle runs whose wand was refunded" : "... ignored"));
            return;
        }
        SFGUID sFGUID = qbq2.cdhk.ehs();
        if (fbq2.aej() == null || !fbq2.aej().equals(sFGUID)) {
            nhv.aav(5, "SFClanGlyphConquestManager", "handleRuneDeclareResult() answer on tag " + n + " came from " + String.valueOf(fbq2.aej()) + ", not from the glyph stone " + String.valueOf(sFGUID) + "... ignored (the timeout refuses if the stone stays silent)");
            return;
        }
        this.cmxi.remove(n);
        if (sFClanConquestOperationsResult == SFClanConquestOperationsResult.NO_RESULT) {
            sFClanConquestOperationsResult = SFClanConquestOperationsResult.GENERIC_ERROR;
        }
        this.aab(qbq2.cdhk, sFClanConquestOperationsResult);
    }

    private void adl(SFGameTime sFGameTime) {
        if (this.cmxi.isEmpty()) {
            return;
        }
        Iterator iterator = this.cmxi.entrySet().iterator();
        ArrayList<qbq> arrayList = null;
        while (iterator.hasNext()) {
            qbq qbq2 = (qbq)iterator.next().getValue();
            if (qbq2 == null || sFGameTime.TotalTime < qbq2.cdhm) continue;
            iterator.remove();
            if (arrayList == null) {
                arrayList = new ArrayList<qbq>();
            }
            arrayList.add(qbq2);
        }
        if (arrayList == null) {
            return;
        }
        for (int i = 0; i < arrayList.size(); ++i) {
            qbq qbq3 = (qbq)arrayList.get(i);
            nhv.aav(4, "SFClanGlyphConquestManager", "expireRuneDeclares() the glyph stone of '" + qbq3.lzu + "' did not answer the rune declaration within 10.0s... failing CLOSED, wand released");
            this.aab(qbq3.cdhk, SFClanConquestOperationsResult.RUNE_DECLARE_NO_ANSWER);
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        if (gxy2 != null && gxy2.lpb() == 13952 && bpb.exd(gxy2.lpc())) {
            qbq qbq2 = (qbq)this.cmxi.remove(gxy2.lpc());
            if (qbq2 != null) {
                nhv.aav(4, "SFClanGlyphConquestManager", "handleSystemMessageSendingErrorMessage() the rune declaration for '" + qbq2.lzu + "' could not be delivered to " + String.valueOf(gxy2.lpe()) + "... failing CLOSED, wand released");
                this.aab(qbq2.cdhk, SFClanConquestOperationsResult.RUNE_DECLARE_NO_ANSWER);
            }
            return;
        }
        super.handleSystemMessageSendingErrorMessage(gxy2);
    }

    public static int uyz() {
        return (int)Math.round(SFClanConquestConfig.uns() / 60.0);
    }

    private void aab(fgo fgo2, SFClanConquestOperationsResult sFClanConquestOperationsResult) {
        if (fgo2 == null) {
            nhv.acy("SFClanGlyphConquestManager", "sendConquestPlayerChallengeResponseMessage() request message is null.");
            return;
        }
        fgp fgp2 = (fgp)this.MessageDelegator.aap(19970, this.GUID, fgo2.aej());
        this.MessageDelegator.aab(fgo2, fgp2);
        fgp2.acom = true;
        fgp2.cmu(sFClanConquestOperationsResult.ordinal());
        fgp2.cmv(0);
        this.MessageDelegator.abd(fgp2);
    }
}

