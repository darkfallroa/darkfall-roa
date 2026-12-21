// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class cts {
    private static final int rhv = 0;
    private static final int rhw = 1;
    private static final int rhx = 0;
    private SFGUID rhr = null;
    private String Name = null;
    private nop[] rhy = null;
    private String rhz = null;

    public cts(String string, SFGUID sFGUID) {
        this.Name = string;
        this.rhr = sFGUID;
    }

    public String hdc() {
        Object object = "SELECT AttackerClanName, EndTimeStamp FROM clan_challenge_history";
        object = (String)object + " WHERE GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx + " AND AttackerChallengeStatus = " + Filters$ChallengeStatusFilters.Won.ordinal();
        object = (String)object + " AND ObjectName = " + this.aoj(this.Name) + " ORDER BY EndTimeStamp desc";
        return object;
    }

    public String hdd() {
        Object object = "SELECT ClanName FROM city_found_history";
        object = (String)object + " WHERE GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx;
        object = (String)object + " AND ObjectName = " + this.aoj(this.Name);
        return object;
    }

    public SFGUID hcy() {
        return this.rhr;
    }

    public boolean hda() {
        return this.rhy != null && this.rhz != null;
    }

    public void abh(man man2) {
        noo noo2 = man2.qrc();
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nohArray.length > 0) {
            if (nohArray[0].getName().compareTo("ClanName") == 0) {
                this.rhz = nopArray.length == 0 ? "" : nopArray[0].sqn()[0].toString();
            } else if (nohArray[0].getName().compareTo("AttackerClanName") == 0) {
                this.rhy = nopArray;
            }
        }
    }

    private String aoj(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('\'');
        for (int i = 0; i < string.length(); ++i) {
            if (string.charAt(i) == '\'') {
                stringBuilder.append("\\'");
                continue;
            }
            if (string.charAt(i) == '\\') {
                stringBuilder.append("\\\\");
                continue;
            }
            stringBuilder.append(string.charAt(i));
        }
        stringBuilder.append('\'');
        return stringBuilder.toString();
    }

    public String[] hdb() {
        Object object = "";
        for (int i = 0; i < 50; ++i) {
            object = (String)object + "=";
        }
        String[] stringArray = new String[this.hda() ? this.rhy.length + 4 : 4];
        int n = 0;
        stringArray[n++] = object;
        stringArray[n++] = "City Ownership History for '" + this.Name + "':";
        if (this.hda()) {
            for (int i = 0; i < this.rhy.length; ++i) {
                noj[] nojArray = this.rhy[i].sqn();
                stringArray[n++] = " - Ownership Changed to '" + nojArray[0].toString() + "', on " + nojArray[1].toString();
            }
            stringArray[n++] = this.rhz.isEmpty() ? "No city found with the name, '" + this.Name + "'; or city has no history and remains a neutral, un-founded city!" : " - Founding Owner: '" + this.rhz + "'";
        } else {
            stringArray[n++] = "*History Unknown*";
        }
        stringArray[n++] = object;
        return stringArray;
    }

    public String toString() {
        return "Clan City History Values for '" + this.Name + "' - Complete: " + this.hda();
    }
}

