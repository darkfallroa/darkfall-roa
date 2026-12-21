// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.factionwar;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.function.IntPredicate;
import java.util.function.ToIntFunction;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterEntry;
import spenefett.gamelogic.framework.object.factionwar.SFFactionQuartermasterStockRow;
import spenefett.gamelogic.framework.object.factionwar.SFFactionXpBoostConfig;

@XStreamAlias(value="Config")
public class SFFactionQuartermasterConfig {
    private static final int MAX_UNITS_PER_PURCHASE = 100;
    @XStreamAlias(value="Enabled")
    private boolean Enabled = false;
    @XStreamAlias(value="Quartermasters")
    private SFFactionQuartermasterEntry[] Quartermasters = new SFFactionQuartermasterEntry[0];
    @XStreamAlias(value="XpBoost")
    private SFFactionXpBoostConfig XpBoost = null;
    public static final String TEMPLATE_SUFFIX = "_faction_quartermaster.xml";

    public void copy(SFFactionQuartermasterConfig sFFactionQuartermasterConfig) {
        this.Enabled = sFFactionQuartermasterConfig.Enabled;
        this.Quartermasters = sFFactionQuartermasterConfig.Quartermasters == null ? new SFFactionQuartermasterEntry[]{} : (SFFactionQuartermasterEntry[])sFFactionQuartermasterConfig.Quartermasters.clone();
        this.XpBoost = sFFactionQuartermasterConfig.XpBoost;
    }

    public SFFactionXpBoostConfig getXpBoost() {
        return this.XpBoost != null ? this.XpBoost : new SFFactionXpBoostConfig();
    }

    public static boolean looksLikeQuartermasterTemplate(String string) {
        return string != null && string.trim().toLowerCase(Locale.ROOT).endsWith(TEMPLATE_SUFFIX);
    }

    public boolean isEnabled() {
        return this.Enabled;
    }

    public List validate(ToIntFunction toIntFunction) {
        return this.validate(toIntFunction, n -> false);
    }

    public List validate(ToIntFunction toIntFunction, IntPredicate intPredicate) {
        SFFactionQuartermasterEntry[] sFFactionQuartermasterEntryArray;
        ArrayList<CallSite> arrayList = new ArrayList<CallSite>();
        ArrayList<SFFactionQuartermasterEntry> arrayList2 = new ArrayList<SFFactionQuartermasterEntry>();
        for (SFFactionQuartermasterEntry sFFactionQuartermasterEntry : sFFactionQuartermasterEntryArray = this.Quartermasters == null ? new SFFactionQuartermasterEntry[]{} : this.Quartermasters) {
            int n;
            SFFactionQuartermasterStockRow[] sFFactionQuartermasterStockRowArray;
            if (sFFactionQuartermasterEntry == null || sFFactionQuartermasterEntry.Template == null || sFFactionQuartermasterEntry.Template.trim().length() == 0 || sFFactionQuartermasterEntry.Alliance < 1 || sFFactionQuartermasterEntry.Alliance > 3) {
                arrayList.add((CallSite)((Object)("quartermaster " + (sFFactionQuartermasterEntry == null ? "null" : sFFactionQuartermasterEntry.Template) + " dropped: no template or no playable alliance")));
                continue;
            }
            ArrayList<SFFactionQuartermasterStockRow> arrayList3 = new ArrayList<SFFactionQuartermasterStockRow>();
            for (SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow : sFFactionQuartermasterStockRowArray = sFFactionQuartermasterEntry.Stock == null ? new SFFactionQuartermasterStockRow[]{} : sFFactionQuartermasterEntry.Stock) {
                int n2 = n = sFFactionQuartermasterStockRow == null || sFFactionQuartermasterStockRow.Resource == null ? -1 : toIntFunction.applyAsInt(sFFactionQuartermasterStockRow.Resource.trim());
                if (n <= 0 || sFFactionQuartermasterStockRow.gjm < 1 || sFFactionQuartermasterStockRow.aqwa < 1 || sFFactionQuartermasterStockRow.MinRank < 0 || sFFactionQuartermasterStockRow.MaxPerPurchase < 1 || sFFactionQuartermasterStockRow.MaxPerPurchase > 100) {
                    arrayList.add((CallSite)((Object)("stock row " + (sFFactionQuartermasterStockRow == null ? "null" : sFFactionQuartermasterStockRow.Resource) + " of " + sFFactionQuartermasterEntry.Template + " dropped")));
                    continue;
                }
                sFFactionQuartermasterStockRow.ResourceType = n;
                arrayList3.add(sFFactionQuartermasterStockRow);
            }
            boolean bl = true;
            HashSet<CallSite> hashSet = new HashSet<CallSite>();
            for (SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow : arrayList3) {
                String string;
                sFFactionQuartermasterStockRow.Skin = sFFactionQuartermasterStockRow.Skin == null || sFFactionQuartermasterStockRow.Skin.trim().length() == 0 ? null : sFFactionQuartermasterStockRow.Skin.trim();
                n = intPredicate.test(sFFactionQuartermasterStockRow.ResourceType) ? 1 : 0;
                if (sFFactionQuartermasterStockRow.Skin != null && n == 0) {
                    arrayList.add((CallSite)((Object)("quartermaster " + sFFactionQuartermasterEntry.Template + " dropped: " + sFFactionQuartermasterStockRow.Resource + " is not a skin scroll but has skin " + sFFactionQuartermasterStockRow.Skin)));
                    bl = false;
                }
                if (sFFactionQuartermasterStockRow.Skin == null && n != 0) {
                    arrayList.add((CallSite)((Object)("quartermaster " + sFFactionQuartermasterEntry.Template + " dropped: skin scroll " + sFFactionQuartermasterStockRow.Resource + " has no skin")));
                    bl = false;
                }
                if (sFFactionQuartermasterStockRow.Skin != null && (sFFactionQuartermasterStockRow.gjm != 1 || sFFactionQuartermasterStockRow.MaxPerPurchase != 1)) {
                    arrayList.add((CallSite)((Object)("quartermaster " + sFFactionQuartermasterEntry.Template + " dropped: skin row " + sFFactionQuartermasterStockRow.Resource + " / " + sFFactionQuartermasterStockRow.Skin + " must have Quantity 1 and MaxPerPurchase 1")));
                    bl = false;
                }
                if (hashSet.add((CallSite)((Object)(string = sFFactionQuartermasterStockRow.ResourceType + "|" + (sFFactionQuartermasterStockRow.Skin == null ? "" : sFFactionQuartermasterStockRow.Skin.toLowerCase(Locale.ROOT)))))) continue;
                arrayList.add((CallSite)((Object)("quartermaster " + sFFactionQuartermasterEntry.Template + " dropped: " + sFFactionQuartermasterStockRow.Resource + (String)(sFFactionQuartermasterStockRow.Skin == null ? "" : " / " + sFFactionQuartermasterStockRow.Skin) + " is listed twice")));
                bl = false;
            }
            if (!bl) continue;
            sFFactionQuartermasterEntry.Stock = arrayList3.toArray(new SFFactionQuartermasterStockRow[arrayList3.size()]);
            arrayList2.add(sFFactionQuartermasterEntry);
        }
        this.Quartermasters = arrayList2.toArray(new SFFactionQuartermasterEntry[arrayList2.size()]);
        if (this.XpBoost != null) {
            arrayList.addAll(this.XpBoost.validate(toIntFunction));
        }
        return arrayList;
    }

    public SFFactionQuartermasterEntry entryForVendor(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        String string3 = string2.substring(Math.max(string2.lastIndexOf(47), string2.lastIndexOf(SFFactionQuartermasterConfig.chr92())) + 1);
        for (SFFactionQuartermasterEntry sFFactionQuartermasterEntry : this.Quartermasters) {
            if (sFFactionQuartermasterEntry.Name != null && sFFactionQuartermasterEntry.Name.trim().equalsIgnoreCase(string2)) {
                return sFFactionQuartermasterEntry;
            }
            if (sFFactionQuartermasterEntry.Template == null || !sFFactionQuartermasterEntry.Template.trim().equalsIgnoreCase(string3)) continue;
            return sFFactionQuartermasterEntry;
        }
        return null;
    }

    public static boolean looksLikeQuartermaster(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        return string2.endsWith(TEMPLATE_SUFFIX) || string2.endsWith(" quartermaster");
    }

    private static char chr92() {
        return '\\';
    }

    public SFFactionQuartermasterEntry entryForTemplate(String string) {
        if (string == null || this.Quartermasters == null) {
            return null;
        }
        for (SFFactionQuartermasterEntry sFFactionQuartermasterEntry : this.Quartermasters) {
            if (sFFactionQuartermasterEntry == null || sFFactionQuartermasterEntry.Template == null || !sFFactionQuartermasterEntry.Template.trim().equalsIgnoreCase(string.trim())) continue;
            return sFFactionQuartermasterEntry;
        }
        return null;
    }

    public SFFactionQuartermasterEntry entryForObject(int n, int n2) {
        if (this.Quartermasters == null) {
            return null;
        }
        for (SFFactionQuartermasterEntry sFFactionQuartermasterEntry : this.Quartermasters) {
            if (sFFactionQuartermasterEntry == null || sFFactionQuartermasterEntry.ObjectSpaceGuid != n || sFFactionQuartermasterEntry.ObjectGuid != n2) continue;
            return sFFactionQuartermasterEntry;
        }
        return null;
    }

    public SFFactionQuartermasterEntry entryForAlliance(int n) {
        if (this.Quartermasters == null) {
            return null;
        }
        for (SFFactionQuartermasterEntry sFFactionQuartermasterEntry : this.Quartermasters) {
            if (sFFactionQuartermasterEntry == null || sFFactionQuartermasterEntry.Alliance != n) continue;
            return sFFactionQuartermasterEntry;
        }
        return null;
    }

    public static long priceFor(SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow, int n) {
        return sFFactionQuartermasterStockRow == null ? 0L : (long)sFFactionQuartermasterStockRow.aqwa * (long)Math.max(1, n);
    }

    public static boolean canAfford(SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow, int n, int n2, int n3) {
        return sFFactionQuartermasterStockRow != null && n3 >= sFFactionQuartermasterStockRow.MinRank && SFFactionQuartermasterConfig.priceFor(sFFactionQuartermasterStockRow, n) <= (long)n2;
    }

    public SFFactionQuartermasterStockRow rowFor(SFFactionQuartermasterEntry sFFactionQuartermasterEntry, int n) {
        if (sFFactionQuartermasterEntry == null || sFFactionQuartermasterEntry.Stock == null) {
            return null;
        }
        SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow = null;
        for (SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow2 : sFFactionQuartermasterEntry.Stock) {
            if (sFFactionQuartermasterStockRow2 == null || sFFactionQuartermasterStockRow2.ResourceType != n) continue;
            if (sFFactionQuartermasterStockRow != null) {
                return null;
            }
            sFFactionQuartermasterStockRow = sFFactionQuartermasterStockRow2;
        }
        return sFFactionQuartermasterStockRow;
    }

    public SFFactionQuartermasterStockRow rowFor(SFFactionQuartermasterEntry sFFactionQuartermasterEntry, int n, String string) {
        int n2 = this.rowIndexFor(sFFactionQuartermasterEntry, n, string);
        return n2 < 0 ? null : sFFactionQuartermasterEntry.Stock[n2];
    }

    public int rowIndexFor(SFFactionQuartermasterEntry sFFactionQuartermasterEntry, int n, String string) {
        if (sFFactionQuartermasterEntry == null || sFFactionQuartermasterEntry.Stock == null) {
            return -1;
        }
        String string2 = string == null || string.trim().length() == 0 ? null : string.trim();
        for (int i = 0; i < sFFactionQuartermasterEntry.Stock.length; ++i) {
            SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow = sFFactionQuartermasterEntry.Stock[i];
            if (sFFactionQuartermasterStockRow == null || sFFactionQuartermasterStockRow.ResourceType != n || !(string2 == null ? sFFactionQuartermasterStockRow.Skin == null : string2.equalsIgnoreCase(sFFactionQuartermasterStockRow.Skin))) continue;
            return i;
        }
        return -1;
    }

    public SFFactionQuartermasterStockRow rowAt(SFFactionQuartermasterEntry sFFactionQuartermasterEntry, int n, int n2) {
        if (sFFactionQuartermasterEntry == null || sFFactionQuartermasterEntry.Stock == null || n < 0 || n >= sFFactionQuartermasterEntry.Stock.length) {
            return null;
        }
        SFFactionQuartermasterStockRow sFFactionQuartermasterStockRow = sFFactionQuartermasterEntry.Stock[n];
        return sFFactionQuartermasterStockRow != null && sFFactionQuartermasterStockRow.ResourceType == n2 ? sFFactionQuartermasterStockRow : null;
    }
}

