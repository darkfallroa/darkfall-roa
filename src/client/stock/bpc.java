// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestAttackerLossCondition;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestWagerDivision;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$ValidationResult;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bpc
extends cgf {
    private int dks = 0;
    private Map dkr = null;

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 20020: {
                this.aaa((fgw)sFMessageBase);
                break;
            }
            case 20022: {
                this.aaa((fgi)sFMessageBase);
                break;
            }
            case 18738: {
                this.aaa((ewq)sFMessageBase);
                break;
            }
            case 20014: {
                this.aaa((fhi)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fgw fgw2, boolean bl) {
        fgx fgx2 = (fgx)this.MessageDelegator.aap(20021, this.GUID, fgw2.aej());
        this.MessageDelegator.aab(fgw2, fgx2);
        fgx2.cib(bl ? 1 : 0);
        this.MessageDelegator.abd(fgx2);
    }

    private void awt(int n) {
        ewp ewp2 = (ewp)this.MessageDelegator.aap(18737, this.GUID, net.bpcc);
        ewp2.blt(n);
        this.MessageDelegator.abd(ewp2);
    }

    private void aai(int n, SFGUID sFGUID, SFGUID sFGUID2) {
        fhh fhh2 = (fhh)this.MessageDelegator.aap(20013, this.GUID, sFGUID);
        fhh2.blt(n);
        fhh2.als(sFGUID2);
        this.MessageDelegator.abd(fhh2);
    }

    private void aaa(fgi fgi2, bon[] bonArray) {
        fgj fgj2 = (fgj)this.MessageDelegator.aap(20023, this.GUID, fgi2.aej());
        this.MessageDelegator.aab(fgi2, fgj2);
        fgj2.aaa(bonArray == null ? new bon[]{} : bonArray);
        this.MessageDelegator.abd(fgj2);
    }

    private void aaa(fgw fgw2) {
        if (!fgw2.aej().equals(net.aagg)) {
            this.aaa(fgw2, false);
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestSetConfigurationSettingRequestMessage() : Request received from non-distributed source... only requests from the game-logic distributor will be processed!... Request = " + String.valueOf(fgw2));
            assert (false);
            return;
        }
        SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(fgw2.kxa());
        switch (sFClanConquestConfig$SettingID.getDataType()) {
            case TIMER: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fgw2.kxc());
                if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.aaa(fgw2, false);
                    return;
                }
                SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, fgw2.kxc());
                break;
            }
            case FLOAT: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fgw2.aom());
                if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.aaa(fgw2, false);
                    return;
                }
                SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, fgw2.aom());
                break;
            }
            case INTEGER: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fgw2.kxb());
                if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.aaa(fgw2, false);
                    return;
                }
                SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, fgw2.kxb());
                break;
            }
            case BOOLEAN: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fgw2.aoa());
                if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.aaa(fgw2, false);
                    return;
                }
                SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, fgw2.aoa());
                break;
            }
            case STRING: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, fgw2.aqc());
                if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.aaa(fgw2, false);
                    return;
                }
                SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, fgw2.aqc());
                break;
            }
            case INTEGER_ARRAY: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult;
                String[] stringArray = fgw2.aqc().split(",");
                int[] nArray = new int[stringArray.length];
                for (int i = 0; i < stringArray.length; ++i) {
                    try {
                        nArray[i] = Integer.parseInt(stringArray[i]);
                        continue;
                    }
                    catch (NumberFormatException numberFormatException) {
                        nArray = null;
                        break;
                    }
                }
                if ((sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, nArray)) != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.aaa(fgw2, false);
                    return;
                }
                SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, nArray);
                break;
            }
            case ENUMERATION: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult;
                Enum enum_ = SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseByName(fgw2.aqc());
                if (enum_ == null) {
                    enum_ = SFClanConquestConfig$SFClanConquestWagerDivision.getWagerDivisionByName(fgw2.aqc());
                }
                if (enum_ == null) {
                    enum_ = SFClanConquestConfig$SFClanConquestAttackerLossCondition.getLossConditionByName(fgw2.aqc());
                }
                if ((sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, enum_)) != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.aaa(fgw2, false);
                    return;
                }
                SFClanConquestConfig.aaa(sFClanConquestConfig$SettingID, enum_);
                break;
            }
        }
        this.aaa(fgw2, true);
    }

    private void aaa(fgi fgi2) {
        Integer n = this.dks++;
        Set set2 = ner.rzl();
        nlc nlc2 = new nlc(0, fgi2, set2);
        if (this.dkr == null) {
            this.dkr = ner.rzk();
        }
        this.dkr.put(n, nlc2);
        this.awt(n);
    }

    private void aaa(ewq ewq2) {
        nlc nlc2;
        nlc nlc3 = nlc2 = this.dkr == null ? null : (nlc)this.dkr.get(ewq2.hqo());
        if (nlc2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleCityListResponseMessage() : City list response received, but no matching request can be located!... Response = " + String.valueOf(ewq2));
            assert (false);
            return;
        }
        int n = 0;
        for (int i = 0; i < ewq2.aght.length; ++i) {
            if (ewq2.aghw[i].equals(net.boys)) continue;
            ++n;
            this.aai(ewq2.hqo(), ewq2.aghw[i], ewq2.aght[i]);
        }
        if (n == 0) {
            this.aaa((fgi)nlc2.bszw, null);
            this.dkr.remove(ewq2.hqo());
        } else {
            nlc2.bszv = n;
        }
    }

    private void aaa(fhi fhi2) {
        nlc nlc2;
        nlc nlc3 = nlc2 = this.dkr == null ? null : (nlc)this.dkr.get(fhi2.hqo());
        if (nlc2 == null) {
            nhv.aav(5, this.getClass().getSimpleName(), "handleConquestStatusResponseMessage() : Conquest status response received, but no matching request can be located!... Response = " + String.valueOf(fhi2));
            assert (false);
            return;
        }
        for (bon bon2 : fhi2.kze()) {
            ((Set)nlc2.bszx).add(bon2);
        }
        nlc2.bszv = (Integer)nlc2.bszv - 1;
        if ((Integer)nlc2.bszv <= 0) {
            bon[] bonArray = new bon[((Set)nlc2.bszx).size()];
            if (bonArray.length > 0) {
                bonArray = ((Set)nlc2.bszx).toArray(bonArray);
            }
            this.aaa((fgi)nlc2.bszw, bonArray);
            this.dkr.remove(fhi2.hqo());
        }
    }
}

