// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGameTime;

public class dbn
extends cgf
implements cgj {
    private dbp tgu = null;
    private static dbn tgn = null;
    private dbm tgv = null;

    public dbn() {
        assert (tgn == null);
        tgn = this;
    }

    @Override
    public void initialize() {
        super.initialize();
        assert (this.MessageDelegator != null);
        this.tgu = new dbp(this, this.MessageDelegator);
        this.tgv = new dbm(this, this.MessageDelegator);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    public void aqa(boolean bl) {
        this.tgu.setEnabled(bl);
    }

    public void aqb(boolean bl) {
        this.tgv.setEnabled(bl);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
        switch (sFRenderResponseBase.abi()) {
            case 3: 
            case 4: {
                this.tgu.receiveRenderResponse(sFRenderResponseBase);
                break;
            }
            default: {
                super.receiveRenderResponse(sFRenderResponseBase);
            }
        }
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        switch (sFResourceResponseBase.rnu()) {
            default: 
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 534: {
                this.tgv.aaa((mta)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public static dbn ibu() {
        return tgn;
    }
}

