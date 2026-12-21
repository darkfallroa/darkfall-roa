// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Node;
import spenefett.util.SFGameTime$DayPeriods;

public class dvg
implements Comparable {
    public static final int zok = 1;
    public static final int zol = 2;
    public static final int zom = 4;
    public static final int zon = 8;
    public static final int zoo = 16;
    public static final int zop = 32;
    public static final int zoq = 64;
    public int zor = -1;
    public String DisplayName = null;
    public String Description = "";
    public float zos = 4.0f;
    private dvi zot = null;
    private Map zou = ner.rzk();

    public String afj(int n, int n2) {
        dvi dvi2 = this.afk(n, n2);
        if (dvi2.zow == null) {
            return this.zot.zow;
        }
        return dvi2.zow;
    }

    public float aaa(float f, int n, int n2) {
        dvi dvi2 = this.afk(n, n2);
        List list = dvi2.zox;
        if (list == null) {
            list = this.zot.zox;
        }
        if (list == null) {
            return 1.0f;
        }
        for (int i = 0; i < list.size() - 1; ++i) {
            if (!(f > ((Float)((nhz)list.get((int)i)).bszv).floatValue()) || !(f < ((Float)((nhz)list.get((int)(i + 1))).bszv).floatValue())) continue;
            float f2 = (f - ((Float)((nhz)list.get((int)i)).bszv).floatValue()) / (((Float)((nhz)list.get((int)(i + 1))).bszv).floatValue() - ((Float)((nhz)list.get((int)i)).bszv).floatValue());
            return ((Float)((nhz)list.get((int)i)).bszw).floatValue() + f2 * (((Float)((nhz)list.get((int)(i + 1))).bszw).floatValue() - ((Float)((nhz)list.get((int)i)).bszw).floatValue());
        }
        return 0.0f;
    }

    public dvj aab(double d, int n, int n2) {
        dvi dvi2 = this.afk(n, n2);
        List list = dvi2.zoy;
        if (list == null) {
            list = this.zot.zoy;
        }
        if (list == null) {
            return null;
        }
        for (dvj dvj2 : list) {
            if (dvj2.zpd == 0.0) {
                dvj2.zpd = d + (Math.random() * 2.0 - 1.0) * (double)dvj2.zoz + (double)dvj2.Period;
            }
            if (!(d > dvj2.zpd)) continue;
            dvj2.zpd = d + (Math.random() * 2.0 - 1.0) * (double)dvj2.zoz + (double)dvj2.Period;
            return dvj2;
        }
        return null;
    }

    private dvi afk(int n, int n2) {
        for (Map.Entry entry : this.zou.entrySet()) {
            int n3 = (Integer)entry.getKey();
            if ((n3 & n) == 0 || (n3 & n2) == 0) continue;
            return (dvi)entry.getValue();
        }
        return this.zot;
    }

    public int aam(Node node) {
        this.zor = Integer.valueOf(lrq.aaf(node, "GlobalId"));
        this.DisplayName = lrq.aaf(node, "Name");
        this.Description = lrq.aaf(node, "Description");
        if (this.Description == null) {
            this.Description = "";
        }
        this.zos = Float.valueOf(lrq.aaf(node, "Dissipation")).floatValue();
        this.zot = this.aao(node);
        List list = lrq.aac("Preset", node);
        for (Node node2 : list) {
            dvi dvi2 = this.aao(node2);
            int n = this.aan(node2);
            this.zou.put(n, dvi2);
        }
        return this.zor;
    }

    private int aan(Node node) {
        int n = 0;
        String string = lrq.aaf(node, "DayTime");
        String[] stringArray = string.split(",");
        for (int i = 0; i < stringArray.length; ++i) {
            if (stringArray[i].equals("MORNING")) {
                n |= 1;
                continue;
            }
            if (stringArray[i].equals("DAY")) {
                n |= 2;
                continue;
            }
            if (stringArray[i].equals("EVENING")) {
                n |= 4;
                continue;
            }
            if (!stringArray[i].equals("NIGHT")) continue;
            n |= 8;
        }
        String string2 = lrq.aaf(node, "Weather");
        String[] stringArray2 = string2.split(",");
        for (int i = 0; i < stringArray2.length; ++i) {
            if (stringArray2[i].equals("CLEAR")) {
                n |= 0x10;
                continue;
            }
            if (stringArray2[i].equals("RAIN")) {
                n |= 0x40;
                continue;
            }
            if (!stringArray2[i].equals("SNOW")) continue;
            n |= 0x20;
        }
        return n;
    }

    private dvi aao(Node node) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Node node2;
        dvi dvi2 = new dvi(this);
        Node node3 = lrq.aaa("Ogg", node);
        if (node3 != null) {
            dvi2.zow = lrq.aaf(node3, "FileName");
        }
        if ((node2 = lrq.aaa("RandomizerList", node)) != null) {
            dvi2.zoy = ner.rzj();
            if (node2 != null) {
                object4 = lrq.aac("Randomizer", node2);
                object3 = object4.iterator();
                while (object3.hasNext()) {
                    object2 = (Node)object3.next();
                    object = new dvj(this);
                    dvi2.zoy.add(object);
                    ((dvj)object).Period = Float.valueOf(lrq.aaf((Node)object2, "Period")).floatValue();
                    ((dvj)object).zoz = Float.valueOf(lrq.aaf((Node)object2, "PeriodDeviation")).floatValue();
                    ((dvj)object).zpa = Integer.valueOf(lrq.aaf((Node)object2, "MinAngle"));
                    ((dvj)object).qan = Integer.valueOf(lrq.aaf((Node)object2, "MaxAngle"));
                    List list = lrq.aac("AudioXml", (Node)object2);
                    for (Node node4 : list) {
                        String string = lrq.aaf(node4, "FileName");
                        float f = Float.valueOf(lrq.aaf(node4, "Volume")).floatValue();
                        ((dvj)object).zpb.add(new dvh(this, string, f));
                    }
                }
            }
        }
        if ((object4 = lrq.aaa("HeightVolumes", node)) != null) {
            dvi2.zox = ner.rzj();
            object3 = lrq.aac("HeightVolume", (Node)object4);
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (Node)object2.next();
                float f = Float.valueOf(lrq.aaf((Node)object, "Height")).floatValue();
                float f2 = Float.valueOf(lrq.aaf((Node)object, "Volume")).floatValue();
                dvi2.zox.add(new nhz(Float.valueOf(f), Float.valueOf(f2)));
            }
        }
        return dvi2;
    }

    public int aaa(dvg dvg2) {
        return this.DisplayName.compareTo(dvg2.DisplayName);
    }

    public static int aac(SFGameTime$DayPeriods sFGameTime$DayPeriods) {
        if (sFGameTime$DayPeriods == SFGameTime$DayPeriods.MORNING) {
            return 1;
        }
        if (sFGameTime$DayPeriods == SFGameTime$DayPeriods.DAY) {
            return 2;
        }
        if (sFGameTime$DayPeriods == SFGameTime$DayPeriods.EVENING) {
            return 4;
        }
        if (sFGameTime$DayPeriods == SFGameTime$DayPeriods.NIGHT) {
            return 8;
        }
        return 0;
    }

    public /* synthetic */ int compareTo(Object object) {
        return this.aaa((dvg)object);
    }
}

