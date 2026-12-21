// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashSet;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager$SFAIChatParameters;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfigTextTemplate;
import spenefett.util.SFGamelogicInfo;

public class biy {
    private static final SFChatEntryConfig jsn = SFGamelogicInfo.sdi();

    public static void aab(Object object, String string) {
        if (object == null) {
            return;
        }
        SFChatEntryConfig sFChatEntryConfig = biy.aaj(object);
        if (sFChatEntryConfig == null) {
            return;
        }
        biy.aaa(sFChatEntryConfig, new SFChatEntryConfigTextTemplate(string));
    }

    public static boolean aaa(Object object, Object object2, String string) {
        if (string == null || string.length() == 0) {
            return false;
        }
        SFChatEntryConfig sFChatEntryConfig = biy.aaa(object, object2, true);
        if (sFChatEntryConfig == null) {
            return false;
        }
        return biy.aaa(sFChatEntryConfig, new SFChatEntryConfigTextTemplate(string));
    }

    public static SFChatEntryConfigTextTemplate[] aai(Object object) {
        SFChatEntryConfig sFChatEntryConfig = biy.aaj(object);
        if (sFChatEntryConfig == null) {
            return null;
        }
        return sFChatEntryConfig.Strings;
    }

    public static SFChatEntryConfigTextTemplate[] aab(Object object, Object object2) {
        SFChatEntryConfig sFChatEntryConfig = biy.aaa(object, object2, false);
        if (sFChatEntryConfig == null) {
            return null;
        }
        return sFChatEntryConfig.Strings;
    }

    public static void aac(Object object, String string) {
        SFChatEntryConfig sFChatEntryConfig = biy.aaj(object);
        if (sFChatEntryConfig == null) {
            return;
        }
        biy.aaa(sFChatEntryConfig, object, new SFChatEntryConfigTextTemplate(string), null);
    }

    public static void aab(Object object, Object object2, String string) {
        SFChatEntryConfig sFChatEntryConfig = biy.aaa(object, object2, false);
        if (sFChatEntryConfig == null) {
            return;
        }
        biy.aaa(sFChatEntryConfig, object2, new SFChatEntryConfigTextTemplate(string), biy.aaj(object));
    }

    private static boolean aaa(SFChatEntryConfig sFChatEntryConfig, SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate) {
        HashSet<SFChatEntryConfigTextTemplate> hashSet;
        if (sFChatEntryConfig.Strings == null) {
            sFChatEntryConfig.Strings = new SFChatEntryConfigTextTemplate[0];
        }
        if (!(hashSet = new HashSet<SFChatEntryConfigTextTemplate>(Arrays.asList(sFChatEntryConfig.Strings))).add(sFChatEntryConfigTextTemplate)) {
            return false;
        }
        sFChatEntryConfig.Strings = hashSet.toArray(new SFChatEntryConfigTextTemplate[hashSet.size()]);
        sFChatEntryConfig.Effect = null;
        sFChatEntryConfig.ParameterCount = SFAIChatManager$SFAIChatParameters.Values.size();
        return true;
    }

    private static SFChatEntryConfig aaj(Object object) {
        return jsn.getOrAddChild(object);
    }

    private static SFChatEntryConfig aaa(Object object, Object object2, boolean bl) {
        SFChatEntryConfig sFChatEntryConfig = biy.aaj(object);
        if (sFChatEntryConfig == null) {
            return null;
        }
        if (bl) {
            return sFChatEntryConfig.getOrAddChild(object2);
        }
        return sFChatEntryConfig.getChild(object2);
    }

    private static void aaa(SFChatEntryConfig sFChatEntryConfig, Object object, SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate, SFChatEntryConfig sFChatEntryConfig2) {
        SFChatEntryConfigTextTemplate[] sFChatEntryConfigTextTemplateArray = sFChatEntryConfig.Strings;
        if (sFChatEntryConfigTextTemplateArray == null) {
            return;
        }
        HashSet<SFChatEntryConfigTextTemplate> hashSet = new HashSet<SFChatEntryConfigTextTemplate>(Arrays.asList(sFChatEntryConfigTextTemplateArray));
        hashSet.removeAll(Arrays.asList(sFChatEntryConfigTextTemplate));
        sFChatEntryConfig.Strings = hashSet.toArray(new SFChatEntryConfigTextTemplate[hashSet.size()]);
        if (sFChatEntryConfig.Strings == null || sFChatEntryConfig.Strings.length == 0) {
            sFChatEntryConfig.copyFrom(new SFChatEntryConfig());
        }
        if (sFChatEntryConfig2 == null) {
            return;
        }
        if (object == null) {
            return;
        }
        if (sFChatEntryConfig.Strings == null || sFChatEntryConfig.Strings.length == 0) {
            sFChatEntryConfig2.removeChild(object);
        }
    }
}

