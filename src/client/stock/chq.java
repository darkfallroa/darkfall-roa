// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.manager.SFCommandConstants$TeamCommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class chq
extends cgf {
    private Map pdu = ner.rzk();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 17153: {
                this.aaa((hav)sFMessageBase);
                break;
            }
            case 17154: {
                this.aaa((haw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(hav hav2) {
        if (hav2.lqk() < 0) {
            nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() TeamCommandType is invalid.");
            return;
        }
        SFCommandConstants$TeamCommandTypes sFCommandConstants$TeamCommandTypes = SFCommandConstants$TeamCommandTypes.getTeamCommandType(hav2.lqk());
        if (sFCommandConstants$TeamCommandTypes == null) {
            nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() TeamCommandType is null.");
            return;
        }
        if (hav2.asi() == null) {
            nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() SystemOSGUID is null.");
            return;
        }
        switch (sFCommandConstants$TeamCommandTypes) {
            case CREATE: {
                if (hav2.lql() == null) {
                    nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() TeamName is null.");
                    return;
                }
                this.aml(hav2.lql());
                break;
            }
            case JOIN: {
                if (hav2.awb() == null) {
                    nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() PlayerName is null.");
                    return;
                }
                if (hav2.lql() == null) {
                    nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() TeamName is null.");
                    return;
                }
                this.aaf(hav2.asi(), hav2.awb(), hav2.lql());
                break;
            }
            case LEAVE: {
                if (hav2.awb() == null) {
                    nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() PlayerName is null.");
                    return;
                }
                if (hav2.lql() == null) {
                    nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() TeamName is null.");
                    return;
                }
                this.aag(hav2.asi(), hav2.awb(), hav2.lql());
                break;
            }
            case REMOVE: {
                if (hav2.lql() == null) {
                    nhv.aav(5, "SFTeamManager", "handleTeamConfigureMessage() TeamName is null.");
                    return;
                }
                this.amm(hav2.lql());
                break;
            }
            default: {
                nhv.aav(5, "SFTeamManager", "handleTeamListMessage() Invalid teamoperationtype provided: " + String.valueOf((Object)sFCommandConstants$TeamCommandTypes));
                return;
            }
        }
    }

    private void aaa(haw haw2) {
    }

    private void aml(String string) {
        assert (string != null);
        chp chp2 = (chp)this.pdu.get(string);
        if (chp2 != null) {
            nhv.aav(5, "SFTeamManager", "createTeam() Team '" + string + "' is already created.");
            return;
        }
        chp2 = new chp();
        chp2.pds = string;
        this.pdu.put(string, chp2);
        nhv.aav(0, "SFTeamManager", "createTeam() Created team '" + string + "'");
    }

    private void aaf(SFGUID sFGUID, String string, String string2) {
        assert (sFGUID != null);
        assert (string != null);
        assert (string2 != null);
        chp chp2 = (chp)this.pdu.get(string2);
        if (chp2 == null) {
            nhv.aav(5, "SFTeamManager", "joinTeam() Could not find team '" + string2 + "'");
            return;
        }
        chb chb2 = new chb();
        chb2.del = sFGUID;
        chb2.dqb = string;
        if (chp2.pdt.contains(chb2)) {
            nhv.aav(5, "SFTeamManager", "joinTeam() '" + string + "' is already a member of '" + chp2.pds + "'");
            return;
        }
        chp2.pdt.add(chb2);
        nhv.aav(0, "SFTeamManager", "joinTeam() '" + string + "' joined '" + chp2.pds + "'");
    }

    private void aag(SFGUID sFGUID, String string, String string2) {
        assert (sFGUID != null);
        assert (string != null);
        assert (string2 != null);
        chp chp2 = (chp)this.pdu.get(string2);
        if (chp2 == null) {
            nhv.aav(5, "SFTeamManager", "leaveTeam() Could not find team '" + string2 + "'");
            return;
        }
        chb chb2 = new chb();
        chb2.del = sFGUID;
        chb2.dqb = string;
        if (!chp2.pdt.contains(chb2)) {
            nhv.aav(5, "SFTeamManager", "leaveTeam() '" + string + "' is not a member of '" + chp2.pds + "'");
            return;
        }
        chp2.pdt.remove(chb2);
        nhv.aav(0, "SFTeamManager", "leaveTeam() '" + string + "' left '" + chp2.pds + "'");
    }

    private void amm(String string) {
        assert (string != null);
        chp chp2 = (chp)this.pdu.get(string);
        if (chp2 == null) {
            nhv.aav(5, "SFTeamManager", "removeTeam() Could not find team '" + string + "'");
            return;
        }
        this.pdu.remove(string);
        nhv.aav(0, "SFTeamManager", "removeTeam() Removed team '" + string + "'");
    }
}

