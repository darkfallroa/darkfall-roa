// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.duel.SFDuelMemberStatus;
import spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class aiu
extends cgf
implements cgj {
    private final ret ciee = new ret();
    private int cief;
    private boolean cieg;
    private int cieh;
    private boolean cifw;
    private int cifx;
    private final Map cify = ner.rzk();
    private final Map cifz = ner.rzk();
    private final Set ciga = ner.rzl();
    private boolean cigb = false;
    public static final String dxf = aiu.class.getSimpleName();
    private final aiq dxg;
    private SFGUID dxh;
    private boolean dxi = false;
    private boolean cjac = false;
    private boolean cigc = false;
    private static final double cigd = 60.0;
    private SFGUID cige;
    private double cigf;
    private final Set dxj = ner.rzl();
    private final Set dxk = ner.rzl();
    private SFDuelMemberStatus dxl = SFDuelMemberStatus.NONE;
    private final Map dxn = ner.rzk();

    private double pni() {
        return this.MessageDelegator.fcs().TotalTime;
    }

    public boolean wjz() {
        if (this.cigc) {
            return false;
        }
        if (this.cjac) {
            return true;
        }
        if (this.dxh == null) {
            return false;
        }
        if (this.dxl == SFDuelMemberStatus.READY) {
            return true;
        }
        return this.ciee.adk(this.dxh, this.cief) && !this.ciee.cyn() && this.ciee.bul(this.dxg.getGUID());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        boolean bl;
        if (this.cieg && !this.ciee.alv(sFGameTime.TotalTime)) {
            this.wkc();
        }
        if (((bl = this.wjz()) || this.cigb) && this.dxg.vin() != null) {
            this.dxg.vin().bxe(!bl);
        }
        this.cigb = bl;
        Iterator iterator = this.cifz.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = iterator.next();
            if (!((Double)entry.getValue() <= sFGameTime.TotalTime)) continue;
            this.cify.remove(entry.getKey());
            iterator.remove();
        }
    }

    public boolean wka() {
        return !this.cjac && this.ciee.alu(this.pni());
    }

    public boolean wkb() {
        return this.cieg && this.ciee.alv(this.pni());
    }

    private void bbd(boolean bl) {
        if (this.dxg.axi() == null) {
            return;
        }
        SFGUID sFGUID = net.aal(this.dxg.aek(), this.dxg.axt(), this.dxg.getGUID().getObjectSpaceGUID());
        fkp fkp2 = (fkp)this.MessageDelegator.aap(33299, this.dxg.getGUID(), sFGUID);
        fkp2.zie = 6;
        fkp2.cief = ++this.cieh;
        fkp2.gog = bl ? 1 : 0;
        this.MessageDelegator.abd(fkp2);
    }

    private void wkc() {
        if (!this.cieg) {
            return;
        }
        this.cieg = false;
        this.bbd(false);
        if (this.dxg.axi() != null && this.dxg.axi().gwi()) {
            this.dxg.axi().hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_GETTING_UP);
        }
    }

    public boolean aal(azz azz2) {
        boolean bl;
        if (this.cjac || azz2.cip() == null) {
            return false;
        }
        azk azk2 = azz2.afom;
        if (!(azk2 == null || azk2.vnn() || azk2.cief <= 0 || !azk2.bug(this.dxg.getGUID()) || this.ciee.adk(azk2.hft, azk2.cief) && this.ciee.isActive())) {
            return true;
        }
        if (!(this.ciee.isActive() || this.wka() || azk2 == null || azk2.cief <= 0 || azk2.bug(this.dxg.getGUID()))) {
            return false;
        }
        SFGUID sFGUID = net.bmt(azz2.cip());
        boolean bl2 = this.ciee.aaa(sFGUID, azz2.afom, bl = bsb.aya(azz2.cit()), this.pni());
        if (bl2 && bl && this.ciee.isActive() && this.ciee.bul(sFGUID) && (azk2 == null || azk2.cief == 0) && this.ciga.add(sFGUID)) {
            nhv.acz(dxf, "Blocked participant damage without round metadata: " + String.valueOf(sFGUID) + " -> " + String.valueOf(this.dxg.getGUID()) + ", duel=" + String.valueOf(this.dxh) + ", round=" + this.cief);
        }
        return bl2;
    }

    public float aaa(azz azz2, float f, float f2) {
        if (f2 >= 0.0f || this.cjac || azz2.cip() == null) {
            return f2;
        }
        if (this.aal(azz2)) {
            return 0.0f;
        }
        SFGUID sFGUID = net.bmt(azz2.cip());
        if (!this.ciee.aaa(sFGUID, azz2.afom)) {
            this.wkc();
            return f2;
        }
        if (f + f2 <= 0.0f) {
            this.acd(sFGUID, false);
            return ret.acj(f, f2);
        }
        return f2;
    }

    private void acd(SFGUID sFGUID, boolean bl) {
        if (!this.ciee.alt(this.pni())) {
            return;
        }
        nhv.acw(dxf, "Knockout: " + String.valueOf(this.dxg.getGUID()) + ", duel=" + String.valueOf(this.dxh) + ", round=" + this.cief);
        this.dxl = SFDuelMemberStatus.KNOCKED_OUT;
        if (this.dxg.axi() != null && this.dxg.axi().gwi()) {
            this.dxg.axi().had().itl();
            this.cieg = true;
            this.bbd(true);
            this.dxg.axi().hah().aaa(SFObjectStateConstants$EventTypes.EVENT_OBJECT_SITTING_DOWN);
        }
        this.ace(sFGUID, bl);
    }

    private void ace(SFGUID sFGUID, boolean bl) {
        if (this.dxh == null || this.cjac) {
            return;
        }
        fkn fkn2 = (fkn)this.MessageDelegator.aap(33293, this.dxg.getGUID(), this.dxh);
        fkn2.cief = this.cief;
        fkn2.ahoj = sFGUID;
        fkn2.ahok = bl;
        fkn2.avf(true);
        this.MessageDelegator.abd(fkn2);
    }

    public void wkd() {
        this.wkc();
        if (this.dxl == SFDuelMemberStatus.FIGHTING && !this.cjac) {
            this.dxl = SFDuelMemberStatus.KNOCKED_OUT;
            this.ace(null, false);
        }
        this.ciee.fdo();
        this.ciee.wnd();
    }

    private void wke() {
        this.dxh = null;
        this.dxl = SFDuelMemberStatus.NONE;
        this.dxi = false;
        this.cifw = false;
        this.cief = 0;
        this.ciee.fdo();
    }

    private String abk(int n, SFGUID sFGUID) {
        return sFGUID.toString() + ":" + n;
    }

    public void aam(azz azz2) {
        boolean bl;
        SFGUID sFGUID;
        azk azk2 = azz2.afom;
        if (azz2.cip() == null) {
            return;
        }
        SFGUID sFGUID2 = net.bmt(azz2.cip());
        String string = this.abk(azz2.ciu(), sFGUID2);
        SFGUID sFGUID3 = sFGUID = this.cige != null && this.pni() < this.cigf ? this.cige : null;
        boolean bl2 = azk2 != null && (azk2.vnn() || azk.aaa(azk2, this.way(), sFGUID, this.dxg.isLawful() && !this.dxg.ayv())) ? true : (bl = false);
        if (azk2 == null || !bl && !this.ciee.aaa(sFGUID2, azk2)) {
            this.cify.remove(string);
            this.cifz.remove(string);
            return;
        }
        this.cify.put(string, azk2);
        this.cifz.put(string, this.pni() + 60.0);
    }

    public azk aaj(bse bse2) {
        if (bse2 == null || bse2.hjk == null) {
            return null;
        }
        return (azk)this.cify.get(this.abk(bse2.hjo, net.bmt(bse2.hjk)));
    }

    private void wkf() {
        if (!this.cigc || this.dxh == null) {
            return;
        }
        this.cige = this.dxh;
        this.cigf = this.pni() + 60.0;
    }

    public aiu(aiq aiq2) {
        this.dxg = aiq2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 33282: {
                this.aaa((fkb)sFMessageBase);
                break;
            }
            case 33284: {
                this.aaa((fkd)sFMessageBase);
                break;
            }
            case 33291: {
                this.aaa((fkm)sFMessageBase);
                break;
            }
            case 33296: {
                this.aaa((fkh)sFMessageBase);
                break;
            }
            case 33299: {
                this.aaa((fkp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fkp fkp2) {
        if (!fkp2.aej().equals(this.dxh)) {
            nhv.acz(dxf, "handleDuelMemberStatusChangedMessage() Received status change message from a duel we're not in. Sender: " + String.valueOf(fkp2.aej()) + ", current duel: " + String.valueOf(this.dxh));
            return;
        }
        if (fkp2.cief < this.cief) {
            return;
        }
        if (fkp2.zie == 5) {
            this.wke();
            return;
        }
        if (fkp2.zie == 1) {
            if (this.cifw || this.wka() || this.dxg.axi() == null || !this.dxg.axi().gwi()) {
                return;
            }
            if (fkp2.cief <= this.cief) {
                return;
            }
            this.cief = fkp2.cief;
            this.ciee.aaa(this.dxh, this.cief, fkp2.cmfa, this.dxg.getGUID());
            this.ciga.clear();
            fko fko2 = (fko)this.MessageDelegator.aap(33298, this.dxg.getGUID(), this.dxh);
            fko2.cief = this.cief;
            fko2.cqtq = true;
            fko2.avf(true);
            this.MessageDelegator.abd(fko2);
            return;
        }
        if (fkp2.zie == 4) {
            if (fkp2.cief == this.cief) {
                this.ciee.buj(fkp2.cqtz);
            }
            return;
        }
        if (fkp2.zie == 7) {
            if (fkp2.cief == this.cief) {
                this.ciee.buk(fkp2.cqtz);
            }
            return;
        }
        if (fkp2.zie == 2 || fkp2.zie == 3) {
            this.cief = fkp2.cief;
            this.ciee.fdo();
            return;
        }
        if (fkp2.gog == SFDuelMemberStatus.FIGHTING.ordinal() && (!this.ciee.adk(this.dxh, fkp2.cief) || this.ciee.cyn() || this.cifw)) {
            return;
        }
        this.cief = fkp2.cief;
        this.dxl = SFDuelMemberStatus.fromOrdinal(fkp2.gog);
        if (this.dxl == SFDuelMemberStatus.FIGHTING) {
            this.ciee.bmb();
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        switch (gxy2.akci) {
            case 33297: {
                SFGUID sFGUID = gxy2.akcl;
                if (sFGUID == null || !sFGUID.equals(this.dxh)) break;
                this.wke();
                break;
            }
            case 33290: 
            case 33293: 
            case 33298: {
                if (gxy2.akcl == null || !gxy2.akcl.equals(this.dxh)) break;
                this.wke();
                break;
            }
            default: {
                nhv.acy(dxf, String.format("handleSystemMessageSendingErrorMessage() Failed to send message of type %d. Reason: %d" + gxy2.akci, gxy2.ahrv));
            }
        }
    }

    private void aaa(fkh fkh2) {
        if (this.dxg.getGUID().equals(fkh2.ahnu)) {
            this.aaa(fkh2.hqo(), fkh2.rqp, 9);
            return;
        }
        if (this.cigc) {
            this.aaa(fkh2.hqo(), fkh2.rqp, 5);
            return;
        }
        if (this.wkg()) {
            this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_NOT_ALLOWED_ON_TUTORIAL_ISLAND);
            this.aaa(fkh2.hqo(), fkh2.rqp, 5);
            return;
        }
        if (this.dxh != null) {
            this.aaa(fkh2.hqo(), fkh2.aej(), this.dxh.equals(fkh2.rqp) ? 4 : 3);
            return;
        }
        if (this.dxg.ado(fkh2.ahnu)) {
            this.aaa(fkh2.hqo(), fkh2.rqp, 10);
            return;
        }
        if (!this.dxg.awu()) {
            this.aaa(fkh2.hqo(), fkh2.rqp, 11);
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime + 15.0;
        String[] stringArray = SFConfirmationDialogConstants.mer;
        bko bko2 = new bko();
        nlg[] nlgArray = new nlg[]{new nly(fkh2.ahnt)};
        SFChatEntryConfig sFChatEntryConfig = bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITATION, SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITATION.ordinal());
        String string = (sFChatEntryConfig == null ? bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_INVITATION, -1, nlgArray) : bko2.aaa(sFChatEntryConfig, nlgArray)).fjh();
        SFGUID sFGUID = net.aal(net.nlu, this.dxg.axt(), this.dxg.getGUID().getObjectSpaceGUID());
        bpy bpy2 = new bpy(this.MessageDelegator.kbu(), d, string, stringArray);
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.dxg.getGUID(), sFGUID);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.dxn.put(bpy2.mew, fkh2);
    }

    private void aaa(int n, SFGUID sFGUID, int n2) {
        fki fki2 = (fki)this.MessageDelegator.aap(33297, this.dxg.getGUID(), sFGUID);
        fki2.blt(n);
        fki2.afpl = n2;
        fki2.edl = this.dxg.avw();
        fki2.edm = this.dxg.avy();
        this.MessageDelegator.abd(fki2);
    }

    public boolean adz(SFGUID sFGUID) {
        return this.dxn.containsKey(sFGUID);
    }

    public void aab(ffd ffd2) {
        fkh fkh2 = (fkh)this.dxn.remove(ffd2.ahcs.mfc);
        if (fkh2 == null) {
            return;
        }
        int n = fkh2.hqo();
        SFGUID sFGUID = fkh2.rqp;
        if (this.dxg.axi() == null || this.dxg.axi().hgs() == null) {
            this.aaa(n, sFGUID, 5);
            return;
        }
        if (!(ffd2.ahcs instanceof bqa)) {
            this.aaa(n, sFGUID, 6);
            return;
        }
        bqa bqa2 = (bqa)ffd2.ahcs;
        int n2 = bqa2.mfe;
        SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getDuelInviteButtonType(n2);
        switch (sFConfirmationDialogConstants$ButtonTypes) {
            case Accept: {
                if (sFGUID.equals(this.dxh)) {
                    this.aaa(n, sFGUID, 4);
                    return;
                }
                if (this.dxh != null) {
                    this.aaa(n, sFGUID, 3);
                    return;
                }
                this.dxh = sFGUID;
                fki fki2 = (fki)this.MessageDelegator.aap(33297, this.dxg.getGUID(), sFGUID);
                fki2.afpl = 1;
                fki2.miz = this.dxg.aek();
                fki2.edl = this.dxg.avw();
                fki2.edm = this.dxg.avy();
                fki2.mja = this.dxg.axt();
                fki2.mjb = this.dxg.axu();
                fki2.mjc = this.dxg.axw();
                fki2.avf(true);
                fki2.blt(fkh2.hqo());
                this.MessageDelegator.abd(fki2);
                Iterator iterator = this.dxn.entrySet().iterator();
                while (iterator.hasNext()) {
                    Map.Entry entry = iterator.next();
                    fkh fkh3 = (fkh)entry.getValue();
                    this.aaa(fkh3.hqo(), fkh3.rqp, 7);
                    iterator.remove();
                }
                break;
            }
            case Ignore: {
                this.dxg.aab(fkh2.ahnu, fkh2.ahnt, false);
                this.aaa(fkh2.hqo(), sFGUID, 8);
                break;
            }
            case Decline: {
                this.aaa(fkh2.hqo(), sFGUID, 2);
            }
        }
    }

    private void aaa(fkb fkb2) {
        if (this.cjac && (fkb2.abac == 0 || fkb2.abac == 2 || fkb2.abac == 3)) {
            this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_ALREADY_IN_DUEL);
            return;
        }
        switch (fkb2.abac) {
            case 0: {
                this.bcc();
                break;
            }
            case 1: {
                this.bcd();
                break;
            }
            case 2: {
                this.bcg();
                if (this.dxh == null) {
                    this.dxj.add(fkb2);
                    break;
                }
                this.aab(fkb2);
                break;
            }
            case 3: {
                this.aac(fkb2);
                break;
            }
            case 4: {
                this.adj(true);
                break;
            }
            case 5: {
                this.adj(false);
                break;
            }
            case 6: {
                this.bcb();
                break;
            }
            default: {
                nhv.acz(dxf, "handleDuelClientRequestMessage() Unhandled requestType " + fkb2.abac);
            }
        }
    }

    private void bcb() {
        if (this.dxh == null || this.cjac || this.dxl != SFDuelMemberStatus.FIGHTING) {
            return;
        }
        this.acd(this.dxg.getGUID(), true);
    }

    private void adj(boolean bl) {
        if (this.dxh == null || this.cifw || this.cjac || bl && (this.wka() || this.dxg.axi() == null || !this.dxg.axi().gwi())) {
            return;
        }
        fko fko2 = (fko)this.MessageDelegator.aap(33298, this.dxg.getGUID(), this.dxh);
        fko2.gog = bl ? SFDuelMemberStatus.READY.ordinal() : SFDuelMemberStatus.NOT_READY.ordinal();
        fko2.cief = this.cief;
        fko2.avf(true);
        this.MessageDelegator.abd(fko2);
    }

    private boolean wkg() {
        if (this.dxg.axi() == null || this.dxg.axi().gdz() == null) {
            return false;
        }
        SFVector3 sFVector3 = this.dxg.axi().gdz().gaw();
        String string = sFVector3 != null ? SFDarkfallConfig.ajj(sFVector3) : null;
        return string != null && SFDarkfallConstants.ayl(string);
    }

    private void bcc() {
        if (this.dxh != null) {
            this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_ALREADY_IN_DUEL);
            return;
        }
        if (this.dxi) {
            this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_ALREADY_CREATING);
            return;
        }
        if (this.wkg()) {
            this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_NOT_ALLOWED_ON_TUTORIAL_ISLAND);
            return;
        }
        this.dxi = true;
        fkc fkc2 = (fkc)this.MessageDelegator.aap(33283, this.dxg.getGUID(), net.bpgv);
        fkc2.hfu = this.dxg.getGUID();
        fkc2.miz = this.dxg.aek();
        fkc2.edl = this.dxg.avw();
        fkc2.edm = this.dxg.avy();
        fkc2.mjb = this.dxg.axu();
        fkc2.mjc = this.dxg.axw();
        fkc2.mja = this.dxg.axt();
        this.MessageDelegator.abd(fkc2);
    }

    private void aaa(fkd fkd2) {
        if (!this.dxi) {
            nhv.acz(dxf, "handleDuelCreateResponseMessage: Was not expecting this message");
            return;
        }
        if (fkd2.hft == null) {
            return;
        }
        this.dxi = false;
        if (this.cjac) {
            this.dxj.clear();
            this.dxk.clear();
            this.btv(fkd2.hft);
            return;
        }
        this.dxh = fkd2.hft;
        for (Cloneable cloneable : this.dxj) {
            this.aab((fkb)cloneable);
        }
        this.dxj.clear();
        for (Cloneable cloneable : this.dxk) {
            this.aeb((SFGUID)cloneable);
        }
        this.dxk.clear();
    }

    private void bcd() {
        if (this.dxh == null) {
            return;
        }
        this.bcf();
    }

    public void bce() {
        if (!this.dxg.awu()) {
            this.wkc();
            this.cify.clear();
            this.cifz.clear();
        }
        this.dxn.clear();
        this.dxk.clear();
        if (this.cjac) {
            if (!this.dxg.awu()) {
                this.waf();
                this.vne();
            }
            return;
        }
        if (this.dxh == null) {
            return;
        }
        if (this.dxg.awu()) {
            return;
        }
        this.dxi = false;
        this.bcf();
    }

    private void bcf() {
        if (this.cifw || this.cjac) {
            return;
        }
        this.cifw = true;
        this.dxl = SFDuelMemberStatus.NONE;
        this.ciee.fdo();
        this.btv(this.dxh);
    }

    private void btv(SFGUID sFGUID) {
        fkl fkl2 = (fkl)this.MessageDelegator.aap(33290, this.dxg.getGUID(), net.bpgv);
        fkl2.aal(this.dxg.getGUID());
        fkl2.bfa(sFGUID);
        fkl2.blt(++this.cifx);
        fkl2.avf(true);
        this.MessageDelegator.abd(fkl2);
    }

    private void aab(fkb fkb2) {
        if (fkb2.edl == null || fkb2.edm == null) {
            nhv.acz(dxf, "handleDuelInviteByNameClientRequest(): Missing first or last name. Received: " + fkb2.edl + " " + fkb2.edm);
            return;
        }
        fkf fkf2 = (fkf)this.MessageDelegator.aap(33294, this.dxg.getGUID(), this.dxh);
        fkf2.edl = fkb2.edl;
        fkf2.edm = fkb2.edm;
        this.MessageDelegator.abd(fkf2);
    }

    private void aaa(fkm fkm2) {
        if (this.dxh == null || !this.dxh.equals(fkm2.aej())) {
            return;
        }
        if (!this.cifw || fkm2.hqo() != this.cifx) {
            return;
        }
        switch (fkm2.afpl) {
            case 0: {
                nhv.acz(dxf, "handleDuelLeaveResponseMessage() Attempted to leave duel, but wasn't in one");
                this.wke();
                break;
            }
            case 1: {
                this.wke();
                break;
            }
            default: {
                nhv.acz(dxf, "handleDuelLeaveResponseMessage() Unhandled result type: " + fkm2.afpl);
            }
        }
    }

    private void aac(fkb fkb2) {
        if (this.dxh == null) {
            return;
        }
        fkj fkj2 = (fkj)this.MessageDelegator.aap(33281, this.dxg.getGUID(), this.dxh);
        fkj2.gof = fkb2.gof;
        this.MessageDelegator.abd(fkj2);
    }

    public azk bbf() {
        azk azk2 = new azk(this.dxl.ordinal(), this.dxh, this.dxg.getGUID());
        int n = azk2.cief = !this.cjac && this.ciee.isActive() ? this.cief : 0;
        if (!this.cjac && this.dxh != null && this.ciee.isActive()) {
            azk2.cmfa = this.ciee.wnf();
        }
        return azk2;
    }

    public void brf(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        if (this.dxh != null && !this.cjac) {
            this.bcf();
        }
        this.wkc();
        this.ciee.fdo();
        this.cief = 0;
        this.cifw = false;
        this.wkf();
        this.dxh = sFGUID;
        this.dxl = SFDuelMemberStatus.FIGHTING;
        this.cjac = true;
        this.cigc = false;
    }

    public void vne() {
        if (!this.cjac || this.cigc) {
            return;
        }
        this.dxh = null;
        this.dxl = SFDuelMemberStatus.NONE;
        this.cjac = false;
    }

    public boolean vnf() {
        return this.cjac && !this.cigc;
    }

    public boolean wac() {
        return this.dxh != null || this.cjac;
    }

    public boolean btu(SFGUID sFGUID) {
        if (!azk.buh(sFGUID)) {
            return false;
        }
        if (this.cjac && !this.cigc) {
            return false;
        }
        if (this.cigc && sFGUID.equals(this.dxh)) {
            return true;
        }
        if (this.dxh != null && !this.cjac) {
            this.bcf();
        }
        this.wkc();
        this.ciee.fdo();
        this.cief = 0;
        this.cifw = false;
        this.wkf();
        this.dxh = sFGUID;
        this.dxl = SFDuelMemberStatus.FIGHTING;
        this.cjac = true;
        this.cigc = true;
        return true;
    }

    public void waf() {
        if (!this.cigc) {
            return;
        }
        this.wkf();
        this.dxh = null;
        this.dxl = SFDuelMemberStatus.NONE;
        this.cjac = false;
        this.cigc = false;
    }

    public boolean wkh() {
        return this.cigc;
    }

    public SFGUID way() {
        return this.cigc ? this.dxh : null;
    }

    public void aea(SFGUID sFGUID) {
        if (this.cjac) {
            this.dxg.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_DUEL_ALREADY_IN_DUEL);
            return;
        }
        this.bcg();
        if (this.dxh == null) {
            this.dxk.add(sFGUID);
        } else {
            this.aeb(sFGUID);
        }
    }

    private void aeb(SFGUID sFGUID) {
        fkg fkg2 = (fkg)this.MessageDelegator.aap(33295, this.dxg.getGUID(), this.dxh);
        fkg2.hfu = sFGUID;
        this.MessageDelegator.abd(fkg2);
    }

    private void bcg() {
        if (this.dxh != null) {
            return;
        }
        if (this.dxi) {
            return;
        }
        this.bcc();
        this.dxk.clear();
        this.dxj.clear();
    }
}

