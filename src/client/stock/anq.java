// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.persist.SFPersistenceWorkerType;
import spenefett.util.SFGUID;

public class anq
extends amu {
    private String flz;
    private mcb fma;

    public anq() {
        super(SFPersistenceWorkerType.LOAD_ONE_GLYPH);
    }

    public void aej(String string) {
        if (this.bmc()) {
            nhv.aav(5, "SFPersistenceWorkerSaveOneGlyph", "setTileIDAndData: Can't set flags while working.");
            assert (false);
            return;
        }
        this.flz = string;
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
        if (this.flz == null) {
            this.adx("No tileID to track");
            return;
        }
        maz[] mazArray = new maz[]{new maz()};
        mazArray[0].chy(5);
        mazArray[0].ahm(SFGUID.DUMMY_GUID);
        mazArray[0].bll(this.flz);
        mazArray[0].blk("glyph_data");
        gbl gbl2 = (gbl)this.MessageDelegator.aap(28673, this.GUID, net.bovu);
        gbl2.airq = mazArray;
        this.MessageDelegator.abd(gbl2);
    }

    @Override
    protected void aaa(amw amw2, mba[] mbaArray) {
        if (mbaArray == null || mbaArray.length <= 0) {
            this.adx("No Results Found");
            return;
        }
        if (mbaArray[0].kph() == 2) {
            this.adx("Not Found");
            return;
        }
        int n = 0;
        for (mba mba2 : mbaArray) {
            if (mba2.kph() != 0) {
                this.adx("Error reading item " + n + ": " + mba2.kph());
                return;
            }
            if (!(mba2.qrv() instanceof mcb)) {
                this.adx("Error reading item " + n + " expected glyph storage object");
                return;
            }
            this.fma = (mcb)mba2.qrv();
        }
        this.adx(null);
    }

    public final String getTileID() {
        return this.flz;
    }

    public mcb boh() {
        return this.fma;
    }
}

