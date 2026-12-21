// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.manager.SFCommandConstants$TeamCommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ird
extends esw {
    private Map jel = kvs.cgz();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 17153: {
                this.a((nx)sFMessageBase);
                break;
            }
            case 17154: {
                this.a((dbl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(nx nx2) {
        if (nx2.kO() < 0) {
            dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() TeamCommandType is invalid.");
            return;
        }
        SFCommandConstants$TeamCommandTypes sFCommandConstants$TeamCommandTypes = SFCommandConstants$TeamCommandTypes.getTeamCommandType(nx2.kO());
        if (sFCommandConstants$TeamCommandTypes == null) {
            dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() TeamCommandType is null.");
            return;
        }
        if (nx2.kP() == null) {
            dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() SystemOSGUID is null.");
            return;
        }
        switch (sFCommandConstants$TeamCommandTypes) {
            case CREATE: {
                if (nx2.kR() == null) {
                    dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() TeamName is null.");
                    return;
                }
                this.og(nx2.kR());
                break;
            }
            case JOIN: {
                if (nx2.kQ() == null) {
                    dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() PlayerName is null.");
                    return;
                }
                if (nx2.kR() == null) {
                    dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() TeamName is null.");
                    return;
                }
                this.d(nx2.kP(), nx2.kQ(), nx2.kR());
                break;
            }
            case LEAVE: {
                if (nx2.kQ() == null) {
                    dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() PlayerName is null.");
                    return;
                }
                if (nx2.kR() == null) {
                    dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() TeamName is null.");
                    return;
                }
                this.e(nx2.kP(), nx2.kQ(), nx2.kR());
                break;
            }
            case REMOVE: {
                if (nx2.kR() == null) {
                    dkh.c(5, "SFTeamManager", "handleTeamConfigureMessage() TeamName is null.");
                    return;
                }
                this.oh(nx2.kR());
                break;
            }
            default: {
                dkh.c(5, "SFTeamManager", "handleTeamListMessage() Invalid teamoperationtype provided: " + (Object)((Object)sFCommandConstants$TeamCommandTypes));
                return;
            }
        }
    }

    private void a(dbl dbl2) {
    }

    private void og(String string) {
        assert (string != null);
        tn tn2 = (tn)this.jel.get(string);
        if (tn2 != null) {
            dkh.c(5, "SFTeamManager", "createTeam() Team '" + string + "' is already created.");
            return;
        }
        tn2 = new tn();
        tn2.HW = string;
        this.jel.put(string, tn2);
        dkh.c(0, "SFTeamManager", "createTeam() Created team '" + string + "'");
    }

    private void d(SFGUID sFGUID, String string, String string2) {
        assert (sFGUID != null);
        assert (string != null);
        assert (string2 != null);
        tn tn2 = (tn)this.jel.get(string2);
        if (tn2 == null) {
            dkh.c(5, "SFTeamManager", "joinTeam() Could not find team '" + string2 + "'");
            return;
        }
        kgo kgo2 = new kgo();
        kgo2.HV = sFGUID;
        kgo2.cV = string;
        if (tn2.QW.contains(kgo2)) {
            dkh.c(5, "SFTeamManager", "joinTeam() '" + string + "' is already a member of '" + tn2.HW + "'");
            return;
        }
        tn2.QW.add(kgo2);
        dkh.c(0, "SFTeamManager", "joinTeam() '" + string + "' joined '" + tn2.HW + "'");
    }

    private void e(SFGUID sFGUID, String string, String string2) {
        assert (sFGUID != null);
        assert (string != null);
        assert (string2 != null);
        tn tn2 = (tn)this.jel.get(string2);
        if (tn2 == null) {
            dkh.c(5, "SFTeamManager", "leaveTeam() Could not find team '" + string2 + "'");
            return;
        }
        kgo kgo2 = new kgo();
        kgo2.HV = sFGUID;
        kgo2.cV = string;
        if (!tn2.QW.contains(kgo2)) {
            dkh.c(5, "SFTeamManager", "leaveTeam() '" + string + "' is not a member of '" + tn2.HW + "'");
            return;
        }
        tn2.QW.remove(kgo2);
        dkh.c(0, "SFTeamManager", "leaveTeam() '" + string + "' left '" + tn2.HW + "'");
    }

    private void oh(String string) {
        assert (string != null);
        tn tn2 = (tn)this.jel.get(string);
        if (tn2 == null) {
            dkh.c(5, "SFTeamManager", "removeTeam() Could not find team '" + string + "'");
            return;
        }
        this.jel.remove(string);
        dkh.c(0, "SFTeamManager", "removeTeam() Removed team '" + string + "'");
    }
}

