// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

import java.sql.Timestamp;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttacker;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestBindStoneDamager;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestChallenge$DBField;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters_Newest;
import spenefett.util.SFGUID;

public class SFStatsDBOConquestChallenge
extends dzt {
    private int aasc = 0;
    private int aase = -1;
    private SFGUID aatb = null;
    private String lsh = null;
    private int aatc = -1;
    private SFGUID lms = null;
    private String gql = null;
    private Timestamp aatd = null;
    private Timestamp aasl = null;
    private Filters$ChallengeStatusFilters_Newest aasm = null;
    private Map luc = ner.rzk();
    private List aate = ner.rzo();

    public int kfo() {
        return this.aase;
    }

    public SFGUID kgl() {
        return this.aatb;
    }

    public String elm() {
        return this.lsh;
    }

    public int kgm() {
        return this.aatc;
    }

    public SFGUID bod() {
        return this.lms;
    }

    public String dxa() {
        return this.gql;
    }

    public Timestamp kgn() {
        return this.aatd;
    }

    public Timestamp kfv() {
        return this.aasl;
    }

    public Filters$ChallengeStatusFilters_Newest kfw() {
        return this.aasm;
    }

    public SFStatsDBOConquestAttacker cgw(int n) {
        return (SFStatsDBOConquestAttacker)this.luc.get(n);
    }

    public Iterable kgo() {
        return this.luc.values();
    }

    public void aaa(SFStatsDBOConquestAttacker sFStatsDBOConquestAttacker) {
        if (sFStatsDBOConquestAttacker != null && sFStatsDBOConquestAttacker.kfn() >= 0) {
            this.luc.put(sFStatsDBOConquestAttacker.kfn(), sFStatsDBOConquestAttacker);
        }
    }

    public Iterable kgp() {
        return this.aate;
    }

    public void aaa(SFStatsDBOConquestBindStoneDamager sFStatsDBOConquestBindStoneDamager) {
        this.aate.add(sFStatsDBOConquestBindStoneDamager);
    }

    private SFStatsDBOConquestChallenge() {
    }

    public void aaa(String string, boolean bl, String string2) {
        nhv.aav(2, string, string2 + "City     : " + this.gql + " " + String.valueOf(this.lms));
        nhv.aav(2, string, string2 + "Defender : " + this.lsh + " " + String.valueOf(this.aatb));
        nhv.aav(2, string, string2 + "Started  : " + String.valueOf(this.aatd));
        nhv.aav(2, string, string2 + "Status   : " + String.valueOf((Object)this.aasm));
        if (this.aasl != null) {
            nhv.aav(2, string, string2 + "Ended    : " + String.valueOf(this.aasl));
        }
        if (bl) {
            String string3 = this.aaa('-', 100 - string2.length());
            nhv.aav(2, string, string2 + string3);
            nhv.aav(2, string, string2 + "Attackers");
            nhv.aav(2, string, string2 + string3);
            int n = 0;
            for (dzt dzt2 : this.luc.values()) {
                ((SFStatsDBOConquestAttacker)dzt2).aaa(string, true, string2 + string2);
                if (n < this.luc.size() - 1) {
                    nhv.aav(2, string, string2 + string3);
                }
                ++n;
            }
            if (!this.aate.isEmpty()) {
                nhv.aav(2, string, string2 + string3);
                nhv.aav(2, string, string2 + "Bind-Stone Damagers");
                nhv.aav(2, string, string2 + string3);
                n = 0;
                for (dzt dzt2 : this.aate) {
                    ((SFStatsDBOConquestBindStoneDamager)dzt2).aaa(string, true, string2 + string2);
                    if (n < this.aate.size() - 1) {
                        nhv.aav(2, string, string2 + string3);
                    }
                    ++n;
                }
            }
        }
    }

    public static SFStatsDBOConquestChallenge aad(noj[] nojArray, noh[] nohArray) {
        if (nojArray == null || nohArray == null || nojArray.length != nohArray.length) {
            return null;
        }
        SFStatsDBOConquestChallenge sFStatsDBOConquestChallenge = new SFStatsDBOConquestChallenge();
        block11: for (int i = 0; i < nojArray.length; ++i) {
            SFStatsDBOConquestChallenge$DBField sFStatsDBOConquestChallenge$DBField = SFStatsDBOConquestChallenge$DBField.getValueByName(nohArray[i].getName());
            if (sFStatsDBOConquestChallenge$DBField == null || sFStatsDBOConquestChallenge$DBField.getType() != nok.dzs(nojArray[i].getType())) continue;
            if (nojArray[i].sqi()) {
                if (!sFStatsDBOConquestChallenge$DBField.canBeNull()) continue;
                ++sFStatsDBOConquestChallenge.aasc;
                continue;
            }
            switch (sFStatsDBOConquestChallenge$DBField.ordinal()) {
                case 0: {
                    sFStatsDBOConquestChallenge.aase = SFStatsDBOConquestChallenge.aad(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.aase < 0) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                    continue block11;
                }
                case 1: {
                    sFStatsDBOConquestChallenge.aatb = SFStatsDBOConquestChallenge.aae(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.aatb == null) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                    continue block11;
                }
                case 2: {
                    sFStatsDBOConquestChallenge.lsh = SFStatsDBOConquestChallenge.aac(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.lsh == null) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                    continue block11;
                }
                case 3: {
                    sFStatsDBOConquestChallenge.aatc = SFStatsDBOConquestChallenge.aad(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.aatc < 0) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                    continue block11;
                }
                case 4: {
                    sFStatsDBOConquestChallenge.lms = SFStatsDBOConquestChallenge.aae(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.lms == null) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                    continue block11;
                }
                case 5: {
                    sFStatsDBOConquestChallenge.gql = SFStatsDBOConquestChallenge.aac(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.gql == null) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                    continue block11;
                }
                case 6: {
                    sFStatsDBOConquestChallenge.aatd = SFStatsDBOConquestChallenge.aaf(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.aatd == null) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                    continue block11;
                }
                case 7: {
                    sFStatsDBOConquestChallenge.aasl = SFStatsDBOConquestChallenge.aaf(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.aasl == null) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                    continue block11;
                }
                case 8: {
                    sFStatsDBOConquestChallenge.aasm = SFStatsDBOConquestChallenge.aaa(nojArray[i]);
                    if (sFStatsDBOConquestChallenge.aasm == null) continue block11;
                    ++sFStatsDBOConquestChallenge.aasc;
                }
            }
        }
        return sFStatsDBOConquestChallenge;
    }
}

