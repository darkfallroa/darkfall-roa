// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashSet;
import spenefett.gamelogic.framework.object.ai.monster.manager.SFAIChatManager$SFAIChatParameters;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfigTextTemplate;

public class lqv {
    private static final SFChatEntryConfig lrF = hsj.bwt();

    public static void d(Object object, String string) {
        if (object == null) {
            return;
        }
        SFChatEntryConfig sFChatEntryConfig = lqv.ax(object);
        if (sFChatEntryConfig == null) {
            return;
        }
        lqv.a(sFChatEntryConfig, new SFChatEntryConfigTextTemplate(string));
    }

    public static boolean a(Object object, Object object2, String string) {
        if (string == null || string.length() == 0) {
            return false;
        }
        SFChatEntryConfig sFChatEntryConfig = lqv.b(object, object2, true);
        if (sFChatEntryConfig == null) {
            return false;
        }
        return lqv.a(sFChatEntryConfig, new SFChatEntryConfigTextTemplate(string));
    }

    public static SFChatEntryConfigTextTemplate[] aw(Object object) {
        SFChatEntryConfig sFChatEntryConfig = lqv.ax(object);
        if (sFChatEntryConfig == null) {
            return null;
        }
        return sFChatEntryConfig.Strings;
    }

    public static SFChatEntryConfigTextTemplate[] h(Object object, Object object2) {
        SFChatEntryConfig sFChatEntryConfig = lqv.b(object, object2, false);
        if (sFChatEntryConfig == null) {
            return null;
        }
        return sFChatEntryConfig.Strings;
    }

    public static void e(Object object, String string) {
        SFChatEntryConfig sFChatEntryConfig = lqv.ax(object);
        if (sFChatEntryConfig == null) {
            return;
        }
        lqv.a(sFChatEntryConfig, object, new SFChatEntryConfigTextTemplate(string), null);
    }

    public static void b(Object object, Object object2, String string) {
        SFChatEntryConfig sFChatEntryConfig = lqv.b(object, object2, false);
        if (sFChatEntryConfig == null) {
            return;
        }
        lqv.a(sFChatEntryConfig, object2, new SFChatEntryConfigTextTemplate(string), lqv.ax(object));
    }

    private static boolean a(SFChatEntryConfig sFChatEntryConfig, SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate) {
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

    private static SFChatEntryConfig ax(Object object) {
        return lrF.getOrAddChild(object);
    }

    private static SFChatEntryConfig b(Object object, Object object2, boolean bl2) {
        SFChatEntryConfig sFChatEntryConfig = lqv.ax(object);
        if (sFChatEntryConfig == null) {
            return null;
        }
        if (bl2) {
            return sFChatEntryConfig.getOrAddChild(object2);
        }
        return sFChatEntryConfig.getChild(object2);
    }

    private static void a(SFChatEntryConfig sFChatEntryConfig, Object object, SFChatEntryConfigTextTemplate sFChatEntryConfigTextTemplate, SFChatEntryConfig sFChatEntryConfig2) {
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

