// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;

public class def {
    private final Map ubg = new HashMap(6);
    private final Map ubh = new HashMap(6);

    public def() {
        this.ubg.put(1, SFResourceConstants.uzc);
        this.ubg.put(3, SFResourceConstants.uze);
        this.ubg.put(2, SFResourceConstants.uzd);
        this.ubg.put(4, SFResourceConstants.uzf);
        this.ubg.put(5, SFResourceConstants.uzg);
        this.ubg.put(6, SFResourceConstants.uzh);
        this.ubh.put(1, SFResourceConstants.uzi);
        this.ubh.put(3, SFResourceConstants.uzk);
        this.ubh.put(2, SFResourceConstants.uzj);
        this.ubh.put(4, SFResourceConstants.uzl);
        this.ubh.put(5, SFResourceConstants.uzm);
        this.ubh.put(6, SFResourceConstants.uzn);
    }

    public int aaa(int n, SFRaceAlliance sFRaceAlliance) {
        Object object;
        Object object2;
        if (n == SFResourceConstants.usb) {
            return SFResourceConstants.use;
        }
        if (n == SFResourceConstants.usc) {
            return SFResourceConstants.usf;
        }
        Map map2 = this.bqj(n);
        if (sFRaceAlliance != null && sFRaceAlliance != SFRaceAlliance.UNKNOWN && map2 != null) {
            object2 = sFRaceAlliance.getRaceTypes();
            object = object2.iterator();
            while (object.hasNext()) {
                Integer n2 = (Integer)object.next();
                if (!map2.containsKey(n2)) continue;
                return (Integer)map2.get(n2);
            }
            assert (false) : "Found map, but failed to find any resource for base resource type " + n + " and faction " + sFRaceAlliance.getDisplayUtterance().fjh();
        }
        object2 = SFGamelogicInfo.sby().dww(n);
        object = SFGamelogicInfo.sby().brf(((String)object2).toLowerCase().replace("clan", "Faction"));
        if (object == null) {
            return n;
        }
        return ((ngx)object).getType();
    }

    private Map bqj(int n) {
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        if (sFListItemTree.adz(n, SFResourceConstants.uxr)) {
            return this.ubg;
        }
        if (sFListItemTree.adz(n, SFResourceConstants.uxs)) {
            return this.ubh;
        }
        return null;
    }
}

