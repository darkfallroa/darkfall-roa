// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Node;
import spenefett.util.SFGameTime$DayPeriods;

public class guf
implements Comparable {
    public static final int hGa = 1;
    public static final int hGb = 2;
    public static final int hGc = 4;
    public static final int hGd = 8;
    public static final int hGe = 16;
    public static final int hGf = 32;
    public static final int hGg = 64;
    public int hGh = -1;
    public String DisplayName = null;
    public String cIj = "";
    public float hGi = 4.0f;
    private ivh hGj = null;
    private Map hGk = kvs.cgz();

    public String bn(int n2, int n3) {
        ivh ivh2 = this.bo(n2, n3);
        if (ivh2.jiP == null) {
            return this.hGj.jiP;
        }
        return ivh2.jiP;
    }

    public float a(float f2, int n2, int n3) {
        ivh ivh2 = this.bo(n2, n3);
        List list = ivh2.jiQ;
        if (list == null) {
            list = this.hGj.jiQ;
        }
        if (list == null) {
            return 1.0f;
        }
        for (int i2 = 0; i2 < list.size() - 1; ++i2) {
            if (!(f2 > ((Float)((gms)list.get((int)i2)).fGI).floatValue()) || !(f2 < ((Float)((gms)list.get((int)(i2 + 1))).fGI).floatValue())) continue;
            float f3 = (f2 - ((Float)((gms)list.get((int)i2)).fGI).floatValue()) / (((Float)((gms)list.get((int)(i2 + 1))).fGI).floatValue() - ((Float)((gms)list.get((int)i2)).fGI).floatValue());
            return ((Float)((gms)list.get((int)i2)).fGJ).floatValue() + f3 * (((Float)((gms)list.get((int)(i2 + 1))).fGJ).floatValue() - ((Float)((gms)list.get((int)i2)).fGJ).floatValue());
        }
        return 0.0f;
    }

    public bnw a(double d2, int n2, int n3) {
        ivh ivh2 = this.bo(n2, n3);
        List list = ivh2.jiR;
        if (list == null) {
            list = this.hGj.jiR;
        }
        if (list == null) {
            return null;
        }
        for (bnw bnw2 : list) {
            if (bnw2.cHV == 0.0) {
                bnw2.cHV = d2 + (Math.random() * 2.0 - 1.0) * (double)bnw2.cHQ + (double)bnw2.Period;
            }
            if (!(d2 > bnw2.cHV)) continue;
            bnw2.cHV = d2 + (Math.random() * 2.0 - 1.0) * (double)bnw2.cHQ + (double)bnw2.Period;
            return bnw2;
        }
        return null;
    }

    private ivh bo(int n2, int n3) {
        for (Map.Entry entry : this.hGk.entrySet()) {
            int n4 = (Integer)entry.getKey();
            if ((n4 & n2) == 0 || (n4 & n3) == 0) continue;
            return (ivh)entry.getValue();
        }
        return this.hGj;
    }

    public int bF(Node node) {
        this.hGh = Integer.valueOf(jqv.j(node, "GlobalId"));
        this.DisplayName = jqv.j(node, "Name");
        this.cIj = jqv.j(node, "Description");
        if (this.cIj == null) {
            this.cIj = "";
        }
        this.hGi = Float.valueOf(jqv.j(node, "Dissipation")).floatValue();
        this.hGj = this.bH(node);
        List list = jqv.h("Preset", node);
        for (Node node2 : list) {
            ivh ivh2 = this.bH(node2);
            int n2 = this.bG(node2);
            this.hGk.put(n2, ivh2);
        }
        return this.hGh;
    }

    private int bG(Node node) {
        int n2 = 0;
        String string = jqv.j(node, "DayTime");
        String[] stringArray = string.split(",");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            if (stringArray[i2].equals("MORNING")) {
                n2 |= 1;
                continue;
            }
            if (stringArray[i2].equals("DAY")) {
                n2 |= 2;
                continue;
            }
            if (stringArray[i2].equals("EVENING")) {
                n2 |= 4;
                continue;
            }
            if (!stringArray[i2].equals("NIGHT")) continue;
            n2 |= 8;
        }
        String string2 = jqv.j(node, "Weather");
        String[] stringArray2 = string2.split(",");
        for (int i3 = 0; i3 < stringArray2.length; ++i3) {
            if (stringArray2[i3].equals("CLEAR")) {
                n2 |= 0x10;
                continue;
            }
            if (stringArray2[i3].equals("RAIN")) {
                n2 |= 0x40;
                continue;
            }
            if (!stringArray2[i3].equals("SNOW")) continue;
            n2 |= 0x20;
        }
        return n2;
    }

    private ivh bH(Node node) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Node node2;
        ivh ivh2 = new ivh(this, null);
        Node node3 = jqv.f("Ogg", node);
        if (node3 != null) {
            ivh2.jiP = jqv.j(node3, "FileName");
        }
        if ((node2 = jqv.f("RandomizerList", node)) != null) {
            ivh2.jiR = kvs.cgy();
            if (node2 != null) {
                object4 = jqv.h("Randomizer", node2);
                object3 = object4.iterator();
                while (object3.hasNext()) {
                    object2 = (Node)object3.next();
                    object = new bnw(this);
                    ivh2.jiR.add(object);
                    ((bnw)object).Period = Float.valueOf(jqv.j((Node)object2, "Period")).floatValue();
                    ((bnw)object).cHQ = Float.valueOf(jqv.j((Node)object2, "PeriodDeviation")).floatValue();
                    ((bnw)object).cHR = Integer.valueOf(jqv.j((Node)object2, "MinAngle"));
                    ((bnw)object).cHS = Integer.valueOf(jqv.j((Node)object2, "MaxAngle"));
                    List list = jqv.h("AudioXml", (Node)object2);
                    for (Node node4 : list) {
                        String string = jqv.j(node4, "FileName");
                        float f2 = Float.valueOf(jqv.j(node4, "Volume")).floatValue();
                        ((bnw)object).cHT.add(new ixy(this, string, f2));
                    }
                }
            }
        }
        if ((object4 = jqv.f("HeightVolumes", node)) != null) {
            ivh2.jiQ = kvs.cgy();
            object3 = jqv.h("HeightVolume", (Node)object4);
            object2 = object3.iterator();
            while (object2.hasNext()) {
                object = (Node)object2.next();
                float f3 = Float.valueOf(jqv.j((Node)object, "Height")).floatValue();
                float f4 = Float.valueOf(jqv.j((Node)object, "Volume")).floatValue();
                ivh2.jiQ.add(new gms(Float.valueOf(f3), Float.valueOf(f4)));
            }
        }
        return ivh2;
    }

    public int a(guf guf2) {
        return this.DisplayName.compareTo(guf2.DisplayName);
    }

    public static int c(SFGameTime$DayPeriods sFGameTime$DayPeriods) {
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
}

