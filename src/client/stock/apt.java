// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collection;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class apt
extends amu {
    private SFGUID[] fux;

    public apt() {
        super(SFPersistenceWorkerType.DELETE_OBJECT_LIST);
    }

    public void aan(Collection collection) {
        this.fux = collection.toArray(new SFGUID[collection.size()]);
    }

    public void aac(SFGUID[] sFGUIDArray) {
        this.fux = sFGUIDArray;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.fux == null) {
            this.adx("GUIDs is null");
            return;
        }
        if (this.fux.length == 0) {
            this.adx(null);
            return;
        }
        switch (this.fux[0].getNodeID()) {
            case 55: 
            case 56: 
            case 57: 
            case 58: 
            case 59: 
            case 69: 
            case 71: {
                this.aaa(this.fux);
                break;
            }
            default: {
                this.aab(this.fux, null);
            }
        }
    }

    @Override
    protected void aac(amw amw2, mba[] mbaArray) {
        for (mba mba2 : mbaArray) {
            if (mba2.kph() == 0 || mba2.kph() == 2) continue;
            this.adx("Could not delete object with GUID " + String.valueOf(mba2.bsf()) + ": " + mba2.kph());
            return;
        }
        this.adx(null);
    }
}

