// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jam
extends kzf {
    private static final float atae = 1.75f;
    private final ndk ataf = new jan(this);
    final jat atag;
    public final lgj atah;
    final boolean atai;
    final Map cfqh;
    final Map cfqi = new HashMap();
    final Map cfqj = new HashMap();
    boolean Initialized;
    private jap[] ataj = new jap[0];
    private int[] atak;
    private int atal;
    Set cstn = Collections.emptySet();
    boolean csto;
    double cuwy = -1.0;
    private static final double cuxf = 0.06666666666666667;
    final ndk cuxg = new jao(this);

    SFGuiDarkfall nbj() {
        return (SFGuiDarkfall)this.axfv;
    }

    nkh aal(SFSkillExtension$ExtensionType sFSkillExtension$ExtensionType) {
        switch (sFSkillExtension$ExtensionType) {
            case ALLOW_JUMPING: {
                return this.nbj().annr.awmn;
            }
            case EXTRA_DAMAGE: {
                return this.nbj().annr.awmo;
            }
            case FASTER_MISSILE: {
                return this.nbj().annr.awmp;
            }
            case LONGER_MAX_TRAVEL: {
                return this.nbj().annr.awmq;
            }
        }
        nhv.aav(5, "SFComponentTreeOfSkills", "getExtensionTexture() Unhandled extensiontype provided: " + String.valueOf((Object)sFSkillExtension$ExtensionType));
        return nkh.btxu;
    }

    protected void aaq(hsa hsa2) {
        hsa hsa3 = hsa.cxo(SFSkillConstants.wbg);
        if (hsa3 != null && hsa2 != null && this.bavf.abk(hsa3) && hsa2.aac((SFGuiItemClass)this.bavf.abj(hsa3))) {
            this.afn(hsa2);
        }
    }

    public final void aaa(hsa hsa2, nkh nkh2, SFColorRGBA sFColorRGBA) {
        this.cfqi.put(hsa2, nkh2);
        this.cfqj.put(hsa2, sFColorRGBA);
    }

    protected jam(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, jat jat2, boolean bl, nky nky2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, jat2, bl, nky2, null);
    }

    protected jam(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, jat jat2, boolean bl, nky nky2, Map map2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, jat2, bl, new lgk(nky2, 2), map2);
    }

    private jam(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, jat jat2, boolean bl, lgj lgj2, Map map2) {
        super((kbr)sFGuiDarkfall, string, sFPoint, sFSize, jat2.atbi, lgj2, new int[]{250, 150});
        this.atag = jat2;
        this.atah = lgj2;
        this.atai = bl;
        this.cfqh = map2;
        this.bgl(false);
    }

    public final lgj nrk() {
        return (lgj)this.bavf;
    }

    public final void dav(int n) {
        int n2 = this.bavh.oyc();
        int n3 = this.bavh.dee(0);
        int n4 = n2 - n3;
        n3 = n - n4;
        n3 = Math.max(n3, this.bavd.bavs.baza);
        this.bavh.aho(0, n3);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        for (int i = 0; i < this.ataj.length; ++i) {
            if (this.ataj[i] == null) continue;
            this.ataj[i].dispose();
            this.ataj[i] = null;
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void aag(int n, int n2, int n3, int n4) {
        assert (this.Initialized);
        assert (n2 >= 0 && n2 <= n4);
        assert (n >= 0 && n <= n3);
        int n5 = n3 - n + 1;
        int n6 = this.ataj.length;
        if (n5 != n6) {
            for (int i = n5; i < n6; ++i) {
                if (this.ataj[i] != null) {
                    this.ataj[i].dispose();
                }
                this.ataj[i] = null;
            }
            jap[] japArray = new jap[n5];
            System.arraycopy(this.ataj, 0, japArray, 0, Math.min(n6, n5));
            this.ataj = japArray;
        }
        int n7 = this.bavf.nqw();
        this.atak = new int[n7];
        this.atal = 0;
        for (int i = 1; i < this.atak.length; ++i) {
            int n8;
            this.atak[i] = n8 = this.aan(SFDimension.HORIZONTAL, i);
            this.atal += n8;
        }
        super.aag(n, n2, n3, n4);
    }

    @Override
    protected void aab(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        assert (this.Initialized);
        assert (nfe.dwt(n2 + n4));
        int n9 = n3 - n;
        hsa hsa2 = (hsa)this.dhx(n3);
        assert (hsa2 != null);
        if (this.ataj[n9] == null || !this.aad(hsa2).isAssignableFrom(this.ataj[n9].getClass())) {
            if (this.ataj[n9] != null) {
                this.ataj[n9].dispose();
            }
            jap jap2 = this.aac(hsa2) ? new jas(this, n9) : new jar(this, n9);
            this.ataj[n9] = jap2;
        }
        this.atak[0] = n7 - this.atal;
        this.ataj[n9].aaa(hsa2, n + n9, n5, n6, this.atak, n7, n8);
    }

    protected int aaa(int n, hsa hsa2) {
        int n2;
        assert (nfe.dwt(n));
        if (this.aac(hsa2)) {
            n2 = this.nrl().annr.aniv;
        } else {
            Objects.requireNonNull(this.nrl().annr);
            Objects.requireNonNull(this.nrl().annr);
            n2 = 10 + 40;
        }
        return n2;
    }

    protected final boolean aac(hsa hsa2) {
        return !this.bave.abc(hsa2);
    }

    protected final SFGuiDarkfall nrl() {
        return (SFGuiDarkfall)this.axfv;
    }

    protected final SFGuiManagerDarkfall nrm() {
        return this.nrl().mfz();
    }

    private Class aad(hsa hsa2) {
        return this.aac(hsa2) ? jas.class : jar.class;
    }

    private void bal(boolean bl) {
        this.prj().aaa(bl, this.ataf);
    }

    static int fpn(int n) {
        return qsz.fbf(n) > 0 ? 50 : 100;
    }

    public final void acd(Set set2) {
        this.cstn = set2 == null ? Collections.emptySet() : set2;
        this.cuwy = this.axfv.axkj.ryj();
        this.psm();
        if (this.cstn.isEmpty() || this.csto) {
            return;
        }
        this.csto = true;
        this.axfv.axkj.aag(this.cuxg);
    }

    final boolean aar(hsa hsa2) {
        return hsa2 != null && this.cstn != null && this.cstn.contains(hsa2.Type);
    }

    @Override
    protected /* synthetic */ int aaf(int n, Object object) {
        return this.aaa(n, (hsa)object);
    }

    @Override
    protected /* synthetic */ void afm(Object object) {
        this.aaq((hsa)object);
    }
}

