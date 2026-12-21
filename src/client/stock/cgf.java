// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.airesponse.SFAIResponseBase;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.renderresponse.SFRenderResponseBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public abstract class cgf
extends SFObject {
    public ekm MessageDelegator = null;
    protected List ObserverObjects;
    protected boolean Active = true;

    public cgf() {
        this.ObjectType = 28;
    }

    @Override
    public void initialize() {
        if (this.Initialized) {
            return;
        }
        this.Initialized = true;
    }

    public ekm getMessageDelegator() {
        return this.MessageDelegator;
    }

    public void setMessageDelegator(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public void addObserverObject(SFGUID sFGUID) {
        if (this.ObserverObjects == null) {
            this.ObserverObjects = ner.dwb(2);
        }
        this.ObserverObjects.add(sFGUID);
    }

    public void removeObserverObject(SFGUID sFGUID) {
        if (this.ObserverObjects != null) {
            this.ObserverObjects.remove(sFGUID);
        }
    }

    public void addRelation(dyr dyr2) {
        if (dyr2.ccb().equals(this.GUID) && !dyr2.ccc().equals(this.GUID)) {
            if (this.ObserverObjects == null) {
                this.ObserverObjects = ner.dwb(2);
            }
            this.ObserverObjects.add(dyr2.ccc());
        }
    }

    public void removeRelation(dyr dyr2) {
        if (dyr2.ccb().equals(this.GUID) && !dyr2.ccc().equals(this.GUID) && this.ObserverObjects != null) {
            this.ObserverObjects.remove(dyr2.ccc());
        }
    }

    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 1027: {
                this.handleObjectRemoveMessage((gdg)sFMessageBase);
                break;
            }
            case 11025: {
                this.handleSystemPingMessage((gyg)sFMessageBase);
                break;
            }
            case 11034: {
                this.handleSystemMessageSendingErrorMessage((gxy)sFMessageBase);
                break;
            }
            case 27905: {
                this.handlePerformanceAnalysisQueryObjectRequestMessage((ggv)sFMessageBase);
                break;
            }
        }
    }

    public void handleSystemMessageSendingErrorMessage(gxy gxy2) {
    }

    private void handleSystemPingMessage(gyg gyg2) {
        gyk gyk2 = (gyk)this.MessageDelegator.aap(11026, this.GUID, gyg2.aej());
        gyk2.aco(this.MessageDelegator.fcs());
        gyk2.acp(gyg2.lpg());
        this.MessageDelegator.abd(gyk2);
    }

    private void handlePerformanceAnalysisQueryObjectRequestMessage(ggv ggv2) {
        ggw ggw2 = (ggw)this.MessageDelegator.aap(27906, this.GUID, ggv2.aej());
        this.MessageDelegator.aab(ggv2, ggw2);
        ggw2.aap(this);
        this.MessageDelegator.abd(ggw2);
    }

    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            default: 
        }
    }

    public void receiveResponse(SFResponseBase sFResponseBase) {
        if (sFResponseBase.kph() != 0) {
            // empty if block
        }
    }

    public void receiveAIResponse(SFAIResponseBase sFAIResponseBase) {
        if (sFAIResponseBase.agn != 0) {
            // empty if block
        }
    }

    public void receiveResourceResponse(SFResourceResponseBase sFResourceResponseBase) {
        mqd mqd2;
        if (sFResourceResponseBase.rnu() != 1 || (mqd2 = (mqd)sFResourceResponseBase).kph() != 0) {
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
        this.MessageDelegator.aoi(this.GUID);
    }

    protected final String getObjectClassName() {
        String string = this.getClass().getName();
        string = string.substring(string.lastIndexOf(46) + 1, string.length());
        return string;
    }

    public String toString() {
        return "{ [" + this.ObjectDescriptionFilename + "] ," + String.valueOf(this.GUID) + ", Type[" + this.ObjectType + ", " + bbi.hxo[this.ObjectType] + "]}";
    }

    public final boolean isActive() {
        return this.Active;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public List getObserverObjects() {
        if (this.ObserverObjects == null) {
            this.ObserverObjects = ner.dwb(2);
        }
        return this.ObserverObjects;
    }

    public void copyValues(cgf cgf2) {
        super.copyValues(cgf2);
        cgf2.setActive(this.Active);
    }

    protected void handleObjectRemoveMessage(gdg gdg2) {
        this.MessageDelegator.aoi(this.GUID);
    }
}

