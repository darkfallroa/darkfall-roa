// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFContextConstants$ContextCommandTypes;
import spenefett.gamelogic.framework.object.session.SFContextSession$States;
import spenefett.gamelogic.framework.object.session.SFSessionConstants$SessionTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class agq
extends jdx {
    private dll iL = null;
    private int jV = 1;
    private llr avj = null;
    private SFVector3 aPM = null;
    private dux ResourceTree = hsj.bvJ();

    @Override
    public knc vK() {
        return this.iL;
    }

    public void a(dll dll2) {
        this.iL = dll2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 4866: {
                this.a((deb)sFMessageBase);
                break;
            }
            case 4871: {
                this.a((cjs)sFMessageBase);
                break;
            }
            case 4873: {
                this.a((hhj)sFMessageBase);
                break;
            }
            case 4875: {
                this.a((jxs)sFMessageBase);
                break;
            }
            case 4877: {
                this.a((add)sFMessageBase);
                break;
            }
            case 4879: {
                this.a((ady)sFMessageBase);
                break;
            }
            case 27650: {
                this.a((may)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void a(cmx cmx2) {
        if (cmx2.hQ <= 0) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginBankMessage() SessionID is invalid.");
            return;
        }
        kvg kvg2 = (kvg)this.EU(cmx2.hQ);
        if (kvg2 != null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginBankMessage() A sessionhandler with sessionID=" + cmx2.hQ + " already exists.");
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginBankMessage() " + kvg2);
            return;
        }
        kvg2 = (kvg)this.a(SFSessionConstants$SessionTypes.SESSION_BANK, cmx2);
        this.jwP.add(kvg2);
        this.MessageDelegator.a(kvg2);
        kvg2.receiveMessage(cmx2);
    }

    @Override
    protected void a(adp adp2) {
        if (adp2.hQ <= 0) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginCraftingMessage() SessionID is invalid.");
            return;
        }
        gff gff2 = (gff)this.EU(adp2.hQ);
        if (gff2 != null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginCraftingMessage() A sessionhandler with sessionID=" + adp2.hQ + " already exists.");
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginCraftingMessage() " + gff2);
            return;
        }
        gff2 = (gff)this.a(SFSessionConstants$SessionTypes.SESSION_CRAFTING, adp2);
        this.jwP.add(gff2);
        this.MessageDelegator.a(gff2);
        gff2.receiveMessage(adp2);
    }

    @Override
    protected void a(dim dim2) {
        if (dim2.hQ <= 0) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginEnchantingMessage() SessionID is invalid.");
            return;
        }
        isa isa2 = (isa)this.EU(dim2.hQ);
        if (isa2 != null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginEnchantingMessage() A sessionhandler with sessionID=" + dim2.hQ + " already exists.");
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginEnchantingMessage() " + isa2);
            return;
        }
        isa2 = (isa)this.a(SFSessionConstants$SessionTypes.SESSION_ENCHANTING, dim2);
        this.jwP.add(isa2);
        this.MessageDelegator.a(isa2);
        isa2.receiveMessage(dim2);
    }

    @Override
    protected void a(dnz dnz2) {
        if (dnz2.hQ <= 0) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginStorageMessage() SessionID is invalid.");
            return;
        }
        gkp gkp2 = (gkp)this.EU(dnz2.hQ);
        if (gkp2 != null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginStorageMessage() A sessionhandler with sessionID=" + dnz2.hQ + " already exists.");
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginStorageMessage() " + gkp2);
            return;
        }
        gkp2 = (gkp)this.a(SFSessionConstants$SessionTypes.SESSION_STORAGE, dnz2);
        this.jwP.add(gkp2);
        this.MessageDelegator.a(gkp2);
        gkp2.receiveMessage(dnz2);
    }

    @Override
    protected void a(leg leg2) {
        if (leg2.hQ <= 0) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginVendorMessage() SessionID is invalid.");
            return;
        }
        ljf ljf2 = (ljf)this.EU(leg2.hQ);
        if (ljf2 != null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginVendorMessage() A sessionhandler with sessionID=" + leg2.hQ + " already exists.");
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginVendorMessage() " + ljf2);
            return;
        }
        ljf2 = (ljf)this.a(SFSessionConstants$SessionTypes.SESSION_VENDOR, leg2);
        this.jwP.add(ljf2);
        this.MessageDelegator.a(ljf2);
        ljf2.receiveMessage(leg2);
    }

    private cbg a(SFSessionConstants$SessionTypes sFSessionConstants$SessionTypes, anl anl2) {
        assert (sFSessionConstants$SessionTypes != null);
        assert (anl2 != null);
        assert (anl2.hQ > 0);
        cbg cbg2 = null;
        switch (sFSessionConstants$SessionTypes) {
            case SESSION_BANK: {
                cbg2 = new kvg(anl2.hQ);
                break;
            }
            case SESSION_CRAFTING: {
                cbg2 = new gff(anl2.hQ);
                break;
            }
            case SESSION_ENCHANTING: {
                cbg2 = new isa(anl2.hQ);
                break;
            }
            case SESSION_STORAGE: {
                cbg2 = new gkp(anl2.hQ);
                break;
            }
            case SESSION_TRADING: {
                cbg2 = new inh(anl2.hQ);
                break;
            }
            case SESSION_VENDOR: {
                cbg2 = new ljf(anl2.hQ);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerSessionManagerClient", "createSessionHandler() Unhandled sessiontype provided: " + (Object)((Object)sFSessionConstants$SessionTypes));
                return null;
            }
        }
        cbg2.setGUID(bvd.i(anl2.cC(), this.GUID.getNodeID()));
        cbg2.a(this);
        return cbg2;
    }

    private SFGUID vL() {
        return this.iL.atH();
    }

    private void a(cjs cjs2) {
        if (cjs2.hQ <= 0) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginTradingMessage() SessionID is invalid.");
            return;
        }
        inh inh2 = (inh)this.EU(cjs2.hQ);
        if (inh2 != null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginTradingMessage() A sessionhandler with sessionID=" + cjs2.hQ + " already exists.");
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginTradingMessage() " + inh2);
            return;
        }
        inh2 = (inh)this.a(SFSessionConstants$SessionTypes.SESSION_TRADING, cjs2);
        this.jwP.add(inh2);
        this.MessageDelegator.a(inh2);
        inh2.receiveMessage(cjs2);
    }

    private void a(ady ady2) {
        if (ady2.aml) {
            cbg cbg2 = this.c(SFSessionConstants$SessionTypes.SESSION_CRAFTING);
            if (cbg2 == null) {
                dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionEndRequest() Could not find a crafting sessionhandler.");
                return;
            }
            cbg2.receiveMessage(ady2);
        } else if (ady2.amm) {
            cbg cbg3 = this.c(SFSessionConstants$SessionTypes.SESSION_ENCHANTING);
            if (cbg3 == null) {
                dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionEndRequest() Could not find an enchanting sessionhandler.");
                return;
            }
            cbg3.receiveMessage(ady2);
        } else {
            dkh.c(5, "SFPlayerSessionManagerClient", "sendSessionContextEndMessage() Unknown session requested ended.");
            return;
        }
    }

    @Override
    protected final void z(SFGUID sFGUID) {
        assert (this.avj != null);
        assert (sFGUID != null);
        dkh.c(5, "SFPlayerSessionManagerClient", "handleMeshObjectNotFound() MeshObject " + sFGUID + " was not found.");
        this.avj.lnu = false;
        this.vM();
    }

    @Override
    protected void y(SFVector3 sFVector3) {
        if (this.avj == null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() ContextSession is null.");
            assert (false);
            return;
        }
        this.avj.lnu = false;
        if (sFVector3 == null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() Position is null for meshobject " + this.avj.bp);
            this.vM();
            return;
        }
        if (this.avj.lnv) {
            this.vM();
            return;
        }
        if (!this.MG(this.avj.ResourceType)) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() PlayerObject has invalid objectstate.");
            this.vM();
            return;
        }
        switch (this.avj.lns) {
            case AWAITING_REQUESTING_COMMAND_LIST: {
                if (lft.Je(this.avj.ResourceType)) {
                    if (this.avj.aau != null && this.bj(this.avj.aau) && !this.ResourceTree.isDescendant(this.avj.ResourceType, lft.ldi)) {
                        this.avj.lns = SFContextSession$States.IDLE;
                        this.avj.jTQ = new int[]{SFContextConstants$ContextCommandTypes.UNSPAWN_OBJECT.ordinal()};
                        this.f(this.avj.jTQ);
                    } else {
                        this.avj = null;
                    }
                    return;
                }
                this.avj.lns = SFContextSession$States.AWAITING_COMMAND_LIST;
                lxl lxl2 = (lxl)this.MessageDelegator.a(4874, this.GUID, this.vL());
                lxl2.bu = this.avj.bu;
                lxl2.bp = this.avj.bp;
                lxl2.aau = this.avj.aau;
                lxl2.ResourceType = this.avj.ResourceType;
                this.MessageDelegator.w(lxl2);
                break;
            }
            case AWAITING_SENDING_COMMAND: {
                SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(this.avj.aPF.hXS);
                if (sFContextConstants$ContextCommandTypes == null) {
                    dkh.c(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() Invalid contextcommandtype provided: " + this.avj.aPF.hXS);
                    this.vM();
                    return;
                }
                if (sFContextConstants$ContextCommandTypes == SFContextConstants$ContextCommandTypes.UNSPAWN_OBJECT && lft.Je(this.avj.ResourceType)) {
                    if (this.avj.ResourceType == lft.ldb) {
                        mba mba2 = (mba)this.MessageDelegator.a(27649, this.GUID, this.avj.aau);
                        this.MessageDelegator.w(mba2);
                        this.aPM = sFVector3;
                        return;
                    }
                    cgs cgs2 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.GUID);
                    cgs2.SkillType = arc.aTa;
                    cgs2.ConfigType = 12;
                    cgs2.TargetObjectGUID = this.avj.aau;
                    cgs2.IU = this.avj.bp;
                    cgs2.TargetResourceType = this.avj.ResourceType;
                    cgs2.TargetPosition = sFVector3;
                    this.iL.receiveMessage(cgs2);
                } else {
                    hhj hhj2 = this.avj.aPF;
                    hhj2.l(this.GUID);
                    hhj2.hD(this.vL());
                    hhj2.bp = this.avj.bp;
                    hhj2.aau = this.avj.aau;
                    hhj2.ResourceType = this.avj.ResourceType;
                    hhj2.Position = sFVector3;
                    this.MessageDelegator.w(hhj2);
                }
                this.vM();
                break;
            }
            default: {
                dkh.c(5, "SFPlayerSessionManagerClient", "handleMeshObjectPosition() Unhandled state of contextsession found: " + (Object)((Object)this.avj.lns));
                assert (false);
                return;
            }
        }
    }

    private boolean bj(SFGUID sFGUID) {
        mp mp2 = (mp)this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (mp2 == null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "canBeUnspawned() Could not find object " + sFGUID);
            return true;
        }
        return mp2.jD();
    }

    private void vM() {
        if (this.avj == null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "endContextSession() ContextSession is null.");
            return;
        }
        if (this.avj.lnt) {
            this.vN();
        }
        if (this.avj.lnu) {
            dkh.c(5, "SFPlayerSessionManagerClient", "endContextSession() Ending contextsession while awaiting meshobject position.");
            dkh.c(5, "SFPlayerSessionManagerClient", "endContextSession() " + this.avj);
        }
        this.avj = null;
    }

    private void a(deb deb2) {
        if (deb2.bp == null) {
            dkh.c(5, "SFPlayerSessionManagerServer", "handleSessionBeginContextMessage() MeshObjectGUID is null.");
            return;
        }
        if (deb2.ResourceType <= 0) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginContextMessage() ResourceType is invalid.");
            return;
        }
        if (this.avj != null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginContextMessage() A contextsession already exists.");
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginContextMessage() " + this.avj);
            return;
        }
        if (!this.iL.iH().LI().isAlive()) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionBeginContextMessage() PlayerObject is not alive.");
            return;
        }
        this.avj = new llr();
        this.avj.lns = SFContextSession$States.AWAITING_REQUESTING_COMMAND_LIST;
        this.avj.bp = deb2.bp;
        this.avj.aau = deb2.aau;
        this.avj.ResourceType = deb2.ResourceType;
        this.avj.bu = this.jV++;
        this.avj.lnu = true;
        if (this.avj.aau != null && this.avj.aau.equals(bvd.cVR)) {
            this.kD(this.avj.bp);
        } else {
            this.kC(this.avj.bp);
        }
    }

    private void a(hhj hhj2) {
        if (this.avj == null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandMessage() No context session is created.");
            return;
        }
        if (hhj2.hXS < 0) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (hhj2.hXS >= SFContextConstants$ContextCommandTypes.values().length) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandMessage() ContextCommandType is invalid.");
            return;
        }
        if (this.avj == null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandMessage() No contextsession exists.");
            return;
        }
        if (this.avj.lnu) {
            return;
        }
        assert (this.avj.jTQ != null);
        assert (!this.avj.lnu);
        this.avj.lns = SFContextSession$States.AWAITING_SENDING_COMMAND;
        this.avj.aPF = hhj2;
        this.avj.lnu = true;
        if (this.avj.aau != null && this.avj.aau.equals(bvd.cVR)) {
            this.kD(this.avj.bp);
        } else {
            this.kC(this.avj.bp);
        }
    }

    private void a(jxs jxs2) {
        if (this.avj == null) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandsResponse() No contextsession exists.");
            return;
        }
        if (this.avj.bu != jxs2.bu) {
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandsResponse() ContextSession.MessageTag=" + this.avj.bu);
            dkh.c(5, "SFPlayerSessionManagerClient", "handleSessionContextCommandsResponse() Message.MessageTag=" + jxs2.bu);
            return;
        }
        assert (this.avj.lns == SFContextSession$States.AWAITING_COMMAND_LIST);
        this.avj.lns = SFContextSession$States.IDLE;
        if (jxs2.jTQ == null || jxs2.jTQ.length == 0) {
            this.vM();
            return;
        }
        this.avj.jTQ = jxs2.jTQ;
        this.f(this.avj.jTQ);
    }

    private void a(add add2) {
        if (this.avj != null && this.avj.lnu) {
            this.avj.lnv = true;
            return;
        }
        this.vM();
    }

    private void vN() {
        hzm hzm2 = (hzm)this.MessageDelegator.a(4876, this.GUID, bvd.cXH);
        this.MessageDelegator.w(hzm2);
    }

    private void f(int[] nArray) {
        assert (nArray != null);
        assert (nArray.length > 0);
        kbr[] kbrArray = new kbr[nArray.length];
        int n2 = kbrArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            lns lns2;
            SFContextConstants$ContextCommandTypes sFContextConstants$ContextCommandTypes = SFContextConstants$ContextCommandTypes.getContextCommandType(nArray[i2]);
            switch (sFContextConstants$ContextCommandTypes) {
                case BIND_TO_CITY: {
                    lns2 = new lns("Bind to city");
                    break;
                }
                case BUILD_CITY: {
                    lns2 = new lns("Build city");
                    break;
                }
                case INVITE_PLAYER_TO_HOUSE: {
                    lns2 = new lns("Invite to house");
                    break;
                }
                case INVITE_TO_CLAN: {
                    lns2 = new lns("Invite to clan");
                    break;
                }
                case INVITE_TO_PARTY: {
                    lns2 = new lns("Invite to party");
                    break;
                }
                case OPEN_CLAN_ACCOUNT: {
                    lns2 = new lns("Open clan bank");
                    break;
                }
                case OPEN_LOCAL_SAFE: {
                    lns2 = new lns("Open local bank");
                    break;
                }
                case OPEN_PERSONAL_ACCOUNT: {
                    lns2 = new lns("Open bank");
                    break;
                }
                case PAY_HOUSE_TAXES: {
                    lns2 = new lns("Pay house taxes");
                    break;
                }
                case START_PLAYER_TRADE: {
                    lns2 = new lns("Start trade");
                    break;
                }
                case WHISPER_TO_PLAYER: {
                    lns2 = new lns("Whisper");
                    break;
                }
                case TRANSFER_HOUSE_TO_PLAYER: {
                    lns2 = new lns("Transfer house to player");
                    break;
                }
                case UNSPAWN_OBJECT: {
                    lns2 = new lns("Unspawn");
                    break;
                }
                default: {
                    lns2 = new lns(sFContextConstants$ContextCommandTypes.name());
                }
            }
            kbrArray[i2] = new kbr(sFContextConstants$ContextCommandTypes.ordinal(), lns2, false);
        }
        this.avj.lnt = true;
        afj afj2 = (afj)this.MessageDelegator.a(2567, this.GUID, bvd.cXH);
        afj2.a(kbrArray);
        this.MessageDelegator.w(afj2);
    }

    private void a(may may2) {
        cgs cgs2 = (cgs)this.MessageDelegator.a(4617, this.GUID, this.GUID);
        cgs2.SkillType = arc.aTa;
        cgs2.ConfigType = 12;
        cgs2.TargetObjectGUID = may2.cvN();
        cgs2.IU = may2.cvO();
        cgs2.TargetResourceType = may2.cvM();
        cgs2.TargetPosition = this.aPM;
        this.iL.receiveMessage(cgs2);
        this.aPM = null;
        this.vM();
    }
}

