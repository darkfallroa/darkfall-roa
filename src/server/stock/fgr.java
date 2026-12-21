// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class fgr
extends etv {
    private SFGUID gbZ;
    private SFGUID gca;
    private Map gcb;
    private int gcc;
    private SFGUID[] gcd;

    public fgr() {
        super(SFPersistenceWorkerType.LOAD_REMOTE_INVENTORY_ITEMS);
    }

    public void E(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.bTA()) {
            dkh.c(5, "SFPersistenceWorkerLoadRemoteInventoryItems", "setGUIDRange: Can't set GUID range while working");
            assert (false);
            return;
        }
        this.gbZ = sFGUID;
        this.gca = sFGUID2;
    }

    public SFGUID[] aOI() {
        return this.gcd;
    }

    public boolean aOJ() {
        return this.gcb != null && !this.gcb.isEmpty();
    }

    public void b(lwx lwx2) {
        if (lwx2 == null) {
            dkh.c(5, "SFPersistenceWorkerLoadRemoteInventoryItems", this + " applyToItems: Can't apply to null Item ");
            return;
        }
        if (lwx2.Mb == null) {
            dkh.c(5, "SFPersistenceWorkerLoadRemoteInventoryItems", this + " applyToItems: Item with null ItemGUID");
            return;
        }
        lwx lwx3 = (lwx)this.gcb.get(lwx2.Mb);
        if (lwx3 != null) {
            if (lwx2.jZ == null) {
                lwx2.jZ = lwx3.jZ;
            } else {
                dkh.c(5, "SFPersistenceWorkerLoadInventoryItems", "applyToItems: Item " + lwx2 + " already has attributes, ignoring remote attributes");
            }
        } else if (lwx2.jZ == null) {
            if (!lwx2.lzY.endsWith("_container")) {
                dkh.c(5, "SFPersistenceWorkerLoadInventoryItems", "applyToItems: Item " + lwx2 + " has no attributes, using empty list");
            }
            lwx2.jZ = new dsy[0];
        }
        if (lwx2.lAa != null && lwx2.lAa.length > 0) {
            for (lwx lwx4 : lwx2.lAa) {
                this.b(lwx4);
            }
        }
    }

    @Override
    protected void x() {
        this.gcc = 0;
        this.gcb = null;
        this.gcd = null;
    }

    @Override
    protected void y() {
        if (this.gbZ == null) {
            this.pI("BeginGUID is null");
            return;
        }
        if (this.gca == null) {
            this.pI("EndGUID is null");
            return;
        }
        this.a(this.gbZ, this.gca, null);
    }

    @Override
    protected void a(ckj ckj2, List list) {
        if (list.isEmpty()) {
            this.pI(null);
        } else {
            this.gcd = list.toArray(new SFGUID[list.size()]);
            this.gcc = list.size();
            this.a(this.gcd, null);
        }
    }

    @Override
    protected void c(ckj ckj2, isq[] isqArray) {
        if (isqArray.length != this.gcc) {
            this.pI("Expected " + this.gcc + " items in range " + this.gbZ + " - " + this.gca + " but got " + isqArray.length + " results");
            return;
        }
        this.gcb = kvs.cgz();
        int n2 = 0;
        for (isq isq2 : isqArray) {
            if (isq2.getResult() != 0) {
                this.pI("Error reading item " + n2 + ": " + isq2.getResult());
                return;
            }
            if (!(isq2.Vz() instanceof lwx)) {
                this.pI("Error reading item " + n2 + ": Expected SFPersistenceStorageObjectInventoryItem instance, got " + isq2.Vz().getClass().getSimpleName());
                return;
            }
            lwx lwx2 = (lwx)isq2.Vz();
            this.gcb.put(lwx2.Mb, lwx2);
            ++n2;
        }
        this.pI(null);
    }
}

