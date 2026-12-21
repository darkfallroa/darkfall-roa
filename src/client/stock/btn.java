// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestAttackerLossCondition;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestChallengePhase;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SFClanConquestWagerDivision;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$SettingID;
import spenefett.gamelogic.framework.object.clan.conquest.SFClanConquestConfig$ValidationResult;
import spenefett.gamelogic.message.SFMessageBase;

public class btn
extends bte {
    private String nbh = null;
    private String nbi = null;

    @Override
    public void initialize() {
        this.nbh = (String)this.naq.get("setting_name");
        if (this.nbh == null) {
            this.akq("Parameter <setting_name> is missing!!!");
            return;
        }
        this.nbi = (String)this.naq.get("setting_value");
        if (this.nbi == null) {
            this.akq("Parameter <setting_value> is missing!!!");
            return;
        }
        SFClanConquestConfig$SettingID sFClanConquestConfig$SettingID = SFClanConquestConfig$SettingID.getSettingByName(this.nbh);
        if (sFClanConquestConfig$SettingID == null) {
            this.akq("No setting can be found with the name '" + this.nbh + "'!!!");
            return;
        }
        switch (sFClanConquestConfig$SettingID.getDataType()) {
            case TIMER: {
                try {
                    double d = Double.parseDouble(this.nbi);
                    SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, d);
                    if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                        this.akq("<setting_value> '" + this.nbi + "' is invalid for the setting '" + this.nbh + "'... Validation result = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult) + "!!!");
                        return;
                    }
                    this.adp(d);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    this.akq("Setting '" + this.nbh + "' is of TIMER data-type, and requires a double value (in seconds)... <setting_value> '" + this.nbi + "' cannot be parsed to a double!!!");
                    return;
                }
            }
            case INTEGER: {
                try {
                    int n = Integer.parseInt(this.nbi);
                    SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, n);
                    if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                        this.akq("<setting_value> '" + this.nbi + "' is invalid for the setting '" + this.nbh + "'... Validation result = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult) + "!!!");
                        return;
                    }
                    this.ayh(n);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    this.akq("Setting '" + this.nbh + "' is of INTEGER data-type... <setting_value> '" + this.nbi + "' cannot be parsed to an integer!!!");
                    return;
                }
            }
            case FLOAT: {
                try {
                    float f = Float.parseFloat(this.nbi);
                    SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, f);
                    if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                        this.akq("<setting_value> '" + this.nbi + "' is invalid for the setting '" + this.nbh + "'... Validation result = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult) + "!!!");
                        return;
                    }
                    this.agr(f);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    this.akq("Setting '" + this.nbh + "' is of FLOAT data-type... <setting_value> '" + this.nbi + "' cannot be parsed to a float!!!");
                    return;
                }
            }
            case BOOLEAN: {
                if (this.nbi.compareToIgnoreCase("false") != 0 && this.nbi.compareToIgnoreCase("true") != 0) {
                    this.akq("Setting '" + this.nbh + "' is of BOOLEAN data-type... <setting_value> '" + this.nbi + "' is not a valid boolean value!!!");
                    return;
                }
                this.ajo(Boolean.parseBoolean(this.nbi));
                break;
            }
            case STRING: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, this.nbi);
                if (sFClanConquestConfig$ValidationResult != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.akq("<setting_value> '" + this.nbi + "' is invalid for the setting '" + this.nbh + "'... Validation result = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult) + "!!!");
                    return;
                }
                this.akr(this.nbi);
                break;
            }
            case ENUMERATION: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult;
                Enum enum_ = SFClanConquestConfig$SFClanConquestChallengePhase.getPhaseByName(this.nbi);
                if (enum_ == null) {
                    enum_ = SFClanConquestConfig$SFClanConquestWagerDivision.getWagerDivisionByName(this.nbi);
                }
                if (enum_ == null) {
                    enum_ = SFClanConquestConfig$SFClanConquestAttackerLossCondition.getLossConditionByName(this.nbi);
                }
                if ((sFClanConquestConfig$ValidationResult = SFClanConquestConfig.aab(sFClanConquestConfig$SettingID, enum_)) != SFClanConquestConfig$ValidationResult.VALIDATED) {
                    this.akq("<setting_value> '" + this.nbi + "' is invalid for the setting '" + this.nbh + "'... Validation result = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult) + "!!!");
                    return;
                }
                this.akr(this.nbi);
                break;
            }
            case INTEGER_ARRAY: {
                SFClanConquestConfig$ValidationResult sFClanConquestConfig$ValidationResult;
                String[] stringArray = this.nbi.split(",");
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
                    this.akq("<setting_value> '" + this.nbi + "' is invalid for the setting '" + this.nbh + "'... Validation result = " + String.valueOf((Object)sFClanConquestConfig$ValidationResult) + "!!!");
                    return;
                }
                this.akr(this.nbi);
                break;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 20021: {
                this.aaa((fgx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void adp(double d) {
        fgw fgw2 = (fgw)this.MessageDelegator.aap(20020, this.GUID, net.aagg);
        fgw2.auy(this.nbh);
        fgw2.agg(d);
        this.MessageDelegator.abd(fgw2);
    }

    private void ayh(int n) {
        fgw fgw2 = (fgw)this.MessageDelegator.aap(20020, this.GUID, net.aagg);
        fgw2.auy(this.nbh);
        fgw2.cmb(n);
        this.MessageDelegator.abd(fgw2);
    }

    private void agr(float f) {
        fgw fgw2 = (fgw)this.MessageDelegator.aap(20020, this.GUID, net.aagg);
        fgw2.auy(this.nbh);
        fgw2.aak(f);
        this.MessageDelegator.abd(fgw2);
    }

    private void ajo(boolean bl) {
        fgw fgw2 = (fgw)this.MessageDelegator.aap(20020, this.GUID, net.aagg);
        fgw2.auy(this.nbh);
        fgw2.acc(bl);
        this.MessageDelegator.abd(fgw2);
    }

    private void akr(String string) {
        fgw fgw2 = (fgw)this.MessageDelegator.aap(20020, this.GUID, net.aagg);
        fgw2.auy(this.nbh);
        fgw2.ach(string);
        this.MessageDelegator.abd(fgw2);
    }

    private void aaa(fgx fgx2) {
        if (fgx2.kpl()) {
            Map map2 = ner.rzk();
            map2.put("Setting Name", this.nbh);
            map2.put("Setting Value", this.nbi);
            map2.put("Result", "Conquest Configuration Setting Value Successfully Changed!");
            this.aal(map2);
            this.ezk();
        } else {
            this.akq("The request to set the value of the configuration setting '" + this.nbh + "' to '" + this.nbi + "' failed!!!");
        }
    }
}

