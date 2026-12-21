// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class btw
extends bte {
    public static bsz dgg = null;
    public static final int nbr = 64;

    @Override
    protected void ezk() {
        super.ezk();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    protected void akq(String string) {
        super.akq(string);
    }

    @Override
    protected void ezj() {
        super.ezj();
    }

    @Override
    protected void aal(Map map2) {
        super.aal(map2);
    }

    protected void aaa(Map map2, bsy bsy2, int n) {
        map2.put(n + "_PlayerName", bsy2.awb());
        map2.put(n + "_AccountName", bsy2.aen());
        map2.put(n + "_PlayerGUID", bsy2.eyp().toOutString());
        map2.put(n + "_PlayerPosition", bsy2.eyr().toString());
        map2.put(n + "_PlayerInfo", bsy2.eyq().toString());
        if (bsy2.getType() == 0) {
            map2.put(n + "_TYPE", "PLAYER");
        } else if (bsy2.getType() == 1) {
            map2.put(n + "_TYPE", "AI");
        } else if (bsy2.getType() == 2) {
            map2.put(n + "_TYPE", "SPAWN");
        } else if (bsy2.getType() == 3) {
            map2.put(n + "_TYPE", "CITY");
        } else if (bsy2.getType() == 4) {
            map2.put(n + "_TYPE", "MOUNT");
        } else if (bsy2.getType() == 5) {
            map2.put(n + "_TYPE", "SHIP");
        } else if (bsy2.getType() == 6) {
            map2.put(n + "_TYPE", "VENDOR");
        } else if (bsy2.getType() == 7) {
            map2.put(n + "_TYPE", "WARHULK");
        }
    }

    void ezq() {
        TreeMap treeMap = ner.rzt();
        int n = 0;
        for (bsy bsy2 : dgg.eyv().values()) {
            this.aaa(treeMap, bsy2, n);
            if (++n < 64) continue;
            n = 0;
            this.aal(treeMap);
            treeMap.clear();
        }
        if (!treeMap.isEmpty()) {
            this.aal(treeMap);
        }
    }

    void apf(SFGUID sFGUID) {
        TreeMap treeMap = ner.rzt();
        bsy bsy2 = (bsy)dgg.eyv().get(sFGUID);
        if (bsy2 == null) {
            return;
        }
        this.aaa(treeMap, bsy2, 0);
        this.aal(treeMap);
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (dgg != null);
        SFGUID sFGUID = null;
        String string = (String)this.naq.get("PlayerGUID");
        if (string != null) {
            sFGUID = SFGUID.fromString("[" + string.replaceAll("[.]", ",") + "]");
        }
        if (sFGUID == null) {
            this.ezq();
        } else {
            this.apf(sFGUID);
        }
        this.ezk();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

