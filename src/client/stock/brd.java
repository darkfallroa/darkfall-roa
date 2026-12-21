// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gamelogic.framework.object.duel.SFDuelStatus;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class brd
extends bqx
implements cgj,
dua {
    private int cief;
    private boolean cnbb;
    private double cnbc;
    private double cnbd;
    private boolean cnbe;
    private final Set cnbf = new HashSet();
    private SFGUID[] cnbg = new SFGUID[0];
    public static final String mji = brd.class.getSimpleName();
    private final ahv mjj;
    private brb mjk;
    private final Map mjl = ner.rzk();
    private final Map mjm = ner.rzk();
    private final Map mjn = ner.rzk();
    private final Map mjo = ner.rzk();
    private duc mjp;
    public static final int mjq = 0;
    public static final int mjr = 3;
    public static final float arld = 100.0f;
    private static final int arle = 0;
    private static final int arlp = 1;
    private static final int bbgy = 2;
    private final Map bbgz = ner.rzk();
    private final Map cnbh = ner.rzk();
    private int cnbi;
    private final Map bbhb = ner.rzk();
    private boolean bbun = false;
    private int mjs = 0;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.cnbb && sFGameTime.TotalTime >= this.cnbc || this.cnbd > 0.0 && sFGameTime.TotalTime >= this.cnbd) {
            this.evd();
            this.aab(this.evp() ? SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY : SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS);
            this.evh();
            nhv.acz(mji, "Duel preparation/range check timed out: " + String.valueOf(this.GUID) + "/" + this.cief);
        }
        if (this.cnbe) {
            this.cnbe = false;
            this.evj();
        }
    }

    private void aab(SFGUID sFGUID, int n, int n2, SFGUID sFGUID2) {
        fkp fkp2 = (fkp)this.MessageDelegator.aap(33299, this.GUID, sFGUID);
        fkp2.zie = n;
        fkp2.cief = this.cief;
        fkp2.gog = n2;
        fkp2.cmfa = this.cnbg;
        fkp2.cqtz = sFGUID2;
        fkp2.avf(true);
        this.MessageDelegator.abd(fkp2);
    }

    private void abo(int n, SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.cnbg) {
            this.aab(sFGUID2, n, -1, sFGUID);
        }
    }

    private void wua() {
        if (this.cnbb) {
            return;
        }
        ++this.cief;
        this.cnbb = true;
        this.cnbc = this.MessageDelegator.fcs().TotalTime + 5.0;
        this.cnbf.clear();
        Set set2 = this.vvw();
        this.cnbg = set2.toArray(new SFGUID[set2.size()]);
        this.abo(1, null);
    }

    public brd(ahv ahv2, fkc fkc2) {
        brb brb2;
        this.mjj = ahv2;
        this.mjk = brb2 = new brb(fkc2.hfu, fkc2.miz, fkc2.edl, fkc2.edm, fkc2.mja, fkc2.mjb, fkc2.mjc, SFDuelMemberStatus.NOT_READY);
    }

    @Override
    public void initialize() {
        super.initialize();
        brb brb2 = this.mjk;
        if (brb2 == null) {
            nhv.acz(mji, "initialize(): No administrator found. This should not happen.");
            return;
        }
        int[] nArray = new int[]{2, 1, 3};
        for (int i = 0; i < nArray.length; ++i) {
            this.aaa(new bre(nArray[i]));
        }
        bre bre2 = this.evi();
        this.mjm.put(brb2.eut(), brb2.euy());
        this.aaa(bre2, brb2);
        this.aaa(brb2);
        this.aab(brb2);
        this.aad(brb2);
        this.aai(brb2);
    }

    private void aaa(bre bre2) {
        this.mjl.put(bre2.cav(), bre2);
        this.aab(bre2);
    }

    private void aab(bre bre2) {
        hdv hdv2 = this.ack(bre2.cav(), 1);
        hdv2.goh = bre2.cax();
        hdv2.amo = bre2.getName();
        hdv2.goi = bre2.getScore();
        this.MessageDelegator.abd(hdv2);
        nhv.acv(mji, String.format("addTeamToWorldState(): Sent world state update message adding team %s (%d) to duel", bre2.getName(), bre2.cav()));
    }

    private void aac(bre bre2) {
        hdv hdv2 = this.ack(bre2.cav(), 4);
        hdv2.goh = bre2.cax();
        hdv2.amo = bre2.getName();
        hdv2.goi = bre2.getScore();
        this.MessageDelegator.abd(hdv2);
        nhv.acv(mji, String.format("updateTeamInWorldState(): Sent world state update message updating team %s (%d)", bre2.getName(), bre2.cav()));
    }

    private void aad(bre bre2) {
        hdv hdv2 = this.ack(bre2.cav(), 2);
        this.MessageDelegator.abd(hdv2);
        nhv.acv(mji, String.format("removeTeamFromWorldState(): Sent world state update message removing team %s (%d) from duel", bre2.getName(), bre2.cav()));
    }

    @Override
    public void cleanUp() {
        this.evd();
        for (bre bre2 : this.mjl.values()) {
            for (brb brb2 : bre2.dhn()) {
                this.aab(brb2.eut(), 5, -1, null);
            }
        }
        super.cleanUp();
        for (bre bre2 : this.mjl.values()) {
            for (brb brb2 : bre2.dhn()) {
                this.aae(brb2);
                this.aac(brb2);
            }
            this.aad(bre2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 33290: {
                this.aaa((fkl)sFMessageBase);
                break;
            }
            case 33293: {
                this.aaa((fkn)sFMessageBase);
                break;
            }
            case 33294: {
                this.aaa((fkf)sFMessageBase);
                break;
            }
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            case 33295: {
                this.aaa((fkg)sFMessageBase);
                break;
            }
            case 33297: {
                this.aaa((fki)sFMessageBase);
                break;
            }
            case 33281: {
                this.aaa((fkj)sFMessageBase);
                break;
            }
            case 33298: {
                this.aaa((fko)sFMessageBase);
                break;
            }
            case 11077: {
                this.aaa((gvt)sFMessageBase);
                break;
            }
            default: {
                nhv.acz(mji, "receiveMessage(): Unhandled message type received " + sFMessageBase.getClass().getSimpleName());
            }
        }
    }

    private void aaa(fko fko2) {
        brb brb2 = this.aon(fko2.aej());
        if (brb2 == null) {
            nhv.acz(mji, "handleMemberStatusChangeRequestMessage() Received status change request from non member pso " + String.valueOf(fko2.aej()));
            return;
        }
        if (fko2.cqtq) {
            if (!this.cnbb || fko2.cief != this.cief || !brb2.cqx()) {
                return;
            }
            this.cnbf.add(brb2.eut());
            if (this.cnbf.size() == this.cnbg.length) {
                this.cnbb = false;
                this.epr(1);
            }
            return;
        }
        if (!(fko2.cief == this.cief || this.cnbb && fko2.cief == this.cief - 1 && fko2.gog == SFDuelMemberStatus.NOT_READY.ordinal())) {
            return;
        }
        if (fko2.gog != SFDuelMemberStatus.READY.ordinal() && fko2.gog != SFDuelMemberStatus.NOT_READY.ordinal()) {
            return;
        }
        if (brd.axg(brb2.cav())) {
            return;
        }
        this.aaa(brb2, SFDuelMemberStatus.fromOrdinal(fko2.gog));
    }

    private void aai(brb brb2) {
        fkp fkp2 = (fkp)this.MessageDelegator.aap(33299, this.GUID, brb2.eut());
        fkp2.gog = brb2.euz().ordinal();
        fkp2.cief = this.cief;
        this.MessageDelegator.abd(fkp2);
    }

    private void aaa(brb brb2, SFDuelMemberStatus sFDuelMemberStatus) {
        SFDuelMemberStatus sFDuelMemberStatus2 = brb2.euz();
        if (!brd.aaa(this.mil, sFDuelMemberStatus2, sFDuelMemberStatus)) {
            nhv.acw(mji, "changeMemberStatus() Transition not valid, returning");
            return;
        }
        brb2.aaa(sFDuelMemberStatus);
        this.aaf(brb2);
        this.aai(brb2);
        if (sFDuelMemberStatus == SFDuelMemberStatus.READY && this.mil == SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY) {
            Set set2 = this.evn();
            for (bre bre2 : set2) {
                if (bre2.cqx()) continue;
                return;
            }
            this.wua();
        } else if (sFDuelMemberStatus == SFDuelMemberStatus.NOT_READY && (this.cnbb || this.cnbd > 0.0 || this.mil == SFDuelStatus.COUNTING_DOWN)) {
            this.aab(this.evp() ? SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY : SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS);
            this.evd();
        } else if (sFDuelMemberStatus == SFDuelMemberStatus.KNOCKED_OUT && this.mil == SFDuelStatus.FIGHTING) {
            this.cnbe = true;
            this.abo(4, brb2.eut());
        }
    }

    private void aaa(ion ion2) {
        this.bbhb.put(ion2.brss, ion2);
        for (SFGUID sFGUID : ion2.brtd) {
            this.bbgz.remove(sFGUID);
            int n = ++this.cnbi;
            this.cnbh.put(sFGUID, n);
            gvs gvs2 = (gvs)this.MessageDelegator.aap(11076, this.GUID, sFGUID);
            gvs2.acom = true;
            gvs2.cqyy = n;
            this.MessageDelegator.abd(gvs2);
        }
        this.vvv();
    }

    private void aaa(gvt gvt2) {
        SFGUID sFGUID = gvt2.aej();
        Integer n = (Integer)this.cnbh.get(sFGUID);
        if (n == null || n != gvt2.cqyy) {
            return;
        }
        this.cnbh.remove(sFGUID);
        this.bbgz.put(sFGUID, gvt2.Position);
        this.vvv();
    }

    private void vvv() {
        int n;
        Iterator iterator = this.bbhb.entrySet().iterator();
        ArrayList<ion> arrayList = new ArrayList<ion>();
        while (iterator.hasNext()) {
            ion ion2 = (ion)iterator.next().getValue();
            n = 1;
            for (SFGUID sFGUID : ion2.brtd) {
                if (this.bbgz.containsKey(sFGUID)) continue;
                n = 0;
                break;
            }
            if (n == 0) continue;
            arrayList.add(ion2);
            iterator.remove();
        }
        n = arrayList.size();
        for (int i = 0; i < n; ++i) {
            this.aac((ion)arrayList.get(i));
        }
    }

    private Set aab(ion ion2) {
        Set set2 = ner.rzl();
        SFVector3 sFVector3 = (SFVector3)this.bbgz.get(ion2.brtb);
        if (sFVector3 == null) {
            for (SFGUID sFGUID : ion2.brtd) {
                if (sFGUID.equals(ion2.brtb)) continue;
                set2.add(sFGUID);
            }
            return set2;
        }
        for (SFGUID sFGUID : ion2.brtd) {
            SFVector3 sFVector32;
            if (sFGUID.equals(ion2.brtb) || (sFVector32 = (SFVector3)this.bbgz.get(sFGUID)) != null && !(Math.abs(sFVector3.distanceLength(sFVector32)) > 100.0f)) continue;
            set2.add(sFGUID);
        }
        return set2;
    }

    private void aac(ion ion2) {
        Set set2 = this.aab(ion2);
        switch (ion2.brss) {
            case 0: {
                if (set2.isEmpty()) {
                    this.aad(ion2.ahnu, ion2.cffa, ion2.cffj);
                    return;
                }
                this.aab(ion2.ahnu, SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_TOO_FAR_AWAY, new nly(ion2.cffb == null ? "" : ion2.cffb));
                return;
            }
            case 1: {
                this.cnbd = 0.0;
                if (this.mil != SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY) {
                    return;
                }
                if (!this.evp()) {
                    return;
                }
                for (bre bre2 : this.evn()) {
                    if (bre2.cqx()) continue;
                    return;
                }
                if (set2.isEmpty()) {
                    this.eve();
                    return;
                }
                this.abk(set2);
                return;
            }
            case 2: {
                this.cnbd = 0.0;
                if (this.mil != SFDuelStatus.COUNTING_DOWN) {
                    return;
                }
                if (set2.isEmpty()) {
                    if (this.bbun) {
                        this.bbun = false;
                        this.evf();
                    }
                    return;
                }
                this.bbun = false;
                this.evd();
                this.aab(this.evp() ? SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY : SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS);
                this.abk(set2);
                return;
            }
        }
        nhv.acz(mji, "resolveRangeCheck() Unknown range check purpose " + ion2.brss);
    }

    private void abk(Set set2) {
        for (SFGUID sFGUID : set2) {
            brb brb2 = this.aon(sFGUID);
            if (brb2 == null) continue;
            this.aaj(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_MEMBER_TOO_FAR_TO_START, new nly(brb2.euy()));
            this.aaa(brb2, SFDuelMemberStatus.NOT_READY);
        }
    }

    private Set vvw() {
        Set set2 = ner.rzl();
        for (bre bre2 : this.evn()) {
            set2.addAll(bre2.evt());
        }
        return set2;
    }

    private void epr(int n) {
        if (this.mjk == null) {
            nhv.acz(mji, "beginStartRangeCheck() No administrator, cannot range check");
            return;
        }
        this.cnbd = this.MessageDelegator.fcs().TotalTime + 5.0;
        Set set2 = this.vvw();
        set2.add(this.mjk.eut());
        this.aaa(new ion(n, this.mjk.eut(), set2, null, null, null, 0));
    }

    private void evd() {
        this.cnbb = false;
        this.cnbd = 0.0;
        this.cnbf.clear();
        this.bbun = false;
        this.bbhb.remove(1);
        this.bbhb.remove(2);
        this.abo(3, null);
        if (this.mjp != null) {
            this.mjp.stop();
        }
        this.mjp = null;
        this.axj(-1);
    }

    private void eve() {
        this.aab(SFDuelStatus.COUNTING_DOWN);
        this.mjp = new duc(1.0, this, 0);
        this.mjp.setGUID(this.MessageDelegator.kbu());
        this.axj(3);
        this.MessageDelegator.aaa(this.mjp);
    }

    private void evf() {
        if (this.mil != SFDuelStatus.COUNTING_DOWN || !this.evp()) {
            return;
        }
        for (bre bre2 : this.evn()) {
            if (bre2.cqx()) continue;
            return;
        }
        this.aab(SFDuelStatus.FIGHTING);
        for (bre bre2 : this.evn()) {
            for (brb brb2 : bre2.dhn()) {
                this.aaa(brb2, SFDuelMemberStatus.FIGHTING);
            }
        }
    }

    private void aaa(fkj fkj2) {
        SFGUID sFGUID = fkj2.aej();
        brb brb2 = this.aon(sFGUID);
        int n = fkj2.gof;
        if (brb2 == null) {
            return;
        }
        int n2 = brb2.cav();
        if (!brd.aaa(this.mil, brb2.euz(), n2, n)) {
            return;
        }
        bre bre2 = (bre)this.mjl.get(n);
        if (bre2 == null) {
            return;
        }
        bre bre3 = (bre)this.mjl.get(brb2.cav());
        this.aab(bre3, brb2);
        this.aaa(bre2, brb2);
        this.aaf(brb2);
        this.aai(brb2);
        if (!bre3.evu() || !bre2.evu()) {
            this.evg();
        }
    }

    private void evg() {
        if (this.mil != SFDuelStatus.FIGHTING) {
            this.evh();
            boolean bl = this.evp();
            if (this.mil == SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS && bl) {
                this.aab(SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY);
            } else if (this.mil == SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY && !bl) {
                this.aab(SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS);
            }
        } else {
            this.cnbe = true;
        }
    }

    private void evh() {
        for (bre bre2 : this.mjl.values()) {
            for (brb brb2 : bre2.dhn()) {
                if (brb2.euz() != SFDuelMemberStatus.READY) continue;
                this.aaa(brb2, SFDuelMemberStatus.NOT_READY);
            }
        }
    }

    private void aaa(fkf fkf2) {
        SFGUID sFGUID = fkf2.aej();
        String string = (fkf2.edl.trim() + " " + fkf2.edm.trim()).trim();
        brb brb2 = this.aon(sFGUID);
        if (brb2 == null) {
            nhv.acz(mji, String.format("%s attempted to invite %s to duel %s, but they aren't a member!", sFGUID, string, this.getGUID()));
            return;
        }
        this.aad(this.mjs, string);
        this.mjn.put(this.mjs++, fkf2);
    }

    private void aad(int n, String string) {
        gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.GUID, net.aagg);
        gdz2.nhn = n;
        gdz2.aai = string;
        this.MessageDelegator.abd(gdz2);
    }

    private void aaa(gdz gdz2) {
        if (gdz2.nhn == -1) {
            nhv.acz(mji, "handleObjectInfoNameLookupMessage() MessageTag is invalid.");
            return;
        }
        fkf fkf2 = (fkf)this.mjn.remove(gdz2.nhn);
        if (fkf2 == null) {
            nhv.acv(mji, "No client invite request message found for tag " + gdz2.nhn);
            return;
        }
        SFGUID sFGUID = fkf2.aej();
        SFGUID sFGUID2 = gdz2.dbz;
        if (sFGUID2 == null) {
            nmc nmc2 = new nmc((fkf2.edl.trim() + " " + fkf2.edm.trim()).trim());
            this.aab(sFGUID, SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_COULD_NOT_FIND_PLAYER, new nly(nmc2.fjh()));
            return;
        }
        String string = gdz2.aai != null ? gdz2.aai : (fkf2.edl.trim() + " " + fkf2.edm.trim()).trim();
        this.aaa(sFGUID, sFGUID2, gdz2.nhn, string);
    }

    private void aaa(fkg fkg2) {
        this.aaa(fkg2.aej(), fkg2.hfu, this.mjs++, null);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, int n, String string) {
        String string2;
        if (this.aon(sFGUID2) != null) {
            return;
        }
        Set set2 = ner.rzl();
        set2.add(sFGUID);
        set2.add(sFGUID2);
        String string3 = string2 = string != null ? string : (String)this.mjm.get(sFGUID2);
        if (string2 == null) {
            nhv.acz(mji, "sendDuelInviteToPso() No name for invitee " + String.valueOf(sFGUID2) + "; a refusal will not name them");
        }
        this.aaa(new ion(0, sFGUID, set2, sFGUID, sFGUID2, string2, n));
    }

    private void aad(SFGUID sFGUID, SFGUID sFGUID2, int n) {
        if (this.aon(sFGUID2) != null) {
            return;
        }
        String string = (String)this.mjm.get(sFGUID);
        if (string == null) {
            nhv.acz(mji, "handleObjectInfoNameLookupMessage() Failed to retrieve inviter name with GUID " + String.valueOf(sFGUID));
            return;
        }
        fkh fkh2 = (fkh)this.MessageDelegator.aap(33296, this.GUID, sFGUID2);
        fkh2.blt(n);
        fkh2.rqp = this.GUID;
        fkh2.ahnu = sFGUID;
        fkh2.ahnt = string;
        this.MessageDelegator.abd(fkh2);
        if (!this.mjo.containsKey(sFGUID2)) {
            this.mjo.put(sFGUID2, new HashSet());
        }
        ((Set)this.mjo.get(sFGUID2)).add(fkh2);
    }

    private void aaa(fki fki2) {
        Object object;
        SFGUID sFGUID = fki2.aej();
        Set set2 = (Set)this.mjo.get(sFGUID);
        if (set2 == null || set2.isEmpty()) {
            nhv.acz(mji, "handleDuelInviteResponseMessage() No pending invites");
            return;
        }
        if (this.aon(sFGUID) != null) {
            nhv.acz(mji, "handleDuelInviteResponseMessage() Player is already a member of this duel");
            return;
        }
        if (fki2.afpl != 1) {
            this.aab(fki2);
            return;
        }
        Object object2 = set2.iterator();
        while (object2.hasNext()) {
            object = (fkh)object2.next();
            this.aab(((fkh)object).ahnu, ((fkr)object).hqo() == fki2.hqo() ? SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_ACCEPTED_YOUR_INVITE : SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_ACCEPTED_ANOTHER_INVITE, new nly(fki2.lau()));
            object2.remove();
        }
        object2 = (bre)this.mjl.get(1);
        if (this.mil != SFDuelStatus.FIGHTING) {
            object2 = this.evi();
        }
        object = new brb(sFGUID, fki2.miz, fki2.edl, fki2.edm, fki2.mja, fki2.mjb, fki2.mjc, SFDuelMemberStatus.NOT_READY);
        this.aaa((bre)object2, (brb)object);
        this.mjm.put(((brb)object).eut(), ((brb)object).euy());
        this.aaa((brb)object);
        this.aab((brb)object);
        this.aad((brb)object);
        this.aai((brb)object);
        if (!((bre)object2).evu()) {
            this.evg();
        }
    }

    private void aaa(bre bre2, brb brb2) {
        boolean bl = bre2.aag(brb2);
        if (bl) {
            this.aac(bre2);
        }
    }

    private void aab(bre bre2, brb brb2) {
        boolean bl = bre2.aah(brb2);
        if (bl) {
            this.aac(bre2);
        }
    }

    private void aab(fki fki2) {
        SFGUID sFGUID = fki2.aej();
        String string = fki2.lau();
        SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_UNKNOWN_ERROR;
        Set set2 = (Set)this.mjo.get(sFGUID);
        switch (fki2.afpl) {
            case 6: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_NO_RESPONSE;
                break;
            }
            case 2: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_DECLINED;
                break;
            }
            case 3: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_ALREADY_IN_ANOTHER_DUEL;
                break;
            }
            case 4: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_ALREADY_IN_SAME_DUEL;
                break;
            }
            case 5: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_CANNOT_ACCEPT_AT_THIS_TIME;
                break;
            }
            case 7: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_JOINED_DIFFERENT_DUEL;
                break;
            }
            case 8: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_PLAYER_ADDED_YOU_TO_IGNORE_LIST;
                break;
            }
            case 9: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_CANNOT_INVITE_YOURSELF;
                break;
            }
            case 10: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_YOU_ARE_IN_IGNORE_LIST;
                break;
            }
            case 11: {
                sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITE_PLAYER_NOT_LOGGED_IN;
            }
        }
        if (fki2.afpl == 6 || fki2.afpl == 2) {
            fkh fkh2 = null;
            for (fkh fkh3 : set2) {
                if (fkh3.hqo() != fki2.hqo()) continue;
                fkh2 = fkh3;
                break;
            }
            if (fkh2 == null) {
                nhv.acz(mji, "handleDuelInviteRejectionResponse() Failed to find original invite");
                return;
            }
            set2.remove(fkh2);
            this.aab(fkh2.ahnu, sFChatConstants$ChatNotificationType, new nly(string));
        } else {
            for (fkh fkh4 : set2) {
                this.aab(fkh4.ahnu, sFChatConstants$ChatNotificationType, new nly(string));
            }
            this.mjo.remove(sFGUID);
        }
    }

    private bre evi() {
        bre bre2 = null;
        for (bre bre3 : this.mjl.values()) {
            if (bre3.evu()) continue;
            if (bre2 == null) {
                bre2 = bre3;
                continue;
            }
            if (bre3.dhn().size() >= bre2.dhn().size()) continue;
            bre2 = bre3;
        }
        return bre2;
    }

    private void aaa(fkn fkn2) {
        if (this.mil != SFDuelStatus.FIGHTING || fkn2.cief != this.cief) {
            return;
        }
        SFGUID sFGUID = fkn2.aej();
        SFGUID sFGUID2 = fkn2.ahoj;
        bre bre2 = this.aoo(sFGUID);
        if (bre2 == null) {
            nhv.acz(mji, "handleDuelMemberKnockedOutNotificationMessage() Player is not a member of this duel");
            return;
        }
        brb brb2 = bre2.aor(sFGUID);
        if (!brb2.chd()) {
            return;
        }
        this.aaa(brb2, sFGUID2, fkn2.ahok);
        this.aaa(brb2, SFDuelMemberStatus.KNOCKED_OUT);
    }

    private void aaa(brb brb2, SFGUID sFGUID, boolean bl) {
        if (brb2 == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        if (sFGUID.equals(brb2.eut())) {
            this.aaj(bl ? SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_PLAYER_SURRENDERED : SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_PLAYER_DEFEATED_THEMSELVES, new nly(brb2.euy()));
        } else {
            brb brb3 = this.aon(sFGUID);
            if (brb3 == null) {
                return;
            }
            this.aaj(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_PLAYER_DEFEATED_OTHER_PLAYER, new nly(brb3.euy()), new nly(brb2.euy()));
        }
    }

    private brb aon(SFGUID sFGUID) {
        for (bre bre2 : this.mjl.values()) {
            if (!bre2.aop(sFGUID)) continue;
            return bre2.aor(sFGUID);
        }
        return null;
    }

    private void evj() {
        if (this.mil != SFDuelStatus.FIGHTING) {
            return;
        }
        int n = brd.abk(this.mjl.values());
        if (n < 0) {
            return;
        }
        nhv.acw(mji, "Round completed: " + String.valueOf(this.GUID) + "/" + this.cief + ", winning team=" + n);
        bre bre2 = (bre)this.mjl.get(n);
        if (bre2 != null) {
            bre2.evw();
            this.aac(bre2);
            this.aaa(bre2, SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_YOUR_TEAM_WON, new nlg[0]);
        }
        this.abo(2, null);
        hdu hdu2 = (hdu)this.MessageDelegator.aap(12060, this.GUID, net.boyy);
        hdu2.aikx = 4;
        hdu2.cief = this.cief;
        hdu2.cnba = bre2 == null ? 0 : bre2.cav();
        this.MessageDelegator.abd(hdu2);
        this.aab(this.evp() ? SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY : SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS);
        for (bre bre3 : this.mjl.values()) {
            if (bre2 != null && bre3 != bre2) {
                if (bre3.evu()) {
                    this.aaa(bre3, SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_A_TEAM_WON, new nly(bre2.getName()));
                } else {
                    this.aaa(bre3, SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_YOUR_TEAM_LOST, new nlg[0]);
                }
            }
            if (bre3.evu()) continue;
            for (brb brb2 : bre3.dhn()) {
                this.aaa(brb2, SFDuelMemberStatus.NOT_READY);
            }
        }
    }

    private void aaa(fkl fkl2) {
        SFGUID sFGUID = fkl2.aej();
        bre bre2 = this.aoo(sFGUID);
        if (bre2 == null) {
            nhv.acz(mji, "handleDuelLeaveClientRequestMessage() Player not found by PSO GUID");
            this.aaq(sFGUID, 0, fkl2.hqo());
            return;
        }
        brb brb2 = bre2.aoq(sFGUID);
        if (this.mil == SFDuelStatus.FIGHTING) {
            this.abo(7, sFGUID);
        }
        this.aab(bre2, brb2);
        if (brb2.chd()) {
            this.aaj(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_PLAYER_ABANDONED, new nly(brb2.euy()));
        }
        this.aaq(sFGUID, 1, fkl2.hqo());
        this.aae(brb2);
        this.aac(brb2);
        if (!bre2.evu()) {
            this.evg();
            if (this.mil == SFDuelStatus.COUNTING_DOWN) {
                this.aab(this.evp() ? SFDuelStatus.WAITING_FOR_TEAMS_TO_BE_READY : SFDuelStatus.WAITING_FOR_MEMBERS_TO_JOIN_TEAMS);
            }
        }
        if (!this.evk()) {
            this.MessageDelegator.aoi(this.getGUID());
        } else if (brb2 == this.mjk) {
            this.evl();
        }
    }

    private boolean evk() {
        for (bre bre2 : this.mjl.values()) {
            if (bre2.isEmpty()) continue;
            return true;
        }
        return false;
    }

    private void evl() {
        for (bre bre2 : this.mjl.values()) {
            if (bre2.isEmpty()) continue;
            this.mjk = (brb)bre2.dhn().iterator().next();
        }
    }

    private void aaq(SFGUID sFGUID, int n, int n2) {
        fkm fkm2 = (fkm)this.MessageDelegator.aap(33291, this.getGUID(), sFGUID);
        fkm2.afpl = n;
        fkm2.blt(n2);
        this.MessageDelegator.abd(fkm2);
    }

    private void aaa(brb brb2) {
        nhv.acv(mji, String.format("subscribeMemberClient(): Sending subscription hint for %s %s (%s)", brb2.getFirstName(), brb2.getLastName(), brb2.eux()));
        gxe gxe2 = (gxe)this.MessageDelegator.aap(11069, this.GUID, net.bozn);
        gxe2.eeq = brb2.eux();
        this.MessageDelegator.abd(gxe2);
    }

    private void aab(brb brb2) {
        nhv.acv(mji, String.format("addSubscriptionKeyToMember(): Sending key %s to PSO of %s %s (%s)", this.mjj, brb2.getFirstName(), brb2.getLastName(), brb2.eut()));
        fyj fyj2 = (fyj)this.MessageDelegator.aap(18947, this.GUID, brb2.eut());
        fyj2.eic = this.mjj;
        this.MessageDelegator.abd(fyj2);
    }

    private void aac(brb brb2) {
        nhv.acv(mji, String.format("removeSubscriptionKeyFromMemberPso(): Requesting removal of key %s to PSO of %s %s (%s)", this.mjj, brb2.getFirstName(), brb2.getLastName(), brb2.eut()));
        fyo fyo2 = (fyo)this.MessageDelegator.aap(18948, this.GUID, brb2.eut());
        fyo2.eic = this.mjj;
        this.MessageDelegator.abd(fyo2);
    }

    private void aad(brb brb2) {
        hdt hdt2 = this.acl(brb2.cau(), 1);
        hdt2.ggx = brb2.getResourceType();
        hdt2.edl = brb2.getFirstName();
        hdt2.edm = brb2.getLastName();
        hdt2.gof = brb2.cav();
        hdt2.gog = brb2.euz().ordinal();
        this.MessageDelegator.abd(hdt2);
        nhv.acv(mji, String.format("addMemberToWorldState(): Sent world state update message adding %s %s to duel", brb2.getFirstName(), brb2.getLastName()));
    }

    private void aae(brb brb2) {
        hdt hdt2 = this.acl(brb2.cau(), 2);
        this.MessageDelegator.abd(hdt2);
        nhv.acv(mji, String.format("removeMemberFromWorldState(): Sent world state update message removing %s %s from duel", brb2.getFirstName(), brb2.getLastName()));
    }

    private void aaf(brb brb2) {
        hdt hdt2 = this.acl(brb2.cau(), 4);
        hdt2.gof = brb2.cav();
        hdt2.gog = brb2.euz().ordinal();
        this.MessageDelegator.abd(hdt2);
        nhv.acv(mji, String.format("updateMemberInWorldState(): Sent world state update message updating %s %s in duel", brb2.getFirstName(), brb2.getLastName()));
    }

    private hdv ack(int n, int n2) {
        hdv hdv2 = (hdv)this.MessageDelegator.aap(12062, this.GUID, net.boyy);
        hdv2.gof = n;
        hdv2.aikx = n2;
        return hdv2;
    }

    private hdt acl(int n, int n2) {
        hdt hdt2 = (hdt)this.MessageDelegator.aap(12061, this.GUID, net.boyy);
        hdt2.goe = n;
        hdt2.aikx = n2;
        return hdt2;
    }

    public ahv evm() {
        return this.mjj;
    }

    private bre aoo(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        for (bre bre2 : this.mjl.values()) {
            if (!bre2.aop(sFGUID)) continue;
            return bre2;
        }
        return null;
    }

    private void aaj(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = this.aah(sFChatConstants$ChatNotificationType, nlgArray);
        Set set2 = ner.rzl();
        for (bre bre2 : this.mjl.values()) {
            set2.addAll(bre2.evt());
        }
        this.aaa(euj2, set2);
    }

    private void aaa(bre bre2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = this.aah(sFChatConstants$ChatNotificationType, nlgArray);
        this.aaa(euj2, bre2.evt());
    }

    private void aab(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = this.aah(sFChatConstants$ChatNotificationType, nlgArray);
        euj2.bfa(sFGUID);
        this.MessageDelegator.abd(euj2);
    }

    private euj aah(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, null);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray.length == 1 && nlgArray[0] == null ? null : nlgArray;
        return euj2;
    }

    private void aaa(euj euj2, Set set2) {
        for (SFGUID sFGUID : set2) {
            euj euj3 = (euj)euj2.clone();
            euj3.bfa(sFGUID);
            this.MessageDelegator.abd(euj3);
        }
    }

    private Set evn() {
        Set set2 = ner.rzl();
        for (bre bre2 : this.mjl.values()) {
            if (bre2.evu()) continue;
            set2.add(bre2);
        }
        return set2;
    }

    @Override
    public void aha(int n) {
        if (n == 0) {
            if (this.mil != SFDuelStatus.COUNTING_DOWN || this.mjp == null) {
                return;
            }
            this.axj(this.mim - 1);
            if (this.mim == 1) {
                this.epr(2);
            }
            if (this.mim == 0) {
                this.mjp.stop();
                this.mjp = null;
                if (this.bbhb.containsKey(2)) {
                    this.bbun = true;
                    return;
                }
                this.evf();
            }
        }
    }

    private void axj(int n) {
        this.mim = n;
        hdu hdu2 = (hdu)this.MessageDelegator.aap(12060, this.GUID, net.boyy);
        hdu2.gre = n;
        hdu2.aikx = 2;
        this.MessageDelegator.abd(hdu2);
    }

    private void aab(SFDuelStatus sFDuelStatus) {
        nhv.acv(mji, String.format("Transitioning from status %s to %s", this.mil.name(), sFDuelStatus.name()));
        this.mil = sFDuelStatus;
        hdu hdu2 = (hdu)this.MessageDelegator.aap(12060, this.GUID, net.boyy);
        hdu2.gog = sFDuelStatus.ordinal();
        hdu2.aikx = 1;
        this.MessageDelegator.abd(hdu2);
    }

    public SFDuelStatus evo() {
        return this.mil;
    }

    private boolean evp() {
        for (bre bre2 : this.evn()) {
            if (!bre2.isEmpty()) continue;
            return false;
        }
        return true;
    }
}

