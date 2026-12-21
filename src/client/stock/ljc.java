// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.util.SFGamelogicInfo;

public class ljc {
    public static float bcfp = 0.01f;
    public static float bcfq = 0.001f;
    public static float bcfr = 0.01f;
    public static double bcfs = 3.0;

    public static String[] djo(int n) {
        ArrayList arrayList = ner.rzj();
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upq)) {
            arrayList.add("portal");
            arrayList.add("portal entrance");
            arrayList.add("entrance");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uox)) {
            arrayList.add("village");
            arrayList.add("control point");
            arrayList.add("control");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upv)) {
            arrayList.add("runebook");
            arrayList.add("rune book");
            arrayList.add("rune");
            arrayList.add("rune glyph");
            arrayList.add("chaos");
            arrayList.add("glyph");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upu)) {
            arrayList.add("bindstone");
            arrayList.add("bind");
            arrayList.add("bind stone");
            arrayList.add("stone");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.ups)) {
            arrayList.add("dungeon");
            arrayList.add("dungeon entrance");
            arrayList.add("entrance");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.uph)) {
            arrayList.add("very easy");
            arrayList.add("mob");
            arrayList.add("monster");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upi)) {
            arrayList.add("easy");
            arrayList.add("mob");
            arrayList.add("monster");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upj)) {
            arrayList.add("medium");
            arrayList.add("mob");
            arrayList.add("monster");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upk)) {
            arrayList.add("hard");
            arrayList.add("mob");
            arrayList.add("monster");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upl)) {
            arrayList.add("very hard");
            arrayList.add("mob");
            arrayList.add("monster");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upm)) {
            arrayList.add("boss");
            arrayList.add("mob");
            arrayList.add("monster");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upn)) {
            arrayList.add("dungeon");
            arrayList.add("mob");
            arrayList.add("monster");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upo)) {
            arrayList.add("champion");
            arrayList.add("120");
            arrayList.add("mob");
            arrayList.add("monster");
        }
        if (SFGamelogicInfo.sby().adz(n, SFResourceConstants.upg)) {
            arrayList.add("spawn");
            arrayList.add("mob spawn");
            arrayList.add("monster spawn");
        }
        return arrayList.toArray(new String[arrayList.size()]);
    }
}

