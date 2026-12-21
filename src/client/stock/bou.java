// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bou
extends cgf {
    private boolean lqx = false;
    private boolean lvv = false;
    private bnl lje = null;
    private bow lqz = null;
    private Set lra = null;
    private Set lrb = null;
    private Set lvw = null;
    private bop lvx = null;
    private boq lvy = null;
    private ffy lvz = null;
    private Set lwa = null;
    private Queue lwb = null;

    public bou(bnl bnl2, bow bow2) {
        this.lje = bnl2;
        this.lqz = bow2;
    }

    public boolean ekp() {
        return this.lqx;
    }

    public boolean amq(SFGUID sFGUID) {
        return this.lqz.amp(sFGUID);
    }

    public int ace(int n, int n2) {
        return this.lqz.ace(n, n2);
    }

    public void aal(SFGUID sFGUID, boolean bl) {
        this.lqz.aal(sFGUID, bl);
    }

    public void aam(SFGUID sFGUID, boolean bl) {
        this.lqz.aam(sFGUID, bl);
    }

    public void aan(SFGUID sFGUID, boolean bl) {
        this.lqz.aan(sFGUID, bl);
    }

    public void aao(SFGUID sFGUID, boolean bl) {
        this.lqz.aad(sFGUID, bl ? SFClanConquestConfig.emj() : SFClanConquestConfig.emi());
    }

    public boolean ekq() {
        return this.lra != null && !this.lra.isEmpty();
    }

    public int ekr() {
        return this.ekq() ? this.lra.size() : 0;
    }

    public boolean amp(SFGUID sFGUID) {
        if (!this.ekq()) {
            return false;
        }
        for (bop bop2 : this.lra) {
            if (!bop2.eik().isActivePhase() || bop2.amy(sFGUID) == null) continue;
            return true;
        }
        return false;
    }

    public boolean amr(SFGUID sFGUID) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "isCityInChallenge", "No challenges are active!");
            return false;
        }
        for (bop bop2 : this.lra) {
            if (!bop2.bod().equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    public bon[] ams(SFGUID sFGUID) {
        if (!this.ekq()) {
            return new bon[0];
        }
        if (sFGUID != null) {
            if (!this.amr(sFGUID)) {
                return new bon[0];
            }
            for (bop bop2 : this.lra) {
                if (!bop2.bod().equals(sFGUID)) continue;
                return new bon[]{bop2.ejb()};
            }
            return new bon[0];
        }
        bon[] bonArray = new bon[this.lra.size()];
        int n = 0;
        for (bop bop3 : this.lra) {
            bonArray[n++] = bop3.ejb();
        }
        return bonArray;
    }

    public void aaa(bnv bnv2) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyPlayerOnlineStatusChange", "Notification received, but no challenges are active!");
            return;
        }
        for (bop bop2 : this.lra) {
            bop2.aaa(bnv2);
        }
    }

    public void aab(bnv bnv2) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyPlayerLeftClan", "Notification received, but no challenges are active!");
            return;
        }
        for (bop bop2 : this.lra) {
            bop2.aab(bnv2);
        }
    }

    public void aae(bnv bnv2) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyPlayerJoinedClan", "Notification received, but no challenges are active!");
            return;
        }
        for (bop bop2 : this.lra) {
            bop2.aae(bnv2);
        }
    }

    public void amn(SFGUID sFGUID) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyPeaceTreatyNegotiated", "Notification received, but no challenges are active!");
            return;
        }
        for (bop bop2 : this.lra) {
            if (bop2.amy(sFGUID) == null) continue;
            bop2.amn(sFGUID);
        }
    }

    public void ehj() {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyClanEmpty", "Notification received, but no challenges are active!");
            return;
        }
        for (bop bop2 : this.lra) {
            bop2.ehj();
        }
    }

    public void akx(SFGUID sFGUID) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyCityWon", "Notification received, but no challenges are active!");
            return;
        }
        for (bop bop2 : this.lra) {
            bop2.akx(sFGUID);
        }
    }

    public void amt(SFGUID sFGUID) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyAbortRequested", "Notification received, but no challenges are active!");
            return;
        }
        if (sFGUID != null) {
            for (bop bop2 : this.lra) {
                if (!bop2.bod().equals(sFGUID)) continue;
                bop2.ejf();
            }
        } else {
            for (bop bop3 : this.lra) {
                bop3.ejf();
            }
        }
    }

    public boolean aaa(SFGUID sFGUID, int n, boolean bl) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "manageGUIMonitor", "GUI monitor management request received, but no challenges are active!");
            return false;
        }
        boolean bl2 = false;
        if (sFGUID != null) {
            for (bop bop2 : this.lra) {
                if (!bop2.bod().equals(sFGUID)) continue;
                bl2 = bop2.aah(n, bl);
            }
        } else {
            for (bop bop3 : this.lra) {
                bl2 |= bop3.aah(n, bl);
            }
        }
        return bl2;
    }

    public void eks() {
        if (!this.lqx) {
            this.epq();
        }
    }

    private void epq() {
        this.lqx = false;
        this.lvy = null;
        this.lvx = null;
        this.lvz = null;
        if (this.lwb == null || this.lwb.isEmpty()) {
            if (this.lvv) {
                return;
            }
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "checkForPendingClanChallengeRequests", "No pending requests waiting... handing over to attacker manager to check for pending attack challenge requests!");
            this.lvv = true;
            this.lqz.epw();
            this.lvv = false;
        } else {
            ffy ffy2 = (ffy)this.lwb.poll();
            this.lwa.remove(ffy2.kyc());
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "checkForPendingClanChallengeRequests", "Processing next pending request, " + this.lwb.size() + " remaining pending request(s)!");
            this.aab(ffy2);
        }
    }

    public boolean aao(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19973: {
                return this.aab((ffh)sFMessageBase);
            }
        }
        return false;
    }

    private boolean aab(ffh ffh2) {
        if (!this.ekq()) {
            return false;
        }
        for (bop bop2 : this.lra) {
            if (!bop2.bod().equals(ffh2.bod())) continue;
            return true;
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19997: {
                this.aab((ffy)sFMessageBase);
                break;
            }
            case 19996: {
                this.aaa((ffp)sFMessageBase);
                break;
            }
            case 19985: {
                this.aaa((ffj)sFMessageBase);
                break;
            }
            case 19973: {
                this.aaa((ffh)sFMessageBase);
                break;
            }
            case 19989: {
                this.aaa((fhj)sFMessageBase);
                break;
            }
            case 20015: {
                this.aaa((fff)sFMessageBase);
                break;
            }
            case 20027: {
                this.aaa((fgv)sFMessageBase);
                break;
            }
            case 20001: {
                this.aab((ffu)sFMessageBase);
                break;
            }
            default: {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "receiveMessage", "Unhandled message recieved! Message = " + sFMessageBase.toString());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(mbt mbt2) {
        bop bop2 = new bop(this.lje, this);
        bop2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(bop2);
        if (this.lrb == null) {
            this.lrb = ner.rzl();
        }
        this.lrb.add(bop2);
        bop2.aaa(mbt2);
        if (this.lvw != null) {
            Iterator iterator = this.lvw.iterator();
            while (iterator.hasNext()) {
                ffu ffu2 = (ffu)iterator.next();
                if (!ffu2.bod().equals(bop2.bod())) continue;
                iterator.remove();
                bop2.receiveMessage(ffu2);
            }
        }
    }

    public void aaa(bop bop2) {
        if (this.lrb != null) {
            this.lrb.remove(bop2);
        }
        if (this.lra == null) {
            this.lra = ner.rzl();
        }
        this.aac(bop2);
    }

    public void aab(bop bop2) {
        if (this.lrb != null) {
            this.lrb.remove(bop2);
        }
        this.MessageDelegator.aoi(bop2.getGUID());
        this.MessageDelegator.bel(bop2.getGUID());
    }

    public void aaa(mbu mbu2, int n) {
        if (!this.ekq()) {
            return;
        }
        int n2 = n;
        for (bop bop2 : this.lra) {
            mbu2.bjch[n2++] = bop2.ejc();
        }
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.ekq()) {
            Iterator iterator = this.lra.iterator();
            while (iterator.hasNext()) {
                bop bop2 = (bop)iterator.next();
                if (bop2.eik().isActivePhase()) {
                    bop2.doTick(sFGameTime);
                }
                if (bop2.eik() != SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED || bop2.eix()) continue;
                SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "doTick", "Active Challenge Ended... Challenge = " + bop2.toString());
                iterator.remove();
                if (this.lje != null && this.lje.eey() != null && bop2.bod() != null && this.lje.eey().alz(bop2.bod()) != null) {
                    this.lje.eey().alz(bop2.bod()).aif(false);
                }
                if (bop2.getGUID() == null) continue;
                this.MessageDelegator.aoi(bop2.getGUID());
                this.MessageDelegator.bel(bop2.getGUID());
            }
        }
    }

    private void aaa(ffy ffy2) {
        assert (this.lvx != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClanChallengeResponseMessage", "Sending response to " + String.valueOf(ffy2.aej()) + "... Result = Success!");
        fga fga2 = (fga)this.MessageDelegator.aap(19998, this.GUID, ffy2.aej());
        this.MessageDelegator.aab(ffy2, fga2);
        fga2.aba(this.lje.getGUID(), this.lje.awc());
        fga2.aml(this.lvx.getGUID());
        fga2.avj(this.lvx.eii());
        fga2.agl(this.lvx.eij());
        fga2.cmq(this.lvx.eoh());
        fga2.aas(this.lvx.eit(), this.lvx.eiu(), this.lvx.eol());
        fga2.cmr(this.lvx.eoi());
        fga2.awo(this.lje.efi());
        this.MessageDelegator.abd(fga2);
    }

    private void aaa(ffy ffy2, int n) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClanChallengeResponseMessage", "Sending response to " + String.valueOf(ffy2.aej()) + "... Result = Failure! Reason = " + n);
        fga fga2 = (fga)this.MessageDelegator.aap(19998, this.GUID, ffy2.aej());
        this.MessageDelegator.aab(ffy2, fga2);
        fga2.cmp(n);
        fga2.aba(this.lje.getGUID(), this.lje.awc());
        fga2.aml(net.boys);
        this.MessageDelegator.abd(fga2);
    }

    private void aaa(ffy ffy2, int n, double d) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClanChallengeResponseMessage", "Sending response to " + String.valueOf(ffy2.aej()) + "... Result = Failure! Reason = Too Soon! Wait Time = " + d);
        fga fga2 = (fga)this.MessageDelegator.aap(19998, this.GUID, ffy2.aej());
        this.MessageDelegator.aab(ffy2, fga2);
        fga2.cmp(n);
        fga2.agl(d);
        fga2.aba(this.lje.getGUID(), this.lje.awc());
        fga2.aml(net.boys);
        this.MessageDelegator.abd(fga2);
    }

    private void aab(fhj fhj2) {
        fhk fhk2 = (fhk)this.MessageDelegator.aap(19990, this.lje.getGUID(), fhj2.aej());
        this.MessageDelegator.aab(fhj2, fhk2);
        fhk2.ahko = false;
        this.MessageDelegator.abd(fhk2);
    }

    private void aaa(fff fff2, int n, double d) {
        assert (fff2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestAdjustTimerResponseMessage", "Sending response to " + String.valueOf(fff2.aej()) + "... Result = " + n);
        ffg ffg2 = (ffg)this.MessageDelegator.aap(20016, this.lje.getGUID(), fff2.aej());
        this.MessageDelegator.aab(fff2, ffg2);
        ffg2.cib(n);
        ffg2.agi(d);
        this.MessageDelegator.abd(ffg2);
    }

    private void aab(ffy ffy2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Clan-challenge request received from " + String.valueOf(ffy2.aej()));
        if (this.lje.eca()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Clan is Invulnerable");
            this.aaa(ffy2, 12);
            this.epq();
            return;
        }
        if (this.lqz.ekp()) {
            if (this.lwa == null) {
                this.lwa = ner.rzl();
            }
            if (this.lwb == null) {
                this.lwb = ner.rzo();
            }
            if (!this.lwa.contains(ffy2.kyc())) {
                this.lwa.add(ffy2.kyc());
                this.lwb.offer(ffy2);
                SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Clan-challenge request, from " + String.valueOf(ffy2.kyc()) + " queued... " + this.lwb.size() + " pending request(s) waiting!");
            } else {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Duplicate clan-challenge request received, from " + String.valueOf(ffy2.kyc()) + "... Ignoring it!");
            }
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Check #1 Passed... Continuing...");
        if (!this.lje.efe().aob(ffy2.kya())) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Not at war with challenging clan (Check #2)!");
            this.aaa(ffy2, 1);
            this.epq();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Check #2 Passed... Continuing...");
        if (!this.lje.eey().akw(ffy2.kxp())) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Clan does not own the challenged city (Check #3)!");
            this.aaa(ffy2, 2);
            this.epq();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Check #3 Passed... Continuing...");
        if (this.lqz.eqc() && !SFClanConquestConfig.emv()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Clan already in active attack challenge (Check #4a)... Cannot counter-challenge!");
            this.aaa(ffy2, 3);
            this.epq();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Check #4 Passed... Continuing...");
        if (this.ekq()) {
            if (this.lra.size() >= SFClanConquestConfig.emp()) {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Too many active challenges (Check #5a)! Active Challenges = " + this.lra.size());
                this.aaa(ffy2, 4);
                this.epq();
                return;
            }
            for (bop bop2 : this.lra) {
                if (!bop2.bod().equals(ffy2.kxp())) continue;
                if (bop2.amy(ffy2.kya()) != null) {
                    SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Clan is already a part of the active challenge for this city (Check #5b1)!");
                    this.aaa(ffy2, 5);
                    this.epq();
                    return;
                }
                if (bop2.eoh() >= SFClanConquestConfig.emr()) {
                    SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Maximum number of attakers already challenging for this city (Check #5b2)! Attackers = " + bop2.eoh());
                    this.aaa(ffy2, 6);
                    this.epq();
                    return;
                }
                if (!bop2.eik().canAttackerJoin(ffy2.kyk(), bop2.eog())) {
                    SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Attacker cannot join challenge in the current phase (Check #5b3)! Current Phase = " + String.valueOf((Object)bop2.eik()));
                    this.aaa(ffy2, 7);
                    this.epq();
                    return;
                }
                if (bop2.ana(ffy2.kya())) {
                    SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Attacker has previously been removed from this challenge, they cannot rejoin (Check #5b4)!");
                    this.aaa(ffy2, 10);
                    this.epq();
                    return;
                }
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "All required checks passed!... Including attacker in an existing challenge!");
                this.lqx = true;
                this.lvx = bop2;
                this.lvy = new boq(ffy2);
                this.lvz = ffy2;
                this.aaa(ffy2);
                return;
            }
            if (this.lra.size() >= SFClanConquestConfig.emq()) {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Too many cities being challenged (Check #5c)! Cities Being Challenged = " + this.lra.size());
                this.aaa(ffy2, 8);
                this.epq();
                return;
            }
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Check #5 Passed... Continuing...");
        if (this.lqz.eqa() > 0.0) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Too soon after another challenge was accepted to accept another being issued (Check #6)!");
            this.aaa(ffy2, 9, this.lqz.eqa());
            this.epq();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Check #6 Passed... Continuing...");
        if (this.lqz.anh(ffy2.kxp()) > 0.0) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "City is still in grace-period and cannot be challenged at this time (Check #7)!");
            this.aaa(ffy2, 11, this.lqz.anh(ffy2.kxp()));
            this.epq();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Check #7 Passed... Continuing...");
        this.lqx = true;
        this.lvx = new bop(this.lje, this);
        this.lvx.aad(this.lje.eey().alz(ffy2.kxp()));
        this.lvx.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lvx);
        this.lvy = new boq(ffy2);
        this.lvz = ffy2;
        this.lje.efe().aoe(ffy2.kya());
        this.aaa(ffy2);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "All checks passed!... Sending response and awaiting acknowledgement...");
    }

    private void aaa(ffp ffp2) {
        assert (this.lqx);
        assert (this.lvx != null);
        assert (this.lvy != null);
        assert (this.lvz != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeAcknowledgedMessage", "Acknowlegement recieved from " + String.valueOf(ffp2.aej()) + "... Challenge Accepted = " + ffp2.kxh());
        if (ffp2.kxh()) {
            this.lvy.avk(ffp2.kxi());
            this.lvy.and(ffp2.eoy());
            this.lvy.avr(ffp2.eoj());
            this.lvx.aaa(this.lvy);
            if (this.lvx.eik() == SFClanConquestConfig$SFClanConquestChallengePhase.INACTIVE) {
                SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeAcknowledgedMessage", "Starting new active challenge!");
                if (this.lra == null) {
                    this.lra = ner.rzl();
                }
                this.lvx.avi((int)this.lje.efr());
                this.aac(this.lvx);
                if (!this.lvx.eom()) {
                    SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeAcknowledgedMessage", "Challenge Failed to Start!!!!!");
                    assert (false);
                }
                this.lje.efs();
                this.lqz.eqb();
            }
            this.lvx.eov();
        } else if (this.lvx.eoh() == 0) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeAcknowledgedMessage", "Releasing challenge, as no attackers exist!");
            this.MessageDelegator.aoi(this.lvx.getGUID());
            this.MessageDelegator.bel(this.lvx.getGUID());
        }
        if (this.lje.efe() != null) {
            this.lje.efe().eru();
            this.epq();
        }
    }

    private void aac(bop bop2) {
        this.lje.eey().alz(bop2.bod()).aif(true);
        this.lra.add(bop2);
    }

    private void aaa(ffj ffj2) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestCityStructureDestructionSensorResponseMessage", "Response message received, but no challenges are active! Message = " + String.valueOf(ffj2));
            return;
        }
        for (bop bop2 : this.lra) {
            if (!bop2.bod().equals(ffj2.aej())) continue;
            bop2.receiveMessage(ffj2);
        }
    }

    private void aaa(ffh ffh2) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestBindStoneDeadMessage", "Message received, but no challenges are active! Message = " + String.valueOf(ffh2));
            return;
        }
        for (bop bop2 : this.lra) {
            if (!bop2.bod().equals(ffh2.bod())) continue;
            bop2.eon();
        }
    }

    private void aaa(fhj fhj2) {
        if (!this.ekq()) {
            this.aab(fhj2);
            return;
        }
        for (bop bop2 : this.lra) {
            bop2.receiveMessage(fhj2);
        }
    }

    private void aaa(fff fff2) {
        if (!this.ekq()) {
            this.aaa(fff2, 1, 0.0);
            return;
        }
        for (bop bop2 : this.lra) {
            if (!bop2.bod().equals(fff2.bod())) continue;
            bnv bnv2 = null;
            if (fff2.kxf() != null) {
                bnv2 = this.lje.aks(fff2.kxf());
                if (bnv2 == null) {
                    this.aaa(fff2, 2, 0.0);
                    return;
                }
                if (!bnv2.ayk().contains((Object)SFClanRole.WARFARE_SPECIALIST)) {
                    this.aaa(fff2, 3, 0.0);
                    return;
                }
                if (!this.lqz.eqe()) {
                    this.aaa(fff2, 5, this.lqz.emm());
                    return;
                }
                this.lqz.eqf();
            }
            if (bop2.aaa(fff2.kxe(), bnv2)) {
                this.aaa(fff2, 6, 0.0);
            } else {
                this.aaa(fff2, 4, 0.0);
            }
            return;
        }
        this.aaa(fff2, 1, 0.0);
    }

    private void aaa(fgv fgv2) {
        if (this.ekq()) {
            for (bop bop2 : this.lra) {
                bop2.aai(fgv2.axt(), fgv2.eyp());
            }
        }
    }

    private void aab(ffu ffu2) {
        bop bop2 = null;
        if (this.lrb != null) {
            for (bop bop3 : this.lrb) {
                if (!bop3.bod().equals(ffu2.bod())) continue;
                bop2 = bop3;
            }
        }
        if (bop2 == null) {
            if (this.lvw == null) {
                this.lvw = ner.rzl();
            }
            this.lvw.add(ffu2);
        } else {
            bop2.receiveMessage(ffu2);
        }
    }

    @Override
    public String toString() {
        String string = "Clan = " + this.lje.awc() + " " + String.valueOf(this.lje.getGUID());
        String string2 = "Active Challenges = " + (this.ekq() ? "0" : Integer.toString(this.lra.size()));
        return this.getClass().getSimpleName() + " :: " + string + " : " + string2;
    }
}

