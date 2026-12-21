// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class anz
extends amu {
    private String flz;
    private mcb fma;

    public anz() {
        super(SFPersistenceWorkerType.SAVE_ONE_GLYPH);
    }

    public void aaa(String string, mcb mcb2) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerSaveOneGlyph", "setTileIDAndData: Can't set flags while working.");
            assert (false);
            return;
        }
        this.flz = string;
        this.fma = mcb2;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    protected void bmk() {
    }

    @Override
    protected void bmj() {
        if (this.flz == null || this.fma == null) {
            this.adx("No data");
            return;
        }
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(4);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(this.flz);
        mazArray[0].aac(this.fma);
        mazArray[0].blk("glyph_data");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
        this.adx(null);
    }

    public final String bqg() {
        return this.flz;
    }
}

