// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import spenefett.util.translations.SFLocale;

public class ntu {
    private static final String bvrj = "**_UNTRANSLATED_**";
    private static final Map bvrk = ner.rzk();
    private static final Object bvrl = new Object();
    private static final Map cyoh = new HashMap();

    public static void aaa(SFLocale sFLocale) {
        if (sFLocale == null) {
            nhv.aav(5, "SFTranslations", "SFLocale == null, defaulting to English");
            sFLocale = SFLocale.EN_GB;
        }
        try {
            ntu.abc(SFLocale.EN_GB.getPropertiesPath(), true);
            if (sFLocale != SFLocale.EN_GB) {
                ntu.abc(sFLocale.getPropertiesPath(), false);
            }
            nhv.aav(2, "SFTranslations", "Loaded translations for locale " + String.valueOf((Object)sFLocale));
        }
        catch (IOException iOException) {
            nhv.aav(5, "SFTranslations", "Could not load translation for locale " + String.valueOf((Object)sFLocale));
            nhv.aad("SFTranslations", iOException);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static void abc(String string, boolean bl) {
        byte[] byArray = lqq.bev(string);
        Properties properties = new Properties();
        properties.load(new StringReader(new String(byArray, "UTF-8")));
        Object object = bvrl;
        synchronized (object) {
            if (bl) {
                bvrk.clear();
            }
            for (Map.Entry entry : properties.entrySet()) {
                bvrk.put((String)entry.getKey(), (String)entry.getValue());
            }
        }
    }

    public static String bur(String string) {
        String string2 = ntu.bus(string);
        if (string2 == null) {
            string2 = ntu.cse(string);
        }
        if (string2 == null) {
            string2 = bvrj;
        }
        return string2;
    }

    public static String cse(String string) {
        return string == null ? null : (String)cyoh.get(string);
    }

    public static String bus(String string) {
        String string2 = (String)bvrk.get(string);
        return string2;
    }

    static {
        cyoh.put("component_targeting_glyph_harvest_fill", "Harvest: %1%");
        cyoh.put("component_targeting_glyph_harvest_ready_in", "Harvest: anyone can collect it in %1");
        cyoh.put("component_targeting_glyph_harvest_ready", "Harvest ready: anyone can collect it (hold Use)");
        cyoh.put("component_targeting_glyph_harvest_collecting", "Collecting: %1");
        cyoh.put("context_menu_glyph_harvest_collect", "Collect Harvest");
        cyoh.put("glyph_harvest_started", "You begin collecting the glyph's harvest. Stay close and don't get hit.");
        cyoh.put("glyph_harvest_not_ready", "This glyph has nothing to collect yet.");
        cyoh.put("rune_hud_overcharge", "Overcharge %1 / %2 (%3)");
        cyoh.put("glyph_harvest_busy", "Someone else is already collecting this glyph.");
        cyoh.put("glyph_harvest_too_far", "Move closer to the glyph to collect its harvest.");
        cyoh.put("glyph_harvest_try_again", "Collecting could not start yet. Try again.");
        cyoh.put("glyph_harvest_need_clan", "You must be in a clan to collect this glyph.");
        cyoh.put("glyph_harvest_need_side", "Only players eligible for the faction war can collect a lawful glyph.");
        cyoh.put("glyph_harvest_interrupted", "Your collecting was interrupted.");
        cyoh.put("glyph_harvest_collected", "You collected the glyph's harvest.");
        cyoh.put("NOTIFICATION_GLYPH_HARVEST_FULL", "The harvest of %1 is full. Anyone can collect it in %2 minutes.");
        cyoh.put("NOTIFICATION_GLYPH_HARVEST_COLLECTED", "The harvest of %1 was collected by %2.");
        cyoh.put("faction_war_reason_glyph_harvest", "glyph harvest");
        cyoh.put("item_skin_name_suffix_untradable", "Skin (Untradable)");
        cyoh.put("item_emote_name_suffix_untradable", "Emote (Untradable)");
        cyoh.put("item_mount_skin_name_suffix_untradable", "Mount Skin (Untradable)");
        cyoh.put("crash_report_title", "Rise of Agon - Crash Report");
        cyoh.put("crash_report_message", "Rise of Agon closed unexpectedly. Sending the crash report helps us find and fix the problem. It contains technical details about the crash and your game log.");
        cyoh.put("crash_report_pending_message", "Rise of Agon closed unexpectedly during an earlier session. Send the crash report so we can find and fix the problem?");
        cyoh.put("crash_report_description_label", "What were you doing when it happened? (optional)");
        cyoh.put("crash_report_send", "Send Report");
        cyoh.put("crash_report_dont_send", "Don't Send");
        cyoh.put("crash_report_sending", "Sending the crash report...");
        cyoh.put("crash_report_sent", "Thank you! The crash report was sent.");
        cyoh.put("crash_report_failed", "The crash report could not be sent. You will be asked again the next time you start the game.");
        cyoh.put("crash_report_close", "Close");
        cyoh.put("mainmenu_survey", "Survey");
        cyoh.put("survey_confirm_title", "Take the Survey");
        cyoh.put("survey_confirm_message", "The survey will open in your web browser.");
    }
}

