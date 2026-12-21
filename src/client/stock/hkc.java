// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNStub;

public class hkc {
    private static final SFSize alld = new SFSize(0, 0);
    private static final nkh alle = new nkh(new SFSize(32, 32), "gui/resources/question_mark.dds");
    private static final Map citv = hkc.vvy();
    private static final Map cqzv = hkc.xrt();
    public static final char allf = '^';
    public static final char allg = '\u00a7';
    public static final char allh = 'L';
    public static final char alli = 'C';
    public static final char allj = 'W';
    public static final char allk = 'I';
    public static final char alll = 'N';
    public static final char allm = 'S';
    public static final char alln = 'O';
    public static final char allo = 'P';
    public static final char allp = 'T';
    public static final char citw = 'E';
    public static final char cqzw = 'G';
    public static final SFSize allq = new SFSize(24, 24);
    public static final SFSize cqzx = new SFSize(36, 18);
    public static final SFSize allr = new SFSize(9, 12);
    private final hjw alls;
    public final SFColorRGBA allt;
    public final kbp allu;
    private final boolean allv;
    public final long allw;
    private String allx;
    private int ally;
    private int allz;
    private int alma;
    private int almb;
    public List almc = null;
    public final nfo almd = new nfo();
    private kbp alme = null;
    private SFColorRGBA almf = null;

    private static Map vvy() {
        HashMap<String, nkh> hashMap = new HashMap<String, nkh>();
        hashMap.put("roalogo", new nkh(new SFSize(32, 32), "gui/chat_emotes/roalogo.dds"));
        hashMap.put("crog", new nkh(new SFSize(32, 32), "gui/chat_emotes/crog.dds"));
        return hashMap;
    }

    private static Map xrt() {
        HashMap<String, nkh> hashMap = new HashMap<String, nkh>();
        hashMap.put("gm", new nkh(new SFSize(64, 32), "gui/chat_badges/chat_badge_gm.dds"));
        hashMap.put("adm", new nkh(new SFSize(64, 32), "gui/chat_badges/chat_badge_adm.dds"));
        return hashMap;
    }

    public static String fkr(int n) {
        String string;
        switch (n) {
            case 2: {
                string = "adm";
                break;
            }
            case 1: {
                string = "gm";
                break;
            }
            default: {
                return "";
            }
        }
        return "^G" + string + "^ ";
    }

    public static String cny(String string) {
        String string2;
        do {
            string2 = string;
        } while ((string = hkc.cnz(string)) != null && !string.equals(string2));
        return string;
    }

    private static String cnz(String string) {
        if (string == null) {
            return null;
        }
        if (string.indexOf("^G") < 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        int n = 0;
        while (n < string.length()) {
            String string2;
            char c = string.charAt(n);
            String string3 = string2 = c == '^' ? hkc.aar(string, n) : null;
            if (string2 == null) {
                stringBuilder.append(c);
                ++n;
                continue;
            }
            int n2 = n + string2.length() + 2;
            if (string2.charAt(0) != 'G') {
                stringBuilder.append(string, n, n2);
            }
            n = n2;
        }
        return stringBuilder.toString();
    }

    public static List vvz() {
        ArrayList arrayList = new ArrayList(citv.keySet());
        Collections.sort(arrayList);
        return arrayList;
    }

    public static nkh cfq(String string) {
        if (string == null) {
            return null;
        }
        return (nkh)citv.get(string.toLowerCase());
    }

    public static String cfr(String string) {
        if (string == null || string.indexOf(58) < 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(string.length());
        int n = 0;
        while (n < string.length()) {
            int n2 = string.indexOf(58, n);
            if (n2 < 0) {
                stringBuilder.append(string.substring(n));
                break;
            }
            int n3 = string.indexOf(58, n2 + 1);
            if (n3 < 0) {
                stringBuilder.append(string.substring(n));
                break;
            }
            String string2 = string.substring(n2 + 1, n3);
            if (citv.containsKey(string2.toLowerCase())) {
                stringBuilder.append(string, n, n2);
                stringBuilder.append('^').append('E').append(string2.toLowerCase()).append('^');
                n = n3 + 1;
                continue;
            }
            stringBuilder.append(string, n, n2 + 1);
            n = n2 + 1;
        }
        return stringBuilder.toString();
    }

    public hkc(hjw hjw2, String string, kbp kbp2, SFColorRGBA sFColorRGBA, boolean bl, long l) {
        this.alls = hjw2;
        this.allx = string;
        this.allu = this.alls.aaa(kbp2.axka, kbp2.axkb, kbp2.axkc, kbp2.axkd);
        this.allt = sFColorRGBA;
        this.allv = bl;
        this.allw = l;
    }

    public int aaa(hkb hkb2) {
        return this.almc.indexOf(hkb2);
    }

    private static String aar(String string, int n) {
        int n2;
        assert (string.length() > n);
        for (n2 = n + 1; n2 < string.length() && string.charAt(n2) != '^'; ++n2) {
        }
        if (n2 >= string.length()) {
            return null;
        }
        String string2 = string.substring(n + 1, n2);
        SFChatEntryDisplayElementType sFChatEntryDisplayElementType = hkc.ayu(string2);
        if (sFChatEntryDisplayElementType == SFChatEntryDisplayElementType.deText) {
            return null;
        }
        switch (sFChatEntryDisplayElementType) {
            case deEmote: {
                break;
            }
            case deSkill: {
                break;
            }
            case deItem: {
                break;
            }
            case deUnsafeSkill: {
                break;
            }
            case deUnsafeItem: {
                break;
            }
            case deTextLink: {
                break;
            }
            case deAttributeReset: {
                if (string2.equals("N")) break;
                return null;
            }
            case deColorChange: {
                if (hyl.aaa(string2.substring(1, string2.length()), null) != null) break;
                return null;
            }
            case deFontItalicsChange: {
                if (string2.equals("I0") || string2.equals("I1")) break;
                return null;
            }
            case deFontWeightChange: {
                try {
                    Integer.parseInt(string2.substring(1), 10);
                    break;
                }
                catch (NumberFormatException numberFormatException) {
                    return null;
                }
            }
        }
        return string2;
    }

    private SFSize ayq(String string) {
        float[] fArray = SFJNStub.getSinglelineTextSize(this.alme, string);
        return new SFSize((int)fArray[0], (int)fArray[1]);
    }

    private int aag(String string, int n, int n2) {
        int n3 = 0;
        float f = 0.0f;
        char c = '\u0000';
        char c2 = '\u0000';
        int n4 = string.length();
        for (int i = 0; i < n4; ++i) {
            c2 = c;
            c = string.charAt(i);
            if ((f += this.alls.aab(this.alme, c)) > (float)n2) {
                if (n3 == 0) {
                    n3 = i;
                }
                return n3;
            }
            if (!(f >= (float)n) || c != ' ' && c2 != ' ') continue;
            n3 = i;
        }
        if (n3 == 0) {
            n3 = string.length();
        }
        return n3;
    }

    private ArrayList ayr(String string) {
        Object object;
        Object object2;
        Object object3;
        ArrayList<hke> arrayList = new ArrayList<hke>();
        int n = 0;
        int n2 = string.length();
        int n3 = 0;
        if (this.alls.alkg.anur.anyj.apdf.msc() && this.allw != 0L) {
            object3 = new GregorianCalendar();
            ((Calendar)object3).setTimeInMillis(this.allw);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("[");
            int n4 = ((Calendar)object3).get(11);
            if (n4 < 10) {
                ((StringBuilder)object2).append("0");
            }
            ((StringBuilder)object2).append(n4);
            ((StringBuilder)object2).append(":");
            int n5 = ((Calendar)object3).get(12);
            if (n5 < 10) {
                ((StringBuilder)object2).append("0");
            }
            ((StringBuilder)object2).append(n5);
            if (this.alls.alkg.anur.anyj.apdf.msd()) {
                ((StringBuilder)object2).append(":");
                int n6 = ((Calendar)object3).get(13);
                if (n6 < 10) {
                    ((StringBuilder)object2).append("0");
                }
                ((StringBuilder)object2).append(n6);
            }
            ((StringBuilder)object2).append("] ");
            object = ((StringBuilder)object2).toString();
            arrayList.add(new hke(this, (String)object, SFChatEntryDisplayElementType.deText, this.ayq((String)object)));
        }
        while (n < n2) {
            char c = string.charAt(n);
            object2 = null;
            if (c == '^') {
                object2 = hkc.aar(string, n);
            }
            if (object2 == null) {
                ++n;
                continue;
            }
            if (n > n3) {
                String string2 = string.substring(n3, n);
                SFSize sFSize = this.ayq(string2);
                arrayList.add(new hke(this, string2, SFChatEntryDisplayElementType.deText, sFSize));
                n3 = n;
            }
            SFChatEntryDisplayElementType sFChatEntryDisplayElementType = hkc.ayu((String)object2);
            switch (sFChatEntryDisplayElementType) {
                case deAttributeReset: 
                case deColorChange: 
                case deFontItalicsChange: 
                case deFontWeightChange: {
                    arrayList.add(new hke(this, (String)object2, sFChatEntryDisplayElementType, this.allv ? allr : alld));
                    break;
                }
                case deEmote: 
                case deSkill: 
                case deItem: 
                case deUnsafeSkill: 
                case deUnsafeItem: {
                    arrayList.add(new hke(this, (String)object2, sFChatEntryDisplayElementType, ((String)object2).charAt(0) == 'G' ? cqzx : allq));
                    break;
                }
                case deTextLink: {
                    String string3 = ((String)object2).substring(1);
                    object = this.ayq(string3);
                    arrayList.add(new hke(this, string3, SFChatEntryDisplayElementType.deTextLink, (SFSize)object));
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            n3 = n += ((String)object2).length() + 2;
        }
        if (n > n3) {
            object3 = string.substring(n3, n);
            object2 = this.ayq((String)object3);
            arrayList.add(new hke(this, (String)object3, SFChatEntryDisplayElementType.deText, (SFSize)object2));
            n3 = n;
        }
        return arrayList;
    }

    private void aaa(ArrayList arrayList, int n, int n2) {
        int n3;
        int n4 = Integer.MAX_VALUE;
        int n5 = 0;
        for (n3 = n; n3 < n2; ++n3) {
            hke hke2 = (hke)arrayList.get(n3);
            if (hke2.alkw.H <= 0) continue;
            if (hke2.alkw.Y < n4) {
                n4 = hke2.alkw.Y;
            }
            if (hke2.alkw.Y + hke2.alkw.H <= n5) continue;
            n5 = hke2.alkw.Y + hke2.alkw.H;
        }
        n3 = n5 - n4;
        for (int i = n; i < n2; ++i) {
            int n6;
            hke hke3 = (hke)arrayList.get(i);
            hke3.alkx = new SFRectangle(hke3.alkw.X, n4, hke3.alkw.W, n3);
            if (hke3.alkw.H <= 0) continue;
            hke3.alkw.Y = n6 = n4 + (n3 - hke3.alkw.H) / 2;
        }
    }

    private ArrayList aab(ArrayList arrayList) {
        ArrayList<hke> arrayList2 = new ArrayList<hke>();
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        int n = 0;
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        boolean bl = false;
        int n5 = 0;
        arrayList3.add(0);
        while (n5 < arrayList.size()) {
            hke hke2 = (hke)arrayList.get(n5);
            if (n2 + hke2.alkw.W <= this.allz) {
                if (hke2.alkw.H > n4) {
                    n4 = hke2.alkw.H;
                }
                hke hke3 = new hke(this, hke2.almj == SFChatEntryDisplayElementType.deText ? hke2.gnq : hke2.almi, hke2.almj, hke2.alkw.getSize());
                hke3.alkw = new SFRectangle(n2, n3, hke2.alkw.W, hke2.alkw.H);
                arrayList2.add(hke3);
                if ((n2 += hke2.alkw.W) > n) {
                    n = n2;
                }
                ++n5;
                continue;
            }
            if (hke2.almj == SFChatEntryDisplayElementType.deText || hke2.almj == SFChatEntryDisplayElementType.deTextLink) {
                int n6;
                int n7;
                int n8 = this.ally - n2;
                if (n8 < 0) {
                    n8 = 0;
                }
                if ((n7 = this.aag(hke2.gnq, n8, n6 = this.allz - n2)) > 0) {
                    String string = hke2.gnq.substring(0, n7);
                    hke hke4 = new hke(this, string, hke2.almj, this.ayq(string));
                    hke4.alkw = new SFRectangle(n2, n3, hke2.alkw.W, hke2.alkw.H);
                    arrayList2.add(hke4);
                    if (hke4.alkw.H > n4) {
                        n4 = hke4.alkw.H;
                    }
                    hke2.gnq = string = hke2.gnq.substring(n7);
                    hke2.alkw.setSize(this.ayq(string));
                }
            }
            if (n2 == 0 && hke2.almj != SFChatEntryDisplayElementType.deText && hke2.almj != SFChatEntryDisplayElementType.deTextLink) {
                hke hke5 = new hke(this, hke2.almi, hke2.almj, hke2.alkw.getSize());
                hke5.alkw = new SFRectangle(n2, n3, hke2.alkw.W, hke2.alkw.H);
                arrayList2.add(hke5);
                if (hke5.alkw.H > n4) {
                    n4 = hke5.alkw.H;
                }
                if (hke2.alkw.W > n) {
                    n = hke2.alkw.W;
                }
                ++n5;
            }
            n2 = 0;
            n3 += n4;
            n4 = 0;
            arrayList3.add(arrayList2.size());
        }
        this.alma = n3 + n4;
        this.almb = n;
        int n9 = 0;
        for (n9 = 0; n9 < arrayList3.size() - 1; ++n9) {
            this.aaa(arrayList2, (Integer)arrayList3.get(n9), (Integer)arrayList3.get(n9 + 1));
        }
        this.aaa(arrayList2, (Integer)arrayList3.get(n9), arrayList2.size());
        return arrayList2;
    }

    public hkb cwu(int n) {
        if (n < 0) {
            return null;
        }
        for (hkb hkb2 : this.almc) {
            if (n < hkb2.alla || n >= hkb2.alla + hkb2.lzp()) continue;
            return hkb2;
        }
        for (hkb hkb2 : this.almc) {
        }
        return null;
    }

    public hkb aag(SFPoint sFPoint) {
        if (sFPoint.X < 0) {
            return null;
        }
        for (hkb hkb2 : this.almc) {
            if (!hkb2.alkx.contains(sFPoint)) continue;
            return hkb2;
        }
        return null;
    }

    public int aah(SFPoint sFPoint) {
        if (sFPoint.X <= 0) {
            return 0;
        }
        for (hkb hkb2 : this.almc) {
            if (!hkb2.alkx.contains(sFPoint)) continue;
            switch (hkb2.alkr) {
                case deEmote: 
                case deSkill: 
                case deItem: 
                case deUnsafeSkill: 
                case deUnsafeItem: 
                case deAttributeReset: 
                case deColorChange: 
                case deFontItalicsChange: 
                case deFontWeightChange: {
                    return hkb2.alla;
                }
                case deTextLink: 
                case deText: {
                    float f = sFPoint.X - hkb2.alkx.X;
                    float f2 = 0.0f;
                    for (int i = 0; i < hkb2.lzp(); ++i) {
                        float f3 = this.alls.aaa(hkb2.alky, hkb2.lzq().charAt(i));
                        if (f >= f2 && f < f2 + f3) {
                            return hkb2.alla + i;
                        }
                        f2 += f3;
                    }
                    break;
                }
            }
        }
        return this.allx.length();
    }

    public SFRectangle cwv(int n) {
        int n2 = 0;
        for (hkb hkb2 : this.almc) {
            int n3 = hkb2.lzp();
            n2 = hkb2.alkx.X + hkb2.alkx.W;
            if (hkb2.alla > n || hkb2.alla + hkb2.lzp() <= n) continue;
            switch (hkb2.alkr) {
                case deEmote: 
                case deSkill: 
                case deItem: 
                case deUnsafeSkill: 
                case deUnsafeItem: 
                case deAttributeReset: 
                case deColorChange: 
                case deFontItalicsChange: 
                case deFontWeightChange: {
                    return new SFRectangle(hkb2.alkx);
                }
                case deTextLink: 
                case deText: {
                    String string = hkb2.getText();
                    int n4 = 0;
                    int n5 = n - hkb2.alla;
                    boolean bl = false;
                    int n6 = 0;
                    if (n5 > 0) {
                        String string2 = string.substring(0, n5);
                        n4 = (int)Math.ceil(SFJNStub.getSinglelineTextSize(hkb2.alky, string2)[0]);
                        string2 = string.substring(n5 - 1, n5);
                        n6 = (int)Math.ceil(SFJNStub.getSinglelineTextSize(hkb2.alky, string2)[0]);
                    }
                    return new SFRectangle(n4 + hkb2.alkx.X, hkb2.alkx.Y, n6, hkb2.alkx.H);
                }
            }
            assert (false);
            return null;
        }
        return new SFRectangle(n2, 0, 1, 0);
    }

    public int lzs() {
        return this.almb;
    }

    public int lzt() {
        return this.alma;
    }

    public void aah(String string, int n, int n2) {
        this.allx = string;
        this.afy(n, n2);
    }

    public void afy(int n, int n2) {
        this.allz = n;
        this.ally = n2;
        this.almc = new ArrayList();
        this.alme = this.allu;
        this.almf = this.allt;
        ArrayList arrayList = this.aab(this.ayr(this.allx));
        this.alme = this.allu;
        this.almf = this.allt;
        int n3 = 0;
        for (hke hke2 : arrayList) {
            switch (hke2.almj) {
                case deText: {
                    this.almc.add(new hkb(hke2.almj, hke2.almi, hke2.gnq, hke2.onx, null, null, hke2.alkw, hke2.alkx, this.alme, this.almf, n3));
                    n3 += hke2.almi.length();
                    break;
                }
                case deTextLink: {
                    this.almc.add(new hkb(hke2.almj, hke2.almi, hke2.gnq, hke2.onx, null, null, hke2.alkw, hke2.alkx, this.alme, this.almf, n3));
                    n3 += hke2.almi.length();
                    break;
                }
                case deColorChange: {
                    this.ayt(hke2.gnq);
                    this.almc.add(new hkb(hke2.almj, "^" + hke2.almi + "^", hke2.gnq, hke2.onx, this.allv ? hpj.amql : null, null, hke2.alkw, hke2.alkx, this.alme, this.almf, n3));
                    n3 += hke2.almi.length() + 2;
                    break;
                }
                case deFontItalicsChange: {
                    this.ays(hke2.gnq);
                    this.almc.add(new hkb(hke2.almj, "^" + hke2.almi + "^", hke2.gnq, hke2.onx, this.allv ? hpj.amqm : null, null, hke2.alkw, hke2.alkx, this.alme, this.almf, n3));
                    n3 += hke2.almi.length() + 2;
                    break;
                }
                case deFontWeightChange: {
                    this.ays(hke2.gnq);
                    this.almc.add(new hkb(hke2.almj, "^" + hke2.almi + "^", hke2.gnq, hke2.onx, this.allv ? hpj.amqn : null, null, hke2.alkw, hke2.alkx, this.alme, this.almf, n3));
                    n3 += hke2.almi.length() + 2;
                    break;
                }
                case deAttributeReset: {
                    this.ayt(hke2.almi);
                    this.ays(hke2.almi);
                    this.almc.add(new hkb(hke2.almj, "^" + hke2.almi + "^", hke2.gnq, hke2.onx, this.allv ? hpj.amqo : null, null, hke2.alkw, hke2.alkx, this.alme, this.almf, n3));
                    n3 += hke2.almi.length() + 2;
                    break;
                }
                case deEmote: 
                case deSkill: 
                case deItem: 
                case deUnsafeSkill: 
                case deUnsafeItem: {
                    this.almc.add(hkc.aac(hke2, n3));
                    n3 += hke2.almi.length() + 2;
                }
            }
        }
        this.alme = null;
        this.almf = null;
        this.almd.say();
    }

    private void ays(String string) {
        switch (string.charAt(0)) {
            case 'W': {
                try {
                    int n = Integer.parseInt(string.substring(1));
                    this.alme = this.alls.aaa(this.alme.axka, this.alme.axkb, n, this.alme.axkd);
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                return;
            }
            case 'I': {
                int n = -1;
                try {
                    n = Integer.parseInt(string.substring(1));
                }
                catch (NumberFormatException numberFormatException) {
                    n = -1;
                }
                if (n == 0 || n == 1) {
                    if (n == 1 == this.alme.axkd) {
                        return;
                    }
                    this.alme = this.alls.aaa(this.alme.axka, this.alme.axkb, this.alme.axkc, n == 1);
                }
                return;
            }
            case 'N': {
                if (string.length() != 1) {
                    return;
                }
                this.alme = this.allu;
                return;
            }
        }
    }

    private void ayt(String string) {
        switch (string.charAt(0)) {
            case 'C': {
                SFColorRGBA sFColorRGBA = hyl.aaa(string.substring(1), null);
                if (sFColorRGBA == null) {
                    return;
                }
                this.almf = sFColorRGBA;
                return;
            }
            case 'N': {
                if (string.length() != 1) {
                    return;
                }
                this.almf = this.allt;
                return;
            }
        }
    }

    private static hkb aaa(hke hke2, int n) {
        ngx ngx2;
        int n2 = -1;
        String string = hke2.gnq.substring(1);
        try {
            n2 = Integer.parseInt(string);
            if (SFGamelogicInfo.sby().dxj(n2) == null) {
                return null;
            }
        }
        catch (NumberFormatException numberFormatException) {
            n2 = -1;
        }
        if (n2 == -1 && (ngx2 = SFGamelogicInfo.sby().brf(string)) != null) {
            n2 = ((njb)ngx2).getType();
        }
        if (n2 == -1) {
            return null;
        }
        ngx2 = SFGamelogicInfo.sby().dxj(n2);
        if (ngx2 == null) {
            return null;
        }
        if (!(ngx2 instanceof njb)) {
            return null;
        }
        njb njb2 = (njb)ngx2;
        if (njb2.fja() == null) {
            return null;
        }
        if (njb2.fja().btxv == null) {
            return null;
        }
        if (njb2.fja().btxv.contains("doom_01.dds")) {
            return null;
        }
        return new hkb(hke2.almi.charAt(0) == 'O' ? SFChatEntryDisplayElementType.deItem : SFChatEntryDisplayElementType.deUnsafeItem, "^" + hke2.almi + "^", hke2.gnq, hke2.onx, null, new hry(n2), hke2.alkw, hke2.alkx, null, null, n);
    }

    private static hkb aad(hke hke2, int n) {
        String string = hke2.gnq.substring(1);
        nkh nkh2 = (nkh)citv.get(string.toLowerCase());
        if (nkh2 == null) {
            return null;
        }
        return new hkb(SFChatEntryDisplayElementType.deEmote, "^" + hke2.almi + "^", hke2.gnq, new ArrayList(), nkh2, null, hke2.alkw, hke2.alkx, null, null, n);
    }

    private static hkb aae(hke hke2, int n) {
        nkh nkh2 = (nkh)cqzv.get(hke2.gnq.substring(1).toLowerCase());
        if (nkh2 == null) {
            return null;
        }
        return new hkb(SFChatEntryDisplayElementType.deEmote, "^" + hke2.almi + "^", hke2.gnq, new ArrayList(), nkh2, null, hke2.alkw, hke2.alkx, null, null, n);
    }

    private static hkb aab(hke hke2, int n) {
        ngx ngx2;
        int n2 = -1;
        String string = hke2.gnq.substring(1);
        try {
            n2 = Integer.parseInt(string);
            if (SFGamelogicInfo.sbz().dxj(n2) == null) {
                return null;
            }
        }
        catch (NumberFormatException numberFormatException) {
            n2 = -1;
        }
        if (n2 == -1 && (ngx2 = SFGamelogicInfo.sbz().brf(string)) != null) {
            n2 = ((njq)ngx2).getType();
        }
        if (n2 == -1) {
            return null;
        }
        ngx2 = SFGamelogicInfo.sbz().dxj(n2);
        if (ngx2 == null) {
            return null;
        }
        if (!(ngx2 instanceof njq)) {
            return null;
        }
        njq njq2 = (njq)ngx2;
        if (njq2.fja() == null) {
            return null;
        }
        if (njq2.fja().btxv == null) {
            return null;
        }
        if (njq2.fja().btxv.contains("doom_01.dds")) {
            return null;
        }
        return new hkb(hke2.almi.charAt(0) == 'S' ? SFChatEntryDisplayElementType.deSkill : SFChatEntryDisplayElementType.deUnsafeSkill, "^" + hke2.almi + "^", hke2.gnq, hke2.onx, null, new hsa(n2), hke2.alkw, hke2.alkx, null, null, n);
    }

    private static hkb aac(hke hke2, int n) {
        hkb hkb2 = null;
        switch (hke2.gnq.charAt(0)) {
            case 'S': 
            case 'T': {
                hkb2 = hkc.aab(hke2, n);
                break;
            }
            case 'O': 
            case 'P': {
                hkb2 = hkc.aaa(hke2, n);
                break;
            }
            case 'E': {
                hkb2 = hkc.aad(hke2, n);
                break;
            }
            case 'G': {
                hkb2 = hkc.aae(hke2, n);
                break;
            }
        }
        if (hkb2 == null) {
            hkb2 = new hkb(SFChatEntryDisplayElementType.deUnsafeItem, "^" + hke2.almi + "^", hke2.gnq, new ArrayList(), alle, null, hke2.alkw, hke2.alkx, null, null, n);
        }
        return hkb2;
    }

    private static SFChatEntryDisplayElementType ayu(String string) {
        if (string.isEmpty()) {
            return SFChatEntryDisplayElementType.deText;
        }
        switch (string.charAt(0)) {
            case 'W': {
                return SFChatEntryDisplayElementType.deFontWeightChange;
            }
            case 'I': {
                return SFChatEntryDisplayElementType.deFontItalicsChange;
            }
            case 'C': {
                return SFChatEntryDisplayElementType.deColorChange;
            }
            case 'N': {
                return SFChatEntryDisplayElementType.deAttributeReset;
            }
            case 'E': 
            case 'G': {
                return SFChatEntryDisplayElementType.deEmote;
            }
            case 'O': {
                return SFChatEntryDisplayElementType.deItem;
            }
            case 'P': {
                return SFChatEntryDisplayElementType.deUnsafeItem;
            }
            case 'S': {
                return SFChatEntryDisplayElementType.deSkill;
            }
            case 'T': {
                return SFChatEntryDisplayElementType.deUnsafeSkill;
            }
            case 'L': {
                return SFChatEntryDisplayElementType.deTextLink;
            }
        }
        return SFChatEntryDisplayElementType.deText;
    }
}

