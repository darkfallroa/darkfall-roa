// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.externalcommands.SFExternalCommandManager;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bte
extends cgf
implements cgj {
    public String nam = null;
    public SFExternalCommandManager nan = null;
    public SFGUID nao = null;
    public String jqk = null;
    public SFExternalCommandManager.AccessLevel nap = null;
    public Map naq;

    @Override
    public String toString() {
        return "SFExternalCommandHandler Command='" + this.jqk + "' CommandID='" + this.nam + "' RequestSource=" + String.valueOf(this.nao) + " GUID=" + String.valueOf(this.getGUID());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }

    public void ezj() {
    }

    protected void akq(String string) {
        this.nan.aaa(this, string);
    }

    protected void ezk() {
        this.nan.aaa(this);
    }

    protected void aal(Map map2) {
        this.nan.aaa(this.nao, this.jqk, this.nam, map2);
    }

    protected void aam(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        etw etw2 = (etw)this.MessageDelegator.aap(2332, this.getGUID(), net.bozb);
        etw2.aaf(sFChatConstants$ChatNotificationType);
        etw2.agbe = nlgArray;
        this.MessageDelegator.abd(etw2);
    }

    protected void aac(SFGUID sFGUID, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg ... nlgArray) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = nlgArray;
        this.MessageDelegator.abd(euj2);
    }
}

