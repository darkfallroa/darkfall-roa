// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.market;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import java.util.List;
import java.util.Set;
import spenefett.util.SFListItemTree;

@XStreamAlias(value="Config")
public class SFMarketRegionExemptionConfig {
    private List Resources = ner.rzj();
    private String CrossRegionTaxRate;
    private String MaxTotalTaxRate;
    private String CrossRegionMinTaxRate;
    private String CrossRegionFullRateKm;
    private transient Set ResolvedTypes = null;
    private transient SFListItemTree ResolvedAgainst = null;

    public void copy(SFMarketRegionExemptionConfig sFMarketRegionExemptionConfig) {
        if (sFMarketRegionExemptionConfig != null && sFMarketRegionExemptionConfig.Resources != null) {
            this.Resources.addAll(sFMarketRegionExemptionConfig.Resources);
        }
        if (sFMarketRegionExemptionConfig != null && sFMarketRegionExemptionConfig.CrossRegionTaxRate != null) {
            this.CrossRegionTaxRate = sFMarketRegionExemptionConfig.CrossRegionTaxRate;
        }
        if (sFMarketRegionExemptionConfig != null && sFMarketRegionExemptionConfig.MaxTotalTaxRate != null) {
            this.MaxTotalTaxRate = sFMarketRegionExemptionConfig.MaxTotalTaxRate;
        }
        if (sFMarketRegionExemptionConfig != null && sFMarketRegionExemptionConfig.CrossRegionMinTaxRate != null) {
            this.CrossRegionMinTaxRate = sFMarketRegionExemptionConfig.CrossRegionMinTaxRate;
        }
        if (sFMarketRegionExemptionConfig != null && sFMarketRegionExemptionConfig.CrossRegionFullRateKm != null) {
            this.CrossRegionFullRateKm = sFMarketRegionExemptionConfig.CrossRegionFullRateKm;
        }
        this.ResolvedTypes = null;
        this.ResolvedAgainst = null;
    }

    public String getCrossRegionTaxRate() {
        return this.CrossRegionTaxRate;
    }

    public void setCrossRegionTaxRate(String string) {
        this.CrossRegionTaxRate = string;
    }

    public String getMaxTotalTaxRate() {
        return this.MaxTotalTaxRate;
    }

    public void setMaxTotalTaxRate(String string) {
        this.MaxTotalTaxRate = string;
    }

    public String getCrossRegionMinTaxRate() {
        return this.CrossRegionMinTaxRate;
    }

    public void setCrossRegionMinTaxRate(String string) {
        this.CrossRegionMinTaxRate = string;
    }

    public String getCrossRegionFullRateKm() {
        return this.CrossRegionFullRateKm;
    }

    public void setCrossRegionFullRateKm(String string) {
        this.CrossRegionFullRateKm = string;
    }

    public List getResources() {
        if (this.Resources == null) {
            this.Resources = ner.rzj();
        }
        return this.Resources;
    }

    public synchronized Set getResolvedTypes(SFListItemTree sFListItemTree) {
        if (this.ResolvedTypes != null && this.ResolvedAgainst == sFListItemTree) {
            return this.ResolvedTypes;
        }
        Set set2 = ner.rzl();
        if (sFListItemTree != null) {
            List list = this.getResources();
            for (int i = 0; i < list.size(); ++i) {
                int n;
                String string = (String)list.get(i);
                if (string == null || string.trim().isEmpty() || (n = sFListItemTree.arm(string.trim())) <= 0) continue;
                set2.add(n);
            }
        }
        this.ResolvedTypes = set2;
        this.ResolvedAgainst = sFListItemTree;
        return set2;
    }
}

