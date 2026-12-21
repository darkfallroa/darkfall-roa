// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;

@XStreamAlias(value="String")
public class SFChatEntryConfigTextTemplate
implements Comparable {
    @XStreamAsAttribute
    public String Value;

    public SFChatEntryConfigTextTemplate() {
    }

    public SFChatEntryConfigTextTemplate(String string) {
        this.Value = string;
    }

    public int compareTo(SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate) {
        return this.Value.compareTo(sFChatEntryConfigTextTemplate.Value);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate = (SFChatEntryConfigTextTemplate)object;
        return !(this.Value == null ? sFChatEntryConfigTextTemplate.Value != null : !this.Value.equals(sFChatEntryConfigTextTemplate.Value));
    }

    public int hashCode() {
        int n2 = 31;
        int n3 = 1;
        n3 = 31 * n3 + (this.Value == null ? 0 : this.Value.hashCode());
        return n3;
    }

    public String toString() {
        return this.Value;
    }
}

