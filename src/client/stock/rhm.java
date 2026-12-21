// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;
import org.bson.Document;

public final class rhm {
    public static final String cmvd = "holding_name";
    public static final String cmve = "faction_siege_phase";
    public static final String cmvf = "faction_siege_attacker";
    public static final String cmvg = "faction_siege_phase_ends_at";
    public static final String cmvh = "faction_siege_last_defender";
    public static final String cmvi = "faction_siege_last_declared_at";
    public static final String cmvj = "updated_at";
    public int cmvk = 0;
    public int cmvl = -1;
    public long cmvm = 0L;
    public int cmvn = -1;
    public long cmvo = 0L;

    public static String cjp(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        if (string2.length() == 0) {
            return null;
        }
        return string2.toLowerCase(Locale.ROOT);
    }

    public static rhm aaa(rhl rhl2) {
        rhm rhm2 = new rhm();
        if (rhl2 == null) {
            return rhm2;
        }
        rhm2.cmvk = rhl2.ele();
        rhm2.cmvl = rhl2.wrz();
        rhm2.cmvm = rhl2.wsa();
        rhm2.cmvn = rhl2.wsb();
        rhm2.cmvo = rhl2.wsc();
        return rhm2;
    }

    public void aab(rhl rhl2) {
        if (rhl2 == null) {
            return;
        }
        rhl2.aaa(this.cmvk, this.cmvl, this.cmvm, this.cmvn, this.cmvo);
    }

    public Document aag(String string, long l) {
        Document document = new Document();
        document.append(cmvd, (Object)(string == null ? "" : string));
        document.append(cmve, (Object)this.cmvk);
        document.append(cmvf, (Object)this.cmvl);
        document.append(cmvg, (Object)this.cmvm);
        document.append(cmvh, (Object)this.cmvn);
        document.append(cmvi, (Object)this.cmvo);
        document.append(cmvj, (Object)l);
        return document;
    }

    public static rhm abq(Document document) {
        rhm rhm2 = new rhm();
        if (document == null) {
            return rhm2;
        }
        rhm2.cmvk = rhm.aab(document, cmve, rhm2.cmvk);
        rhm2.cmvl = rhm.aab(document, cmvf, rhm2.cmvl);
        rhm2.cmvm = rhm.aab(document, cmvg, rhm2.cmvm);
        rhm2.cmvn = rhm.aab(document, cmvh, rhm2.cmvn);
        rhm2.cmvo = rhm.aab(document, cmvi, rhm2.cmvo);
        return rhm2;
    }

    private static int aab(Document document, String string, int n) {
        Object object = document.get((Object)string);
        return object instanceof Number ? ((Number)object).intValue() : n;
    }

    private static long aab(Document document, String string, long l) {
        Object object = document.get((Object)string);
        return object instanceof Number ? ((Number)object).longValue() : l;
    }

    public String toString() {
        return "phase=" + this.cmvk + " attacker=" + this.cmvl + " endsAt=" + this.cmvm + " lastDefender=" + this.cmvn + " lastDeclaredAt=" + this.cmvo;
    }
}

