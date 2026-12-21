// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

import java.sql.Timestamp;
import java.util.List;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttacker$DBField;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttackerSiegeStone;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters_Newest;
import spenefett.util.SFGUID;

public class SFStatsDBOConquestAttacker
extends dzt {
    private int aasc = 0;
    private int aasd = -1;
    private int aase = -1;
    private SFGUID aasf = null;
    private String aasg = null;
    private int aash = -1;
    private SFGUID aasi = null;
    private String aasj = null;
    private Timestamp aask = null;
    private int lpa = -1;
    private int loa = -1;
    private Timestamp aasl = null;
    private Filters$ChallengeStatusFilters_Newest aasm = null;
    private int aasn = -1;
    private List aaso = ner.rzo();

    public int kfn() {
        return this.aasd;
    }

    public int kfo() {
        return this.aase;
    }

    public SFGUID kfp() {
        return this.aasf;
    }

    public String kfq() {
        return this.aasg;
    }

    public int kfr() {
        return this.aash;
    }

    public SFGUID kfs() {
        return this.aasi;
    }

    public String kft() {
        return this.aasj;
    }

    public Timestamp kfu() {
        return this.aask;
    }

    public int eja() {
        return this.lpa;
    }

    public int eil() {
        return this.loa;
    }

    public Timestamp kfv() {
        return this.aasl;
    }

    public Filters$ChallengeStatusFilters_Newest kfw() {
        return this.aasm;
    }

    public int kfx() {
        return this.aasn;
    }

    public Iterable kfy() {
        return this.aaso;
    }

    public void aaa(SFStatsDBOConquestAttackerSiegeStone sFStatsDBOConquestAttackerSiegeStone) {
        this.aaso.add(sFStatsDBOConquestAttackerSiegeStone);
    }

    private SFStatsDBOConquestAttacker() {
    }

    public void aaa(String string, boolean bl, String string2) {
        nhv.aav(2, string, string2 + "Attacker    : " + this.aasg + " " + String.valueOf(this.aasf));
        nhv.aav(2, string, string2 + "Initiator   : " + this.aasj + " " + String.valueOf(this.aasi));
        nhv.aav(2, string, string2 + "Joined Time : " + String.valueOf(this.aask));
        nhv.aav(2, string, string2 + "Gold Cost   : " + this.lpa);
        nhv.aav(2, string, string2 + "Wager       : " + this.loa);
        nhv.aav(2, string, string2 + "Status      : " + String.valueOf((Object)this.aasm));
        if (this.aasl != null) {
            nhv.aav(2, string, string2 + "End Time    : " + String.valueOf(this.aasl));
            nhv.aav(2, string, string2 + "Wager Won   : " + this.aasn);
        }
        if (bl && !this.aaso.isEmpty()) {
            String string3 = this.aaa('-', 100 - string2.length());
            nhv.aav(2, string, string2 + string3);
            nhv.aav(2, string, string2 + "Siege-Stones");
            nhv.aav(2, string, string2 + string3);
            int n = 0;
            for (SFStatsDBOConquestAttackerSiegeStone sFStatsDBOConquestAttackerSiegeStone : this.aaso) {
                sFStatsDBOConquestAttackerSiegeStone.aaa(string, true, string2 + string2);
                if (n < this.aaso.size() - 1) {
                    nhv.aav(2, string, string2 + string3);
                }
                ++n;
            }
        }
    }

    public static SFStatsDBOConquestAttacker aaa(noj[] nojArray, noh[] nohArray) {
        if (nojArray == null || nohArray == null || nojArray.length != nohArray.length) {
            return null;
        }
        SFStatsDBOConquestAttacker sFStatsDBOConquestAttacker = new SFStatsDBOConquestAttacker();
        block15: for (int i = 0; i < nojArray.length; ++i) {
            SFStatsDBOConquestAttacker$DBField sFStatsDBOConquestAttacker$DBField = SFStatsDBOConquestAttacker$DBField.getValueByName(nohArray[i].getName());
            if (sFStatsDBOConquestAttacker$DBField == null || sFStatsDBOConquestAttacker$DBField.getType() != nok.dzs(nojArray[i].getType())) continue;
            if (nojArray[i].sqi()) {
                if (!sFStatsDBOConquestAttacker$DBField.canBeNull()) continue;
                ++sFStatsDBOConquestAttacker.aasc;
                continue;
            }
            switch (sFStatsDBOConquestAttacker$DBField.ordinal()) {
                case 0: {
                    sFStatsDBOConquestAttacker.aasd = SFStatsDBOConquestAttacker.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aasd < 0) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 1: {
                    sFStatsDBOConquestAttacker.aase = SFStatsDBOConquestAttacker.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aase < 0) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 2: {
                    sFStatsDBOConquestAttacker.aasf = SFStatsDBOConquestAttacker.aae(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aasf == null) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 3: {
                    sFStatsDBOConquestAttacker.aasg = SFStatsDBOConquestAttacker.aac(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aasg == null) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 4: {
                    sFStatsDBOConquestAttacker.aash = SFStatsDBOConquestAttacker.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aash < 0) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 5: {
                    sFStatsDBOConquestAttacker.aasi = SFStatsDBOConquestAttacker.aae(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aasi == null) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 6: {
                    sFStatsDBOConquestAttacker.aasj = SFStatsDBOConquestAttacker.aac(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aasj == null) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 7: {
                    sFStatsDBOConquestAttacker.aask = SFStatsDBOConquestAttacker.aaf(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aask == null) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 8: {
                    sFStatsDBOConquestAttacker.lpa = SFStatsDBOConquestAttacker.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.lpa < 0) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 9: {
                    sFStatsDBOConquestAttacker.loa = SFStatsDBOConquestAttacker.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.loa < 0) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 10: {
                    sFStatsDBOConquestAttacker.aasl = SFStatsDBOConquestAttacker.aaf(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aasl == null) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 11: {
                    sFStatsDBOConquestAttacker.aasm = SFStatsDBOConquestAttacker.aaa(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aasm == null) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                    continue block15;
                }
                case 12: {
                    sFStatsDBOConquestAttacker.aasn = SFStatsDBOConquestAttacker.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttacker.aasn < 0) continue block15;
                    ++sFStatsDBOConquestAttacker.aasc;
                }
            }
        }
        return sFStatsDBOConquestAttacker;
    }
}

