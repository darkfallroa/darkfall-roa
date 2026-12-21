// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class isn
extends awl {
    public static krk boi = null;
    private double brB = 0.0;

    @Override
    protected void FS() {
        super.FS();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.brB < 1.0) {
            this.brB = sFGameTime.TotalTime + 5.0;
        } else if (sFGameTime.TotalTime > this.brB) {
            this.FS();
        }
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

    @Override
    public void initialize() {
        SFGUID sFGUID;
        block7: {
            String string;
            block6: {
                super.initialize();
                assert (boi != null);
                string = (String)this.bmO.get("guid");
                if (string == null) {
                    this.cU("Required parameter guid is missing");
                    return;
                }
                sFGUID = SFGUID.fromString("[" + string.replaceAll("[.]", ",") + "]");
                if (sFGUID == null) {
                    this.cU("Could not parse guid " + string);
                    return;
                }
                bmq bmq2 = (bmq)boi.ceZ().get(sFGUID);
                if (bmq2 == null) break block6;
                if (bmq2.getType() == 2) break block7;
            }
            this.cU("Could not find spawnpoint with guid " + string);
            return;
        }
        ils ils2 = (ils)this.MessageDelegator.a(11080, this.getGUID(), sFGUID);
        ils2.iVC = true;
        ils2.iVD = true;
        this.MessageDelegator.w(ils2);
    }

    private void a(fdd fdd2) {
        int n2;
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("SpawnGUID", fdd2.cC().toOutString());
        treeMap.put("PlayersOnNode", "" + fdd2.fXk);
        treeMap.put("PlayersOnSpawn", "" + fdd2.fXl);
        treeMap.put("MaxNumberOfSpawns", "" + fdd2.fXh);
        if (fdd2.fXj != null && fdd2.fXi != null && fdd2.fXj.length == fdd2.fXi.length) {
            for (n2 = 0; n2 < fdd2.fXj.length; ++n2) {
                treeMap.put(fdd2.fXi[n2], "" + fdd2.fXj[n2]);
            }
        }
        if (fdd2.aCu != null) {
            for (n2 = 0; n2 < fdd2.aCu.length; ++n2) {
                treeMap.put(n2 + "_PlayerGUID", fdd2.aCu[n2].toOutString());
            }
        }
        this.c(treeMap);
        this.FS();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11081: {
                this.a((fdd)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

