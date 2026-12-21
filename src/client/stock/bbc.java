// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;

public class bbc
extends cgf {
    private static bbc hoe = null;
    private final bbb hof;

    public bbc(bbb bbb2) {
        this.hof = bbb2;
        if (hoe == null) {
            hoe = this;
        }
    }

    public final void ckr() {
        assert (hoe != null);
        assert (bbc.hoe.Initialized);
        this.GUID = bbc.hoe.MessageDelegator.kbu();
        bbc.hoe.MessageDelegator.aaa(this);
    }

    public final void cks() {
        assert (hoe != null);
        assert (bbc.hoe.Initialized);
        assert (this.Initialized);
        bbc.hoe.MessageDelegator.aoi(this.GUID);
        bbc.hoe.MessageDelegator.bel(this.GUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.hof != null && this.hof.aai(sFMessageBase)) {
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (this.hof != null && this.hof.aaa(sFMiddlewareMessage)) {
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (this.hof != null && this.hof.aaa(sFResponseBase)) {
            return;
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
        if (this.hof != null && this.hof.aaa(sFRenderResponseBase)) {
            return;
        }
        super.receiveRenderResponse(sFRenderResponseBase);
    }

    @Override
    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        if (this.hof != null && this.hof.aaa(sFAIResponseBase)) {
            return;
        }
        super.receiveAIResponse(sFAIResponseBase);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (this.hof != null && this.hof.aaa(sFResourceResponseBase)) {
            return;
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }
}

