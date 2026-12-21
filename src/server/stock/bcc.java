// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFGUID;

public class bcc {
    public static final aej aP = xr.Xf;
    private final kki fq;
    private final kwk aHN;
    private final hts aHI;
    private final eys bwK = new eys();
    private final eys bwL = new eys();
    private final aps bwM = new hsn(this);
    private final hcz bwN = new hsm(this);
    private SFGUID bwO;
    private bie[] bwP;
    private aur bwQ;
    private boolean bwR;

    public bcc(kki kki2, kwk kwk2, hts hts2) {
        this.fq = kki2;
        this.aHN = kwk2;
        this.aHI = hts2;
        this.d(true);
    }

    public void dispose() {
        this.d(false);
        assert (this.bwK.isEmpty());
    }

    public final boolean a(ixw ixw2) {
        if (this.bwO == null) {
            return false;
        }
        if (!ixw2.cC().equals(this.bwO)) {
            return false;
        }
        this.bwP = null;
        this.bwQ = null;
        this.bwK.aKM();
        return true;
    }

    public final boolean Is() {
        return this.bwP != null;
    }

    public final bie[] It() {
        assert (this.Is());
        return this.bwP;
    }

    public final aur Iu() {
        assert (this.Is());
        return this.bwQ;
    }

    public final boolean a(ge ge2, gft gft2, aur aur2) {
        aur aur3 = (aur)ge2.a(aur2);
        if (aur3 == null) {
            return this.a(gft2, aur2);
        }
        while (aur3 != null) {
            if (this.a(ge2, gft2, aur3)) {
                return true;
            }
            aur3 = (aur)ge2.b(aur3);
        }
        return false;
    }

    public final boolean a(gft gft2, aur aur2) {
        if (gft2 == null || aur2 == null) {
            return false;
        }
        if (!gft2.d(aur2)) {
            return false;
        }
        aax aax2 = aur2.eo(gft2.bdE().gQ());
        if (aax2 == null) {
            return false;
        }
        hou[] houArray = gft2.e(aax2);
        assert (houArray != null);
        int[] nArray = gft2.c(aax2);
        assert (nArray != null);
        assert (houArray.length == nArray.length) : houArray.length;
        for (int i2 = 0; i2 < houArray.length; ++i2) {
            if (nArray[i2] >= houArray[i2].jW) continue;
            return false;
        }
        return true;
    }

    public final void Iv() {
        ady ady2 = ady.d(this.fq.kyT, this.aHN.gQ);
        ady2.aml = true;
        this.fq.kyU.l(ady2);
    }

    public final gve Iw() {
        return this.bwK;
    }

    public final gve Ix() {
        return this.bwL;
    }

    public final void a(bie bie2, aur aur2, int n2) {
        cgs cgs2 = cgs.d(this.fq.kyT);
        cgs2.SkillType = bie2.Type;
        cgs2.ConfigType = 16;
        cgs2.dBD = aur2.Type;
        cgs2.dBE = n2;
        cgs2.hD(this.aHN.gQ);
        this.fq.kyU.l(cgs2);
    }

    public final boolean Iy() {
        return this.bwR;
    }

    private void a(SFGUID sFGUID, int[] nArray, int n2) {
        assert (this.bwP == null);
        this.bwO = sFGUID;
        LinkedList<bie> linkedList = new LinkedList<bie>();
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            int n3 = nArray[i2];
            bie bie2 = bie.hP(n3);
            linkedList.add(bie2);
        }
        this.bwP = new bie[linkedList.size()];
        linkedList.toArray(this.bwP);
        this.bwQ = aur.gb(n2);
        this.bwK.aKM();
    }

    private void Fb() {
        boolean bl2 = false;
        izs izs2 = this.aHI.bxi();
        if (izs2.jrg && izs2.jrf.hWb.c(bie.ctR)) {
            bl2 = true;
        }
        if (bl2 != this.bwR) {
            this.bwR = bl2;
            this.bwL.aKM();
        }
    }

    private void d(boolean bl2) {
        this.fq.dIH.a(bl2, adp.class, this.bwM);
        this.aHI.bxh().a(bl2, this.bwN);
    }

    static /* synthetic */ void a(bcc bcc2, SFGUID sFGUID, int[] nArray, int n2) {
        bcc2.a(sFGUID, nArray, n2);
    }

    static /* synthetic */ void a(bcc bcc2) {
        bcc2.Fb();
    }
}

