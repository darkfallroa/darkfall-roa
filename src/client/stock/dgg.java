// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFContextSession;
import spenefett.gamelogic.framework.object.session.SFContextSession$States;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.framework.object.session.SFSessionHandler;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class dgg
extends dge {
    private cuv oxy = null;
    private int dah = 1;
    private SFContextSession vrk = null;
    private SFVector3 vrl = null;
    private SFListItemTree ResourceTree = SFGamelogicInfo.sby();

    @Override
    public cuu gpr() {
        return this.oxy;
    }

    public void aaa(cuv cuv2) {
        this.oxy = cuv2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4866: {
                this.aaa((gka)sFMessageBase);
                break;
            }
            case 4871: {
                this.aaa((gkh)sFMessageBase);
                break;
            }
            case 4873: {
                this.aaa((gkj)sFMessageBase);
                break;
            }
            case 4875: {
                this.aaa((gkl)sFMessageBase);
                break;
            }
            case 4877: {
                this.aaa((gkn)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            case 27650: {
                this.aaa((gjn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(gjz gjz2) {
        if (gjz2.hjo <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginBankMessage() SessionID is invalid.");
            return;
        }
        dft dft2 = (dft)this.bvv(gjz2.hjo);
        if (dft2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginBankMessage() A sessionhandler with sessionID=" + gjz2.hjo + " already exists.");
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginBankMessage() " + String.valueOf(dft2));
            return;
        }
        dft2 = (dft)this.aaa(SFSessionConstants$SessionTypes.SESSION_BANK, gjz2);
        this.vrh.add(dft2);
        this.MessageDelegator.aaa(dft2);
        dft2.receiveMessage(gjz2);
    }

    @Override
    protected void aaa(gkb gkb2) {
        if (gkb2.hjo <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginCraftingMessage() SessionID is invalid.");
            return;
        }
        if (this.ika()) {
            return;
        }
        dfw dfw2 = (dfw)this.bvv(gkb2.hjo);
        if (dfw2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginCraftingMessage() A sessionhandler with sessionID=" + gkb2.hjo + " already exists.");
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginCraftingMessage() " + String.valueOf(dfw2));
            return;
        }
        this.vqp = gkb2.vqp;
        dfw2 = (dfw)this.aaa(SFSessionConstants$SessionTypes.SESSION_CRAFTING, gkb2);
        this.vrh.add(dfw2);
        this.MessageDelegator.aaa(dfw2);
        dfw2.receiveMessage(gkb2);
    }

    @Override
    protected void aaa(gkd gkd2) {
        if (gkd2.hjo <= 0) {
            return;
        }
        dfw dfw2 = (dfw)this.aab(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
        if (dfw2 != null) {
            return;
        }
        dgc dgc2 = (dgc)this.bvv(gkd2.hjo);
        if (dgc2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginMarketMessage() A session handler with this session ID already exists " + String.valueOf(dgc2));
            return;
        }
        dgc2 = (dgc)this.aaa(SFSessionConstants$SessionTypes.SESSION_MARKET, gkd2);
        this.vrh.add(dgc2);
        this.MessageDelegator.aaa(dgc2);
        dgc2.receiveMessage(gkd2);
    }

    @Override
    protected void aaa(gkc gkc2) {
        if (gkc2.hjo <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginEnchantingMessage() SessionID is invalid.");
            return;
        }
        if (this.ika()) {
            return;
        }
        dfz dfz2 = (dfz)this.bvv(gkc2.hjo);
        if (dfz2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginEnchantingMessage() A sessionhandler with sessionID=" + gkc2.hjo + " already exists.");
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginEnchantingMessage() " + String.valueOf(dfz2));
            return;
        }
        dfz2 = (dfz)this.aaa(SFSessionConstants$SessionTypes.SESSION_ENCHANTING, gkc2);
        this.vrh.add(dfz2);
        this.MessageDelegator.aaa(dfz2);
        dfz2.receiveMessage(gkc2);
    }

    @Override
    protected void aaa(gkg gkg2) {
        if (gkg2.hjo <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginStorageMessage() SessionID is invalid.");
            return;
        }
        dgl dgl2 = (dgl)this.bvv(gkg2.hjo);
        if (dgl2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginStorageMessage() A sessionhandler with sessionID=" + gkg2.hjo + " already exists.");
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginStorageMessage() " + String.valueOf(dgl2));
            return;
        }
        dgl2 = (dgl)this.aaa(SFSessionConstants$SessionTypes.SESSION_STORAGE, gkg2);
        this.vrh.add(dgl2);
        this.MessageDelegator.aaa(dgl2);
        dgl2.receiveMessage(gkg2);
    }

    @Override
    protected void aaa(gki gki2) {
        if (gki2.hjo <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginVendorMessage() SessionID is invalid.");
            return;
        }
        if (this.ika()) {
            return;
        }
        dgu dgu2 = (dgu)this.bvv(gki2.hjo);
        if (dgu2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginVendorMessage() A sessionhandler with sessionID=" + gki2.hjo + " already exists.");
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginVendorMessage() " + String.valueOf(dgu2));
            return;
        }
        dgu2 = (dgu)this.aaa(SFSessionConstants$SessionTypes.SESSION_VENDOR, gki2);
        this.vrh.add(dgu2);
        this.MessageDelegator.aaa(dgu2);
        dgu2.receiveMessage(gki2);
    }

    private SFSessionHandler aaa(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes, gke gke2) {
        assert (sFSessionConstants$SessionTypes != null);
        assert (gke2 != null);
        assert (gke2.hjo > 0);
        SFSessionHandler sFSessionHandler = null;
        switch (sFSessionConstants$SessionTypes) {
            case SESSION_BANK: {
                sFSessionHandler = new dft(gke2.hjo);
                break;
            }
            case SESSION_CRAFTING: {
                sFSessionHandler = new dfw(gke2.hjo);
                break;
            }
            case SESSION_MARKET: {
                sFSessionHandler = new dgc(gke2.hjo);
                break;
            }
            case SESSION_ENCHANTING: {
                sFSessionHandler = new dfz(gke2.hjo);
                break;
            }
            case SESSION_STORAGE: {
                sFSessionHandler = new dgl(gke2.hjo);
                break;
            }
            case SESSION_TRADING: {
                sFSessionHandler = new dgo(gke2.hjo);
                break;
            }
            case SESSION_VENDOR: {
                sFSessionHandler = new dgu(gke2.hjo);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerSessionManagerClient", "createSessionHandler() Unhandled sessiontype provided: " + String.valueOf((Object)sFSessionConstants$SessionTypes));
                return null;
            }
        }
        sFSessionHandler.setGUID(net.acu(gke2.aej(), this.GUID.getNodeID()));
        sFSessionHandler.aaa(this);
        return sFSessionHandler;
    }

    private SFGUID ijt() {
        return this.oxy.fpd();
    }

    private void aaa(gkh gkh2) {
        if (gkh2.hjo <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginTradingMessage() SessionID is invalid.");
            return;
        }
        dgo dgo2 = (dgo)this.bvv(gkh2.hjo);
        if (dgo2 != null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginTradingMessage() A sessionhandler with sessionID=" + gkh2.hjo + " already exists.");
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginTradingMessage() " + String.valueOf(dgo2));
            return;
        }
        dgo2 = (dgo)this.aaa(SFSessionConstants$SessionTypes.SESSION_TRADING, gkh2);
        this.vrh.add(dgo2);
        this.MessageDelegator.aaa(dgo2);
        dgo2.receiveMessage(gkh2);
    }

    private void aaa(gkp gkp2) {
        if (gkp2.ajgh) {
            this.vqp = true;
            SFSessionHandler sFSessionHandler = this.aab(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
            if (sFSessionHandler == null) {
                nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionEndRequest() Could not find a crafting sessionhandler.");
                return;
            }
            sFSessionHandler.receiveMessage(gkp2);
        } else if (gkp2.ajgi) {
            SFSessionHandler sFSessionHandler = this.aab(SFSessionConstants$SessionTypes.SESSION_ENCHANTING);
            if (sFSessionHandler == null) {
                nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionEndRequest() Could not find an enchanting sessionhandler.");
                return;
            }
            sFSessionHandler.receiveMessage(gkp2);
        } else {
            nhv.aav(5, "SFPlayerSessionManagerClient", "sendSessionContextEndMessage() Unknown session requested ended.");
            return;
        }
    }

    @Override
    protected final void baj(SFGUID sFGUID) {
        assert (this.vrk != null);
        assert (sFGUID != null);
        nhv.aav(5, "SFPlayerSessionManagerClient", "handleMeshObjectNotFound() MeshObject " + String.valueOf(sFGUID) + " was not found.");
        this.vrk.vql = false;
        this.iju();
    }

    @Override
    protected void aau(SFVector3 sFVector3, nir nir2) {
        if (this.vrk == null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() ContextSession is null.");
            assert (false);
            return;
        }
        this.vrk.vql = false;
        if (sFVector3 == null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() Position is null for meshobject " + String.valueOf(this.vrk.dho));
            this.iju();
            return;
        }
        if (this.vrk.vqm) {
            this.iju();
            return;
        }
        if (!this.wib() && !this.bvw(this.vrk.ResourceType)) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() PlayerObject has invalid objectstate.");
            this.iju();
            return;
        }
        switch (this.vrk.vqi) {
            case AWAITING_REQUESTING_COMMAND_LIST: {
                if (SFResourceConstants.brg(this.vrk.ResourceType)) {
                    if (this.vrk.nla != null && this.ban(this.vrk.nla) && !this.ResourceTree.adz(this.vrk.ResourceType, SFResourceConstants.uub)) {
                        this.vrk.vqi = SFContextSession$States.IDLE;
                        this.vrk.vqj = new int[]{SFContextConstants$ContextCommandTypes.UNSPAWN_OBJECT.ordinal()};
                        this.abh(this.vrk.vqj);
                    } else {
                        this.vrk = null;
                    }
                    return;
                }
                this.vrk.vqi = SFContextSession$States.AWAITING_COMMAND_LIST;
                gkk gkk2 = (gkk)this.MessageDelegator.aap(4874, this.GUID, this.ijt());
                gkk2.nhn = this.vrk.nhn;
                gkk2.dho = this.vrk.dho;
                gkk2.nla = this.vrk.nla;
                gkk2.ResourceType = this.vrk.ResourceType;
                this.MessageDelegator.abd(gkk2);
                break;
            }
            case AWAITING_SENDING_COMMAND: {
                SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(this.vrk.vqn.ajgf);
                if (sFContextConstants$ContextCommandTypes == null) {
                    nhv.aav(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() Invalid contextcommandtype provided: " + this.vrk.vqn.ajgf);
                    this.iju();
                    return;
                }
                if (sFContextConstants$ContextCommandTypes == SFContextConstants$ContextCommandTypes.UNSPAWN_OBJECT && SFResourceConstants.brg(this.vrk.ResourceType)) {
                    if (this.vrk.ResourceType == SFResourceConstants.utu) {
                        if (this.vrk.nla == null || SFGUID.RESERVED_GUID.equals(this.vrk.nla)) {
                            nhv.aav(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() Ships helm has no owned object (" + String.valueOf(this.vrk.nla) + ") - not asking it for an owner.");
                            this.iju();
                            return;
                        }
                        gjm gjm2 = (gjm)this.MessageDelegator.aap(27649, this.GUID, this.vrk.nla);
                        this.MessageDelegator.abd(gjm2);
                        this.vrl = sFVector3;
                        return;
                    }
                    grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                    grh2.SkillType = SFSkillConstants.weh;
                    grh2.ConfigType = 12;
                    grh2.TargetObjectGUID = this.vrk.nla;
                    grh2.njt = this.vrk.dho;
                    grh2.TargetResourceType = this.vrk.ResourceType;
                    grh2.TargetPosition = sFVector3;
                    this.oxy.receiveMessage(grh2);
                } else if (sFContextConstants$ContextCommandTypes == SFContextConstants$ContextCommandTypes.HOLDING_PROSPERITY) {
                    grh grh3 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
                    grh3.SkillType = SFSkillConstants.vyf;
                    grh3.ConfigType = 268;
                    grh3.TargetObjectGUID = this.vrk.nla;
                    grh3.njt = this.vrk.dho;
                    grh3.TargetResourceType = this.vrk.ResourceType;
                    grh3.TargetPosition = sFVector3;
                    grh3.xoi = true;
                    this.oxy.receiveMessage(grh3);
                } else {
                    gkj gkj2 = this.vrk.vqn;
                    gkj2.aal(this.GUID);
                    gkj2.bfa(this.ijt());
                    gkj2.dho = this.vrk.dho;
                    gkj2.nla = this.vrk.nla;
                    gkj2.ResourceType = this.vrk.ResourceType;
                    gkj2.Position = sFVector3;
                    this.MessageDelegator.abd(gkj2);
                }
                this.iju();
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() Unhandled state of contextsession found: " + String.valueOf((Object)this.vrk.vqi));
                assert (false);
                return;
            }
        }
    }

    private boolean ban(SFGUID sFGUID) {
        cys cys2 = (cys)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (cys2 == null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "canBeUnspawned() Could not find object " + String.valueOf(sFGUID));
            return true;
        }
        return cys2.hut();
    }

    private void iju() {
        if (this.vrk == null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "endContextSession() ContextSession is null.");
            return;
        }
        if (this.vrk.vqk) {
            this.ijv();
        }
        if (this.vrk.vql) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "endContextSession() Ending contextsession while awaiting meshobject position.");
            nhv.aav(5, "SFPlayerSessionManagerClient", "endContextSession() " + String.valueOf(this.vrk));
        }
        this.vrk = null;
    }

    private void aaa(gka gka2) {
        if (gka2.dho == null) {
            nhv.aav(5, "SFPlayerSessionManagerServer", "handleSessionBeginContextMessage() MeshObjectGUID is null.");
            return;
        }
        if (gka2.ResourceType <= 0) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginContextMessage() ResourceType is invalid.");
            return;
        }
        if (this.vrk != null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginContextMessage() A contextsession already exists.");
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginContextMessage() " + String.valueOf(this.vrk));
            return;
        }
        if (!this.oxy.hah().goy().fnf()) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionBeginContextMessage() PlayerObject is not alive.");
            return;
        }
        this.vrk = new SFContextSession();
        this.vrk.vqi = SFContextSession$States.AWAITING_REQUESTING_COMMAND_LIST;
        this.vrk.dho = gka2.dho;
        this.vrk.nla = gka2.nla;
        this.vrk.ResourceType = gka2.ResourceType;
        this.vrk.nhn = this.dah++;
        this.vrk.vql = true;
        if (this.vrk.nla != null && this.vrk.nla.equals(net.boys)) {
            this.bal(this.vrk.dho);
        } else {
            this.bak(this.vrk.dho);
        }
    }

    private void aaa(gkj gkj2) {
        if (this.vrk == null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandMessage() No context session is created.");
            return;
        }
        if (gkj2.ajgf < 0) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (gkj2.ajgf >= SFContextConstants$ContextCommandTypes.values().length) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (this.vrk == null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandMessage() No contextsession exists.");
            return;
        }
        if (this.vrk.vql) {
            return;
        }
        assert (this.vrk.vqj != null);
        assert (!this.vrk.vql);
        this.vrk.vqi = SFContextSession$States.AWAITING_SENDING_COMMAND;
        this.vrk.vqn = gkj2;
        this.vrk.vql = true;
        if (this.vrk.nla != null && this.vrk.nla.equals(net.boys)) {
            this.bal(this.vrk.dho);
        } else {
            this.bak(this.vrk.dho);
        }
    }

    private void aaa(gkl gkl2) {
        if (this.vrk == null) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandsResponse() No contextsession exists.");
            return;
        }
        if (this.vrk.nhn != gkl2.nhn) {
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandsResponse() ContextSession.MessageTag=" + this.vrk.nhn);
            nhv.aav(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandsResponse() Message.MessageTag=" + gkl2.nhn);
            return;
        }
        assert (this.vrk.vqi == SFContextSession$States.AWAITING_COMMAND_LIST);
        this.vrk.vqi = SFContextSession$States.IDLE;
        if (gkl2.vqj == null || gkl2.vqj.length == 0) {
            this.iju();
            return;
        }
        this.vrk.vqj = rbv.aea(this.adi(gkl2.vqj));
        this.vrk.vqj = rbv.aab(this.vrk.vqj, rpc.fhp(this.bwn(this.vrk.nla)));
        if (this.vrk.vqj.length == 0) {
            this.iju();
            return;
        }
        this.abh(this.vrk.vqj);
    }

    private int[] adi(int[] nArray) {
        if (nArray == null || nArray.length == 0) {
            return nArray;
        }
        if (this.vrk == null || this.vrk.nla == null) {
            return nArray;
        }
        if (!this.ResourceTree.adz(this.vrk.ResourceType, SFResourceConstants.urw)) {
            return nArray;
        }
        if (!this.bpl(this.vrk.nla)) {
            return nArray;
        }
        int[] nArray2 = rbv.adu(nArray);
        if (nArray2 == nArray) {
            return nArray;
        }
        return nArray2;
    }

    private boolean bpl(SFGUID sFGUID) {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (!(sFObject instanceof cre)) {
            return false;
        }
        cre cre2 = (cre)sFObject;
        if (cre2.gvy() == null) {
            return false;
        }
        afm afm2 = cre2.gvy().acx(1328);
        if (!(afm2 instanceof agi)) {
            return false;
        }
        return SFDarkfallConfig.cbl(((agi)afm2).aqc());
    }

    private boolean wib() {
        if (this.vrk == null || this.vrk.nla == null) {
            return false;
        }
        if (!this.ResourceTree.adz(this.vrk.ResourceType, SFResourceConstants.ury) && !this.ResourceTree.adz(this.vrk.ResourceType, SFResourceConstants.urz)) {
            return false;
        }
        if (this.bpl(this.vrk.nla)) {
            return false;
        }
        boolean bl = this.vrk.vqi == SFContextSession$States.AWAITING_SENDING_COMMAND && this.vrk.vqn != null;
        int n = bl ? this.vrk.vqn.ajgf : 0;
        return rbv.aaa(this.btp(this.vrk.nla), bl, n);
    }

    private boolean btp(SFGUID sFGUID) {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (!(sFObject instanceof cre)) {
            return false;
        }
        cre cre2 = (cre)sFObject;
        if (cre2.gvy() == null) {
            return false;
        }
        if (rqz.aac(cre2)) {
            return false;
        }
        afm afm2 = cre2.gvy().acx(9872);
        return afm2 instanceof afu && ((afu)afm2).aom() > 0.0f;
    }

    private void aaa(gkn gkn2) {
        if (this.vrk != null && this.vrk.vql) {
            this.vrk.vqm = true;
            return;
        }
        this.iju();
    }

    private void ijv() {
        gkm gkm2 = (gkm)this.MessageDelegator.aap(4876, this.GUID, net.bpct);
        this.MessageDelegator.abd(gkm2);
    }

    private void abh(int[] nArray) {
        assert (nArray != null);
        assert (nArray.length > 0);
        hkk[] hkkArray = new hkk[nArray.length];
        int n = hkkArray.length;
        for (int i = 0; i < n; ++i) {
            SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(nArray[i]);
            if (sFContextConstants$ContextCommandTypes == null) continue;
            nlg nlg2 = sFContextConstants$ContextCommandTypes.getUtterance();
            if (sFContextConstants$ContextCommandTypes == SFContextConstants$ContextCommandTypes.CHAOS_BINDSTONE_CANCEL_CHALLENGE) {
                nlg2 = rbv.xfr();
            }
            boolean bl = false;
            if (sFContextConstants$ContextCommandTypes == SFContextConstants$ContextCommandTypes.OPEN_PERSONAL_ACCOUNT2 && !this.ijw()) {
                bl = true;
                nlg2 = nfb.bskg;
            }
            hkkArray[i] = new hkk(sFContextConstants$ContextCommandTypes.ordinal(), nlg2, bl);
        }
        if (hkkArray.length == 1) {
            gkj gkj2 = (gkj)this.MessageDelegator.aap(4873, this.GUID, this.GUID);
            gkj2.ajgf = hkkArray[0].alno;
            this.aaa(gkj2);
            return;
        }
        this.vrk.vqk = true;
        fqh fqh2 = (fqh)this.MessageDelegator.aap(2567, this.GUID, net.bpct);
        fqh2.aaa(hkkArray);
        this.MessageDelegator.abd(fqh2);
    }

    private int bwn(SFGUID sFGUID) {
        if (sFGUID == null || this.MessageDelegator == null) {
            return 0;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (!(sFObject instanceof cre)) {
            return 0;
        }
        cre cre2 = (cre)sFObject;
        if (cre2.gvy() == null) {
            return 0;
        }
        afm afm2 = cre2.gvy().acx(9891);
        return afm2 instanceof afx ? ((afx)afm2).aop() : 0;
    }

    private boolean ijw() {
        afx afx2 = this.gpr().gvx().adi(4099);
        return afx2 != null && afx2.aop() > 0;
    }

    private void aaa(gjn gjn2) {
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, this.GUID);
        grh2.SkillType = SFSkillConstants.weh;
        grh2.ConfigType = 12;
        grh2.TargetObjectGUID = gjn2.liv();
        grh2.njt = gjn2.liw();
        grh2.TargetResourceType = gjn2.liu();
        grh2.TargetPosition = this.vrl;
        this.oxy.receiveMessage(grh2);
        this.vrl = null;
        this.iju();
    }

    private int ijx() {
        int n = 0;
        int n2 = this.vrh.size();
        for (int i = 0; i < n2; ++i) {
            if (!(this.vrh.get(i) instanceof dgo)) continue;
            ++n;
        }
        return n;
    }

    public boolean ijy() {
        return this.ijx() > 0;
    }

    public boolean ijz() {
        return this.vrk != null;
    }

    public boolean ika() {
        for (SFSessionHandler sFSessionHandler : this.vrh) {
            if (!(sFSessionHandler instanceof dgc)) continue;
            return true;
        }
        return false;
    }
}

