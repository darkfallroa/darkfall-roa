// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class lzq
extends esw {
    private SFGUID IW;
    private SFGUID bU;
    private izn lEq = null;
    private izn lEr = null;
    private aem lEs = null;
    private aem lEt = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 23304: {
                this.b((day)sFMessageBase);
                break;
            }
            case 23300: {
                this.b((izn)sFMessageBase);
                break;
            }
            case 12812: {
                this.b((aem)sFMessageBase);
                break;
            }
            case 13887: {
                this.a((iwd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aAC() {
        this.MessageDelegator.bv(this.GUID);
        this.MessageDelegator.gA(this.GUID);
    }

    private void b(izn izn2) {
        if (!izn2.cC().equals(this.IW) && !izn2.cC().equals(this.bU)) {
            assert (false);
            return;
        }
        if (izn2.cC().equals(this.IW)) {
            this.lEq = izn2;
        }
        if (izn2.cC().equals(this.bU)) {
            this.lEr = izn2;
        }
        if (this.lEq == null || this.lEr == null) {
            return;
        }
        if (this.lEq.kS < 0 || this.lEr.iAe || this.lEr.kS < 0) {
            this.aAC();
            return;
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.IW);
        this.MessageDelegator.w(gmi2);
        gmi gmi3 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.bU);
        this.MessageDelegator.w(gmi3);
    }

    private void b(aem aem2) {
        if (!aem2.cC().equals(this.IW) && !aem2.cC().equals(this.bU)) {
            assert (false);
            return;
        }
        if (aem2.cC().equals(this.IW)) {
            this.lEs = aem2;
        }
        if (aem2.cC().equals(this.bU)) {
            this.lEt = aem2;
        }
        if (this.lEs == null || this.lEt == null) {
            return;
        }
        if (!igs.bC(this.lEs.uw(), this.lEt.uw())) {
            this.aAC();
            return;
        }
        if (this.lEs.uz() != null && this.lEs.uz().equals(this.lEt.uz())) {
            this.aAC();
            return;
        }
        if (this.lEs.nu() != null) {
            if (this.lEs.nu().equals(this.lEt.nu())) {
                this.aAC();
                return;
            }
            if (this.lEt.nu() != null) {
                ako ako2 = (ako)this.MessageDelegator.a(13886, this.GUID, this.lEt.nu());
                ako2.mP(true);
                ako2.L = this.lEs.nu();
                this.MessageDelegator.w(ako2);
                return;
            }
        }
        dpm dpm2 = (dpm)this.MessageDelegator.a(23303, this.getGUID(), this.IW);
        dpm2.Magnitude = -10.0f;
        dpm2.TargetObjectGUID = this.bU;
        this.MessageDelegator.w(dpm2);
        this.aAC();
    }

    private void a(iwd iwd2) {
        SFClanPoliticsTypes sFClanPoliticsTypes = SFClanPoliticsTypes.getValueByOrdinal(iwd2.jjR);
        if (sFClanPoliticsTypes == null) {
            dkh.c(5, "SFAlignmentObjectDamagedHarvester", "handleClanRelationToClanResponse() Invalid ClanPoliticsTypeOrdinal provided: " + iwd2.jjR);
            assert (false);
            this.aAC();
            return;
        }
        switch (sFClanPoliticsTypes) {
            case ALLIED: {
                this.aAC();
                break;
            }
            case ENEMY: 
            case PEACE_TREATY_ACCEPT: 
            case PEACE_TREATY_CANCEL: 
            case PEACE_TREATY_OFFER: 
            case PEACE_TREATY_REJECT: {
                this.aAC();
                break;
            }
            default: {
                dpm dpm2 = (dpm)this.MessageDelegator.a(23303, this.getGUID(), this.IW);
                dpm2.Magnitude = -10.0f;
                dpm2.TargetObjectGUID = this.bU;
                this.MessageDelegator.w(dpm2);
                this.aAC();
            }
        }
    }

    private void b(day day2) {
        if (day2.elp == null) {
            this.aAC();
            return;
        }
        if (day2.elo == null) {
            this.aAC();
            return;
        }
        this.IW = day2.elp;
        this.bU = day2.elo;
        if (!hip.bqA() && this.IW.equals(this.bU)) {
            this.aAC();
            return;
        }
        bnv bnv2 = (bnv)this.MessageDelegator.a(23299, this.getGUID(), this.IW);
        this.MessageDelegator.w(bnv2);
        bnv bnv3 = (bnv)this.MessageDelegator.a(23299, this.getGUID(), this.bU);
        this.MessageDelegator.w(bnv3);
    }
}

