// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFSize;

public final class sjj {
    private static final Map cwbr = sjj.yon();
    public static final SFColorRGBA cwbs = sjj.aaa("PANEL_BACKGROUND", 0.04f, 0.035f, 0.025f, 0.92f);
    public static final SFColorRGBA cwbt = sjj.aaa("BORDER", 0.36f, 0.24f, 0.12f, 1.0f);
    public static final SFColorRGBA cwbu = sjj.aaa("RULE", 0.33f, 0.26f, 0.18f, 1.0f);
    public static final SFColorRGBA cwbv = sjj.aaa("BADGE_FILL", 0.1f, 0.08f, 0.05f, 0.95f);
    public static final SFColorRGBA cwbw = sjj.aaa("BUTTON_FILL", 0.17f, 0.135f, 0.09f, 1.0f);
    public static final SFColorRGBA cwbx = sjj.aaa("BUTTON_BORDER", 0.58f, 0.42f, 0.21f, 1.0f);
    public static final SFColorRGBA cwby = sjj.aaa("HEADING", 0.85f, 0.72f, 0.35f, 1.0f);
    public static final SFColorRGBA cwbz = sjj.aaa("SECONDARY", 0.78f, 0.62f, 0.3f, 1.0f);
    public static final SFColorRGBA cwca = sjj.aaa("TITLE", 0.92f, 0.9f, 0.86f, 1.0f);
    public static final SFColorRGBA cwcb = sjj.aaa("WORLD_TEXT", 0.99f, 0.98f, 0.955f, 1.0f);
    public static final SFColorRGBA cwcc = sjj.aaa("BODY", 0.72f, 0.7f, 0.64f, 1.0f);
    public static final SFColorRGBA cwcd = sjj.aaa("TAG", 0.72f, 0.62f, 0.44f, 1.0f);
    public static final SFColorRGBA cwce = sjj.aaa("MUTED", 0.69f, 0.67f, 0.615f, 1.0f);
    public static final SFColorRGBA cwcf = sjj.aaa("FAINT", 0.55f, 0.51f, 0.44f, 1.0f);
    public static final SFColorRGBA cwcg = sjj.aaa("POSITIVE", 0.55f, 0.72f, 0.55f, 1.0f);
    public static final SFColorRGBA cwch = sjj.aaa("ACTIVE", 0.45f, 0.85f, 0.45f, 1.0f);
    public static final SFColorRGBA cwci = sjj.aaa("WARNING", 0.88f, 0.45f, 0.25f, 1.0f);
    public static final SFColorRGBA cwcj = sjj.aaa("NEGATIVE", 0.82f, 0.35f, 0.35f, 1.0f);
    public static final SFColorRGBA cwck = sjj.aaa("ROW_SELECTED", 0.36f, 0.29f, 0.2f, 1.0f);
    public static final SFColorRGBA cwcl = sjj.aaa("ROW_HOVER", 0.22f, 0.19f, 0.15f, 1.0f);
    public static final SFColorRGBA cwcm = sjj.aaa("ROW_HOVER_TINT", 1.45f, 1.38f, 1.25f, 1.0f);
    public static final SFColorRGBA cwcn = sjj.aaa("ROW_SELECTED_TINT", 1.85f, 1.6f, 1.2f, 1.0f);
    public static final SFColorRGBA cwco = sjj.aaa("MAP_FRAME_FILL", 0.094f, 0.094f, 0.063f, 1.0f);
    public static final SFColorRGBA cwcp = sjj.aaa("MAP_FRAME_LINE", 0.518f, 0.38f, 0.224f, 1.0f);
    public static final SFColorRGBA cwcq = sjj.aaa("MAP_TITLE", 0.95f, 0.85f, 0.6f, 1.0f);
    public static final SFColorRGBA cwcr = sjj.aaa("MAP_LABEL", 0.96f, 0.91f, 0.78f, 1.0f);
    public static final SFColorRGBA cwcs = sjj.aaa("MAP_LABEL_MOB", 0.95f, 0.66f, 0.58f, 1.0f);
    public static final SFColorRGBA cwct = sjj.aaa("MAP_LABEL_OUTLINE", 0.03f, 0.025f, 0.02f, 0.95f);
    public static final SFColorRGBA cwcu = sjj.aaa("MAP_LEADER", 0.86f, 0.74f, 0.5f, 1.0f);
    public static final SFColorRGBA cwcv = sjj.aaa("MAP_LEADER_BACKING", 0.03f, 0.025f, 0.02f, 0.85f);
    public static final SFColorRGBA cwcw = sjj.aaa("ROW_ALTERNATE", 0.13f, 0.115f, 0.1f, 1.0f);
    public static final SFColorRGBA cwcx = sjj.aaa("HEADER_BAR", 0.2f, 0.17f, 0.14f, 1.0f);
    public static final SFColorRGBA cwcy = sjj.aaa("WINDOW_FILL", 0.106f, 0.09f, 0.078f, 1.0f);
    public static final SFColorRGBA cwcz = sjj.aaa("ZONE_SAFE", 0.314f, 0.627f, 0.922f, 1.0f);
    public static final SFColorRGBA cwda = sjj.aaa("ZONE_LAWFUL", 0.882f, 0.804f, 0.275f, 1.0f);
    public static final SFColorRGBA cwdb = sjj.aaa("ZONE_LAWLESS", 0.902f, 0.294f, 0.243f, 1.0f);
    public static final SFColorRGBA cwdc = sjj.aaa("TASKBOOK_BUTTON", 0.549f, 0.282f, 0.031f, 1.0f);
    public static final SFColorRGBA cwdd = sjj.aaa("CLAN_ACTIVE", 0.333f, 0.592f, 0.333f, 1.0f);
    public static final SFColorRGBA cwde = sjj.aaa("CLAN_PROTECTED", 0.792f, 0.635f, 0.255f, 1.0f);
    public static final SFColorRGBA cwdf = sjj.aaa("CLAN_INACTIVE", 0.533f, 0.18f, 0.157f, 1.0f);
    public static final SFColorRGBA cwdg = sjj.aaa("STAT_STRENGTH", 0.863f, 0.392f, 0.333f, 1.0f);
    public static final SFColorRGBA cwdh = sjj.aaa("STAT_VITALITY", 0.49f, 0.784f, 0.431f, 1.0f);
    public static final SFColorRGBA cwdi = sjj.aaa("STAT_DEXTERITY", 0.882f, 0.784f, 0.373f, 1.0f);
    public static final SFColorRGBA cwdj = sjj.aaa("STAT_QUICKNESS", 0.431f, 0.804f, 0.804f, 1.0f);
    public static final SFColorRGBA cwdk = sjj.aaa("STAT_INTELLIGENCE", 0.451f, 0.608f, 0.922f, 1.0f);
    public static final SFColorRGBA cwdl = sjj.aaa("STAT_WISDOM", 0.706f, 0.549f, 0.902f, 1.0f);
    public static final SFColorRGBA cwdm = sjj.aaa("STAT_PHYSICAL", 0.941f, 0.925f, 0.894f, 1.0f);
    public static final SFColorRGBA cwdn = sjj.aaa("STAT_ACID", 0.569f, 0.804f, 0.333f, 1.0f);
    public static final SFColorRGBA cwdo = sjj.aaa("STAT_ARCANE", 0.725f, 0.529f, 0.941f, 1.0f);
    public static final SFColorRGBA cwdp = sjj.aaa("STAT_COLD", 0.529f, 0.765f, 0.961f, 1.0f);
    public static final SFColorRGBA cwdq = sjj.aaa("STAT_FIRE", 0.941f, 0.49f, 0.255f, 1.0f);
    public static final SFColorRGBA cwdr = sjj.aaa("STAT_HOLY", 0.941f, 0.843f, 0.529f, 1.0f);
    public static final SFColorRGBA cwds = sjj.aaa("STAT_IMPACT", 0.784f, 0.647f, 0.451f, 1.0f);
    public static final SFColorRGBA cwdt = sjj.aaa("STAT_LIGHTNING", 0.922f, 0.882f, 0.412f, 1.0f);
    public static final SFColorRGBA cwdu = sjj.aaa("STAT_UNHOLY", 0.686f, 0.373f, 0.706f, 1.0f);
    public static final SFColorRGBA cwdv = sjj.aaa("STAT_MALEDICTION", 0.824f, 0.392f, 0.569f, 1.0f);
    public static final SFColorRGBA cwdw = sjj.aaa("STAT_MENTAL", 0.843f, 0.569f, 0.804f, 1.0f);
    public static final SFColorRGBA cwdx = sjj.aaa("STAT_INFLICTION", 0.824f, 0.294f, 0.294f, 1.0f);
    public static final SFColorRGBA cwdy = sjj.aaa("STAT_LABEL", 0.875f, 0.78f, 0.678f, 1.0f);
    public static final int cwdz = 10;
    public static final int cwea = 2;
    private static final String[] cweb = new String[]{"corner_top_left", "edge_top", "corner_top_right", "edge_left", "middle", "edge_right", "corner_bottom_left", "edge_bottom", "corner_bottom_right"};
    private static nkh[] cwec;
    private static nkh[] cwed;

    private static Map yon() {
        HashMap<String, float[]> hashMap = new HashMap<String, float[]>();
        String string = "xml-files/client/gui/gui_palette.properties";
        try {
            if (!lqq.bey(string)) {
                return hashMap;
            }
            for (String string2 : lqq.bex(string).split("\r?\n")) {
                if (!(string2 = string2.trim()).startsWith("code.") || string2.indexOf(61) < 0) continue;
                String string3 = string2.substring(5, string2.indexOf(61)).trim();
                String[] stringArray = string2.substring(string2.indexOf(61) + 1).split(",");
                float[] fArray = new float[]{1.0f, 1.0f, 1.0f, 1.0f};
                for (int i = 0; i < stringArray.length && i < 4; ++i) {
                    fArray[i] = (float)Integer.parseInt(stringArray[i].trim()) / 255.0f;
                }
                hashMap.put(string3, fArray);
            }
        }
        catch (Exception exception) {
            nhv.aav(5, "SFBadgeStyle", "gui_palette.properties unreadable, using built-in colours: " + String.valueOf(exception));
        }
        return hashMap;
    }

    private static SFColorRGBA aaa(String string, float f, float f2, float f3, float f4) {
        float[] fArray = (float[])cwbr.get(string);
        return fArray != null ? new SFColorRGBA(fArray[0], fArray[1], fArray[2], fArray[3]) : new SFColorRGBA(f, f2, f3, f4);
    }

    public static SFColorRGBA crb(String string) {
        return cwdy;
    }

    private sjj() {
    }

    public static kxa aaa(jzh jzh2, SFColorRGBA sFColorRGBA) {
        return sjj.aaa(jzh2, sFColorRGBA, SFComponentText$ALIGNMENT_X.LEFT);
    }

    public static kxa aaa(jzh jzh2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X) {
        return new kxa(jzh2.awtk.awim, sFColorRGBA, sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }

    public static kwy aaa(kwy kwy2, SFColorRGBA sFColorRGBA) {
        if (kwy2 instanceof kwz) {
            kwz kwz2 = (kwz)kwy2;
            return new kwz(kwz2.bapz, sFColorRGBA, kwz2.baqd, kwz2.baqe, kwz2.baqc);
        }
        if (kwy2 instanceof kxa) {
            kxa kxa2 = (kxa)kwy2;
            return new kxa(kxa2.bapz, sFColorRGBA, kxa2.baqd, kxa2.baqe);
        }
        return kwy2;
    }

    private static nkh[] crc(String string) {
        nkh[] nkhArray = new nkh[cweb.length];
        for (int i = 0; i < nkhArray.length; ++i) {
            SFSize sFSize = i == 4 ? new SFSize(64, 32) : new SFSize(5, 5);
            nkhArray[i] = i == 4 ? new nkh(64, 32, "gui/button/matrix/middle_" + string + ".dds", true, false) : new nkh(sFSize, "gui/button/matrix/" + cweb[i] + "_" + string + ".dds");
        }
        return nkhArray;
    }

    public static void aaa(lfp lfp2, boolean bl) {
        if (cwed == null) {
            cwed = sjj.crc("selected");
        }
        if (!bl) {
            lfp2.aaa((nkh[][])null);
            return;
        }
        nkh[][] nkhArray = new nkh[3][3];
        for (int i = 0; i < 9; ++i) {
            nkhArray[i / 3][i % 3] = cwed[i];
        }
        lfp2.aaa(nkhArray);
    }
}

