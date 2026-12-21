// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.city.SFCityType;
import spenefett.gui.darkfall.managers.SFManagerForConquest;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengePhase;
import spenefett.gui.darkfall.managers.SFManagerForConquest$ChallengeType;
import spenefett.util.SFGUID;

public class jms {
    public jth auxm = null;
    SFGUID pey = null;
    String auxn = null;
    boolean pex = false;
    int lnp = -1;
    SFManagerForConquest$ChallengeType ahhf = null;
    SFManagerForConquest$ChallengePhase ahhg = null;
    String gql = null;
    SFCityType kvk = null;
    double ahhi = -1.0;
    int ahhj = -1;
    int ahhk = -1;
    boolean ahhl = false;
    boolean ahhm = false;
    String lsh = null;
    int ahhn = -1;
    int ahho = -1;
    int ahhp = -1;
    int auxo = -1;
    int ahhq = -1;
    int lov = -1;
    int ahhr = -1;
    String ahhs = null;
    int[] ahht = null;
    int[] auxp = null;
    boolean[] ahhu = null;
    String[] lsi = null;
    float auxq = 0.0f;
    float auxr = 0.0f;

    public jms(SFManagerForConquest sFManagerForConquest) {
    }

    public boolean kyy() {
        return this.pex;
    }

    public String kza() {
        return this.auxn;
    }

    public int eii() {
        return this.lnp;
    }

    public SFManagerForConquest$ChallengeType ogh() {
        return this.ahhf;
    }

    public boolean ogi() {
        return this.ahhf == SFManagerForConquest$ChallengeType.Attack;
    }

    public boolean ogj() {
        return this.ahhf == SFManagerForConquest$ChallengeType.Defence;
    }

    public SFManagerForConquest$ChallengePhase ogk() {
        return this.ahhg;
    }

    public String dxa() {
        return this.gql;
    }

    public SFCityType dxi() {
        return this.kvk;
    }

    public double ogl() {
        return this.ahhi;
    }

    public int ogm() {
        return this.ahhj;
    }

    public int ogn() {
        return this.ahhk;
    }

    public boolean ogo() {
        return this.ahhl;
    }

    public boolean ogp() {
        return this.ahhm;
    }

    public String elm() {
        return this.lsh;
    }

    public int ekh() {
        return this.ahhn;
    }

    public int ogq() {
        return this.ahho;
    }

    public int ogr() {
        return this.ahhp;
    }

    public int ogs() {
        return this.auxo;
    }

    public int eoh() {
        return this.ahhq;
    }

    public int ogt() {
        return this.lov;
    }

    public int ogu() {
        return this.ahhr;
    }

    public String ogv() {
        return this.ahhs;
    }

    public int[] ogw() {
        return this.ahht;
    }

    public int[] ogx() {
        return this.auxp;
    }

    public boolean[] ogy() {
        return this.ahhu;
    }

    public String[] eln() {
        return this.lsi;
    }

    public float ogz() {
        return this.auxq;
    }

    public float oha() {
        return this.auxr;
    }

    public boolean ahf(double d) {
        double d2 = this.ahhi;
        this.ahhi -= d;
        return (int)d2 > (int)this.ahhi;
    }

    public boolean isValid() {
        if (this.gql == null || this.gql.isEmpty()) {
            return false;
        }
        if (this.ahhi < 0.0) {
            return false;
        }
        if (this.kvk == null) {
            return false;
        }
        if (this.ahhf == null) {
            return false;
        }
        switch (this.ahhf.ordinal()) {
            case 0: {
                return this.ohb();
            }
            case 1: {
                return this.ohf();
            }
        }
        return false;
    }

    private boolean ohb() {
        if (this.lsh == null || this.lsh.isEmpty()) {
            return false;
        }
        if (this.ahhg == null) {
            return false;
        }
        switch (this.ahhg.ordinal()) {
            case 0: {
                return this.ohc();
            }
            case 1: {
                return this.ohd();
            }
            case 2: {
                return this.ohe();
            }
        }
        return false;
    }

    private boolean ohc() {
        if (this.ahhn < 0) {
            return false;
        }
        if (this.ahho < 0) {
            return false;
        }
        return this.ahhp >= 0;
    }

    private boolean ohd() {
        if (this.ahhj < 0) {
            return false;
        }
        return this.ahhk >= 0;
    }

    private boolean ohe() {
        if (this.ahhj < 0) {
            return false;
        }
        if (this.ahhk < 0) {
            return false;
        }
        if (this.ahhq < 0) {
            return false;
        }
        if (this.lov < 0) {
            return false;
        }
        if (this.ahhr < 0) {
            return false;
        }
        return this.ahhs != null && !this.ahhs.isEmpty();
    }

    private boolean ohf() {
        if (this.ahhg == null) {
            return false;
        }
        if (this.ahhj < 0) {
            return false;
        }
        if (this.ahhk < 0) {
            return false;
        }
        if (this.lsi == null) {
            return false;
        }
        if (this.ahht == null) {
            return false;
        }
        if (this.ahhu == null) {
            return false;
        }
        int n = this.lsi.length;
        if (n == 0) {
            return false;
        }
        if (this.ahht.length != n) {
            return false;
        }
        return this.ahhu.length == n;
    }

    public boolean aaa(fge fge2) {
        if (fge2 == null) {
            return false;
        }
        return this.pex || fge2.pex ? this.lnp == fge2.lnp && fge2.pey != null && fge2.pey.equals(this.pey) : this.lnp == fge2.lnp;
    }
}

