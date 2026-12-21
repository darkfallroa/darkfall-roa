// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestOperationsResult;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bol
extends cgf {
    private double lps = -1.7976931348623157E308;
    private boolean lqx = false;
    private boolean lqy = false;
    private bnl lje = null;
    private bow lqz = null;
    private Set lra = null;
    private Set lrb = null;
    private boi lrc = null;
    private fgo lrd = null;
    private fga lre = null;
    private Set lrf = null;
    private Queue lrg = null;
    private Map lrh = null;
    private Map lri = null;
    private Set lrj = null;
    private int lpa = 0;
    private int lrk = 0;
    private int lrl = 0;
    private int lrm = 0;
    private int lrn = 0;
    private int lro = 0;
    private int lrp = 0;
    private SFVector3[] lrq = null;
    private float[] lrr = null;
    private SFGUID[] lrs = null;
    private boolean lrt = false;
    private static final double cdgx = 10.0;
    private static final int cdgy = 3211000;
    private static final int cdgz = 1000000;
    private boolean cdha = false;
    private double cdhb = 0.0;
    private int cdhc = -1;
    private int cdhd = 0;
    private static final double cdhe = 60.0;
    private double cdhf = 0.0;

    public bol(bnl bnl2, bow bow2) {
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
        for (boi boi2 : this.lra) {
            if (!boi2.eik().isActivePhase() || !boi2.eip().equals(sFGUID)) continue;
            return true;
        }
        return false;
    }

    public boolean eiw() {
        if (this.ekq()) {
            for (boi boi2 : this.lra) {
                if (!boi2.eiw()) continue;
                return true;
            }
        }
        return false;
    }

    public boolean amr(SFGUID sFGUID) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "isCityInChallenge", "No challenges are active!");
            return false;
        }
        for (boi boi2 : this.lra) {
            if (!boi2.bod().equals(sFGUID)) continue;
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
            for (boi boi2 : this.lra) {
                if (!boi2.bod().equals(sFGUID)) continue;
                return new bon[]{boi2.ejb()};
            }
            return new bon[0];
        }
        bon[] bonArray = new bon[this.lra.size()];
        int n = 0;
        for (boi boi3 : this.lra) {
            bonArray[n++] = boi3.ejb();
        }
        return bonArray;
    }

    public void aaa(bnv bnv2) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyPlayerOnlineStatusChange", "Notification received, but no challenges are active!");
            return;
        }
        for (boi boi2 : this.lra) {
            boi2.aaa(bnv2);
        }
    }

    public void aab(bnv bnv2) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyPlayerLeftClan", "Notification received, but no challenges are active!");
            return;
        }
        for (boi boi2 : this.lra) {
            boi2.aab(bnv2);
        }
    }

    public void aae(bnv bnv2) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyPlayerJoinedClan", "Notification received, but no challenges are active!");
            return;
        }
        for (boi boi2 : this.lra) {
            boi2.aae(bnv2);
        }
    }

    public void amn(SFGUID sFGUID) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyPeaceTreatyNegotiated", "Notification received, but no challenges are active!");
            return;
        }
        for (boi boi2 : this.lra) {
            if (!boi2.eip().equals(sFGUID)) continue;
            boi2.amn(sFGUID);
        }
    }

    public void ehj() {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyClanEmpty", "Notification received, but no challenges are active!");
            return;
        }
        for (boi boi2 : this.lra) {
            boi2.ehj();
        }
    }

    public void aky(SFGUID sFGUID) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyCityLost", "Notification received, but no challenges are active!");
            return;
        }
        if (this.lje.eey().eic() > 1) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyCityLost", "Clan still owns other cities, challenge continues!");
            return;
        }
        for (boi boi2 : this.lra) {
            boi2.eje();
        }
    }

    public void amt(SFGUID sFGUID) {
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "notifyAbortRequested", "Notification received, but no challenges are active!");
            return;
        }
        if (sFGUID != null) {
            for (boi boi2 : this.lra) {
                if (!boi2.bod().equals(sFGUID)) continue;
                boi2.ejf();
            }
        } else {
            for (boi boi3 : this.lra) {
                boi3.ejf();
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
            for (boi boi2 : this.lra) {
                if (!boi2.bod().equals(sFGUID)) continue;
                bl2 = boi2.aah(n, bl);
            }
        } else {
            for (boi boi3 : this.lra) {
                bl2 |= boi3.aah(n, bl);
            }
        }
        return bl2;
    }

    public void eks() {
        if (!this.lqx) {
            this.ekt();
        }
    }

    private void ekt() {
        this.lqx = false;
        this.lrc = null;
        this.lrd = null;
        this.cdha = false;
        this.cdhc = -1;
        if (this.lrg == null || this.lrg.isEmpty()) {
            if (this.lqy) {
                return;
            }
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "checkForPendingPlayerChallengeRequests", "No pending requests waiting... handing over to defender manager to check for pending defence challenge requests!");
            this.lqy = true;
            this.lqz.epx();
            this.lqy = false;
        } else {
            fgo fgo2 = (fgo)this.lrg.poll();
            this.lrf.remove(fgo2.aej());
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "checkForPendingPlayerChallengeRequests", "Processing next pending request, " + this.lrg.size() + " remaining pending request(s)!");
            this.aab(fgo2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 19969: {
                this.aab((fgo)sFMessageBase);
                break;
            }
            case 17416: {
                if (rov.aat((eon)sFMessageBase)) {
                    return;
                }
                if (this.acj(sFMessageBase)) {
                    this.aac((eon)sFMessageBase);
                    break;
                }
                this.aaa((eon)sFMessageBase);
                break;
            }
            case 18703: {
                this.aaa((ewm)sFMessageBase);
                break;
            }
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            case 19998: {
                this.aaa((fga)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 18180: {
                this.aaa((ffd)sFMessageBase);
                break;
            }
            case 19981: {
                this.aab((fhc)sFMessageBase);
                break;
            }
            case 19983: {
                this.aaa((fhf)sFMessageBase);
                break;
            }
            case 19973: {
                this.aaa((ffh)sFMessageBase);
                break;
            }
            case 17417: 
            case 17430: {
                this.aan(sFMessageBase);
                break;
            }
            case 18697: {
                this.aaa((ewd)sFMessageBase);
                break;
            }
            case 12550: {
                this.aaa((flz)sFMessageBase);
                break;
            }
            case 19989: {
                this.aaa((fhj)sFMessageBase);
                break;
            }
            case 20027: {
                this.aaa((fgv)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            case 17428: {
                this.aab((epg)sFMessageBase);
                break;
            }
            default: {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "receiveMessage", "Unhandled message recieved! Message = " + sFMessageBase.toString());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void aaa(mbt mbt2) {
        SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "restoreFromPersistence", "Restoring challenge from persistence... Challenge ID = " + mbt2.lnp + ", Challenged City = " + String.valueOf(mbt2.lms) + ", Defender Clan GUID = " + String.valueOf(mbt2.lof));
        boi boi2 = new boi(this.lje, this);
        boi2.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(boi2);
        if (this.lrb == null) {
            this.lrb = ner.rzl();
        }
        this.lrb.add(boi2);
        boi2.aaa(mbt2);
        if (mbt2.loy) {
            this.lqz.anl(boi2.eip());
        }
    }

    public void aaa(boi boi2) {
        SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "restorationComplete", "Restoration of challenge complete, moving to active status... Challenge = " + boi2.toString());
        if (this.lrb != null) {
            this.lrb.remove(boi2);
        }
        if (this.lra == null) {
            this.lra = ner.rzl();
        }
        this.lra.add(boi2);
        this.ekv();
        if (this.lrj != null) {
            Iterator iterator = this.lrj.iterator();
            while (iterator.hasNext()) {
                if (!boi2.aaa((epg)iterator.next())) continue;
                iterator.remove();
            }
        }
    }

    public void aab(boi boi2) {
        SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "restorationFailed", "Restoration of challenge failed!... Releasing resources!... Challenge = " + boi2.toString());
        if (this.lrb != null) {
            this.lrb.remove(boi2);
        }
        this.MessageDelegator.aoi(boi2.getGUID());
        this.MessageDelegator.bel(boi2.getGUID());
    }

    public void aaa(mbu mbu2, int n) {
        if (!this.ekq()) {
            return;
        }
        int n2 = n;
        for (boi boi2 : this.lra) {
            mbu2.bjch[n2++] = boi2.ejc();
        }
    }

    private void eku() {
        assert (this.lrc != null);
        assert (this.lrd != null);
        assert (this.lre != null);
        if (!this.lqx) {
            return;
        }
        this.lrc.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.lrc);
        if (this.lra == null) {
            this.lra = ner.rzl();
        }
        this.lra.add(this.lrc);
        this.lrc.bmb();
        this.aab(this.lrc.dxa(), this.lrc.bod(), false);
        this.ekv();
        this.lqz.epz();
        if (this.lrp > 0) {
            this.lrc.aih(true);
            this.lqz.anl(this.lrc.eip());
        }
        this.lje.efs();
        this.lje.efe().eru();
        this.elc();
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeResponseMessage", "Challenge valid... attack challenge started... sending acknowlegement to defeder!");
        this.aab(this.lrd, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL);
        this.aaa(this.lre, true, this.lpa - this.lro, this.lpa);
        this.ekt();
    }

    public void doTick(SFGameTime sFGameTime) {
        boolean bl;
        if (this.cdha && sFGameTime.TotalTime >= this.cdhb) {
            this.cdha = false;
            this.cdhc = -1;
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "doTick", "Territory gateway-glyph gate (Check #11a) timed out after 10.0s... failing OPEN, siege allowed!");
            if (this.lqx && this.lrc != null && this.lrd != null) {
                this.unq();
            }
        }
        boolean bl2 = bl = sFGameTime.TotalTime >= this.cdhf;
        if (bl) {
            this.cdhf = sFGameTime.TotalTime + 60.0;
        }
        if (this.ekq()) {
            Iterator iterator = this.lra.iterator();
            while (iterator.hasNext()) {
                boi boi2 = (boi)iterator.next();
                if (boi2.eik().isActivePhase()) {
                    boi2.doTick(sFGameTime);
                }
                if (boi2.eik() == SFClanConquestConfig$SFClanConquestChallengePhase.CHALLENGE_ENDED && !boi2.eix()) {
                    SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "doTick", "Active Challenge Ended... Challenge = " + boi2.toString());
                    this.aab(boi2.dxa(), boi2.bod(), true);
                    iterator.remove();
                    this.MessageDelegator.aoi(boi2.getGUID());
                    this.MessageDelegator.bel(boi2.getGUID());
                    if (!boi2.eiz()) continue;
                    this.lqz.anm(boi2.eip());
                    continue;
                }
                if (!bl || !boi2.eik().isActivePhase()) continue;
                this.aab(boi2.dxa(), boi2.bod(), false);
            }
        }
    }

    private void aab(String string, SFGUID sFGUID, boolean bl) {
        if (net.cdvn == null) {
            return;
        }
        if (string == null || string.length() == 0) {
            return;
        }
        ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.GUID, net.cdvn);
        ewl2.gql = string;
        ewl2.lms = sFGUID;
        ewl2.hnr = this.lje.getGUID();
        ewl2.agha = false;
        ewl2.blt(bl ? 5211002 : 5211001);
        this.MessageDelegator.abd(ewl2);
    }

    private void ekv() {
        this.lrt = false;
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.aagg);
        this.MessageDelegator.abd(ewp2);
    }

    private void aaa(ewq ewq2) {
        int n;
        if (ewq2.aght == null) {
            this.lrq = new SFVector3[0];
            this.lrr = new float[0];
            this.lrs = new SFGUID[0];
            this.lrt = true;
            return;
        }
        int n2 = 0;
        for (n = 0; n < ewq2.aght.length; ++n) {
            if (ewq2.aghq[n] != SFCityType.ClanCity.ordinal() && ewq2.aghq[n] != SFCityType.ClanHamlet.ordinal() || ewq2.aghs[n] == null) continue;
            ++n2;
        }
        this.lrq = new SFVector3[n2];
        this.lrr = new float[n2];
        this.lrs = new SFGUID[n2];
        n = 0;
        for (int i = 0; i < ewq2.aght.length; ++i) {
            if (ewq2.aghq[i] != SFCityType.ClanCity.ordinal() && ewq2.aghq[i] != SFCityType.ClanHamlet.ordinal() || ewq2.aghs[i] == null) continue;
            this.lrq[n] = ewq2.aghs[i];
            this.lrr[n] = ewq2.aghu[i];
            this.lrs[n] = ewq2.aght[i];
            ++n;
        }
        this.lrt = true;
    }

    public boolean ekw() {
        return this.lrt;
    }

    public SFVector3[] ekx() {
        return this.lrq;
    }

    public float[] eky() {
        return this.lrr;
    }

    public SFGUID[] ekz() {
        return this.lrs;
    }

    private void ela() {
        assert (this.lqx);
        assert (this.lrc != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendBindStoneOwnerRequestMessage", "Sending bind-stone owner request to " + String.valueOf(this.lrc.eir()));
        eom eom2 = (eom)this.MessageDelegator.aap(17415, this.GUID, this.lrc.eir());
        eom2.acom = true;
        this.MessageDelegator.abd(eom2);
    }

    private void amu(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCityTakeOverRequestMessage", "Sending neutral city take-over request to " + String.valueOf(sFGUID));
        this.aaa(sFGUID, this.lje.getGUID(), this.lje.awc(), true);
    }

    private void aaa(SFGUID sFGUID, SFGUID sFGUID2, String string, boolean bl) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        assert (string != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCityTakeOverRequestMessage", "Sending city take-over request to " + String.valueOf(sFGUID));
        ewc ewc2 = (ewc)this.MessageDelegator.aap(18696, this.GUID, sFGUID);
        ewc2.acom = true;
        ewc2.avf(true);
        ewc2.avz(bl);
        ewc2.ahp(sFGUID2);
        ewc2.acy(string);
        ewc2.ahy(false);
        ewc2.awa(true);
        this.MessageDelegator.abd(ewc2);
    }

    private void amv(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCityResetMessage", "Sending city reset message to " + String.valueOf(sFGUID));
        exc exc2 = (exc)this.MessageDelegator.aap(18724, this.GUID, sFGUID);
        exc2.acom = true;
        exc2.esz = this.lje.getGUID();
        this.MessageDelegator.abd(exc2);
    }

    private void aau(SFGUID sFGUID, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCityInformationRequestMessage", "Sending city information request to, " + String.valueOf(sFGUID) + ", for information about city " + String.valueOf(sFGUID2));
        ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.GUID, sFGUID);
        ewl2.acom = true;
        ewl2.lms = sFGUID2;
        ewl2.agha = false;
        this.MessageDelegator.abd(ewl2);
    }

    private void elb() {
        assert (this.lqx);
        assert (this.lrc != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClanChallengeRequestMessage", "Sending conquest clan challenge request to " + String.valueOf(this.lrc.eip()));
        int n = 0;
        int n2 = this.lje.eey().eic();
        SFGUID[] sFGUIDArray = new SFGUID[n2];
        String[] stringArray = new String[n2];
        SFVector3[] sFVector3Array = new SFVector3[n2];
        int[] nArray = new int[n2];
        for (bof bof2 : this.lje.eey().eif()) {
            sFGUIDArray[n] = bof2.bod();
            stringArray[n] = bof2.dxa();
            sFVector3Array[n] = bof2.dxc();
            nArray[n++] = (int)bof2.ehu();
        }
        ffy ffy2 = (ffy)this.MessageDelegator.aap(19997, this.GUID, this.lrc.eip());
        ffy2.acom = true;
        ffy2.bgz(this.lrc.bod());
        ffy2.aaz(this.lje.getGUID(), this.lje.awc());
        ffy2.cmo(this.lrc.eii());
        ffy2.aai(this.lrc.eim(), this.lrc.ein(), this.lrc.eio());
        ffy2.aaa(sFGUIDArray, stringArray, sFVector3Array, nArray);
        ffy2.cmn(this.lrc.eil());
        ffy2.agj(this.lrc.eij());
        this.MessageDelegator.abd(ffy2);
    }

    private void amw(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendCharacterNamedPropertiesRequestMessage", "Sending character named properties request message to player's PSO, PSO-GUID = " + String.valueOf(sFGUID));
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.GUID, sFGUID);
        ery2.acom = true;
        this.MessageDelegator.abd(ery2);
    }

    private void acf(int n, int n2) {
        assert (this.lqx);
        assert (this.lrc != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConfirmationRequestMessage", "Sending cost confirmation request to initiating client, PSO-GUID = " + String.valueOf(this.lrc.eim()) + ", Client Node ID = " + n + ", Character ID = " + n2);
        String string = "If you start this challenge " + Integer.toString(this.lpa) + " gold will be deducted from you clan's vault\n\r";
        string = string + "\n\rDo you still want to start this challenge?";
        SFGUID sFGUID = net.aal(net.nlu, n, n2);
        bpy bpy2 = new bpy(this.MessageDelegator.kbu(), this.MessageDelegator.fcs().TotalTime + 15.0, string, SFConfirmationDialogConstants.mep);
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.GUID, sFGUID);
        ffc2.acom = true;
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
    }

    private void aab(fgo fgo2, SFClanConquestOperationsResult sFClanConquestOperationsResult) {
        assert (fgo2 != null);
        assert (sFClanConquestOperationsResult != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestPlayerChallengeResponseMessage", "Sending response to " + String.valueOf(fgo2.aej()) + "... Result = " + String.valueOf((Object)sFClanConquestOperationsResult));
        fgp fgp2 = (fgp)this.MessageDelegator.aap(19970, this.GUID, fgo2.aej());
        this.MessageDelegator.aab(fgo2, fgp2);
        fgp2.acom = true;
        fgp2.cmu(sFClanConquestOperationsResult.ordinal());
        this.MessageDelegator.abd(fgp2);
    }

    private void aaa(fgo fgo2, SFClanConquestOperationsResult sFClanConquestOperationsResult, double d) {
        assert (fgo2 != null);
        assert (sFClanConquestOperationsResult != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestPlayerChallengeResponseMessage", "Sending response to " + String.valueOf(fgo2.aej()) + "... Result = " + String.valueOf((Object)sFClanConquestOperationsResult));
        fgp fgp2 = (fgp)this.MessageDelegator.aap(19970, this.GUID, fgo2.aej());
        this.MessageDelegator.aab(fgo2, fgp2);
        fgp2.acom = true;
        fgp2.cmu(sFClanConquestOperationsResult.ordinal());
        fgp2.ago(d);
        this.MessageDelegator.abd(fgp2);
    }

    private void aaa(fgo fgo2, SFClanConquestOperationsResult sFClanConquestOperationsResult, int n) {
        assert (fgo2 != null);
        assert (sFClanConquestOperationsResult != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestPlayerChallengeResponseMessage", "Sending response to " + String.valueOf(fgo2.aej()) + "... Result = " + String.valueOf((Object)sFClanConquestOperationsResult));
        fgp fgp2 = (fgp)this.MessageDelegator.aap(19970, this.GUID, fgo2.aej());
        this.MessageDelegator.aab(fgo2, fgp2);
        fgp2.acom = true;
        fgp2.cmu(sFClanConquestOperationsResult.ordinal());
        fgp2.cmv(n);
        this.MessageDelegator.abd(fgp2);
    }

    private void aaa(fga fga2, boolean bl, int n, int n2) {
        assert (fga2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestClanChallengeAcknowledgedMessage", "Sending acknowledgement message to " + String.valueOf(fga2.aej()) + "... Accepted = " + bl);
        ffp ffp2 = (ffp)this.MessageDelegator.aap(19996, this.GUID, fga2.aej());
        this.MessageDelegator.aab(fga2, ffp2);
        ffp2.acom = true;
        ffp2.awl(bl);
        ffp2.cmf(n);
        ffp2.and(bl ? this.lrc.getGUID() : net.boys);
        ffp2.cmg(n2);
        this.MessageDelegator.abd(ffp2);
    }

    private void aaa(fhc fhc2, int n) {
        assert (fhc2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSiegeStonePlacmentResponseMessage", "Sending response message to " + String.valueOf(fhc2.aej()) + "... Result = " + n);
        fhd fhd2 = (fhd)this.MessageDelegator.aap(19982, this.GUID, fhc2.aej());
        this.MessageDelegator.aab(fhc2, fhd2);
        fhd2.acom = true;
        fhd2.agn = n;
        fhd2.ahka = SFClanConquestConfig.aac(SFCityType.ClanHamlet);
        this.MessageDelegator.abd(fhd2);
    }

    private void amx(SFGUID sFGUID) {
        assert (sFGUID != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendDamageEventSummaryRequestMessage", "Sending damage event summary request to " + String.valueOf(sFGUID));
        fly fly2 = (fly)this.MessageDelegator.aap(12549, this.GUID, sFGUID);
        fly2.acom = true;
        this.MessageDelegator.abd(fly2);
    }

    private void elc() {
        assert (this.lrc != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendStatsClanChallengeMessage", "Sending challenge statistics message to statistics server!");
        gtb gtb2 = (gtb)this.MessageDelegator.aap(3600, this.GUID, net.bpgk);
        gtb2.acom = true;
        gtb2.ajul = this.lrc.eim();
        gtb2.dqz = this.lrc.ein();
        gtb2.dra = this.lrc.eio();
        gtb2.ahev = this.lje.getGUID();
        gtb2.ahew = this.lje.awc();
        gtb2.lof = this.lrc.eip();
        gtb2.log = this.lrc.eiq();
        gtb2.lms = this.lrc.bod();
        gtb2.gql = this.lrc.dxa();
        gtb2.abra = Filters$ChallengeStatusFilters.Active.ordinal();
        gtb2.ldq = this.lrc.eii();
        this.MessageDelegator.abd(gtb2);
    }

    private void aaa(int n, Filters$CityHamletStatusFilters filters$CityHamletStatusFilters, SFGUID sFGUID, String string, boolean bl) {
        assert (filters$CityHamletStatusFilters != null);
        assert (sFGUID != null);
        assert (string != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendStatsClanCityHamletMessage", "Sending clan city/hamlet message to statistics server, for update on status of city " + string + " " + String.valueOf(sFGUID) + ", status = " + String.valueOf((Object)filters$CityHamletStatusFilters));
        gtf gtf2 = (gtf)this.MessageDelegator.aap(3601, this.GUID, net.bpgk);
        gtf2.acom = true;
        gtf2.ahev = this.lje.getGUID();
        gtf2.ahew = this.lje.awc();
        gtf2.ldq = this.lje.efr();
        gtf2.eer = sFGUID;
        gtf2.ahx = string;
        gtf2.ajvb = filters$CityHamletStatusFilters.ordinal();
        gtf2.ObjectType = n;
        gtf2.ajvc = bl;
        this.MessageDelegator.abd(gtf2);
    }

    private void aab(fhj fhj2) {
        assert (fhj2 != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendConquestSystemExtendCountdownTimerResponseMessge", "No active challenges, sending appropriate response to " + String.valueOf(fhj2.aej()));
        fhk fhk2 = (fhk)this.MessageDelegator.aap(19990, this.lje.getGUID(), fhj2.aej());
        this.MessageDelegator.aab(fhj2, fhk2);
        fhk2.acom = true;
        fhk2.ahko = false;
        this.MessageDelegator.abd(fhk2);
    }

    private void aab(fgo fgo2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Player-challenge request received from " + String.valueOf(fgo2.aej()));
        if (this.lqz.ekp()) {
            if (this.lrf == null) {
                this.lrf = ner.rzl();
            }
            if (this.lrg == null) {
                this.lrg = ner.rzo();
            }
            if (!this.lrf.contains(fgo2.aej())) {
                this.lrf.add(fgo2.aej());
                this.lrg.offer(fgo2);
                SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Player-challenge request, from " + String.valueOf(fgo2.aej()) + " queued... " + this.lrg.size() + " pending request(s) waiting!");
            } else {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Duplicate player-challenge request received, from " + String.valueOf(fgo2.aej()) + "... Ignoring it!");
            }
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Check #1 Passed... Continuing...");
        if (fgo2.ehs() == null || fgo2.eyp() == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Request message fields are invalid (Check #2)!");
            this.aab(fgo2, SFClanConquestOperationsResult.GENERIC_ERROR);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Check #2 Passed... Continuing...");
        bnv bnv2 = this.lje.aks(fgo2.eyp());
        if (bnv2 == null) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Player is not part of this clan (Check #3)!");
            this.aab(fgo2, SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Check #3 Passed... Continuing...");
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.lje.akt(fgo2.eyp());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Player cannot perform a conquest challenge (Check #3)!");
            this.aab(fgo2, sFClanConquestOperationsResult);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Check #4 Passed... Continuing...");
        if (!SFClanConquestConfig.enq().canAttackerJoin(this.lje.eey().eex())) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Clan is not eligable to join challenges! (Check #5)... Clan Owns Cities = " + this.lje.eey().eex());
            this.aab(fgo2, SFClanConquestOperationsResult.CANNOT_JOIN_CHALLENGES_WITHOUT_CITIES);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Check #5 Passed... Continuing...");
        if (this.ekq()) {
            if (this.lra.size() >= SFClanConquestConfig.emo()) {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Maximum active challenges, for attacker, reached! (Check #6a)... Active Challenges = " + this.lra.size());
                this.aab(fgo2, SFClanConquestOperationsResult.MAX_ACTIVE_ATTACKER_CHALLENGES_REACHED);
                this.ekt();
                return;
            }
            for (boi boi2 : this.lra) {
                if (boi2.eir() == null || !boi2.eir().equals(fgo2.ehs())) continue;
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "City is already being challenged by the clan (Check #6b)!");
                this.aab(fgo2, SFClanConquestOperationsResult.CITY_ALREADY_IN_ACTIVE_ATTACK_CHALLENGE_BY_CLAN);
                this.ekt();
                return;
            }
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Check #6 Passed... Continuing...");
        if (this.lqz.eqd() && !SFClanConquestConfig.emu()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Active defence challenge in-progress, cannot start an attack challenge (Check #7)!");
            this.aab(fgo2, SFClanConquestOperationsResult.ACTIVE_DEFENCE_CHALLENGE_IN_PROGRESS);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Check #7 Passed... Continuing...");
        if (this.lqz.epy() > 0.0) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Too soon after issuing a previous attack challenge to issue another (Check #8)!");
            this.aaa(fgo2, SFClanConquestOperationsResult.TOO_SOON_TO_START_ANOTHER_CHALLENGE, this.lqz.epy());
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeRequestMessage", "Check #8 Passed... Continuing...");
        this.lrc = new boi(this.lje, this);
        this.lrc.aac(fgo2.eyp(), bnv2.avw(), bnv2.avy());
        this.lrc.amm(fgo2.ehs());
        this.lrd = fgo2;
        this.lqx = true;
        this.ela();
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Bind-stone owner request message sent, to " + String.valueOf(fgo2.ehs()) + ", waiting for response...");
    }

    private void aaa(eon eon2) {
        assert (this.lqx);
        assert (this.lrc != null);
        assert (this.lrd != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Bind-stone owner response received, from " + String.valueOf(eon2.aej()) + ", continuing with checks...");
        if (eon2.dxi() != null && eon2.dxi().isFaction()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Faction city!");
            SFClanConquestOperationsResult sFClanConquestOperationsResult = eon2.eae() == SFRaceAlliance.UNKNOWN ? SFClanConquestOperationsResult.RACE_ALLIANCE_NEUTRAL_CITIES_CANNOT_BE_CAPTURED_BY_CLANS : SFClanConquestOperationsResult.RACE_ALLIANCE_OWNED_CITIES_CANNOT_BE_SIEGED_BY_CLANS;
            this.aab(this.lrd, sFClanConquestOperationsResult);
            this.ekt();
            return;
        }
        if (eon2.auz() == null) {
            double d = this.MessageDelegator.fcs().TotalTime;
            double d2 = this.lps + SFClanConquestConfig.eme();
            if (d2 >= d) {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Neutral-city take-over wait time has not passed! (Check #9a)");
                this.aaa(this.lrd, SFClanConquestOperationsResult.NEUTRAL_CITY_ALREADY_TAKEN_OVER, d2 - d);
                this.ekt();
                return;
            }
            int n = this.lje.efb().size();
            if (!SFClanConquestConfig.emt()) {
                SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Subtracting trial members from clan size...");
                for (bnv bnv2 : this.lje.efb().values()) {
                    if (!bnv2.bas()) continue;
                    --n;
                }
            }
            if (n < SFClanConquestConfig.ems()) {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Not enough members in clan to claim a neutral city! (Check #9b)");
                this.aab(this.lrd, SFClanConquestOperationsResult.CLAN_TOO_SMALL_TO_START_A_CHALLENGE);
                this.ekt();
                return;
            }
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Neutral-City!... Sending take-over request to the city!");
            this.amu(eon2.bod());
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Check #9 Passed... Continuing...");
        if (eon2.auz().equals(this.lje.getGUID())) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Clan already owns this city (Check #10)... Cannot self-siege!");
            this.aab(this.lrd, SFClanConquestOperationsResult.CLAN_ALREADY_OWNS_CITY);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Check #10 Passed... Continuing...");
        if (this.lje.eca()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Clan is inside its own protected window (Check #10a)... Cannot siege!");
            this.aab(this.lrd, SFClanConquestOperationsResult.ATTACKER_CLAN_IS_PROTECTED);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Check #10a Passed... Continuing...");
        if (!this.lje.efe().aob(eon2.auz())) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Clan is not at war with city's owner clan! (Check #11)");
            this.aab(this.lrd, SFClanConquestOperationsResult.CLAN_NOT_AT_WAR);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Check #11 Passed... Continuing...");
        this.lrc.avi((int)this.lje.efr());
        this.lrc.amk(eon2.auz());
        this.lrc.als(eon2.bod());
        this.lrc.aev(eon2.dxa());
        this.lrc.abs(eon2.dxc());
        this.lrc.abo(eon2.kqc());
        this.lrc.avn(eon2.kqe());
        this.lrc.avo(eon2.kqd());
        if (this.unr()) {
            return;
        }
        this.unq();
    }

    private void unq() {
        assert (this.lqx);
        assert (this.lrc != null);
        assert (this.lrd != null);
        bnv bnv2 = this.lje.aks(this.lrd.eyp());
        if (bnv2 == null) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Player is no longer part of this clan (Check #12)!");
            this.aab(this.lrd, SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Check #12 Passed... Continuing...");
        SFClanConquestOperationsResult sFClanConquestOperationsResult = this.lje.akt(this.lrd.eyp());
        if (!sFClanConquestOperationsResult.isSuccessFull()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Player cannot perform a conquest challenge anymore (Check #13)!");
            this.aab(this.lrd, sFClanConquestOperationsResult);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Check #13 Passed... Continuing...");
        this.aau(this.lrc.eip(), this.lrc.bod());
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "City information request, for city " + String.valueOf(this.lrc.bod()) + ", sent to clan " + String.valueOf(this.lrc.eip()));
    }

    private boolean acj(SFMessageBase sFMessageBase) {
        return net.cdvn != null && net.cdvn.equals(sFMessageBase.aej());
    }

    private boolean unr() {
        assert (this.lqx);
        assert (this.lrc != null);
        if (net.cdvn == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "sendTerritoryGatewayGateRequestMessage", "No territory control manager GUID on this node (Check #11a)... failing OPEN, siege allowed!");
            return false;
        }
        if (this.lrc.dxa() == null || this.lrc.dxa().length() == 0) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "sendTerritoryGatewayGateRequestMessage", "Challenged holding reported no name (Check #11a)... failing OPEN, siege allowed!");
            return false;
        }
        if (this.lje.getGUID() == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "sendTerritoryGatewayGateRequestMessage", "Attacking clan has no GUID (Check #11a)... failing OPEN, siege allowed!");
            return false;
        }
        this.cdhd = (this.cdhd + 1) % 1000000;
        this.cdhc = 3211000 + this.cdhd;
        this.cdha = true;
        this.cdhb = this.MessageDelegator.fcs().TotalTime + 10.0;
        ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.GUID, net.cdvn);
        ewl2.acom = true;
        ewl2.gql = this.lrc.dxa();
        ewl2.lms = this.lrc.bod();
        ewl2.hnr = this.lje.getGUID();
        ewl2.agha = false;
        ewl2.blt(this.cdhc);
        this.MessageDelegator.abd(ewl2);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "sendTerritoryGatewayGateRequestMessage", "Gateway-glyph gate query, for holding " + this.lrc.dxa() + ", sent to " + String.valueOf(net.cdvn) + " with tag " + this.cdhc + ", waiting for response...");
        return true;
    }

    private void aac(eon eon2) {
        if (!this.cdha) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleTerritoryGatewayGateResponseMessage", "Gateway-glyph gate answer received with no gate outstanding... ignoring it!");
            return;
        }
        if (eon2.hqo() != this.cdhc) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleTerritoryGatewayGateResponseMessage", "Gateway-glyph gate answer carries tag " + eon2.hqo() + " but the outstanding query is tag " + this.cdhc + " (stale answer from an earlier challenge)... ignoring it!");
            return;
        }
        this.cdha = false;
        this.cdhc = -1;
        if (!this.lqx || this.lrc == null || this.lrd == null) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleTerritoryGatewayGateResponseMessage", "Gateway-glyph gate answered after the challenge chain ended... ignoring it!");
            return;
        }
        if (eon2.kqb()) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleTerritoryGatewayGateResponseMessage", "Check #11a Passed (gateway glyph " + eon2.erb() + " controlled)... Continuing...");
            this.unq();
            return;
        }
        SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleTerritoryGatewayGateResponseMessage", "Clan does not control the gateway rune glyph (" + eon2.erb() + ") of " + this.lrc.dxa() + " (Check #11a)!");
        this.adu(eon2.erb(), this.lrc.dxa());
        this.aab(this.lrd, SFClanConquestOperationsResult.GATEWAY_GLYPH_NOT_CONTROLLED);
        this.ekt();
    }

    private void adu(String string, String string2) {
        if (this.lrd == null) {
            return;
        }
        SFGUID sFGUID = this.lrd.eyp();
        if (sFGUID == null) {
            return;
        }
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{nfb.cdvx.aad(new nly(string != null ? string : "?"), new nly(string2 != null ? string2 : "?"))};
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(ewm ewm2) {
        Object object2;
        assert (this.lqx);
        assert (this.lrc != null);
        assert (this.lrd != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "City information response received, from " + String.valueOf(ewm2.aej()) + ", continuing with checks...");
        if (ewm2.aghm != 1) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "City information response does not contain any cities (Check #14)!");
            this.aab(this.lrd, SFClanConquestOperationsResult.GENERIC_ERROR);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "Check #14 Passed... Continuing...");
        int n = this.lje.efb().size();
        if (!SFClanConquestConfig.emt()) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Subtracting trial members from clan size...");
            for (Object object2 : this.lje.efb().values()) {
                if (!((bnv)object2).bas()) continue;
                --n;
            }
        }
        if (n < SFClanConquestConfig.aab(SFCityType.getValueByOrdinal(ewm2.aghl[0]))) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Not enough members in clan to start a challenge! (Check #15)... Clan Size (with Trials / without Trials) = " + this.lje.efb().size() + " / " + n + ", City Type = " + ewm2.aghl[0] + ", Required Clan Size = " + SFClanConquestConfig.aab(SFCityType.getValueByOrdinal(ewm2.aghl[0])) + ", Trial Members Included = " + SFClanConquestConfig.emt());
            this.aab(this.lrd, SFClanConquestOperationsResult.CLAN_TOO_SMALL_TO_START_A_CHALLENGE);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestPlayerChallengeRequestMessage", "Check #15 Passed... Continuing...");
        bnv bnv2 = this.lje.aks(this.lrd.eyp());
        if (bnv2 == null) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "Player is no longer part of this clan (Check #16)!");
            this.aab(this.lrd, SFClanConquestOperationsResult.PLAYER_NOT_CLANMEMBER);
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "Check #16 Passed... Continuing...");
        object2 = this.lje.akt(this.lrd.eyp());
        if (!((SFClanConquestOperationsResult)((Object)object2)).isSuccessFull()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "Player cannot perform a conquest challenge anymore (Check #17)!");
            this.aab(this.lrd, (SFClanConquestOperationsResult)((Object)object2));
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "Check #17 Passed... Continuing...");
        this.lrc.aaa(SFCityType.getValueByOrdinal(ewm2.aghl[0]));
        this.lrc.abs(ewm2.aghk[0]);
        this.lrc.avm((int)ewm2.aghg[0]);
        this.lrc.avl((int)((njb)SFGamelogicInfo.sby().dxj(SFResourceConstants.vam)).sjg());
        this.lje.efe().aoe(this.lrc.eip());
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "Challenge is valid, from attacker's point-of-view... sending clan-challenge request to other clan...");
        this.elb();
    }

    private void aaa(fga fga2) {
        assert (this.lqx);
        assert (this.lrc != null);
        assert (this.lrd != null);
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeResponseMessage", "Clan-challenge response received, from " + String.valueOf(fga2.aej()) + "... Result = " + fga2.kyl());
        if (!fga2.kys()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeResponseMessage", "Response result is unsuccessful (Check #18)!... Result = " + fga2.kyl());
            this.lje.efe().eru();
            SFClanConquestOperationsResult sFClanConquestOperationsResult = fga2.kyt();
            switch (sFClanConquestOperationsResult) {
                case TOO_SOON_TO_START_ANOTHER_CHALLENGE: 
                case CITY_IS_IN_GRACE_PERIOD_AND_CANNOT_BE_CHALLENGED_NOW: {
                    this.aaa(this.lrd, sFClanConquestOperationsResult, fga2.kyp());
                    break;
                }
                default: {
                    this.aab(this.lrd, sFClanConquestOperationsResult);
                }
            }
            this.ekt();
            return;
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeResponseMessage", "Check #18 Passed... Continuing...");
        this.lrk = SFClanConquestConfig.aaa(this.lrc.eis(), this.lje.eey().eex(), this.lrc.dxi(), fga2.efi());
        this.lrp = this.lqz.ank(this.lrc.eip()) ? (int)((float)this.lrk * SFClanConquestConfig.emx()) : 0;
        this.lrk -= this.lrp;
        int n = fga2.kyp() > 0.0 ? (int)((this.MessageDelegator.fcs().TotalTime - fga2.kyp()) / 3600.0) : 0;
        this.lrm = SFClanConquestConfig.acg(fga2.kyq() + fga2.kyr(), this.lrk);
        this.lrn = SFClanConquestConfig.aci(this.ekr(), this.lrk);
        this.lrl = SFClanConquestConfig.ach(n, this.lrk);
        this.lpa = this.lrk + this.lrm + this.lrn + this.lrl;
        this.lro = SFClanConquestConfig.awh(this.lrm + this.lrn + this.lrl);
        int n2 = this.lpa - this.lro;
        this.lro += (int)((float)n2 * SFClanConquestConfig.enc());
        if ((!this.lje.eey().eex() || SFClanConquestConfig.ena()) && this.lpa > 0) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleCityInformationResponseMessage", "Attempting to subtract gold cost from attacker's clan-vault... Gold cost = " + this.lpa);
            if (!this.lje.acb(SFResourceConstants.ukv, this.lpa)) {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleBindStoneClanOwnerResponseMessage", "Not enough gold in attacker's clan-vault (Check #19)! Gold Cost = " + this.lpa);
                this.lje.efe().eru();
                this.aaa(this.lrd, SFClanConquestOperationsResult.NOT_ENOUGH_GOLD_IN_CLANVAULT, this.lpa);
                this.aaa(fga2, false, 0, 0);
                this.ekt();
                return;
            }
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeResponseMessage", "Check #19 Passed... Continuing...");
        this.lre = fga2;
        this.lrc.ajr(fga2.eiq());
        this.lrc.aml(fga2.kyn());
        this.lrc.avj(fga2.kyo());
        this.lrc.avk(this.lpa - this.lro);
        this.lrc.avr(this.lpa);
        this.lrc.avq(fga2.kyq() + 1);
        if (fga2.kyq() > 0) {
            SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeResponseMessage", "Additional Attacker! :: Updating city walls counts... Current: old = " + this.lrc.eit() + ", new = " + fga2.eit() + "... Maximum: old = " + this.lrc.eiu() + ", new = " + fga2.eiu());
            this.lrc.avn(fga2.eit());
            this.lrc.avo(fga2.eiu());
            this.lrc.avp(fga2.eol());
        }
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestClanChallengeResponseMessage", "Gold cost confirmation required before proceeding!");
        this.amw(this.lrc.eim());
    }

    private void aaa(erz erz2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleCharacterNamedPropertiesResponseMessage", "Character named properties response received, " + String.valueOf(erz2) + "... Continuing initiation processing...");
        if (!erz2.bla()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleCharacterNamedPropertiesResponseMessage", "Character is reported as being off-line... Cannot request confirmation, ending challenge initiation!");
            this.lje.efe().eru();
            this.aab(this.lrd, SFClanConquestOperationsResult.GENERIC_ERROR);
            this.aaa(this.lre, false, 0, 0);
            this.ekt();
            return;
        }
        this.acf(erz2.axt(), erz2.aek().getObjectSpaceGUID());
    }

    private void aaa(ffd ffd2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConfirmationResponseMessage", "Confirmation response received, " + String.valueOf(ffd2) + "... Continuing initiation processing...");
        assert (this.lrd != null);
        assert (this.lre != null);
        if (!this.lqx) {
            return;
        }
        if (ffd2.ahcs instanceof bqa) {
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getClanConquestCostConfirmationButtonType(((bqa)ffd2.ahcs).mfe);
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    if (!this.lje.aca(SFResourceConstants.ukv, this.lpa)) {
                        SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConfirmationResponseMessage", "Confirmation accepted, but there is no longer enough gold in the clan-vault to start the challenge!");
                        this.lje.efe().eru();
                        this.aaa(this.lrd, SFClanConquestOperationsResult.NOT_ENOUGH_GOLD_IN_CLANVAULT, this.lpa);
                        this.aaa(this.lre, false, 0, 0);
                        this.ekt();
                        return;
                    }
                    SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConfirmationResponseMessage", "Client confirmed challenge initiation for gold cost, gold removed from clan-vault... starting challenge!");
                    this.lrc.adb(this.MessageDelegator.fcs().TotalTime);
                    if (this.lre.kyp() > 0.0) {
                        this.lrc.adc(this.lrc.eij() - this.lre.kyp());
                        this.lrc.adb(this.lre.kyp());
                    }
                    this.eku();
                    break;
                }
                default: {
                    SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConfirmationResponseMessage", "Challenge initiation confirmation declined!");
                    this.lje.efe().eru();
                    this.aab(this.lrd, SFClanConquestOperationsResult.CLIENT_DECLINED_CHALLENGE_INITIATION_CONFIRMATION);
                    this.aaa(this.lre, false, 0, 0);
                    this.ekt();
                    break;
                }
            }
        } else if (ffd2.ahcs instanceof bqb) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConfirmationResponseMessage", "Challenge initiation confirmation timed-out!");
            this.lje.efe().eru();
            this.aab(this.lrd, SFClanConquestOperationsResult.CLIENT_DIDNT_RESPOND_TO_CHALLENGE_INITIATION_CONFIRMATION_IN_TIME);
            this.aaa(this.lre, false, 0, 0);
            this.ekt();
        } else {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConfirmationResponseMessage", "Unrecognised confirmation response received!!! Message = " + String.valueOf(ffd2));
            assert (false);
            this.lje.efe().eru();
            this.aab(this.lrd, SFClanConquestOperationsResult.GENERIC_ERROR);
            this.aaa(this.lre, false, 0, 0);
            this.ekt();
        }
    }

    private void aab(fhc fhc2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "Siege-Stone placement request received from " + String.valueOf(fhc2.mvx) + "... Processing request...");
        if (!this.ekq()) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "No challenges are active!... Denying siege-stone placmenet request!");
            this.aaa(fhc2, 3);
            return;
        }
        for (boi boi2 : this.lra) {
            if (!boi2.aaa(fhc2)) continue;
            if (this.lrh == null) {
                this.lrh = ner.rzk();
            }
            this.lrh.put(fhc2.mvx, boi2);
            return;
        }
        SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementRequestMessage", "No appropriate challenge found... placement MUST be too far from any city!... Denying siege-stone placmenet request!");
        this.aaa(fhc2, 9);
    }

    private void aaa(fhf fhf2) {
        boi boi2;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "Siege-Stone placement verification received from " + String.valueOf(fhf2.mvx));
        boi boi3 = boi2 = this.lrh == null ? null : (boi)this.lrh.remove(fhf2.mvx);
        if (boi2 == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestSiegeStonePlacementVerificationMessage", "No active challenge found that is in the process of siege-stone placement!!!");
            assert (false);
            return;
        }
        boi2.receiveMessage(fhf2);
    }

    private void aaa(ffh ffh2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestBindStoneDeadMessage", "Bind-Stone death notification received for " + ffh2.dxa() + " " + String.valueOf(ffh2.bod()));
        if (this.lri != null && this.lri.containsKey(ffh2.bod())) {
            SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleConquestBindStoneDeadMessage", "Multiple messages received for the same bind-stone!!!");
            return;
        }
        if (!this.lje.eey().akw(ffh2.bod())) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleConquestBindStoneDeadMessage", "Bind-Stone death notification received for a bind-stone that is from a city that this clan does not own!?!");
            return;
        }
        if (this.lri == null) {
            this.lri = ner.rzk();
        }
        this.lri.put(ffh2.bod(), ffh2);
        this.amx(ffh2.bod());
    }

    private void aan(SFMessageBase sFMessageBase) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleBindStoneAndSiegeStoneBindRemoveMessages", "Bind remove notification received, passing to active challenges for handling... Message = " + String.valueOf(sFMessageBase));
        if (this.ekq()) {
            for (boi boi2 : this.lra) {
                boi2.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(ewd ewd2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleCityTakeOverResponseMessage", "Received neutral-city take-over response from " + String.valueOf(ewd2.aej()));
        if (this.lqx) {
            if (ewd2.kqb()) {
                SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleCityTakeOverResponseMessage", "Neutral-city take-over successful!");
                this.lps = this.MessageDelegator.fcs().TotalTime;
                this.aaa(ewd2.dzz(), Filters$CityHamletStatusFilters.All, ewd2.bod(), ewd2.dxa(), false);
                this.aab(this.lrd, SFClanConquestOperationsResult.OPERATION_SUCCESSFULL);
                this.ekt();
            } else {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleCityTakeOverResponseMessage", "Neutral-city take-over failed!");
                this.aab(this.lrd, SFClanConquestOperationsResult.GENERIC_ERROR);
                this.ekt();
            }
            return;
        }
        if (ewd2.kqb()) {
            this.aaa(ewd2.dzz(), Filters$CityHamletStatusFilters.Lost, ewd2.bod(), ewd2.dxa(), true);
        } else {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleCityTakeOverResponseMessage", "City hand-over failed!!!");
            assert (false);
        }
    }

    private void aaa(flz flz2) {
        Object object2;
        int n;
        int n2;
        ffh ffh2;
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleDamageEventSummaryResponseMessage", "Damage event summary received from " + String.valueOf(flz2.aej()));
        ffh ffh3 = ffh2 = this.lri == null ? null : (ffh)this.lri.remove(flz2.aej());
        if (ffh2 == null) {
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleDamageEventSummaryResponseMessage", "No bind-stone dead message found for the received damage event summary!!!");
            assert (false);
            return;
        }
        int n3 = -1;
        SFGUID[] sFGUIDArray = null;
        String[] stringArray = null;
        float[] fArray = null;
        if (flz2.lbp().length == 0) {
            if (SFClanConquestConfig.eno()) {
                this.amv(ffh2.bod());
                this.aaa(ffh2.dzz(), Filters$CityHamletStatusFilters.Lost, ffh2.bod(), ffh2.dxa(), true);
                return;
            }
            n2 = 0;
            n = this.lra.size();
            sFGUIDArray = new SFGUID[n];
            stringArray = new String[n];
            fArray = new float[n];
            for (boi boi2 : this.lra) {
                sFGUIDArray[n2] = boi2.eip();
                stringArray[n2] = boi2.eiq();
                fArray[n2] = 1.0f;
                ++n2;
            }
        } else if (SFClanConquestConfig.enn()) {
            n2 = flz2.lbp().length;
            sFGUIDArray = new SFGUID[n2];
            stringArray = new String[n2];
            fArray = new float[n2];
            for (n = 0; n < n2; ++n) {
                sFGUIDArray[n] = flz2.lbp()[n].getGUID();
                stringArray[n] = flz2.lbp()[n].getName();
                fArray[n] = flz2.lbp()[n].eyh();
                if (!flz2.lbp()[n].eyi()) continue;
                n3 = n;
            }
        } else {
            n2 = 0;
            bsu[] bsuArray = flz2.lbp();
            int n4 = bsuArray.length;
            for (int i = 0; i < n4; ++i) {
                object2 = bsuArray[i];
                for (boi boi3 : this.lra) {
                    if (!((bst)object2).getGUID().equals(boi3.eip())) continue;
                    ++n2;
                }
            }
            if (n2 == 0) {
                n = 0;
                n4 = this.lra.size();
                sFGUIDArray = new SFGUID[n4];
                stringArray = new String[n4];
                fArray = new float[n4];
                for (Object object2 : this.lra) {
                    sFGUIDArray[n] = ((boi)object2).eip();
                    stringArray[n] = ((boi)object2).eiq();
                    fArray[n] = 1.0f;
                    ++n;
                }
            } else {
                n = 0;
                sFGUIDArray = new SFGUID[n2];
                stringArray = new String[n2];
                fArray = new float[n2];
                for (n4 = 0; n4 < flz2.lbp().length; ++n4) {
                    for (Object object2 : this.lra) {
                        if (!flz2.lbp()[n4].getGUID().equals(((boi)object2).eip())) continue;
                        sFGUIDArray[n] = flz2.lbp()[n4].getGUID();
                        stringArray[n] = flz2.lbp()[n4].getName();
                        fArray[n] = flz2.lbp()[n4].eyh();
                        if (flz2.lbp()[n4].eyi()) {
                            n3 = n;
                        }
                        ++n;
                    }
                }
            }
        }
        for (n2 = 0; n2 < fArray.length; ++n2) {
            int n5 = n2;
            fArray[n5] = fArray[n5] * (float)SFClanConquestConfig.ent();
            if (n2 != n3) continue;
            int n6 = n2;
            fArray[n6] = fArray[n6] + (float)SFClanConquestConfig.env();
        }
        n2 = fArray.length - 1;
        n = 0;
        while (n == 0) {
            n = 1;
            for (int i = 0; i < n2; ++i) {
                if (!(fArray[i] < fArray[i + 1])) continue;
                SFGUID sFGUID = sFGUIDArray[i + 1];
                sFGUIDArray[i + 1] = sFGUIDArray[i];
                sFGUIDArray[i] = sFGUID;
                object2 = stringArray[i + 1];
                stringArray[i + 1] = stringArray[i];
                stringArray[i] = object2;
                float f = fArray[i + 1];
                fArray[i + 1] = fArray[i];
                fArray[i] = f;
                if (n3 == i) {
                    n3 = i + 1;
                } else if (n3 == i + 1) {
                    n3 = i;
                }
                n = 0;
            }
            --n2;
        }
        int n7 = 0;
        float f = 0.0f;
        int n8 = 0;
        while (n8 < fArray.length && fArray[n8] >= f) {
            f = fArray[n8];
            n7 = n8++;
        }
        n8 = 0;
        if (n7 > 0) {
            n8 = (int)(niu.six().siy() * (float)n7);
        }
        SFClanConquestConfig.aaa(0, this.getClass().getSimpleName(), this.lje, "handleDamageEventSummaryResponseMessage", "Winner determined, awarding city to them!... Winner = " + stringArray[n8] + " " + String.valueOf(sFGUIDArray[n8]));
        this.aaa(ffh2.bod(), sFGUIDArray[n8], stringArray[n8], false);
    }

    private void aaa(fhj fhj2) {
        SFClanConquestConfig.aaa(1, this.getClass().getSimpleName(), this.lje, "handleConquestSystemExtendCountdownTimerRequestMessage", "Extend count-down timer request message received! Message = " + String.valueOf(fhj2));
        if (!this.ekq()) {
            this.aab(fhj2);
            return;
        }
        for (boi boi2 : this.lra) {
            boi2.receiveMessage(fhj2);
        }
    }

    private void aaa(fgv fgv2) {
        if (this.ekq()) {
            for (boi boi2 : this.lra) {
                boi2.aai(fgv2.axt(), fgv2.eyp());
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleSystemMessageSendingErrorMessage", "Message delivery failed! Failed Message Type = " + gxy2.lpb() + ", Intended Recipient = " + String.valueOf(gxy2.lpe()));
        if (gxy2.akci == 18702 && net.cdvn != null && net.cdvn.equals(gxy2.lpe())) {
            boolean bl;
            boolean bl2 = bl = this.cdha && gxy2.lpc() == this.cdhc;
            if (bl) {
                this.cdha = false;
                this.cdhc = -1;
            }
            SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleSystemMessageSendingErrorMessage", "Territory gateway-glyph gate query could not be delivered (Check #11a)... failing OPEN, siege allowed! Failed tag = " + gxy2.lpc() + ", gate still outstanding = " + bl);
            if (bl && this.lqx && this.lrc != null && this.lrd != null) {
                this.unq();
            }
            return;
        }
        switch (gxy2.akci) {
            case 12812: 
            case 17415: 
            case 18179: 
            case 18702: 
            case 19997: {
                this.aab(this.lrd, SFClanConquestOperationsResult.GENERIC_ERROR);
                this.ekt();
                break;
            }
            case 19996: {
                int n = (int)(this.lje.efr() - 1L);
                for (boi boi2 : this.lra) {
                    if (boi2.eii() != n) continue;
                    boi2.ejf();
                    break;
                }
                this.lje.aaw(n);
                break;
            }
            case 12549: 
            case 18696: 
            case 18724: {
                SFClanConquestConfig.aaa(5, this.getClass().getSimpleName(), this.lje, "handleSystemMessageSendingErrorMessage", "Failed to contact our city, cannot transfer ownership!!! CityGUID = " + String.valueOf(gxy2.lpe()));
                assert (false);
                break;
            }
        }
    }

    private void aab(epg epg2) {
        boolean bl = false;
        if (this.ekq()) {
            for (boi boi2 : this.lra) {
                if (!boi2.aaa(epg2)) continue;
                bl = true;
                break;
            }
        }
        if (!bl) {
            if (this.lrj == null) {
                this.lrj = ner.rzl();
            }
            this.lrj.add(epg2);
        }
    }

    @Override
    public String toString() {
        String string = "Clan = " + this.lje.awc() + " " + String.valueOf(this.lje.getGUID());
        String string2 = "Active Challenges = " + (this.ekq() ? "0" : Integer.toString(this.lra.size()));
        return this.getClass().getSimpleName() + " :: " + string + " : " + string2;
    }
}

