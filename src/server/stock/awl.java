// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class awl
extends esw
implements lct {
    String bmJ = null;
    protected hot bmK = null;
    protected SFGUID bmL = null;
    protected String bmM = null;
    protected SFExternalCommandManager.AccessLevel bmN = null;
    protected Map bmO;

    @Override
    public String toString() {
        return "SFExternalCommandHandler Command='" + this.bmM + "' CommandID='" + this.bmJ + "' RequestSource=" + this.bmL + " GUID=" + this.getGUID();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    protected void FR() {
    }

    protected void cU(String string) {
        this.bmK.a(this, string);
    }

    protected void FS() {
        this.bmK.a(this);
    }

    protected void c(Map map2) {
        this.bmK.a(this.bmL, this.bmM, this.bmJ, map2);
    }

    protected void c(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        anq anq2 = (anq)this.MessageDelegator.a(2332, this.getGUID(), bvd.cWb);
        anq2.a(sFChatConstants$ChatNotificationType);
        anq2.aKO = hbeArray;
        this.MessageDelegator.w(anq2);
    }

    protected void c(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, hbe ... hbeArray) {
        heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, sFGUID);
        heu2.a(sFChatConstants$ChatNotificationType);
        heu2.aKO = hbeArray;
        this.MessageDelegator.w(heu2);
    }
}

