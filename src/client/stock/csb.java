// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class csb
extends crv {
    float qzk = 20.0f;
    float qzl = 10.0f;
    private czr qzm;
    private czm qzn = null;
    private boolean qzo = false;
    private Map qzp = ner.rzk();
    dae qzq = null;
    private double qzr = 0.0;
    private boolean qzs = false;
    czj qzt = null;
    private SFGUID lbw = null;
    private cgi qxr = null;

    public csb(int n) {
        super(true, n);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    public void gxe() {
        this.gwm();
    }

    public void aaa(cgi cgi2) {
        this.qxr = cgi2;
    }

    public void aaa(czm czm2) {
        this.qzn = czm2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.qzn.ehz()) {
            return;
        }
        if (sFGameTime.TotalTime >= this.qzr) {
            this.qzr = sFGameTime.TotalTime + 1.0;
            this.gyh();
        }
    }

    @Override
    protected void gye() {
        this.qzt.edk();
        this.qzq = null;
        this.qzp.clear();
        this.qzo = false;
        this.setActive(false);
    }

    @Override
    protected void gyf() {
        if (this.qzo) {
            return;
        }
        this.qzt.edj();
        this.qzo = true;
        this.setActive(true);
    }

    public void aaa(czr czr2) {
        this.qzm = czr2;
    }

    public czj gyg() {
        return this.qzt;
    }

    public void cqy() {
        this.gye();
    }

    public void cqz() {
        this.gyf();
    }

    public void aaa(czj czj2) {
        this.qzt = czj2;
    }

    public void gyh() {
        Object object;
        if (this.qzq != null) {
            this.qzq.bmo(1);
        }
        Iterator iterator = this.qzp.entrySet().iterator();
        while (iterator.hasNext()) {
            csc object2 = (csc)iterator.next().getValue();
            object = this.qzn.hvp().azl(object2.jik);
            if (object != null) continue;
            iterator.remove();
        }
        if (!this.qzp.isEmpty()) {
            if (this.qzp.size() > 1) {
                this.qzn.bmk(this.qzt.hvm());
                return;
            }
            for (Map.Entry entry : this.qzp.entrySet()) {
                dae dae2;
                object = (csc)entry.getValue();
                if (this.qzq != null && this.qzq.azj().equals(((csc)object).jik)) {
                    this.qzn.bmk(this.qzt.hvm());
                    continue;
                }
                float f = ((csc)object).gym();
                this.qzn.bmj(this.qzt.hvm());
                if (this.qzq != null) {
                    if (!(f >= this.qzl)) continue;
                    this.gyi();
                    continue;
                }
                if (!(f >= this.qzk) || (dae2 = this.qzn.hvp().azl(((csc)object).jik)) == null) continue;
                this.aaa(dae2);
            }
        } else {
            this.qzn.bmk(this.qzt.hvm());
        }
    }

    private void gyi() {
        this.qzq.bmq(this.qzt.hvm());
        this.qzq = null;
        this.qzn.bmi(this.qzt.hvm());
        for (csc csc2 : this.qzp.values()) {
            csc2.qzw = 0.0f;
        }
    }

    private void aaa(dae dae2) {
        if (dae2 == null) {
            return;
        }
        this.qzq = dae2;
        this.qzn.bmh(this.qzt.hvm());
        this.qzq.bmp(this.qzt.hvm());
        for (csc csc2 : this.qzp.values()) {
            csc2.qzw = 0.0f;
            for (SFGUID sFGUID : csc2.qzv) {
                dae2.azq(sFGUID);
            }
        }
    }

    public void aaa(dad dad2) {
        csc csc2;
        if (dad2 == null) {
            return;
        }
        dae dae2 = this.qzn.hvp().azl(dad2.azj());
        if (dae2 == null) {
            return;
        }
        if (this.qzp == null) {
            this.qzp = ner.rzk();
        }
        if ((csc2 = (csc)this.qzp.get(dae2.azj())) == null) {
            csc2 = new csc(this, dae2.azj(), dae2);
        }
        csc2.awn(dad2.boo());
        this.qzp.put(dae2.azj(), csc2);
    }

    public void aab(dad dad2) {
        if (dad2 == null) {
            return;
        }
        dae dae2 = this.qzn.hvp().azl(dad2.azj());
        if (dae2 == null) {
            return;
        }
        csc csc2 = (csc)this.qzp.get(dae2.azj());
        if (csc2 != null) {
            csc2.awo(dad2.boo());
            if (!csc2.evk()) {
                this.qzp.remove(dae2.azj());
            }
        }
    }

    public void aab(dae dae2) {
        if (this.qzq != null && this.qzq.azj().equals(dae2.azj())) {
            this.gyi();
        }
    }

    public boolean gyj() {
        return this.qzq != null;
    }

    public czr gyk() {
        return this.qzm;
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
    }
}

