// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bun
extends bte {
    public static bsz dgg = null;
    private double nbm = 0.0;

    @Override
    protected void ezk() {
        super.ezk();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.nbm < 1.0) {
            this.nbm = sFGameTime.TotalTime + 5.0;
        } else if (sFGameTime.TotalTime > this.nbm) {
            this.ezk();
        }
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

    @Override
    public void initialize() {
        SFGUID sFGUID;
        block7: {
            String string;
            block6: {
                super.initialize();
                assert (dgg != null);
                string = (String)this.naq.get("guid");
                if (string == null) {
                    this.akq("Required parameter guid is missing");
                    return;
                }
                sFGUID = SFGUID.fromString("[" + string.replaceAll("[.]", ",") + "]");
                if (sFGUID == null) {
                    this.akq("Could not parse guid " + string);
                    return;
                }
                bsy bsy2 = (bsy)dgg.eyv().get(sFGUID);
                if (bsy2 == null) break block6;
                if (bsy2.getType() == 2) break block7;
            }
            this.akq("Could not find spawnpoint with guid " + string);
            return;
        }
        gyx gyx2 = (gyx)this.MessageDelegator.aap(11080, this.getGUID(), sFGUID);
        gyx2.akde = true;
        gyx2.akdf = true;
        this.MessageDelegator.abd(gyx2);
    }

    private void aaa(gyy gyy2) {
        int n;
        TreeMap treeMap = ner.rzt();
        treeMap.put("SpawnGUID", gyy2.aej().toOutString());
        treeMap.put("PlayersOnNode", "" + gyy2.rps);
        treeMap.put("PlayersOnSpawn", "" + gyy2.akdj);
        treeMap.put("MaxNumberOfSpawns", "" + gyy2.akdg);
        if (gyy2.akdi != null && gyy2.akdh != null && gyy2.akdi.length == gyy2.akdh.length) {
            for (n = 0; n < gyy2.akdi.length; ++n) {
                treeMap.put(gyy2.akdh[n], "" + gyy2.akdi[n]);
            }
        }
        if (gyy2.fux != null) {
            for (n = 0; n < gyy2.fux.length; ++n) {
                treeMap.put(n + "_PlayerGUID", gyy2.fux[n].toOutString());
            }
        }
        this.aal(treeMap);
        this.ezk();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11081: {
                this.aaa((gyy)sFMessageBase);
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

