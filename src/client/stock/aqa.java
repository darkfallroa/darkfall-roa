// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceStorableCategory;
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;

public class aqa
extends amu {
    private int fbd;
    private List fgi;

    public aqa() {
        super(SFPersistenceWorkerType.GET_GUID_RANGE);
    }

    public void ajc(int n) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerGetServerCharacterGUIDs", "setServerIndex: Can't set server index while working");
            assert (false);
            return;
        }
        this.fbd = n;
    }

    @Override
    protected void bmk() {
        this.fgi = null;
    }

    @Override
    protected void bmj() {
        if (this.fbd < 0) {
            this.adx("ServerIndex is invalid");
            return;
        }
        int n = 50000 + this.fbd * 10000;
        int n2 = n + 10000;
        ana ana2 = new ana();
        List list = ana2.aam(SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(n), SFPersistenceStorableCategory.PERSISTENT_SESSION_OBJECT.getPersistenceGUID(n2));
        this.aaa(null, list);
    }

    @Override
    protected void aaa(amw amw2, List list) {
        this.fgi = list;
        this.adx(null);
    }

    public List bsj() {
        return this.fgi;
    }
}

