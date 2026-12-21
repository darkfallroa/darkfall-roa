// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class apu
extends amu {
    private SFGUID fuy;
    private SFGUID fuz;

    public apu() {
        super(SFPersistenceWorkerType.DELETE_OBJECT_RANGE);
    }

    public void aan(SFGUID sFGUID, SFGUID sFGUID2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerDeleteObjects(" + this.getClass().getSimpleName() + ")", "setGUIDRange: Can't set GUID range while working");
            assert (false);
            return;
        }
        this.fuy = sFGUID;
        this.fuz = sFGUID2;
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        ana ana2 = new ana();
        List list = ana2.aam(this.fuy, this.fuz);
        this.aaa(null, list);
    }

    @Override
    protected void aaa(amw amw2, List list) {
        if (list.isEmpty()) {
            this.adx(null);
        } else {
            this.aab(list.toArray(new SFGUID[list.size()]), null);
        }
    }

    @Override
    protected void aac(amw amw2, mba[] mbaArray) {
        this.adx(null);
    }
}

