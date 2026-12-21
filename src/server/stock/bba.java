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

public interface bba {
    public boolean b(SFMessageBase var1);

    public boolean a(SFMiddlewareMessage var1);

    public boolean a(SFResponseBase var1);

    public boolean a(SFRenderResponseBase var1);

    public boolean a(SFAIResponseBase var1);

    public boolean a(SFResourceResponseBase var1);
}

