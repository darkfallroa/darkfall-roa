// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestChallenge;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBWConquestChallenges;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBWConquestHistory$ConquestHistoryType;
import spenefett.util.SFGUID;

public class SFStatsDBWConquestHistory
extends dzw
implements dzz {
    private SFStatsDBWConquestHistory$ConquestHistoryType aatk = null;
    private SFGUID aatl = null;
    private String aatm = null;
    private SFStatsDBOConquestChallenge[] aatn = null;

    public SFGUID kgy() {
        return this.aatl;
    }

    public String kgz() {
        return this.aatm;
    }

    public SFStatsDBOConquestChallenge[] kgw() {
        return this.aatn;
    }

    public SFStatsDBWConquestHistory(SFStatsDBWConquestHistory$ConquestHistoryType sFStatsDBWConquestHistory$ConquestHistoryType, SFGUID sFGUID, String string) {
        this.aatk = sFStatsDBWConquestHistory$ConquestHistoryType;
        this.aatl = sFGUID;
        this.aatm = string;
    }

    @Override
    public boolean kgs() {
        if (this.aatk == null || this.aatl == null || this.aatm == null || !this.Initialized) {
            return false;
        }
        String string = null;
        switch (this.aatk.ordinal()) {
            case 0: {
                string = dzt.bfj(this.aatl);
                break;
            }
            case 1: {
                string = dzt.bfi(this.aatl);
                break;
            }
            default: {
                return false;
            }
        }
        this.aad(new SFStatsDBWConquestChallenges(string));
        return this.khm();
    }

    @Override
    public void aac(dzw dzw2) {
        if (dzw2 == null || !(dzw2 instanceof SFStatsDBWConquestChallenges)) {
            this.khl();
            return;
        }
        this.aatn = ((SFStatsDBWConquestChallenges)dzw2).kgw();
        this.khk();
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + " :: Database worker to retrieve the conquest history for the " + String.valueOf((Object)this.aatk) + ", '" + this.aatm + "' " + String.valueOf(this.aatl);
    }
}

