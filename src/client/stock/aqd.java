// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class aqd
extends amu {
    private SFGUID fuy;
    private SFGUID fuz;
    private Map fwf;
    private int fwg;
    private SFGUID[] fwh;

    public aqd() {
        super(SFPersistenceWorkerType.LOAD_REMOTE_INVENTORY_ITEMS);
    }

    public void aan(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerLoadRemoteInventoryItems", "setGUIDRange: Can't set GUID range while working");
            assert (false);
            return;
        }
        this.fuy = sFGUID;
        this.fuz = sFGUID2;
    }

    public SFGUID[] bsx() {
        return this.fwh;
    }

    public boolean bsy() {
        return this.fwf != null && !this.fwf.isEmpty();
    }

    public void aad(mcc mcc2) {
        if (mcc2 == null) {
            nhv.aav(5, "SFPersistenceWorkerLoadRemoteInventoryItems", String.valueOf(this) + " applyToItems: Can't apply to null Item ");
            return;
        }
        if (mcc2.ili == null) {
            nhv.aav(5, "SFPersistenceWorkerLoadRemoteInventoryItems", String.valueOf(this) + " applyToItems: Item with null ItemGUID");
            return;
        }
        mcc mcc3 = (mcc)this.fwf.get(mcc2.ili);
        if (mcc3 != null) {
            if (mcc2.caq == null) {
                mcc2.caq = mcc3.caq;
            } else {
                nhv.aav(5, "SFPersistenceWorkerLoadInventoryItems", "applyToItems: Item " + String.valueOf(mcc2) + " already has attributes, ignoring remote attributes");
            }
        } else if (mcc2.caq == null) {
            if (!mcc2.bjcx.endsWith("_container")) {
                nhv.aav(5, "SFPersistenceWorkerLoadInventoryItems", "applyToItems: Item " + String.valueOf(mcc2) + " has no attributes, using empty list");
            }
            mcc2.caq = new afm[0];
        }
        if (mcc2.bjda != null && mcc2.bjda.length > 0) {
            for (mcc mcc4 : mcc2.bjda) {
                this.aad(mcc4);
            }
        }
    }

    @Override
    protected void bmk() {
        this.fwg = 0;
        this.fwf = null;
        this.fwh = null;
    }

    @Override
    protected void bmj() {
        if (this.fuy == null) {
            this.adx("BeginGUID is null");
            return;
        }
        if (this.fuz == null) {
            this.adx("EndGUID is null");
            return;
        }
        this.agw(this.fuy);
    }

    @Override
    protected void aaa(amw amw2, mba[] mbaArray) {
        if (mbaArray == null || mbaArray.length < 0) {
            this.adx(null);
            return;
        }
        if (mbaArray[0].kph() == 2) {
            this.adx(null);
            return;
        }
        this.fwf = ner.rzk();
        int n = 0;
        this.fwh = new SFGUID[1];
        this.fwh[0] = mbaArray[0].bsf();
        for (mba mba2 : mbaArray) {
            if (mba2.kph() != 0) {
                this.adx("Error reading item " + n + ": " + mba2.kph());
                return;
            }
            if (!(mba2.qrv() instanceof mcc)) {
                this.adx("Error reading item " + n + ": Expected SFPersistenceStorageObjectInventoryItem instance, got " + mba2.qrv().getClass().getSimpleName());
                return;
            }
            mcc mcc2 = (mcc)mba2.qrv();
            this.fwf.put(mcc2.ili, mcc2);
            ++n;
        }
        this.adx(null);
    }
}

