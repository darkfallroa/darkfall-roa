// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import com.thoughtworks.xstream.annotations.XStreamAlias;
import com.thoughtworks.xstream.annotations.XStreamAsAttribute;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfigTextTemplate;

@XStreamAlias(value="ChatEvent")
public class SFChatEntryConfig {
    @XStreamAlias(value="ChatBucket")
    @XStreamAsAttribute
    public String ChatBucket = "Default";
    @XStreamAlias(value="Effect")
    @XStreamAsAttribute
    public String Effect = "";
    @XStreamAlias(value="Market")
    @XStreamAsAttribute
    public String Market = "";
    @XStreamAlias(value="ParameterCount")
    @XStreamAsAttribute
    public int ParameterCount = 0;
    @XStreamAlias(value="Strings")
    public SFChatEntryConfigTextTemplate[] Strings;
    @XStreamAlias(value="Title")
    @XStreamAsAttribute
    public String Title = null;
    @XStreamAlias(value="Children")
    private TreeMap Children = null;

    public void copyFrom(SFChatEntryConfig sFChatEntryConfig) {
        this.Strings = sFChatEntryConfig.Strings != null ? sFChatEntryConfig.Strings : null;
        this.ParameterCount = sFChatEntryConfig.ParameterCount;
        this.Title = sFChatEntryConfig.Title;
        this.Effect = sFChatEntryConfig.Effect;
        this.Market = sFChatEntryConfig.Market;
        this.ChatBucket = sFChatEntryConfig.ChatBucket;
        if (sFChatEntryConfig.Children == null) {
            this.Children = null;
        } else {
            this.Children = ner.rzt();
            for (String string : sFChatEntryConfig.Children.keySet()) {
                SFChatEntryConfig sFChatEntryConfig2 = (SFChatEntryConfig)sFChatEntryConfig.Children.get(string);
                SFChatEntryConfig sFChatEntryConfig3 = new SFChatEntryConfig();
                sFChatEntryConfig3.copyFrom(sFChatEntryConfig2);
                this.Children.put(string, sFChatEntryConfig3);
            }
        }
    }

    public SFChatEntryConfig getChild(Object object) {
        return this.findChild(String.valueOf(object));
    }

    public SFChatEntryConfig getOrAddChild(Object object) {
        return this.requireChild(String.valueOf(object));
    }

    public SFChatEntryConfig removeChild(Object object) {
        if (this.Children == null) {
            return null;
        }
        SFChatEntryConfig sFChatEntryConfig = (SFChatEntryConfig)this.Children.remove(String.valueOf(object));
        if (this.Children.size() == 0) {
            this.Children = null;
        }
        return sFChatEntryConfig;
    }

    private SFChatEntryConfig findChild(String string) {
        if (this.Children == null) {
            return null;
        }
        return (SFChatEntryConfig)this.Children.get(string);
    }

    private SFChatEntryConfig requireChild(String string) {
        SFChatEntryConfig sFChatEntryConfig;
        if (this.Children == null) {
            this.Children = ner.rzt();
        }
        if ((sFChatEntryConfig = (SFChatEntryConfig)this.Children.get(string)) == null) {
            sFChatEntryConfig = new SFChatEntryConfig();
            this.Children.put(string, sFChatEntryConfig);
        }
        return sFChatEntryConfig;
    }
}

