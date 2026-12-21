// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class cpw
extends cpt {
    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.qqt != null) {
            this.MessageDelegator.aoi(this.qqt.getGUID());
        }
    }

    @Override
    protected void gsx() {
        assert (this.Initialized);
        assert (!this.qqn);
        assert (this.qqj != null);
        this.qqn = true;
        String string = SFResourceConstants.bsc(this.gsw());
        this.qqu = afl.acb(string);
        if (this.qqu == null) {
            nhv.aav(5, "SFPaperdollManagerPlayer", "initializePaperdollManager() No attachpointmap found for meshobject '" + string + "'");
            nhv.aav(5, "SFPaperdollManagerPlayer", "initializePaperdollManager() ResourceType='" + this.gsv() + "'");
            assert (false);
            return;
        }
        this.wxt();
        this.qqt = new cpm();
        this.qqt.setGUID(this.MessageDelegator.kbu());
        this.MessageDelegator.aaa(this.qqt);
        if (SFResourceConstants.bvg(this.gsw()) && !this.qre) {
            this.gtj();
        }
        this.gte();
    }

    @Override
    protected final void bhe(int n) {
        assert (n > 0);
        assert (this.qqj == null);
        assert (this.qqk == null);
        assert (!this.qqn);
        if (SFResourceConstants.bvg(n)) {
            this.qqk = SFGamelogicInfo.dxa(n);
            if (this.qqk == null) {
                nhv.aav(5, "SFPaperdollManagerPlayer", "selectPaperdollItemMap() PaperdollItemMap is null.");
                return;
            }
        } else if (!SFGamelogicInfo.sby().adz(n, SFResourceConstants.uck)) {
            nhv.aav(5, "SFPaperdollManagerPlayer", "selectPaperdollItemMap() Unknown resource provided: '" + SFGamelogicInfo.sby().dww(n) + "'");
            assert (false);
        }
    }
}

