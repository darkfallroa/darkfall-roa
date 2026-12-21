// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class jmp
extends awl {
    public static krk boi = null;
    public static final int jKM = 64;

    @Override
    protected void FS() {
        super.FS();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    @Override
    protected void cU(String string) {
        super.cU(string);
    }

    @Override
    protected void FR() {
        super.FR();
    }

    @Override
    protected void c(Map map2) {
        super.c(map2);
    }

    protected void a(Map map2, bmq bmq2, int n2) {
        map2.put(n2 + "_PlayerName", bmq2.kQ());
        map2.put(n2 + "_AccountName", bmq2.cF());
        map2.put(n2 + "_PlayerGUID", bmq2.SE().toOutString());
        map2.put(n2 + "_PlayerPosition", bmq2.xf().toString());
        map2.put(n2 + "_PlayerInfo", bmq2.getInfo().toString());
        if (bmq2.getType() == 0) {
            map2.put(n2 + "_TYPE", "PLAYER");
        } else if (bmq2.getType() == 1) {
            map2.put(n2 + "_TYPE", "AI");
        } else if (bmq2.getType() == 2) {
            map2.put(n2 + "_TYPE", "SPAWN");
        } else if (bmq2.getType() == 3) {
            map2.put(n2 + "_TYPE", "CITY");
        } else if (bmq2.getType() == 4) {
            map2.put(n2 + "_TYPE", "MOUNT");
        } else if (bmq2.getType() == 5) {
            map2.put(n2 + "_TYPE", "SHIP");
        } else if (bmq2.getType() == 6) {
            map2.put(n2 + "_TYPE", "VENDOR");
        } else if (bmq2.getType() == 7) {
            map2.put(n2 + "_TYPE", "WARHULK");
        }
    }

    void bSu() {
        TreeMap treeMap = kvs.cgJ();
        int n2 = 0;
        for (bmq bmq2 : boi.ceZ().values()) {
            this.a(treeMap, bmq2, n2);
            if (++n2 < 64) continue;
            n2 = 0;
            this.c(treeMap);
            treeMap.clear();
        }
        if (!treeMap.isEmpty()) {
            this.c(treeMap);
        }
    }

    void ck(SFGUID sFGUID) {
        TreeMap treeMap = kvs.cgJ();
        bmq bmq2 = (bmq)boi.ceZ().get(sFGUID);
        if (bmq2 == null) {
            return;
        }
        this.a(treeMap, bmq2, 0);
        this.c(treeMap);
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (boi != null);
        SFGUID sFGUID = null;
        String string = (String)this.bmO.get("PlayerGUID");
        if (string != null) {
            sFGUID = SFGUID.fromString("[" + string.replaceAll("[.]", ",") + "]");
        }
        if (sFGUID == null) {
            this.bSu();
        } else {
            this.ck(sFGUID);
        }
        this.FS();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

