// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.resource.response.SFResourceResponseBase;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;

public interface cgh {
    public void setMessageDelegator(ekm var1);

    public SFGUID getGUID();

    public void receiveMessage(SFMessageBase var1);

    public void receiveResponse(SFResponseBase var1);

    public void receiveResourceResponse(SFResourceResponseBase var1);

    public void initialize();

    public void reset();

    public void cleanUp();
}

