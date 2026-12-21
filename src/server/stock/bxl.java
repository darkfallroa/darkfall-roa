// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;

public class bxl
extends esw
implements lct {
    private cle def = null;
    private static bxl deg = null;
    private kaa deh = null;

    public bxl() {
        assert (deg == null);
        deg = this;
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.MessageDelegator != null);
        this.def = new cle(this, this.MessageDelegator);
        this.deh = new kaa(this, this.MessageDelegator);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    public void dP(boolean bl2) {
        this.def.setEnabled(bl2);
    }

    public void dQ(boolean bl2) {
        this.deh.setEnabled(bl2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
        switch (sFRenderResponseBase.apS()) {
            case 3: 
            case 4: {
                this.def.receiveRenderResponse(sFRenderResponseBase);
                break;
            }
            default: {
                super.receiveRenderResponse(sFRenderResponseBase);
            }
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.aFn()) {
            default: 
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 534: {
                this.deh.b((doy)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public static bxl YA() {
        return deg;
    }
}

