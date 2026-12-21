// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import spenefett.gui.darkfall.SFChatEntryDisplayElementType;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class ecv {
    private static final SFSize feU = new SFSize(0, 0);
    private static final lzk feV = new lzk(new SFSize(32, 32), "gui/resources/question_mark.dds");
    public static final char feW = '^';
    public static final char feX = '\u00a7';
    public static final char feY = 'L';
    public static final char feZ = 'C';
    public static final char ffa = 'W';
    public static final char ffb = 'I';
    public static final char ffc = 'N';
    public static final char ffd = 'S';
    public static final char ffe = 'O';
    public static final char fff = 'P';
    public static final char ffg = 'T';
    public static final SFSize ffh = new SFSize(24, 24);
    public static final SFSize ffi = new SFSize(9, 12);
    private final af aoQ;
    public final SFColorRGBA ffj;
    public final dhe ffk;
    private final boolean ffl;
    public final long blX;
    private String ffm;
    private int ffn;
    private int ffo;
    private int ffp;
    private int ffq;
    public List ffr = null;
    public final eys ffs = new eys();
    private dhe fft = null;
    private SFColorRGBA ffu = null;

    public ecv(af af2, String string, dhe dhe2, SFColorRGBA sFColorRGBA, boolean bl2, long l2) {
        this.aoQ = af2;
        this.ffm = string;
        this.ffk = this.aoQ.a(dhe2.era, dhe2.erb, dhe2.erc, dhe2.erd);
        this.ffj = sFColorRGBA;
        this.ffl = bl2;
        this.blX = l2;
    }

    public int a(fzv fzv2) {
        return this.ffr.indexOf(fzv2);
    }

    private String q(String string, int n2) {
        int n3;
        assert (string.length() > n2);
        for (n3 = n2 + 1; n3 < string.length() && string.charAt(n3) != '^'; ++n3) {
        }
        if (n3 >= string.length()) {
            return null;
        }
        String string2 = string.substring(n2 + 1, n3);
        SFChatEntryDisplayElementType sFChatEntryDisplayElementType = ecv.hQ(string2);
        if (sFChatEntryDisplayElementType == SFChatEntryDisplayElementType.deText) {
            return null;
        }
        switch (sFChatEntryDisplayElementType) {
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
                if (em.a(string2.substring(1, string2.length()), null) != null) break;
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

    private SFSize hM(String string) {
        int n2 = 0;
        int n3 = 0;
        int n4 = string.length();
        for (int i2 = 0; i2 < n4; ++i2) {
            SFSize sFSize = this.aoQ.b(this.fft, string.charAt(i2));
            n2 += sFSize.W;
            n3 = n3 < sFSize.H ? sFSize.H : n3;
        }
        return new SFSize(n2, n3);
    }

    private int k(String string, int n2, int n3) {
        int n4 = 0;
        int n5 = 0;
        char c2 = '\u0000';
        char c3 = '\u0000';
        int n6 = string.length();
        for (int i2 = 0; i2 < n6; ++i2) {
            c3 = c2;
            c2 = string.charAt(i2);
            if ((n5 += this.aoQ.b((dhe)this.fft, (char)c2).W) > n3) {
                if (n4 == 0) {
                    n4 = i2;
                }
                return n4;
            }
            if (n5 < n2 || c2 != ' ' && c3 != ' ') continue;
            n4 = i2;
        }
        if (n4 == 0) {
            n4 = string.length();
        }
        return n4;
    }

    private ArrayList hN(String string) {
        Object object;
        Object object2;
        Object object3;
        ArrayList<iuo> arrayList = new ArrayList<iuo>();
        int n2 = 0;
        int n3 = string.length();
        int n4 = 0;
        if (this.aoQ.aK.bAB.aEE.hj.bzA() && this.blX != 0L) {
            object3 = new GregorianCalendar();
            ((Calendar)object3).setTimeInMillis(this.blX);
            object2 = new StringBuilder();
            ((StringBuilder)object2).append("[");
            int n5 = ((Calendar)object3).get(11);
            if (n5 < 10) {
                ((StringBuilder)object2).append("0");
            }
            ((StringBuilder)object2).append(n5);
            ((StringBuilder)object2).append(":");
            int n6 = ((Calendar)object3).get(12);
            if (n6 < 10) {
                ((StringBuilder)object2).append("0");
            }
            ((StringBuilder)object2).append(n6);
            if (this.aoQ.aK.bAB.aEE.hj.bzB()) {
                ((StringBuilder)object2).append(":");
                int n7 = ((Calendar)object3).get(13);
                if (n7 < 10) {
                    ((StringBuilder)object2).append("0");
                }
                ((StringBuilder)object2).append(n7);
            }
            ((StringBuilder)object2).append("] ");
            object = ((StringBuilder)object2).toString();
            arrayList.add(new iuo(this, (String)object, SFChatEntryDisplayElementType.deText, this.hM((String)object)));
        }
        while (n2 < n3) {
            char c2 = string.charAt(n2);
            object2 = null;
            if (c2 == '^') {
                object2 = this.q(string, n2);
            }
            if (object2 == null) {
                ++n2;
                continue;
            }
            if (n2 > n4) {
                String string2 = string.substring(n4, n2);
                SFSize sFSize = this.hM(string2);
                arrayList.add(new iuo(this, string2, SFChatEntryDisplayElementType.deText, sFSize));
                n4 = n2;
            }
            SFChatEntryDisplayElementType sFChatEntryDisplayElementType = ecv.hQ((String)object2);
            switch (sFChatEntryDisplayElementType) {
                case deAttributeReset: 
                case deColorChange: 
                case deFontItalicsChange: 
                case deFontWeightChange: {
                    arrayList.add(new iuo(this, (String)object2, sFChatEntryDisplayElementType, this.ffl ? ffi : feU));
                    break;
                }
                case deSkill: 
                case deItem: 
                case deUnsafeSkill: 
                case deUnsafeItem: {
                    arrayList.add(new iuo(this, (String)object2, sFChatEntryDisplayElementType, ffh));
                    break;
                }
                case deTextLink: {
                    String string3 = ((String)object2).substring(1);
                    object = this.hM(string3);
                    arrayList.add(new iuo(this, string3, SFChatEntryDisplayElementType.deTextLink, (SFSize)object));
                    break;
                }
                default: {
                    assert (false);
                    break;
                }
            }
            n4 = n2 += ((String)object2).length() + 2;
        }
        if (n2 > n4) {
            object3 = string.substring(n4, n2);
            object2 = this.hM((String)object3);
            arrayList.add(new iuo(this, (String)object3, SFChatEntryDisplayElementType.deText, (SFSize)object2));
            n4 = n2;
        }
        return arrayList;
    }

    private void a(ArrayList arrayList, int n2, int n3) {
        int n4;
        int n5 = Integer.MAX_VALUE;
        int n6 = 0;
        for (n4 = n2; n4 < n3; ++n4) {
            iuo iuo2 = (iuo)arrayList.get(n4);
            if (iuo2.hbB.H <= 0) continue;
            if (iuo2.hbB.Y < n5) {
                n5 = iuo2.hbB.Y;
            }
            if (iuo2.hbB.Y + iuo2.hbB.H <= n6) continue;
            n6 = iuo2.hbB.Y + iuo2.hbB.H;
        }
        n4 = n6 - n5;
        for (int i2 = n2; i2 < n3; ++i2) {
            int n7;
            iuo iuo3 = (iuo)arrayList.get(i2);
            iuo3.hbC = new SFRectangle(iuo3.hbB.X, n5, iuo3.hbB.W, n4);
            if (iuo3.hbB.H <= 0) continue;
            iuo3.hbB.Y = n7 = n5 + (n4 - iuo3.hbB.H) / 2;
        }
    }

    private ArrayList a(ArrayList arrayList) {
        ArrayList<iuo> arrayList2 = new ArrayList<iuo>();
        ArrayList<Integer> arrayList3 = new ArrayList<Integer>();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        boolean bl2 = false;
        int n6 = 0;
        arrayList3.add(0);
        while (n6 < arrayList.size()) {
            iuo iuo2 = (iuo)arrayList.get(n6);
            if (n3 + iuo2.hbB.W <= this.ffo) {
                if (iuo2.hbB.H > n5) {
                    n5 = iuo2.hbB.H;
                }
                iuo iuo3 = new iuo(this, iuo2.hby == SFChatEntryDisplayElementType.deText ? iuo.a(iuo2) : iuo.b(iuo2), iuo2.hby, iuo2.hbB.getSize());
                iuo3.hbB = new SFRectangle(n3, n4, iuo2.hbB.W, iuo2.hbB.H);
                arrayList2.add(iuo3);
                if ((n3 += iuo2.hbB.W) > n2) {
                    n2 = n3;
                }
                ++n6;
                continue;
            }
            if (iuo2.hby == SFChatEntryDisplayElementType.deText || iuo2.hby == SFChatEntryDisplayElementType.deTextLink) {
                int n7 = this.ffn - n3;
                if (n7 < 0) {
                    n7 = 0;
                }
                int n8 = this.ffo - n3;
                int n9 = this.k(iuo.a(iuo2), n7, n8);
                if (n9 > 0) {
                    String string = iuo.a(iuo2).substring(0, n9);
                    iuo iuo4 = new iuo(this, string, iuo2.hby, this.hM(string));
                    iuo4.hbB = new SFRectangle(n3, n4, iuo2.hbB.W, iuo2.hbB.H);
                    arrayList2.add(iuo4);
                    if (iuo4.hbB.H > n5) {
                        n5 = iuo4.hbB.H;
                    }
                    string = iuo.a(iuo2).substring(n9);
                    iuo.a(iuo2, string);
                    iuo2.hbB.setSize(this.hM(string));
                }
            }
            n3 = 0;
            n4 += n5;
            n5 = 0;
            arrayList3.add(arrayList2.size());
        }
        this.ffp = n4 + n5;
        this.ffq = n2;
        int n10 = 0;
        for (n10 = 0; n10 < arrayList3.size() - 1; ++n10) {
            this.a(arrayList2, (Integer)arrayList3.get(n10), (Integer)arrayList3.get(n10 + 1));
        }
        this.a(arrayList2, (Integer)arrayList3.get(n10), arrayList2.size());
        return arrayList2;
    }

    public fzv pV(int n2) {
        if (n2 < 0) {
            return null;
        }
        for (fzv fzv2 : this.ffr) {
            if (n2 < fzv2.hbD || n2 >= fzv2.hbD + fzv2.aZP()) continue;
            return fzv2;
        }
        for (fzv fzv2 : this.ffr) {
        }
        return null;
    }

    public fzv r(SFPoint sFPoint) {
        if (sFPoint.X < 0) {
            return null;
        }
        for (fzv fzv2 : this.ffr) {
            if (!fzv2.hbC.contains(sFPoint)) continue;
            return fzv2;
        }
        return null;
    }

    public int s(SFPoint sFPoint) {
        if (sFPoint.X <= 0) {
            return 0;
        }
        for (fzv fzv2 : this.ffr) {
            if (!fzv2.hbC.contains(sFPoint)) continue;
            switch (fzv2.hby) {
                case deSkill: 
                case deItem: 
                case deUnsafeSkill: 
                case deUnsafeItem: 
                case deAttributeReset: 
                case deColorChange: 
                case deFontItalicsChange: 
                case deFontWeightChange: {
                    return fzv2.hbD;
                }
                case deTextLink: 
                case deText: {
                    SFPoint sFPoint2 = new SFPoint(sFPoint.X - fzv2.hbC.X, sFPoint.Y - fzv2.hbC.Y);
                    int n2 = 0;
                    for (int i2 = 0; i2 < fzv2.aZP(); ++i2) {
                        SFSize sFSize = this.aoQ.a(fzv2.axJ, fzv2.aZQ().charAt(i2));
                        if (sFPoint2.X >= n2 && sFPoint2.X < n2 + sFSize.W) {
                            return fzv2.hbD + i2;
                        }
                        n2 += sFSize.W;
                    }
                    break;
                }
            }
        }
        return this.ffm.length();
    }

    public SFRectangle pW(int n2) {
        int n3 = 0;
        for (fzv fzv2 : this.ffr) {
            int n4 = fzv2.aZP();
            n3 = fzv2.hbC.X + fzv2.hbC.W;
            if (fzv2.hbD > n2 || fzv2.hbD + fzv2.aZP() <= n2) continue;
            switch (fzv2.hby) {
                case deSkill: 
                case deItem: 
                case deUnsafeSkill: 
                case deUnsafeItem: 
                case deAttributeReset: 
                case deColorChange: 
                case deFontItalicsChange: 
                case deFontWeightChange: {
                    return new SFRectangle(fzv2.hbC);
                }
                case deTextLink: 
                case deText: {
                    String string = fzv2.getText();
                    int n5 = 0;
                    int n6 = n2 - fzv2.hbD;
                    SFSize sFSize = SFSize.llm;
                    for (int i2 = 0; i2 < n6; ++i2) {
                        sFSize = this.aoQ.a(fzv2.axJ, string.charAt(i2));
                        n5 += sFSize.W;
                    }
                    return new SFRectangle(n5 + fzv2.hbC.X, fzv2.hbC.Y, sFSize.W, fzv2.hbC.H);
                }
            }
            assert (false);
            return null;
        }
        return new SFRectangle(n3, 0, 1, 0);
    }

    public int aAI() {
        return this.ffq;
    }

    public int aAJ() {
        return this.ffp;
    }

    public void l(String string, int n2, int n3) {
        this.ffm = string;
        this.aC(n2, n3);
    }

    public void aC(int n2, int n3) {
        this.ffo = n2;
        this.ffn = n3;
        this.ffr = new ArrayList();
        this.fft = this.ffk;
        this.ffu = this.ffj;
        ArrayList arrayList = this.a(this.hN(this.ffm));
        this.fft = this.ffk;
        this.ffu = this.ffj;
        int n4 = 0;
        for (iuo iuo2 : arrayList) {
            switch (iuo2.hby) {
                case deText: {
                    this.ffr.add(new fzv(iuo2.hby, iuo.b(iuo2), iuo.a(iuo2), iuo2.bcs, null, null, iuo2.hbB, iuo2.hbC, this.fft, this.ffu, n4));
                    n4 += iuo.b(iuo2).length();
                    break;
                }
                case deTextLink: {
                    this.ffr.add(new fzv(iuo2.hby, iuo.b(iuo2), iuo.a(iuo2), iuo2.bcs, null, null, iuo2.hbB, iuo2.hbC, this.fft, this.ffu, n4));
                    n4 += iuo.b(iuo2).length();
                    break;
                }
                case deColorChange: {
                    this.hP(iuo.a(iuo2));
                    this.ffr.add(new fzv(iuo2.hby, '^' + iuo.b(iuo2) + '^', iuo.a(iuo2), iuo2.bcs, this.ffl ? kcc.kaR : null, null, iuo2.hbB, iuo2.hbC, this.fft, this.ffu, n4));
                    n4 += iuo.b(iuo2).length() + 2;
                    break;
                }
                case deFontItalicsChange: {
                    this.hO(iuo.a(iuo2));
                    this.ffr.add(new fzv(iuo2.hby, '^' + iuo.b(iuo2) + '^', iuo.a(iuo2), iuo2.bcs, this.ffl ? kcc.kaS : null, null, iuo2.hbB, iuo2.hbC, this.fft, this.ffu, n4));
                    n4 += iuo.b(iuo2).length() + 2;
                    break;
                }
                case deFontWeightChange: {
                    this.hO(iuo.a(iuo2));
                    this.ffr.add(new fzv(iuo2.hby, '^' + iuo.b(iuo2) + '^', iuo.a(iuo2), iuo2.bcs, this.ffl ? kcc.kaT : null, null, iuo2.hbB, iuo2.hbC, this.fft, this.ffu, n4));
                    n4 += iuo.b(iuo2).length() + 2;
                    break;
                }
                case deAttributeReset: {
                    this.hP(iuo.b(iuo2));
                    this.hO(iuo.b(iuo2));
                    this.ffr.add(new fzv(iuo2.hby, '^' + iuo.b(iuo2) + '^', iuo.a(iuo2), iuo2.bcs, this.ffl ? kcc.kaU : null, null, iuo2.hbB, iuo2.hbC, this.fft, this.ffu, n4));
                    n4 += iuo.b(iuo2).length() + 2;
                    break;
                }
                case deSkill: 
                case deItem: 
                case deUnsafeSkill: 
                case deUnsafeItem: {
                    this.ffr.add(ecv.c(iuo2, n4));
                    n4 += iuo.b(iuo2).length() + 2;
                }
            }
        }
        this.fft = null;
        this.ffu = null;
        this.ffs.aKM();
    }

    private void hO(String string) {
        switch (string.charAt(0)) {
            case 'W': {
                try {
                    int n2 = Integer.parseInt(string.substring(1));
                    this.fft = this.aoQ.a(this.fft.era, this.fft.erb, n2, this.fft.erd);
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                return;
            }
            case 'I': {
                int n3 = -1;
                try {
                    n3 = Integer.parseInt(string.substring(1));
                }
                catch (NumberFormatException numberFormatException) {
                    n3 = -1;
                }
                if (n3 == 0 || n3 == 1) {
                    if (n3 == 1 == this.fft.erd) {
                        return;
                    }
                    this.fft = this.aoQ.a(this.fft.era, this.fft.erb, this.fft.erc, n3 == 1);
                }
                return;
            }
            case 'N': {
                if (string.length() != 1) {
                    return;
                }
                this.fft = this.ffk;
                return;
            }
        }
    }

    private void hP(String string) {
        switch (string.charAt(0)) {
            case 'C': {
                SFColorRGBA sFColorRGBA = em.a(string.substring(1), null);
                if (sFColorRGBA == null) {
                    return;
                }
                this.ffu = sFColorRGBA;
                return;
            }
            case 'N': {
                if (string.length() != 1) {
                    return;
                }
                this.ffu = this.ffj;
                return;
            }
        }
    }

    private static fzv a(iuo iuo2, int n2) {
        fcv fcv2;
        int n3 = -1;
        String string = iuo.a(iuo2).substring(1);
        try {
            n3 = Integer.parseInt(string);
            if (hsj.bvJ().pi(n3) == null) {
                return null;
            }
        }
        catch (NumberFormatException numberFormatException) {
            n3 = -1;
        }
        if (n3 == -1 && (fcv2 = hsj.bvJ().hv(string)) != null) {
            n3 = ((cex)fcv2).getType();
        }
        if (n3 == -1) {
            return null;
        }
        fcv2 = hsj.bvJ().pi(n3);
        if (fcv2 == null) {
            return null;
        }
        if (!(fcv2 instanceof cex)) {
            return null;
        }
        cex cex2 = (cex)fcv2;
        if (cex2.kS() == null) {
            return null;
        }
        if (cex2.kS().Name == null) {
            return null;
        }
        if (cex2.kS().Name.contains("doom_01.dds")) {
            return null;
        }
        return new fzv(iuo.b(iuo2).charAt(0) == 'O' ? SFChatEntryDisplayElementType.deItem : SFChatEntryDisplayElementType.deUnsafeItem, '^' + iuo.b(iuo2) + '^', iuo.a(iuo2), iuo2.bcs, null, new aur(n3), iuo2.hbB, iuo2.hbC, null, null, n2);
    }

    private static fzv b(iuo iuo2, int n2) {
        fcv fcv2;
        int n3 = -1;
        String string = iuo.a(iuo2).substring(1);
        try {
            n3 = Integer.parseInt(string);
            if (hsj.bvK().pi(n3) == null) {
                return null;
            }
        }
        catch (NumberFormatException numberFormatException) {
            n3 = -1;
        }
        if (n3 == -1 && (fcv2 = hsj.bvK().hv(string)) != null) {
            n3 = ((big)fcv2).getType();
        }
        if (n3 == -1) {
            return null;
        }
        fcv2 = hsj.bvK().pi(n3);
        if (fcv2 == null) {
            return null;
        }
        if (!(fcv2 instanceof big)) {
            return null;
        }
        big big2 = (big)fcv2;
        if (big2.kS() == null) {
            return null;
        }
        if (big2.kS().Name == null) {
            return null;
        }
        if (big2.kS().Name.contains("doom_01.dds")) {
            return null;
        }
        return new fzv(iuo.b(iuo2).charAt(0) == 'S' ? SFChatEntryDisplayElementType.deSkill : SFChatEntryDisplayElementType.deUnsafeSkill, '^' + iuo.b(iuo2) + '^', iuo.a(iuo2), iuo2.bcs, null, new bie(n3), iuo2.hbB, iuo2.hbC, null, null, n2);
    }

    private static fzv c(iuo iuo2, int n2) {
        fzv fzv2 = null;
        switch (iuo.a(iuo2).charAt(0)) {
            case 'S': 
            case 'T': {
                fzv2 = ecv.b(iuo2, n2);
                break;
            }
            case 'O': 
            case 'P': {
                fzv2 = ecv.a(iuo2, n2);
                break;
            }
        }
        if (fzv2 == null) {
            fzv2 = new fzv(SFChatEntryDisplayElementType.deUnsafeItem, '^' + iuo.b(iuo2) + '^', iuo.a(iuo2), new ArrayList(), feV, null, iuo2.hbB, iuo2.hbC, null, null, n2);
        }
        return fzv2;
    }

    private static SFChatEntryDisplayElementType hQ(String string) {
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

