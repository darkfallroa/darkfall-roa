// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class qdw
extends cgf
implements cgj {
    private static qdw cead;
    private SFGUID acko;
    private int euw = -1;
    private boolean eux;
    private String euu;
    private boolean akbp;
    private int[] aiby;
    private String aiay;
    private String aiaz;
    private SFGUID[] aiba;
    private String[] aibb;
    private String[] aibc;
    private boolean[] aibd;
    private int aiad;
    private boolean ceae;
    private boolean ceaf;
    private boolean ceag;
    private qdv ceah;
    private final nfo ceai = new nfo();
    private final nfo ceaj = new nfo();
    private final nfr ceak = new nfr();

    public static qdw utv() {
        return cead;
    }

    public nfo utw() {
        return this.ceai;
    }

    public nfo utx() {
        return this.ceaj;
    }

    public nfr uty() {
        return this.ceak;
    }

    public boolean utz() {
        return this.akbp;
    }

    public SFGUID uua() {
        return this.acko;
    }

    public qdv uub() {
        return this.ceah;
    }

    public qdw() {
        cead = this;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (sFMessageBase == null) {
            return;
        }
        switch (sFMessageBase.kor()) {
            case 23840: {
                this.aac((frd)sFMessageBase);
                break;
            }
            case 23821: {
                this.aab((fsg)sFMessageBase);
                break;
            }
            case 23830: {
                this.aab((fry)sFMessageBase);
                break;
            }
            case 23826: {
                this.aab((fro)sFMessageBase);
                break;
            }
            case 23844: {
                this.akw(0, ((frw)sFMessageBase).agn);
                break;
            }
            case 23848: {
                this.akw(1, ((frs)sFMessageBase).ldp());
                break;
            }
            case 23836: {
                this.akw(2, ((fsc)sFMessageBase).agn);
            }
        }
    }

    private void aac(frd frd2) {
        if (frd2 == null) {
            return;
        }
        this.acko = frd2.acko;
        this.euw = frd2.euw;
        this.eux = frd2.eux;
        this.euu = frd2.euu;
        this.akbp = this.acko != null;
        this.ceag = false;
        this.ceaf = false;
        this.ceae = false;
        if (!this.akbp) {
            this.ceah = qdv.utu();
            this.ceaj.say();
        }
        this.ceai.say();
    }

    private void aab(fsg fsg2) {
        if (fsg2 == null) {
            return;
        }
        this.aiby = fsg2.aiby;
        this.ceae = true;
        this.uuc();
    }

    private void aab(fry fry2) {
        if (fry2 == null) {
            return;
        }
        this.aiay = fry2.aiay;
        this.aiaz = fry2.aiaz;
        this.aiba = fry2.aiba;
        this.aibb = fry2.aibb;
        this.aibc = fry2.aibc;
        this.aibd = fry2.aibd;
        this.ceaf = true;
        this.uuc();
    }

    private void aab(fro fro2) {
        if (fro2 == null) {
            return;
        }
        this.aiad = fro2.aiad;
        this.ceag = true;
        this.uuc();
    }

    private void uuc() {
        if (!(this.akbp && this.ceae && this.ceaf && this.ceag)) {
            return;
        }
        int n = this.aiba == null ? 0 : this.aiba.length;
        String[] stringArray = new String[n];
        boolean[] blArray = new boolean[n];
        SFGUID[] sFGUIDArray = new SFGUID[n];
        for (int i = 0; i < n; ++i) {
            String string = this.aibb != null && i < this.aibb.length && this.aibb[i] != null ? this.aibb[i] : "";
            String string2 = this.aibc != null && i < this.aibc.length && this.aibc[i] != null ? this.aibc[i] : "";
            stringArray[i] = (string + " " + string2).trim();
            blArray[i] = this.aibd != null && i < this.aibd.length && this.aibd[i];
            sFGUIDArray[i] = this.aiba[i];
        }
        String string = ((this.aiay == null ? "" : this.aiay) + " " + (this.aiaz == null ? "" : this.aiaz)).trim();
        this.ceah = new qdv(true, this.acko, this.euw, !this.eux, this.euu, string, this.aiby, sFGUIDArray, stringArray, blArray, this.aiad);
        this.ceaj.say();
    }

    private void akw(int n, int n2) {
        this.ceak.abt(new qdu(n, n2));
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
    }
}

