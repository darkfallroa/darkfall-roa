// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegion;
import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class bny
extends cgf {
    public static final String lkq = "SFClanTerritoryRegistry";
    private final bnl lkr;
    private final Map lks = new EnumMap(SFRegion.class);

    public bny(bnl bnl2) {
        this.lkr = bnl2;
    }

    public void aaa(glc glc2) {
        if (glc2 == null) {
            return;
        }
        SFTerritoryResourceType[] sFTerritoryResourceTypeArray = SFTerritoryResourceType.values();
        if (glc2.dly < 0 || glc2.dly >= sFTerritoryResourceTypeArray.length) {
            return;
        }
        bnz bnz2 = new bnz(glc2.ajgv, sFTerritoryResourceTypeArray[glc2.dly], glc2.rah, glc2.rai);
        switch (glc2.Type) {
            case 0: {
                this.aaa(bnz2, glc2.ajgu);
                break;
            }
            case 1: {
                this.aab(bnz2, glc2.ajgu);
                break;
            }
        }
    }

    public void aaa(bnz bnz2, int n) {
        if (bnz2 == null) {
            return;
        }
        SFRegion sFRegion = bny.acp(bnz2.getPosition());
        if (sFRegion == null) {
            nhv.aav(5, lkq, "onResourceAcquired() no region match for " + String.valueOf(bnz2) + " clan=" + this.lkr.awc());
            return;
        }
        Set set2 = this.aab(sFRegion, bnz2.ehg());
        boolean bl = set2.add(bnz2);
        if (bl) {
            this.ehe();
        }
    }

    public void aab(bnz bnz2, int n) {
        Set set2;
        if (bnz2 == null) {
            return;
        }
        SFRegion sFRegion = bny.acp(bnz2.getPosition());
        if (sFRegion == null) {
            nhv.aav(5, lkq, "onResourceLost() no region match for " + String.valueOf(bnz2) + " clan=" + this.lkr.awc());
            return;
        }
        Map map2 = (Map)this.lks.get((Object)sFRegion);
        boolean bl = false;
        if (map2 != null && (set2 = (Set)map2.get((Object)bnz2.ehg())) != null) {
            bl = set2.remove(bnz2);
        }
        if (bl) {
            this.ehe();
        }
    }

    public void aaa(bnv bnv2) {
        if (bnv2 == null) {
            return;
        }
        if (bnv2.bla()) {
            this.alj(bnv2.ego());
        }
    }

    public void aab(bnv bnv2) {
        if (bnv2 == null) {
            return;
        }
        if (bnv2.bla()) {
            this.aaa(bnv2.ego(), new bnz[0]);
        }
    }

    private bnz[] ehd() {
        ArrayList arrayList = new ArrayList();
        for (Map map2 : this.lks.values()) {
            if (map2 == null) continue;
            for (Set set2 : map2.values()) {
                if (set2 == null) continue;
                arrayList.addAll(set2);
            }
        }
        return arrayList.toArray(new bnz[arrayList.size()]);
    }

    private void ehe() {
        bnz[] bnzArray = this.ehd();
        for (bnv bnv2 : this.lkr.efb().values()) {
            if (bnv2 == null || !bnv2.bla()) continue;
            this.aaa(bnv2.ego(), bnzArray);
        }
    }

    private void alj(SFGUID sFGUID) {
        this.aaa(sFGUID, this.ehd());
    }

    private void aaa(SFGUID sFGUID, bnz[] bnzArray) {
        if (sFGUID == null) {
            return;
        }
        fdf fdf2 = (fdf)this.MessageDelegator.aap(13966, this.getGUID(), sFGUID);
        fdf2.agsx = bnzArray;
        this.MessageDelegator.abd(fdf2);
    }

    public Set aaa(SFRegion sFRegion, SFTerritoryResourceType sFTerritoryResourceType) {
        Map map2 = (Map)this.lks.get((Object)sFRegion);
        if (map2 == null) {
            return Collections.emptySet();
        }
        Set set2 = (Set)map2.get((Object)sFTerritoryResourceType);
        if (set2 == null) {
            return Collections.emptySet();
        }
        return set2;
    }

    private Set aab(SFRegion sFRegion, SFTerritoryResourceType sFTerritoryResourceType) {
        Set set2;
        EnumMap<SFTerritoryResourceType, Set> enumMap = (EnumMap<SFTerritoryResourceType, Set>)this.lks.get((Object)sFRegion);
        if (enumMap == null) {
            enumMap = new EnumMap<SFTerritoryResourceType, Set>(SFTerritoryResourceType.class);
            this.lks.put(sFRegion, enumMap);
        }
        if ((set2 = (Set)enumMap.get((Object)sFTerritoryResourceType)) == null) {
            set2 = ner.rzl();
            enumMap.put(sFTerritoryResourceType, set2);
        }
        return set2;
    }

    private static SFRegion acp(SFVector3 sFVector3) {
        return SFGamelogicInfo.aju(sFVector3);
    }
}

