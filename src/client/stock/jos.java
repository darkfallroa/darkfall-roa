// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.util.SFGUID;

public class jos {
    private final njj avgb;
    private cer aipi = new cer();
    private final List avgc = new ArrayList();
    private String avgd;
    private final List avge = new ArrayList();
    private SFGUID avgf;
    private int aipy = 0;
    private long[] aipp = new long[0];
    private long[] aipq = new long[0];
    private final ndf avgg = new jot(this);
    private final ndf avgh = new jou(this);
    private final ndf avgi = new jov(this);
    private final ndf avgj = new jow(this);
    private final ndf avgk = new jox(this);
    private final ndf avgl = new joy(this);
    private final ndf avgm = new joz(this);
    private static final long avgn = 0xFFFFFFFFFFFFL;

    public jos(njj njj2) {
        this.avgb = njj2;
        this.avgb.btpz.aab(true, fzn.class, this.avgg);
        this.avgb.btpz.aab(true, fzt.class, this.avgh);
        this.avgb.btpz.aab(true, fzq.class, this.avgi);
        this.avgb.btpz.aab(true, fzf.class, this.avgj);
        this.avgb.btpz.aab(true, fzh.class, this.avgk);
        this.avgb.btpz.aab(true, fzv.class, this.avgl);
        this.avgb.btpz.aab(true, fzl.class, this.avgm);
    }

    public void dispose() {
        this.avgb.btpz.aab(false, fzn.class, this.avgg);
        this.avgb.btpz.aab(false, fzt.class, this.avgh);
        this.avgb.btpz.aab(false, fzq.class, this.avgi);
        this.avgb.btpz.aab(false, fzf.class, this.avgj);
        this.avgb.btpz.aab(false, fzh.class, this.avgk);
        this.avgb.btpz.aab(false, fzv.class, this.avgl);
        this.avgb.btpz.aab(false, fzl.class, this.avgm);
        this.aipy = 0;
    }

    public int okq() {
        return this.aipy;
    }

    public boolean okr() {
        return this.aipy == 0;
    }

    public boolean oks() {
        if (this.aipy <= 0) {
            return false;
        }
        return this.avgc.size() < this.aipy;
    }

    public void aaa(jpa jpa2) {
        this.avge.add(jpa2);
    }

    public void aab(jpa jpa2) {
        this.avge.remove(jpa2);
    }

    public cer okt() {
        return this.aipi;
    }

    public List oku() {
        return this.avgc;
    }

    public String okv() {
        return this.avgd;
    }

    public void aad(cer cer2) {
        this.aipi = cer2 != null ? cer2 : new cer();
    }

    public void bkq(SFGUID sFGUID) {
        this.avgf = sFGUID;
    }

    public SFGUID vcd() {
        return this.avgf;
    }

    public void aat(int n, int n2, int n3) {
        if (this.avgd == null) {
            return;
        }
        this.aipi.aac(new cet(n, n2, n3));
        this.oll();
        this.okz();
    }

    public void bcu(int n) {
        if (this.avgd == null) {
            return;
        }
        this.aipi.bcu(n);
        this.oll();
        this.okz();
    }

    public void ahh(int n, int n2) {
        if (this.avgd == null) {
            return;
        }
        List list = this.aipi.fst();
        if (n >= 0 && n < list.size()) {
            ((cet)list.get(n)).akx(Math.max(1, n2));
            this.oll();
        }
    }

    public void aad(int n, float f, float f2) {
        if (this.avgd == null) {
            return;
        }
        List list = this.aipi.fst();
        if (n >= 0 && n < list.size()) {
            cet cet2 = (cet)list.get(n);
            cet2.ahs(Math.max(0.0f, Math.min(100.0f, f)));
            cet2.aht(Math.max(0.0f, Math.min(100.0f, f2)));
            this.oll();
            this.okz();
        }
    }

    public void abf(int n, boolean bl) {
        if (this.avgd == null) {
            return;
        }
        List list = this.aipi.fst();
        if (n >= 0 && n < list.size()) {
            ((cet)list.get(n)).alq(bl);
            this.oll();
            this.okz();
        }
    }

    public void aaa(int n, int n2, float f, float f2, int n3, float f3, float f4) {
        if (this.avgd == null) {
            return;
        }
        List list = this.aipi.fst();
        if (n >= 0 && n < list.size()) {
            cet cet2 = (cet)list.get(n);
            cet2.bcw(n2);
            cet2.aho(f);
            cet2.ahp(f2);
            cet2.bcx(n3);
            cet2.ahq(f3);
            cet2.ahr(f4);
            this.oll();
            this.okz();
        }
    }

    public boolean bch(String string) {
        String string2 = this.bcl(string);
        if (string2 == null || this.bck(string2) != null) {
            return false;
        }
        if (!this.oks()) {
            return false;
        }
        fzw fzw2 = new fzw(string2, new cer());
        this.avgc.add(fzw2);
        this.avgd = null;
        this.aipi = new cer();
        this.okz();
        this.ola();
        return true;
    }

    public boolean okw() {
        if (!this.oks()) {
            return false;
        }
        String string = nfb.bsox.fjh();
        Object object = string;
        int n = 2;
        while (this.bck((String)object) != null) {
            object = string + " " + n++;
        }
        fzw fzw2 = new fzw((String)object, new cer());
        this.avgc.add(fzw2);
        this.avgd = object;
        fzw2.aipi = this.aipi = fzw2.aipi;
        this.okz();
        this.ola();
        return true;
    }

    public boolean bci(String string) {
        if (this.avgd == null) {
            return false;
        }
        String string2 = this.bcl(string);
        if (string2 == null) {
            return false;
        }
        fzw fzw2 = this.bck(string2);
        if (fzw2 != null && !this.avgd.equalsIgnoreCase(string2)) {
            return false;
        }
        fzw fzw3 = this.bck(this.avgd);
        if (fzw3 == null) {
            return false;
        }
        fzw3.Name = string2;
        this.avgd = string2;
        this.okz();
        this.ola();
        return true;
    }

    public boolean okx() {
        if (this.avgd == null) {
            return false;
        }
        for (int i = 0; i < this.avgc.size(); ++i) {
            fzw fzw2 = (fzw)this.avgc.get(i);
            if (fzw2.Name == null || !fzw2.Name.equalsIgnoreCase(this.avgd)) continue;
            this.avgc.remove(i);
            break;
        }
        this.avgd = null;
        this.aipi = new cer();
        this.okz();
        this.ola();
        return true;
    }

    public boolean cbr(String string) {
        String string2 = this.bcl(string);
        if (string2 == null) {
            return false;
        }
        if (!this.oks()) {
            return false;
        }
        this.oll();
        int n = this.cbs(string2);
        if (n < 0) {
            return false;
        }
        fzw fzw2 = (fzw)this.avgc.get(n);
        cer cer2 = fzw2.aipi != null ? fzw2.aipi : new cer();
        fzw fzw3 = new fzw(this.cbt(fzw2.Name), cer2.utq());
        fzw3.aipz = fzw2.aipz;
        fzw3.aiqa = fzw2.aiqa;
        this.avgc.add(n + 1, fzw3);
        this.okz();
        this.ola();
        return true;
    }

    public boolean akx(int n, int n2) {
        int n3 = this.avgc.size();
        if (n < 0 || n >= n3) {
            return false;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        if (n2 >= n3) {
            n2 = n3 - 1;
        }
        if (n == n2) {
            return false;
        }
        this.oll();
        fzw fzw2 = (fzw)this.avgc.remove(n);
        this.avgc.add(n2, fzw2);
        this.okz();
        this.ola();
        return true;
    }

    private int cbs(String string) {
        if (string == null) {
            return -1;
        }
        for (int i = 0; i < this.avgc.size(); ++i) {
            fzw fzw2 = (fzw)this.avgc.get(i);
            if (fzw2.Name == null || !fzw2.Name.equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    private String cbt(String string) {
        String string2 = nfb.cesh.fjh();
        String string3 = string + string2;
        int n = 2;
        while (this.bck(string3) != null) {
            string3 = string + string2 + " " + n++;
        }
        return string3;
    }

    public boolean bcj(String string) {
        if (string == null) {
            return this.oky();
        }
        fzw fzw2 = this.bck(string);
        if (fzw2 == null) {
            return false;
        }
        this.avgd = fzw2.Name;
        fzw2.aipi = this.aipi = fzw2.aipi != null ? fzw2.aipi : new cer();
        this.okz();
        return true;
    }

    public boolean oky() {
        this.avgd = null;
        this.aipi = new cer();
        this.okz();
        return true;
    }

    private void okz() {
        for (jpa jpa2 : this.avge) {
            jpa2.ngz();
        }
    }

    public void ola() {
        if (this.avgf == null) {
            nhv.aav(5, "SFManagerForLoadout", "sendSaveRequest() BankSessionGUID is null, request dropped.");
            return;
        }
        fzs fzs2 = new fzs();
        fzs2.bfa(this.avgf);
        fzs2.aipi = this.aipi;
        fzs2.aipv = this.olk();
        fzs2.aipw = this.avgd;
        this.avgb.btqb.aah(fzs2);
    }

    public boolean olb() {
        fzw fzw2 = this.bck(this.avgd);
        return fzw2 != null && fzw2.aipz;
    }

    public void bek(boolean bl) {
        fzw fzw2 = this.bck(this.avgd);
        if (fzw2 != null) {
            fzw2.aipz = bl;
            this.okz();
        }
    }

    public boolean olc() {
        fzw fzw2 = this.bck(this.avgd);
        return fzw2 != null && fzw2.aiqa;
    }

    public void bel(boolean bl) {
        fzw fzw2 = this.bck(this.avgd);
        if (fzw2 != null) {
            fzw2.aiqa = bl;
            this.okz();
        }
    }

    public void old() {
        if (this.avgf == null) {
            nhv.aav(5, "SFManagerForLoadout", "sendResupplyRequest() BankSessionGUID is null, request dropped.");
            return;
        }
        fzp fzp2 = new fzp();
        fzp2.bfa(this.avgf);
        fzp2.aipi = this.avgd != null ? this.aipi : null;
        fzp2.aipz = this.olb();
        fzp2.aiqa = this.olc();
        fzp2.aiqb = this.avgd;
        this.avgb.btqb.aah(fzp2);
    }

    public void ole() {
        if (this.avgf == null) {
            nhv.aav(5, "SFManagerForLoadout", "sendAddToBagRequest() BankSessionGUID is null, request dropped.");
            return;
        }
        fze fze2 = new fze();
        fze2.bfa(this.avgf);
        fze2.aipi = this.avgd != null ? this.aipi : null;
        this.avgb.btqb.aah(fze2);
    }

    public void olf() {
        if (this.avgf == null) {
            nhv.aav(5, "SFManagerForLoadout", "sendSyncRequest() BankSessionGUID is null, request dropped.");
            return;
        }
        fzu fzu2 = new fzu();
        fzu2.bfa(this.avgf);
        fzu2.aipi = this.avgd != null ? this.aipi : null;
        fzu2.aiqb = this.avgd;
        this.avgb.btqb.aah(fzu2);
    }

    public void olg() {
        if (this.avgf == null) {
            nhv.aav(5, "SFManagerForLoadout", "sendDepositLootRequest() BankSessionGUID is null, request dropped.");
            return;
        }
        fzi fzi2 = new fzi();
        fzi2.bfa(this.avgf);
        this.avgb.btqb.aah(fzi2);
    }

    public void aaa(long l, String string) {
        if (this.avgf == null) {
            nhv.aav(5, "SFManagerForLoadout", "sendGenerateFromContainerRequest() BankSessionGUID is null, request dropped.");
            return;
        }
        fzk fzk2 = new fzk();
        fzk2.bfa(this.avgf);
        fzk2.aips = l & 0xFFFFFFFFFFFFL;
        fzk2.aipt = string;
        this.avgb.btqb.aah(fzk2);
    }

    private void olh() {
        if (this.avgf == null) {
            return;
        }
        fzm fzm2 = new fzm();
        fzm2.bfa(this.avgf);
        this.avgb.btqb.aah(fzm2);
    }

    public void oli() {
        fzm fzm2 = new fzm();
        fzm2.bfa(net.dgh);
        this.avgb.btqb.aah(fzm2);
    }

    void aaa(fzn fzn2) {
        boolean bl;
        int n = this.aipy;
        this.aipy = fzn2.aipy;
        boolean bl2 = bl = fzn2.aipx != null && fzn2.aipv == null && fzn2.aipi == null;
        if (fzn2.aipx != null) {
            this.avgf = fzn2.aipx;
        }
        boolean bl3 = false;
        if (fzn2.aipv != null) {
            this.avgc.clear();
            for (fzw fzw2 : fzn2.aipv) {
                String string = this.bcl(fzw2 != null ? fzw2.Name : null);
                if (string == null) continue;
                cer cer2 = fzw2.aipi != null ? fzw2.aipi : new cer();
                fzw fzw3 = new fzw(string, cer2);
                fzw3.aipz = fzw2.aipz;
                fzw3.aiqa = fzw2.aiqa;
                this.avgc.add(fzw3);
            }
            this.avgd = null;
            this.aipi = new cer();
            for (jpa jpa2 : this.avge) {
                jpa2.aac(this.aipi);
            }
            bl3 = true;
        } else if (fzn2.aipi != null) {
            this.avgc.clear();
            this.avgc.add(new fzw(nfb.bsoy.fjh(), fzn2.aipi));
            this.avgd = null;
            this.aipi = new cer();
            for (jpa jpa3 : this.avge) {
                jpa3.aac(this.aipi);
            }
            bl3 = true;
        } else if (bl) {
            this.olh();
        } else if (this.avgf != null) {
            this.avgc.clear();
            this.avgd = null;
            this.aipi = new cer();
            for (jpa jpa4 : this.avge) {
                jpa4.aac(this.aipi);
            }
            bl3 = true;
        }
        if (!bl) {
            this.aipp = fzn2.aipp != null ? fzn2.aipp : new long[]{};
            this.aipq = fzn2.aipq != null ? fzn2.aipq : new long[]{};
            for (jpa jpa5 : this.avge) {
                jpa5.nha();
            }
        }
        if (!bl3 && n != this.aipy) {
            for (jpa jpa6 : this.avge) {
                jpa6.ngz();
            }
        }
    }

    void aaa(fzh fzh2) {
        if (fzh2 == null || !fzh2.agf) {
            return;
        }
        this.aipp = fzh2.aipp != null ? fzh2.aipp : new long[]{};
        this.aipq = fzh2.aipq != null ? fzh2.aipq : new long[]{};
        for (jpa jpa2 : this.avge) {
            jpa2.nha();
        }
    }

    public void olj() {
        for (jpa jpa2 : this.avge) {
            jpa2.nha();
        }
    }

    public int abq(long l) {
        long l2 = l & 0xFFFFFFFFFFFFL;
        if (l2 == 0L) {
            return 0;
        }
        for (long l3 : this.aipp) {
            if ((l3 & 0xFFFFFFFFFFFFL) != l2) continue;
            return 1;
        }
        for (long l3 : this.aipq) {
            if ((l3 & 0xFFFFFFFFFFFFL) != l2) continue;
            return 2;
        }
        return 0;
    }

    public void aac(long l, int n) {
        if ((l &= 0xFFFFFFFFFFFFL) == 0L) {
            return;
        }
        if (n != 0 && n != 1 && n != 2) {
            return;
        }
        if (this.avgf == null) {
            nhv.aav(5, "SFManagerForLoadout", "sendBagTagSetRequest() BankSessionGUID is null, request dropped.");
            return;
        }
        fzg fzg2 = new fzg();
        fzg2.bfa(this.avgf);
        fzg2.aipn = l;
        fzg2.aipo = n;
        this.avgb.btqb.aah(fzg2);
    }

    void aaa(fzt fzt2) {
        for (jpa jpa2 : this.avge) {
            jpa2.bcn(fzt2.agf);
        }
    }

    void aab(fzq fzq2) {
        for (jpa jpa2 : this.avge) {
            jpa2.aaa(fzq2);
        }
    }

    void aab(fzf fzf2) {
        for (jpa jpa2 : this.avge) {
            jpa2.aaa(fzf2);
        }
    }

    void aab(fzv fzv2) {
        for (jpa jpa2 : this.avge) {
            jpa2.aaa(fzv2);
        }
    }

    void aab(fzl fzl2) {
        if (fzl2 != null && fzl2.agf && fzl2.aipv != null) {
            this.avgc.clear();
            for (fzw fzw2 : fzl2.aipv) {
                String string = this.bcl(fzw2 != null ? fzw2.Name : null);
                if (string == null) continue;
                cer cer2 = fzw2.aipi != null ? fzw2.aipi : new cer();
                fzw fzw3 = new fzw(string, cer2);
                fzw3.aipz = fzw2.aipz;
                fzw3.aiqa = fzw2.aiqa;
                this.avgc.add(fzw3);
            }
            if (fzl2.aipu != null) {
                this.avgd = fzl2.aipu;
                fzw fzw4 = this.bck(this.avgd);
                if (fzw4 != null) {
                    this.aipi = fzw4.aipi;
                }
            }
            for (jpa jpa2 : this.avge) {
                jpa2.ngz();
            }
        }
        for (jpa jpa3 : this.avge) {
            jpa3.aaa(fzl2);
        }
    }

    private fzw[] olk() {
        this.oll();
        fzw[] fzwArray = new fzw[this.avgc.size()];
        for (int i = 0; i < this.avgc.size(); ++i) {
            fzw fzw2 = (fzw)this.avgc.get(i);
            fzwArray[i] = new fzw(fzw2.Name, fzw2.aipi);
            fzwArray[i].aipz = fzw2.aipz;
            fzwArray[i].aiqa = fzw2.aiqa;
        }
        return fzwArray;
    }

    private fzw bck(String string) {
        if (string == null) {
            return null;
        }
        for (fzw fzw2 : this.avgc) {
            if (fzw2.Name == null || !fzw2.Name.equalsIgnoreCase(string)) continue;
            return fzw2;
        }
        return null;
    }

    private String bcl(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim();
        return string2.length() > 0 ? string2 : null;
    }

    private void oll() {
        if (this.avgd == null) {
            return;
        }
        fzw fzw2 = this.bck(this.avgd);
        if (fzw2 != null) {
            fzw2.aipi = this.aipi;
        }
    }
}

