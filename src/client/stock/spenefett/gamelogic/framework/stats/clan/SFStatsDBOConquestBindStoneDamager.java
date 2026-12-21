// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.stats.clan;

import spenefett.gamelogic.framework.stats.clan.SFStatsDBOConquestBindStoneDamager$DBField;
import spenefett.util.SFGUID;

public class SFStatsDBOConquestBindStoneDamager
extends dzt {
    private int aasc = 0;
    private int aase = -1;
    private SFGUID aasx = null;
    private String aasy = null;
    private SFGUID esz = null;
    private String fjk = null;
    private int aasz = -1;
    private boolean muu = false;

    public int kfo() {
        return this.aase;
    }

    public SFGUID kgh() {
        return this.aasx;
    }

    public String kgi() {
        return this.aasy;
    }

    public SFGUID auz() {
        return this.esz;
    }

    public String awc() {
        return this.fjk;
    }

    public int kgj() {
        return this.aasz;
    }

    public boolean eyi() {
        return this.muu;
    }

    private SFStatsDBOConquestBindStoneDamager() {
    }

    public void aaa(String string, boolean bl, String string2) {
        nhv.aav(2, string, string2 + "Damager      : " + this.aasy + " " + String.valueOf(this.aasx));
        nhv.aav(2, string, string2 + "Damager Clan : " + this.fjk + " " + String.valueOf(this.esz));
        nhv.aav(2, string, string2 + "Damage Done  : " + this.aasz);
        nhv.aav(2, string, string2 + "Critical Hit : " + this.muu);
    }

    public static SFStatsDBOConquestBindStoneDamager aac(noj[] nojArray, noh[] nohArray) {
        if (nojArray == null || nohArray == null || nojArray.length != nohArray.length) {
            return null;
        }
        SFStatsDBOConquestBindStoneDamager sFStatsDBOConquestBindStoneDamager = new SFStatsDBOConquestBindStoneDamager();
        block9: for (int i = 0; i < nojArray.length; ++i) {
            SFStatsDBOConquestBindStoneDamager$DBField sFStatsDBOConquestBindStoneDamager$DBField = SFStatsDBOConquestBindStoneDamager$DBField.getValueByName(nohArray[i].getName());
            if (sFStatsDBOConquestBindStoneDamager$DBField == null || sFStatsDBOConquestBindStoneDamager$DBField.getType() != nok.dzs(nojArray[i].getType())) continue;
            if (nojArray[i].sqi()) {
                if (!sFStatsDBOConquestBindStoneDamager$DBField.canBeNull()) continue;
                ++sFStatsDBOConquestBindStoneDamager.aasc;
                continue;
            }
            switch (sFStatsDBOConquestBindStoneDamager$DBField.ordinal()) {
                case 0: {
                    sFStatsDBOConquestBindStoneDamager.aase = SFStatsDBOConquestBindStoneDamager.aad(nojArray[i]);
                    if (sFStatsDBOConquestBindStoneDamager.aase < 0) continue block9;
                    ++sFStatsDBOConquestBindStoneDamager.aasc;
                    continue block9;
                }
                case 1: {
                    sFStatsDBOConquestBindStoneDamager.aasx = SFStatsDBOConquestBindStoneDamager.aae(nojArray[i]);
                    if (sFStatsDBOConquestBindStoneDamager.aasx == null) continue block9;
                    ++sFStatsDBOConquestBindStoneDamager.aasc;
                    continue block9;
                }
                case 2: {
                    sFStatsDBOConquestBindStoneDamager.aasy = SFStatsDBOConquestBindStoneDamager.aac(nojArray[i]);
                    if (sFStatsDBOConquestBindStoneDamager.aasy == null) continue block9;
                    ++sFStatsDBOConquestBindStoneDamager.aasc;
                    continue block9;
                }
                case 3: {
                    sFStatsDBOConquestBindStoneDamager.esz = SFStatsDBOConquestBindStoneDamager.aae(nojArray[i]);
                    if (sFStatsDBOConquestBindStoneDamager.esz == null) continue block9;
                    ++sFStatsDBOConquestBindStoneDamager.aasc;
                    continue block9;
                }
                case 4: {
                    sFStatsDBOConquestBindStoneDamager.fjk = SFStatsDBOConquestBindStoneDamager.aac(nojArray[i]);
                    if (sFStatsDBOConquestBindStoneDamager.fjk == null) continue block9;
                    ++sFStatsDBOConquestBindStoneDamager.aasc;
                    continue block9;
                }
                case 5: {
                    sFStatsDBOConquestBindStoneDamager.aasz = SFStatsDBOConquestBindStoneDamager.aad(nojArray[i]);
                    if (sFStatsDBOConquestBindStoneDamager.aasz < 0) continue block9;
                    ++sFStatsDBOConquestBindStoneDamager.aasc;
                    continue block9;
                }
                case 6: {
                    sFStatsDBOConquestBindStoneDamager.muu = SFStatsDBOConquestBindStoneDamager.aab(nojArray[i]);
                    ++sFStatsDBOConquestBindStoneDamager.aasc;
                }
            }
        }
        return sFStatsDBOConquestBindStoneDamager;
    }
}

