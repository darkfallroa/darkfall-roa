// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import spenefett.util.SFGUID;

public class cbi
implements Comparable {
    public static final Comparator obr = new cbj();
    public static final int obs = 2;
    public static final int obt = 1;
    public static final int obu = 65535;
    private int Type = 0;
    private SFGUID GUID = null;
    private int obv = 0;
    private String obw = null;
    cbk obx;
    private cbk oby;
    private cbk obz;
    private int oca;
    private int[] gde;
    private int[] gdf;
    private nkh Texture;
    private List ocb;
    private int MeditationPoints = 0;

    public int getType() {
        return this.Type;
    }

    public void setType(int n) {
        this.Type = n;
    }

    public SFGUID getGUID() {
        return this.GUID;
    }

    public void setGUID(SFGUID sFGUID) {
        this.GUID = sFGUID;
    }

    public cbk fiw() {
        return this.obx;
    }

    public void aab(cbk cbk2) {
        this.obx = cbk2;
    }

    public cbk fix() {
        return this.oby;
    }

    public void aac(cbk cbk2) {
        this.oby = cbk2;
    }

    public int fiy() {
        return this.obv;
    }

    public void baq(int n) {
        this.obv = n;
    }

    public cbk fiz() {
        return this.obz;
    }

    public void aad(cbk cbk2) {
        this.obz = cbk2;
    }

    public nkh fja() {
        return this.Texture;
    }

    public void aaa(nkh nkh2) {
        this.Texture = nkh2;
    }

    public List fcm() {
        return this.ocb;
    }

    public void acc(List list) {
        this.ocb = Collections.unmodifiableList(list);
    }

    public int fjb() {
        return this.oca;
    }

    public void bar(int n) {
        this.oca = n;
    }

    public int[] fjc() {
        return this.gde;
    }

    public void aay(int[] nArray) {
        this.gde = nArray;
    }

    public int[] fjd() {
        return this.gdf;
    }

    public void aaz(int[] nArray) {
        this.gdf = nArray;
    }

    public int fje() {
        return this.MeditationPoints;
    }

    public void bas(int n) {
        this.MeditationPoints = n;
    }

    public int compareTo(Object object) {
        if (!(object instanceof cbi)) {
            nhv.aav(5, this.getClass().getSimpleName(), "compareTo() : Other Object is not same class. Returning 0");
            return 0;
        }
        cbi cbi2 = (cbi)object;
        if (this.obv == cbi2.obv) {
            return 0;
        }
        if (this.obv < cbi2.obv) {
            return -1;
        }
        return 1;
    }

    public String fjf() {
        return this.obw;
    }

    public void all(String string) {
        this.obw = string;
    }
}

