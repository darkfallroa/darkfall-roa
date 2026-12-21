// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;

public class qju {
    private boolean cfjn = false;
    private SFChatConstants$ChatMessageTarget[] cfjo = null;
    private Set cfjp = null;
    private Set cfjq = null;
    private String cfjr = null;

    public qju uzd() {
        this.cfjn = true;
        return this;
    }

    public qju ccx(String string) {
        this.cfjr = string;
        return this;
    }

    public String uze() {
        return this.cfjr;
    }

    public qju aaa(SFChatConstants$ChatMessageTarget ... sFChatConstants$ChatMessageTargetArray) {
        this.cfjo = sFChatConstants$ChatMessageTargetArray;
        return this;
    }

    public qju ack(String ... stringArray) {
        this.cfjp = new HashSet<String>(Arrays.asList(stringArray));
        return this;
    }

    public Set uzf() {
        return this.cfjp != null ? this.cfjp : new HashSet();
    }

    public boolean abx(Set set2) {
        if (this.cfjp == null || !this.cfjp.removeAll(set2)) {
            return false;
        }
        if (this.cfjr != null && set2.contains(this.cfjr)) {
            this.cfjr = null;
        }
        return true;
    }

    public qju aaa(SFChatConstants$ChatNotificationType ... sFChatConstants$ChatNotificationTypeArray) {
        this.cfjq = new HashSet<SFChatConstants$ChatNotificationType>(Arrays.asList(sFChatConstants$ChatNotificationTypeArray));
        return this;
    }

    public boolean aab(biz biz2, String string) {
        if (this.cfjn && !biz2.pje()) {
            return false;
        }
        if (this.cfjo != null) {
            boolean bl = false;
            for (SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget : this.cfjo) {
                if (sFChatConstants$ChatMessageTarget != biz2.jtm) continue;
                bl = true;
                break;
            }
            if (!bl) {
                return false;
            }
        }
        if (this.cfjp != null && !this.cfjp.contains(qjt.aaa(biz2, string))) {
            return false;
        }
        return this.cfjq == null || this.cfjq.contains((Object)biz2.jtg);
    }
}

