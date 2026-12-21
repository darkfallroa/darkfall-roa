// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import java.lang.reflect.Field;
import java.util.Iterator;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public final class DfWorldSpawnpoint
extends eal {
    private final SFVector3 at;
    private boolean reported;
    private lzi observed;
    private double nextReport;
    private int pendingReports;
    private dnm activation;
    String lootGenerator;
    String lootSlot;
    private static final Field COMBAT_READY = DfWorldSpawnpoint.combatReadyField();

    private static Field combatReadyField() {
        try {
            Field field = lzi.class.getDeclaredField("lDN");
            field.setAccessible(true);
            return field;
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            throw new IllegalStateException("Missing native combat initialization state", reflectiveOperationException);
        }
    }

    public DfWorldSpawnpoint(SFVector3 sFVector3) {
        this.at = sFVector3.createCopy();
    }

    public void initialize() {
        super.initialize();
        try {
            Field field = eal.class.getDeclaredField("fbp");
            field.setAccessible(true);
            this.activation = (dnm)field.get((Object)this);
        }
        catch (ReflectiveOperationException reflectiveOperationException) {
            throw new IllegalStateException("Missing native spawn activation state", reflectiveOperationException);
        }
    }

    public SFVector3 ayz() {
        return this.at.createCopy();
    }

    public boolean combatReady() {
        return this.reported;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.activation != null) {
            this.activation.ewU = sFGameTime.TotalTime;
        }
        boolean bl = hpf.iue;
        hpf.iue = true;
        try {
            super.doTick(sFGameTime);
        }
        finally {
            hpf.iue = bl;
        }
        if (this.fbN != null) {
            for (Object v : this.fbN.values()) {
                lzi lzi2 = ((gyh)v).blM();
                if (lzi2 == null || lzi2.isTerminated()) continue;
                if (this.observed != lzi2) {
                    this.observed = lzi2;
                    this.reported = false;
                    this.pendingReports = 0;
                    this.nextReport = 0.0;
                    if (this.lootGenerator != null) {
                        DfWorldGeneratorLoot.observe(this.lootSlot, this.lootGenerator, lzi2.getGUID());
                    }
                }
                if (this.reported) break;
                try {
                    if (lzi2.ctZ() && COMBAT_READY.getBoolean((Object)lzi2)) {
                        this.reported = true;
                        HostBridge.hostLog("world-edit: monster combat ready " + this.getName() + " at " + lzi2.getPosition() + " controller=" + lzi2.getGUID() + " character=" + lzi2.ctj());
                        break;
                    }
                    if (!(sFGameTime.TotalTime >= this.nextReport) || this.pendingReports >= 4) break;
                    this.nextReport = sFGameTime.TotalTime + 10.0;
                    ++this.pendingReports;
                    HostBridge.hostLog("world-edit: monster initialization pending " + this.getName() + " controller=" + lzi2.getGUID() + " character=" + lzi2.ctj() + " targetReady=" + lzi2.ctZ() + " combatReady=" + COMBAT_READY.getBoolean((Object)lzi2));
                    break;
                }
                catch (IllegalAccessException illegalAccessException) {
                    throw new IllegalStateException("Cannot inspect monster initialization", illegalAccessException);
                }
            }
        }
    }

    public void retire() {
        if (this.lootSlot != null) {
            DfWorldGeneratorLoot.retire(this.lootSlot);
        }
        if (this.fbN != null) {
            Iterator iterator = this.fbN.values().iterator();
            while (iterator.hasNext()) {
                lzi lzi2 = ((gyh)iterator.next()).blM();
                if (lzi2 == null || lzi2.isTerminated()) continue;
                lzi2.selfDestruct();
            }
        }
        this.selfDestruct();
        this.MessageDelegator.gA(this.getGUID());
    }
}

