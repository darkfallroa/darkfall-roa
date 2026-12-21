// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class pzw {
    private String Name;
    private int ccnd = -1;
    private String gql;
    private double ccne;
    private double ccnf;
    private double ccng;
    private int ccnh;
    private double ccni;
    private double ccnj;
    private int ccnk = -1;
    private int zlj = -1;
    private int ccnl = 0;
    private final Map ccnm = new HashMap();
    private final Map ccnn = new HashMap();
    private final List ccno = new ArrayList();
    private int ccnp = 0;
    private double ccnq = 90.0;

    public String getName() {
        return this.Name;
    }

    public void setName(String string) {
        this.Name = string;
    }

    public int uqd() {
        return this.ccnd;
    }

    public void efs(int n) {
        this.ccnd = n;
    }

    public String dxa() {
        return this.gql;
    }

    public void aev(String string) {
        this.gql = string;
    }

    public String vej() {
        if (this.Name == null) {
            return null;
        }
        if (this.gql == null || this.gql.trim().length() == 0) {
            return this.Name;
        }
        return this.Name + " @ " + this.gql.trim();
    }

    public double uqe() {
        return this.ccne;
    }

    public void akk(double d) {
        this.ccne = d;
    }

    public double uqf() {
        return this.ccnf;
    }

    public void akl(double d) {
        this.ccnf = d;
    }

    public double uqg() {
        return this.ccng;
    }

    public void akm(double d) {
        this.ccng = d;
    }

    public int uqh() {
        return this.ccnh;
    }

    public void eft(int n) {
        this.ccnh = n;
    }

    public double uqi() {
        return this.ccni;
    }

    public void akn(double d) {
        this.ccni = d;
    }

    public double uqj() {
        return this.ccnj;
    }

    public void ako(double d) {
        this.ccnj = d;
    }

    public int uqk() {
        return this.ccnk;
    }

    public void efu(int n) {
        this.ccnk = n;
    }

    public int jqp() {
        return this.zlj;
    }

    public void cer(int n) {
        this.zlj = n;
    }

    public int uql() {
        return this.ccnl;
    }

    public void efv(int n) {
        this.ccnl = n;
    }

    public void aah(int n, double d) {
        this.ccnm.put(n, d);
    }

    public double efw(int n) {
        Double d = (Double)this.ccnm.get(n);
        return d == null ? 0.0 : d;
    }

    public void aai(int n, double d) {
        this.ccnn.put(n, d);
    }

    public double efx(int n) {
        Double d = (Double)this.ccnn.get(n);
        return d == null ? 0.0 : d;
    }

    public void aaa(pzx pzx2) {
        this.ccno.add(pzx2);
    }

    public List uqm() {
        return this.ccno;
    }

    public int uqn() {
        return this.ccnp;
    }

    public void efy(int n) {
        this.ccnp = n;
    }

    public double uqo() {
        return this.ccnq;
    }

    public void akp(double d) {
        this.ccnq = d;
    }
}

