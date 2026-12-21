// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumMap;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.regions.SFRegion;
import spenefett.gamelogic.framework.object.clan.SFTerritoryResourceType;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

public class ajh
extends cgf
implements dua {
    public static final String edn = "SFPlayerTerritoryBonusManager";
    private static final double edo = 1.0;
    private duc edp;
    private final cux edq;
    private final Map edr = new EnumMap(SFRegion.class);
    private SFRegion eds = null;
    private final Map edt = new EnumMap(SFTerritoryResourceType.class);
    private boolean edu = false;

    public ajh(cux cux2) {
        this.edq = cux2;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.edp = new duc(1.0, this, 0);
        this.edp.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.edp);
    }

    @Override
    public void cleanUp() {
        if (this.edp != null) {
            this.edp.stop();
            this.edp = null;
        }
        super.cleanUp();
    }

    public void aaa(fdf fdf2) {
        if (fdf2 == null) {
            return;
        }
        this.edr.clear();
        if (fdf2.agsx != null) {
            for (int i = 0; i < fdf2.agsx.length; ++i) {
                Set set2;
                bnz bnz2 = fdf2.agsx[i];
                if (bnz2 == null) continue;
                SFTerritoryResourceType sFTerritoryResourceType = bnz2.ehg();
                if (sFTerritoryResourceType == null) {
                    nhv.acz(edn, "handleResourcesUpdate() Received null territory resource type for " + String.valueOf(bnz2));
                    continue;
                }
                SFRegion sFRegion = SFGamelogicInfo.aju(bnz2.getPosition());
                if (sFRegion == null) continue;
                EnumMap<SFTerritoryResourceType, Set> enumMap = (EnumMap<SFTerritoryResourceType, Set>)this.edr.get((Object)sFRegion);
                if (enumMap == null) {
                    enumMap = new EnumMap<SFTerritoryResourceType, Set>(SFTerritoryResourceType.class);
                    this.edr.put(sFRegion, enumMap);
                }
                if ((set2 = (Set)enumMap.get((Object)sFTerritoryResourceType)) == null) {
                    set2 = ner.rzl();
                    enumMap.put(sFTerritoryResourceType, set2);
                }
                set2.add(bnz2);
            }
        }
        this.bdq();
    }

    public Map bdm() {
        return this.edr;
    }

    public SFRegion bdn() {
        return this.eds;
    }

    private SFRegion bdo() {
        if (this.edq.gdz() == null) {
            return null;
        }
        SFVector3 sFVector3 = this.edq.gdz().gaw();
        if (sFVector3 == null) {
            return null;
        }
        return SFGamelogicInfo.aju(sFVector3);
    }

    private boolean bdp() {
        if (this.edq == null) {
            return false;
        }
        aiq aiq2 = this.edq.bes();
        if (aiq2 == null) {
            return false;
        }
        return aiq2.awu();
    }

    private void bdq() {
        if (!this.bdp()) {
            this.edu = true;
            return;
        }
        this.edu = false;
        for (SFTerritoryResourceType sFTerritoryResourceType : SFTerritoryResourceType.values()) {
            float f = this.aaa(sFTerritoryResourceType);
            Float f2 = (Float)this.edt.get((Object)sFTerritoryResourceType);
            if (f2 != null && f2.floatValue() == f) continue;
            this.edt.put(sFTerritoryResourceType, Float.valueOf(f));
            this.edq.aab(sFTerritoryResourceType, f);
        }
    }

    private float aaa(SFTerritoryResourceType sFTerritoryResourceType) {
        int n = this.aab(sFTerritoryResourceType);
        switch (sFTerritoryResourceType) {
            case LawlessVillage: {
                return n == 0 ? 0.0f : (float)n + 1.0f;
            }
            case SeaVillage: {
                return n;
            }
        }
        return 0.0f;
    }

    private int aab(SFTerritoryResourceType sFTerritoryResourceType) {
        if (this.eds == null) {
            return 0;
        }
        Map map2 = (Map)this.edr.get((Object)this.eds);
        if (map2 == null) {
            return 0;
        }
        Set set2 = (Set)map2.get((Object)sFTerritoryResourceType);
        if (set2 == null) {
            return 0;
        }
        return set2.size();
    }

    @Override
    public void aha(int n) {
        boolean bl;
        if (!this.bdp()) {
            return;
        }
        SFRegion sFRegion = this.bdo();
        boolean bl2 = bl = sFRegion != this.eds;
        if (bl) {
            this.eds = sFRegion;
        }
        if (bl || this.edu) {
            this.bdq();
        }
    }
}

