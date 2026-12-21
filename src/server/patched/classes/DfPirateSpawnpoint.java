// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.services.PirateDecks;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class DfPirateSpawnpoint
extends eal {
    final int ship;
    final int slot;
    final String label;
    private boolean spawned = false;
    private boolean retired = false;
    private int ticks = 0;
    static int seq = 0;
    static int made = 0;
    static int retiredN = 0;
    static final int TIMEOUT_TICKS = 6000;
    static Field fbpField;
    static Method gCMethod;
    static int aoiMoves;
    static int aoiFail;
    private float aoiX = Float.NaN;
    private float aoiZ = Float.NaN;
    private int aoiTick = 0;

    DfPirateSpawnpoint(int n, int n2, String string) {
        this.ship = n;
        this.slot = n2;
        this.label = string;
    }

    static String spawn(String string, String string2, SFVector3 sFVector3) {
        fro fro2;
        int n;
        int n2;
        String[] stringArray = string.split("[|]");
        try {
            n2 = Integer.parseInt(stringArray[1]);
            n = Integer.parseInt(stringArray[2]);
        }
        catch (Throwable throwable) {
            return "rejected: bad pirate display '" + string + "'";
        }
        if (PirateDecks.state(n2) == 0) {
            return "rejected: pirate deck " + n2 + " unknown on this AI node (no pose frame yet)";
        }
        SFObjectSpaceManager sFObjectSpaceManager = jej.gcl;
        guv guv2 = sFObjectSpaceManager == null ? null : sFObjectSpaceManager.bx(bvd.cVt);
        fro fro3 = fro2 = sFObjectSpaceManager == null ? null : sFObjectSpaceManager.bt(bvd.cVt);
        if (guv2 == null || fro2 == null) {
            return "rejected: no spawnpoint objectspace";
        }
        int n3 = ++seq;
        String string3 = "pirate_dungeon_" + n3 + " ship " + n2 + " slot " + n + " '" + string2 + "'";
        DfPirateSpawnpoint dfPirateSpawnpoint = new DfPirateSpawnpoint(n2, n, string3);
        SFGUID sFGUID = fro2.DT();
        fro2.ho(sFGUID);
        dfPirateSpawnpoint.setGUID(sFGUID);
        dfPirateSpawnpoint.setName("pirate_dungeon_" + n3);
        dfPirateSpawnpoint.setObjectDescriptionFilename("pirate_spawn_" + n3);
        float[] fArray = PirateDecks.centre(n2);
        dfPirateSpawnpoint.setPosition(fArray == null ? sFVector3.createCopy() : new SFVector3(fArray[0], fArray[1], fArray[2]));
        dfPirateSpawnpoint.setRadius(100.0f);
        dfPirateSpawnpoint.fr(1000000.0f);
        dfPirateSpawnpoint.fq(1000000.0f);
        dfPirateSpawnpoint.an(0.1);
        dfPirateSpawnpoint.pI(1);
        dfPirateSpawnpoint.pH(1);
        HashMap<String, Integer> hashMap = new HashMap<String, Integer>();
        hashMap.put(string2, new Integer(100));
        dfPirateSpawnpoint.k(hashMap);
        dfPirateSpawnpoint.hI("pirate_deck_" + n2);
        dfPirateSpawnpoint.b(SFAINavMeshGenerator.SFAINavMeshType.NORMAL);
        guv2.a((kof)dfPirateSpawnpoint);
        ++made;
        return "pirate spawnpoint " + sFGUID + " (" + string3 + ") on deck " + n2;
    }

    public SFVector3 ayz() {
        float[] fArray = PirateDecks.spot(this.ship, this.slot);
        return fArray == null ? super.ayz() : new SFVector3(fArray[0], fArray[1], fArray[2]);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void doTick(SFGameTime sFGameTime) {
        int n;
        block23: {
            if (this.retired) {
                return;
            }
            ++this.ticks;
            n = PirateDecks.state(this.ship);
            float[] fArray = PirateDecks.centre(this.ship);
            if (fArray != null && n != 4) {
                SFVector3 sFVector3 = new SFVector3(fArray[0], fArray[1], fArray[2]);
                this.setPosition(sFVector3);
                PirateDecks.moveSensors(this.GUID, fArray[0], fArray[1], fArray[2]);
                float f = fArray[0] - this.aoiX;
                float f2 = fArray[2] - this.aoiZ;
                if (this.spawned && (Float.isNaN(f) || f * f + f2 * f2 > 100.0f || this.ticks - this.aoiTick > 100)) {
                    try {
                        if (gCMethod == null) {
                            gCMethod = eal.class.getDeclaredMethod("gC", Boolean.TYPE);
                            gCMethod.setAccessible(true);
                        }
                        gCMethod.invoke((Object)this, Boolean.FALSE);
                        this.aoiX = fArray[0];
                        this.aoiZ = fArray[2];
                        this.aoiTick = this.ticks;
                        ++aoiMoves;
                    }
                    catch (Throwable throwable) {
                        if (aoiFail++ >= 5) break block23;
                        dkh.c((int)5, (String)"DfPirateSpawnpoint", (String)("[PIRATES] spawn area move failed: " + throwable));
                    }
                }
            }
        }
        try {
            if (fbpField == null) {
                fbpField = eal.class.getDeclaredField("fbp");
                fbpField.setAccessible(true);
            }
            ((dnm)DfPirateSpawnpoint.fbpField.get((Object)((Object)this))).ewU = sFGameTime.TotalTime;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        boolean bl = hpf.iue;
        if (!this.spawned) {
            hpf.iue = true;
        }
        try {
            super.doTick(sFGameTime);
        }
        finally {
            hpf.iue = bl;
        }
        boolean bl2 = false;
        lzi lzi2 = null;
        if (this.fbN != null) {
            Iterator iterator = this.fbN.values().iterator();
            while (iterator.hasNext()) {
                lzi lzi3 = ((gyh)iterator.next()).blM();
                if (lzi3 == null) continue;
                bl2 = true;
                if (!lzi3.isTerminated()) {
                    lzi2 = lzi3;
                }
                if (this.spawned) continue;
                dkh.c((int)4, (String)"DfPirateSpawnpoint", (String)("[PIRATES] " + this.label + ": monster AI " + lzi3.getGUID() + " created at " + this.ayz()));
            }
        }
        if (bl2) {
            this.spawned = true;
        }
        if (n == 4) {
            if (lzi2 != null) {
                try {
                    lzi2.sr("pirate ship gone");
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            dkh.c((int)4, (String)"DfPirateSpawnpoint", (String)("[PIRATES] " + this.label + ": ship gone, retiring"));
            this.retire();
            return;
        }
        if (this.spawned && !bl2) {
            dkh.c((int)4, (String)"DfPirateSpawnpoint", (String)("[PIRATES] " + this.label + ": monster gone, retiring"));
            this.retire();
            return;
        }
        if (!this.spawned && this.ticks > 6000) {
            dkh.c((int)5, (String)"DfPirateSpawnpoint", (String)("[PIRATES] " + this.label + ": nothing spawned after " + this.ticks + " ticks, retiring"));
            this.retire();
        }
    }

    private void retire() {
        if (this.retired) {
            return;
        }
        this.retired = true;
        ++retiredN;
        this.selfDestruct();
        this.MessageDelegator.gA(this.GUID);
    }

    public static String report() {
        return "pirate spawnpoints: made=" + made + " retired=" + retiredN + " areaMoves=" + aoiMoves;
    }

    static {
        aoiMoves = 0;
        aoiFail = 0;
    }
}

