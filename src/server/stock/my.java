// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.util.SFGUID;

public class my {
    private static final int wL = 0;
    private static final int wM = 1;
    private static final int wN = 0;
    private SFGUID wO = null;
    private String Name = null;
    private hiu[] wP = null;
    private String wQ = null;

    public my(String string, SFGUID sFGUID) {
        this.Name = string;
        this.wO = sFGUID;
    }

    public String jN() {
        String string = "SELECT AttackerClanName, EndTimeStamp FROM clan_challenge_history";
        string = string + " WHERE GameID = " + hip.bba + " AND WorldID = " + hip.bbb + " AND AttackerChallengeStatus = " + Filters$ChallengeStatusFilters.Won.ordinal();
        string = string + " AND ObjectName = " + this.ah(this.Name) + " ORDER BY EndTimeStamp desc";
        return string;
    }

    public String jO() {
        String string = "SELECT ClanName FROM city_found_history";
        string = string + " WHERE GameID = " + hip.bba + " AND WorldID = " + hip.bbb;
        string = string + " AND ObjectName = " + this.ah(this.Name);
        return string;
    }

    public SFGUID jP() {
        return this.wO;
    }

    public boolean isComplete() {
        return this.wP != null && this.wQ != null;
    }

    public void c(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (lpsArray.length > 0) {
            if (lpsArray[0].getName().compareTo("ClanName") == 0) {
                this.wQ = hiuArray.length == 0 ? "" : hiuArray[0].bqM()[0].toString();
            } else if (lpsArray[0].getName().compareTo("AttackerClanName") == 0) {
                this.wP = hiuArray;
            }
        }
    }

    private String ah(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('\'');
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (string.charAt(i2) == '\'') {
                stringBuilder.append("\\'");
                continue;
            }
            if (string.charAt(i2) == '\\') {
                stringBuilder.append("\\\\");
                continue;
            }
            stringBuilder.append(string.charAt(i2));
        }
        stringBuilder.append('\'');
        return stringBuilder.toString();
    }

    public String[] jQ() {
        String string = "";
        for (int i2 = 0; i2 < 50; ++i2) {
            string = string + "=";
        }
        String[] stringArray = new String[this.isComplete() ? this.wP.length + 4 : 4];
        int n2 = 0;
        stringArray[n2++] = string;
        stringArray[n2++] = "City Ownership History for '" + this.Name + "':";
        if (this.isComplete()) {
            for (int i3 = 0; i3 < this.wP.length; ++i3) {
                czn[] cznArray = this.wP[i3].bqM();
                stringArray[n2++] = " - Ownership Changed to '" + cznArray[0].toString() + "', on " + cznArray[1].toString();
            }
            stringArray[n2++] = this.wQ.isEmpty() ? "No city found with the name, '" + this.Name + "'; or city has no history and remains a neutral, un-founded city!" : " - Founding Owner: '" + this.wQ + "'";
        } else {
            stringArray[n2++] = "*History Unknown*";
        }
        stringArray[n2++] = string;
        return stringArray;
    }

    public String toString() {
        return "Clan City History Values for '" + this.Name + "' - Complete: " + this.isComplete();
    }
}

