// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

import java.sql.Timestamp;
import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestAttackerSiegeStone$DBField;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFStatsDBOConquestAttackerSiegeStone
extends dzt {
    private int aasc = 0;
    private int aasd = -1;
    private SFVector3 Position = null;
    private int ResourceType = -1;
    private String Name = null;
    private SFGUID aasq = null;
    private String luy = null;
    private Timestamp aasr = null;
    private Timestamp aass = null;
    private SFGUID aast = null;
    private String aasu = null;
    private int aasv = -1;

    public int kfn() {
        return this.aasd;
    }

    public SFVector3 getPosition() {
        return this.Position;
    }

    public int getResourceType() {
        return this.ResourceType;
    }

    public String getName() {
        return this.Name;
    }

    public SFGUID kga() {
        return this.aasq;
    }

    public String epj() {
        return this.luy;
    }

    public Timestamp kgb() {
        return this.aasr;
    }

    public Timestamp kgc() {
        return this.aass;
    }

    public SFGUID kgd() {
        return this.aast;
    }

    public String kge() {
        return this.aasu;
    }

    public int kgf() {
        return this.aasv;
    }

    private SFStatsDBOConquestAttackerSiegeStone() {
    }

    public void aaa(String string, boolean bl, String string2) {
        nhv.aav(2, string, string2 + "Resource       : " + this.ResourceType);
        nhv.aav(2, string, string2 + "Name           : " + this.Name);
        nhv.aav(2, string, string2 + "Position       : " + String.valueOf(this.Position));
        nhv.aav(2, string, string2 + "Placer         : " + this.luy + " " + String.valueOf(this.aasq));
        nhv.aav(2, string, string2 + "Placed Time    : " + String.valueOf(this.aasr));
        if (this.aass != null) {
            if (this.aast.equals(net.boys)) {
                nhv.aav(2, string, string2 + "-- Still Standing at Challenge/Attacker End! --");
            } else {
                nhv.aav(2, string, string2 + "Destroyer      : " + this.aasu + " " + String.valueOf(this.aast));
                nhv.aav(2, string, string2 + "Destroyed Time : " + String.valueOf(this.aass));
                nhv.aav(2, string, string2 + "Wager Reward   : " + this.aasv);
            }
        }
    }

    public static SFStatsDBOConquestAttackerSiegeStone aab(noj[] nojArray, noh[] nohArray) {
        if (nojArray == null || nohArray == null || nojArray.length != nohArray.length) {
            return null;
        }
        SFStatsDBOConquestAttackerSiegeStone sFStatsDBOConquestAttackerSiegeStone = new SFStatsDBOConquestAttackerSiegeStone();
        block13: for (int i = 0; i < nojArray.length; ++i) {
            SFStatsDBOConquestAttackerSiegeStone$DBField sFStatsDBOConquestAttackerSiegeStone$DBField = SFStatsDBOConquestAttackerSiegeStone$DBField.getValueByName(nohArray[i].getName());
            if (sFStatsDBOConquestAttackerSiegeStone$DBField == null || sFStatsDBOConquestAttackerSiegeStone$DBField.getType() != nok.dzs(nojArray[i].getType())) continue;
            if (nojArray[i].sqi()) {
                if (!sFStatsDBOConquestAttackerSiegeStone$DBField.canBeNull()) continue;
                ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                continue;
            }
            switch (sFStatsDBOConquestAttackerSiegeStone$DBField.ordinal()) {
                case 0: {
                    sFStatsDBOConquestAttackerSiegeStone.aasd = SFStatsDBOConquestAttackerSiegeStone.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.aasd < 0) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 1: {
                    sFStatsDBOConquestAttackerSiegeStone.Position = SFStatsDBOConquestAttackerSiegeStone.aag(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.Position == null) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 2: {
                    sFStatsDBOConquestAttackerSiegeStone.ResourceType = SFStatsDBOConquestAttackerSiegeStone.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.ResourceType < 0) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 3: {
                    sFStatsDBOConquestAttackerSiegeStone.Name = SFStatsDBOConquestAttackerSiegeStone.aac(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.Name == null) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 4: {
                    sFStatsDBOConquestAttackerSiegeStone.aasq = SFStatsDBOConquestAttackerSiegeStone.aae(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.aasq == null) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 5: {
                    sFStatsDBOConquestAttackerSiegeStone.luy = SFStatsDBOConquestAttackerSiegeStone.aac(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.luy == null) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 6: {
                    sFStatsDBOConquestAttackerSiegeStone.aasr = SFStatsDBOConquestAttackerSiegeStone.aaf(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.aasr == null) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 7: {
                    sFStatsDBOConquestAttackerSiegeStone.aass = SFStatsDBOConquestAttackerSiegeStone.aaf(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.aass == null) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 8: {
                    sFStatsDBOConquestAttackerSiegeStone.aast = SFStatsDBOConquestAttackerSiegeStone.aae(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.aast == null) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 9: {
                    sFStatsDBOConquestAttackerSiegeStone.aasu = SFStatsDBOConquestAttackerSiegeStone.aac(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.aasu == null) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                    continue block13;
                }
                case 10: {
                    sFStatsDBOConquestAttackerSiegeStone.aasv = SFStatsDBOConquestAttackerSiegeStone.aad(nojArray[i]);
                    if (sFStatsDBOConquestAttackerSiegeStone.aasv < 0) continue block13;
                    ++sFStatsDBOConquestAttackerSiegeStone.aasc;
                }
            }
        }
        return sFStatsDBOConquestAttackerSiegeStone;
    }
}

