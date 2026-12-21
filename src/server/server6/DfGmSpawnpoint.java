













import java.util.Iterator;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class DfGmSpawnpoint
extends eal {
    private final SFVector3 at;
    private final String label;
    private boolean spawned = false;
    private boolean retired = false;
    private int ticks = 0;
    private SFGameTime lastTime;

    private static final int TIMEOUT_TICKS = Integer.getInteger("dfhost.gmSpawnTimeoutTicks", 50 * 180).intValue();

    public DfGmSpawnpoint(SFVector3 position, String label) {
        this.at = position.createCopy();
        this.label = label;
    }


    @Override
    public SFVector3 ayz() {
        return this.at.createCopy();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.lastTime = sFGameTime;
        if (this.retired) {
            return;
        }
        ++this.ticks;
        boolean prev = hpf.iue;
        if (!this.spawned) {
            hpf.iue = true;
        }
        try {
            super.doTick(sFGameTime);
        }
        catch (RuntimeException e) {


            dkh.c(5, "DfGmSpawnpoint", "[GM-SPAWN] " + this.label + ": the monster's AI failed (" + e + "), removing it and retiring spawnpoint " + this.getGUID());
            if (this.fbN != null) {
                Iterator it = this.fbN.values().iterator();
                while (it.hasNext()) {
                    lzi m = ((gyh) it.next()).blM();
                    if (m != null && !m.isTerminated()) { try { m.selfDestruct(); } catch (RuntimeException ignored) { } }
                }
            }
            this.retire();
            return;
        }
        finally {
            hpf.iue = prev;
        }
        boolean any = false;
        boolean live = false;
        if (this.fbN != null) {
            Iterator iterator = this.fbN.values().iterator();
            while (iterator.hasNext()) {
                gyh gyh2 = (gyh)iterator.next();
                lzi lzi2 = gyh2.blM();
                if (lzi2 == null) continue;
                any = true;
                if (!lzi2.isTerminated()) {
                    live = true;
                    dfhost.CombatProbe.sample(lzi2, this.label);
                }
                if (!this.spawned) {
                    dkh.c(4, "DfGmSpawnpoint", "[GM-SPAWN] " + this.label + ": monster AI " + lzi2.getGUID() + " created at " + this.at + " (spawnpoint " + this.getGUID() + ", live monsters world-wide: cap " + glo.hsr + ")");
                }
            }
        }
        if (any) {
            this.spawned = true;
        }
        if (this.spawned && !any) {
            dkh.c(4, "DfGmSpawnpoint", "[GM-SPAWN] " + this.label + ": monster gone (terminated), retiring spawnpoint " + this.getGUID());
            this.retire();
            return;
        }
        if (!this.spawned && this.ticks > TIMEOUT_TICKS) {
            dkh.c(5, "DfGmSpawnpoint", "[GM-SPAWN] " + this.label + ": nothing spawned after " + this.ticks + " ticks (navmesh/cap/resource problem?), retiring spawnpoint " + this.getGUID());
            this.retire();
        }
    }

    private void retire() {
        if (this.retired) {
            return;
        }
        this.retired = true;
        this.selfDestruct();
        this.MessageDelegator.gA(this.GUID);
    }

    @Override
    public String toString() {
        return "GM spawnpoint " + this.label + " at " + this.at + " spawned=" + this.spawned + " retired=" + this.retired;
    }
}
