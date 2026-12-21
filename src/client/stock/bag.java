// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.modifier.effectmodifier.SFEffectModifierInfo;
import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;

public class bag {
    private Map hkt = ner.rzk();
    private Map hku = ner.rzk();
    private Map hkv = ner.rzk();

    public SFEffectModifierInfo app(int n) {
        return (SFEffectModifierInfo)this.hkt.get(n);
    }

    public List apq(int n) {
        return (List)this.hku.get(n);
    }

    public List aac(SFTerritoryResourceType sFTerritoryResourceType) {
        return (List)this.hkv.get((Object)sFTerritoryResourceType);
    }

    public Map cke() {
        return this.hkt;
    }

    public Map ckf() {
        return this.hku;
    }

    public Map ckg() {
        return this.hkv;
    }

    public void aaa(int n, SFEffectModifierInfo sFEffectModifierInfo) {
        if (!this.hkt.containsKey(n)) {
            this.hkt.put(n, sFEffectModifierInfo);
        }
    }

    public void aab(int n, SFEffectModifierInfo sFEffectModifierInfo) {
        if (this.apq(n) == null) {
            this.hku.put(n, new ArrayList());
        }
        this.apq(n).add(sFEffectModifierInfo);
    }

    public void aaa(SFTerritoryResourceType sFTerritoryResourceType, SFEffectModifierInfo sFEffectModifierInfo) {
        if (this.aac(sFTerritoryResourceType) == null) {
            this.hkv.put(sFTerritoryResourceType, new ArrayList());
        }
        this.aac(sFTerritoryResourceType).add(sFEffectModifierInfo);
    }
}

