// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.SFTileRatingConstraint;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;

public class dee {
    public int ResourceType = 0;
    public Map ubf = ner.rzk();

    public List aaf(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        ArrayList arrayList = new ArrayList();
        if (sFGamelogicInfo$TileRating.isLawless()) {
            arrayList.addAll((Collection)this.ubf.get((Object)SFTileRatingConstraint.Lawless));
        } else if (sFGamelogicInfo$TileRating.isLawful()) {
            arrayList.addAll((Collection)this.ubf.get((Object)SFTileRatingConstraint.Lawful));
        }
        if (this.ubf.containsKey((Object)SFTileRatingConstraint.None)) {
            arrayList.addAll((Collection)this.ubf.get((Object)SFTileRatingConstraint.None));
        }
        return arrayList;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFObeliskInventoryInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }
}

