// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public class dws
extends duw {
    private dwt aaaz = null;
    private boolean aaba = false;

    public dws(dwt dwt2) {
        this.aaaz = dwt2;
        this.ObjectType = 142;
    }

    @Override
    public void initialize() {
        if (!SFDarkfallConfig.bpli) {
            nhv.aav(5, this.getClass().getName(), "initialize() : road control point objects should only be created from the worldbuilder");
            return;
        }
        this.ObjectDescriptionFilename = "gizmos\\gizmo_road_marker_01.xml";
        this.Rotation = new nir();
        super.initialize();
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.roa() == 516) {
            mtk mtk2 = (mtk)sFResponseBase;
            this.Position = mtk2.getPosition();
            this.aaaz.jyo();
            mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
            mnc2.dth(16);
            mnc2.apw(this.ple);
            mnc2.bll(this.getGUID());
            mnc2.blu(this.getGUID());
            mnc2.bjk(false);
            mnc2.avf(true);
            this.MessageDelegator.aaa(mnc2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.ple != null && !this.aaba) {
            this.aaba = true;
            mnc mnc2 = (mnc)this.MessageDelegator.aae(517);
            mnc2.ayg(false);
            mnc2.bls(false);
            mnc2.avf(true);
            mnc2.bjk(false);
            mnc2.bll(this.getGUID());
            mnc2.blu(this.getGUID());
            mnc2.apw(this.ple);
            mnc2.dtj(1);
            mnc2.dtk(1);
            mnc2.dth(1);
            mnc2.dti(3);
            mnc2.cby(50);
            this.MessageDelegator.aaa(mnc2);
        }
    }
}

