// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class cpy
extends cpt {
    @Override
    public final void cleanUp() {
        super.cleanUp();
        if (this.qqt != null) {
            this.MessageDelegator.aoi(this.qqt.getGUID());
        }
    }

    @Override
    protected final void gsx() {
        assert (this.Initialized);
        assert (!this.qqn);
        assert (this.qqj != null);
        this.qqn = true;
        if (SFResourceConstants.bvg(this.gsw())) {
            this.qqk = SFGamelogicInfo.dxa(this.gsw());
            if (this.qqk == null) {
                return;
            }
            this.wxt();
            this.qqt = new cpm();
            this.qqt.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.qqt);
            this.gtj();
            String string = SFResourceConstants.bsc(this.gsw());
            this.qqu = afl.acb(string);
            if (this.qqu == null) {
                this.qqu = afl.acb("animations/" + string);
            }
            if (this.qqu == null) {
                nhv.aav(5, "SFPaperdollManagerVendor", "initializePaperdollManager() No attachpointmap for meshobject '" + string + "' (resource '" + this.gsv() + "') - attached pieces will be dropped.");
            }
        }
    }

    @Override
    protected final void bhe(int n) {
    }
}

