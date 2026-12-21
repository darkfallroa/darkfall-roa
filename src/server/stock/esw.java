// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public abstract class esw
extends kof {
    protected exv MessageDelegator = null;
    protected List ObserverObjects;
    protected boolean Active = true;

    public esw() {
        this.ObjectType = 28;
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            return;
        }
        this.Initialized = true;
    }

    public exv getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public void addObserverObject(SFGUID sFGUID) {
        if (this.ObserverObjects == null) {
            this.ObserverObjects = kvs.Il(2);
        }
        this.ObserverObjects.add(sFGUID);
    }

    public void removeObserverObject(SFGUID sFGUID) {
        if (this.ObserverObjects != null) {
            this.ObserverObjects.remove(sFGUID);
        }
    }

    public void addRelation(abg abg2) {
        if (abg2.rG().equals(this.GUID) && !abg2.rH().equals(this.GUID)) {
            if (this.ObserverObjects == null) {
                this.ObserverObjects = kvs.Il(2);
            }
            this.ObserverObjects.add(abg2.rH());
        }
    }

    public void removeRelation(abg abg2) {
        if (abg2.rG().equals(this.GUID) && !abg2.rH().equals(this.GUID) && this.ObserverObjects != null) {
            this.ObserverObjects.remove(abg2.rH());
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 1027: {
                this.handleObjectRemoveMessage((aon)sFMessageBase);
                break;
            }
            case 11025: {
                this.handleSystemPingMessage((fgw)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((lpv)sFMessageBase);
                break;
            }
        }
    }

    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
    }

    private void handleSystemPingMessage(fgw fgw2) {
        acr acr2 = (acr)this.MessageDelegator.a(11026, this.GUID, fgw2.cC());
        acr2.h(this.MessageDelegator.yx());
        acr2.i(fgw2.st());
        this.MessageDelegator.w(acr2);
    }

    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            default: 
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.getResult() != 0) {
            // empty if block
        }
    }

    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        if (sFAIResponseBase.cW != 0) {
            // empty if block
        }
    }

    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        exm exm2;
        if (sFResourceResponseBase.aFn() != 1 || (exm2 = (exm)sFResourceResponseBase).getResult() != 0) {
            // empty if block
        }
    }

    public void receiveRenderResponse(SFRenderResponseBase sFRenderResponseBase) {
    }

    @Override
    public void reset() {
        super.reset();
        this.MessageDelegator = null;
        this.setDefaultState();
    }

    protected void setDefaultState() {
    }

    protected void selfDestruct() {
        this.MessageDelegator.bv(this.GUID);
    }

    protected final String getObjectClassName() {
        String string = this.getClass().getName();
        string = string.substring(string.lastIndexOf(46) + 1, string.length());
        return string;
    }

    public String toString() {
        return "{ [" + this.ObjectDescriptionFilename + "] ," + this.GUID + ", Type[" + this.ObjectType + ", " + kiv.kxa[this.ObjectType] + "]" + "}";
    }

    public final boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public List getObserverObjects() {
        if (this.ObserverObjects == null) {
            this.ObserverObjects = kvs.Il(2);
        }
        return this.ObserverObjects;
    }

    public void copyValues(esw esw2) {
        super.copyValues(esw2);
        esw2.setActive(this.Active);
    }

    protected void handleObjectRemoveMessage(aon aon2) {
        this.MessageDelegator.bv(this.GUID);
    }
}

