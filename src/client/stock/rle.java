// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class rle {
    public static final int cnqj = 1;
    public static final int cnqk = 2;
    public static final int cnql = 4;
    public static final int cnqm = 8;
    public static final int cnqn = 16;
    public static final int cnqo = 32;
    public static final int cnqp = 64;
    public static final int cnqq = 128;
    public static final String[] cnqr = new String[]{"party_tag_pve", "party_tag_faction_warfare", "party_tag_trade_routes", "party_tag_dungeons", "party_tag_social", "party_tag_casual", "party_tag_hardcore", "party_tag_new_players"};
    public static final int cnqs = cnqr.length;
    public static final int cnqt = (1 << cnqs) - 1;
    public static final int cnqu = 255;
    public static final int cnqv = 200;
    public static final double cnqw = 60.0;
    public static final double cnqx = 180.0;
    public static final int cnqy = 25;

    private rle() {
    }

    public static boolean aaa(rlg rlg2, String string, int n, int n2) {
        String string2;
        if (rlg2.cnqz > 0 && rlg2.cgwf >= rlg2.cnqz) {
            return false;
        }
        String string3 = string2 = string == null ? "" : string.trim().toLowerCase();
        if (!(string2.isEmpty() || rlg2.cezd != null && rlg2.cezd.toLowerCase().contains(string2))) {
            return false;
        }
        if (n != 0 && (rlg2.cnra & n) == 0) {
            return false;
        }
        return n2 == 0 || (rlg2.cnrb & n2) != 0;
    }

    public static boolean aaa(rlg rlg2, double d) {
        return d - rlg2.cnrc > 180.0;
    }

    public static String cku(String string) {
        if (string == null) {
            return "";
        }
        String string2 = string.replaceAll("\\s+", " ").trim();
        return string2.length() > 200 ? string2.substring(0, 200) : string2;
    }

    public static int ezh(int n) {
        return Math.max(1, Math.min(25, n));
    }

    public static int anm(int n, int n2) {
        int n3 = rle.ezh(n2);
        return Math.max(1, (n + n3 - 1) / n3);
    }

    public static List aah(List list, int n, int n2) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList, new rlf());
        int n3 = rle.ezh(n2);
        int n4 = rle.anm(arrayList.size(), n3);
        int n5 = Math.max(1, Math.min(n, n4));
        int n6 = (n5 - 1) * n3;
        int n7 = Math.min(arrayList.size(), n6 + n3);
        return n6 >= n7 ? new ArrayList() : new ArrayList(arrayList.subList(n6, n7));
    }
}

