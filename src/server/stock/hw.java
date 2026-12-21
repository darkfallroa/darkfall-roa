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

public class hw
extends esw {
    private static hw mX = null;
    private final bba mY;

    public hw(bba bba2) {
        this.mY = bba2;
        if (mX == null) {
            mX = this;
        }
    }

    public final void fA() {
        assert (mX != null);
        assert (hw.mX.Initialized);
        this.GUID = hw.mX.MessageDelegator.DT();
        hw.mX.MessageDelegator.a(this);
    }

    public final void fB() {
        assert (mX != null);
        assert (hw.mX.Initialized);
        assert (this.Initialized);
        hw.mX.MessageDelegator.bv(this.GUID);
        hw.mX.MessageDelegator.gA(this.GUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.mY != null && this.mY.b(sFMessageBase)) {
            return;
        }
        super.receiveMessage(sFMessageBase);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        if (this.mY != null && this.mY.a(sFMiddlewareMessage)) {
            return;
        }
        super.receiveMiddlewareMessage(sFMiddlewareMessage);
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (this.mY != null && this.mY.a(sFResponseBase)) {
            return;
        }
        super.receiveResponse(sFResponseBase);
    }

    @Override
    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
        if (this.mY != null && this.mY.a(sFRenderResponseBase)) {
            return;
        }
        super.receiveRenderResponse(sFRenderResponseBase);
    }

    @Override
    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        if (this.mY != null && this.mY.a(sFAIResponseBase)) {
            return;
        }
        super.receiveAIResponse(sFAIResponseBase);
    }

    @Override
    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        if (this.mY != null && this.mY.a(sFResourceResponseBase)) {
            return;
        }
        super.receiveResourceResponse(sFResourceResponseBase);
    }
}

