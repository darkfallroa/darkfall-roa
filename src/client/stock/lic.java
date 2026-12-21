// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;

class lic
implements ndf {
    final /* synthetic */ lhy bccn;

    lic(lhy lhy2) {
        this.bccn = lhy2;
    }

    public final void aac(lni lni2) {
        this.bccn.bccg = lni2;
        switch (lni2.bdtm) {
            case 256: 
            case 260: {
                int n = lni2.bdtn;
                int n2 = lni2.bdto & 0xFFFF;
                boolean bl = (lni2.bdto & 0x40000000) != 0;
                this.bccn.abs(n, true);
                Set set2 = EnumSet.copyOf(this.bccn.bccd);
                set2.removeAll(SFKeyModifier.SetOfLeftAndRightOnes);
                set2 = Collections.unmodifiableSet(set2);
                for (int i = 0; i < n2; ++i) {
                    this.bccn.aac(n, bl, set2);
                    bl = true;
                }
                break;
            }
            case 257: 
            case 261: {
                int n = lni2.bdtn;
                this.bccn.abs(n, false);
                this.bccn.deg(n);
                break;
            }
            case 258: {
                char c = (char)lni2.bdtn;
                int n = lni2.bdto & 0xFFFF;
                for (int i = 0; i < n; ++i) {
                    this.bccn.aaf(c);
                }
                break;
            }
            case 512: {
                this.djm(lni2.bdto);
                break;
            }
            case 515: {
                this.djm(lni2.bdto);
                this.bccn.bfd(true);
                break;
            }
            case 518: {
                this.djm(lni2.bdto);
                this.bccn.bfe(true);
                break;
            }
            case 521: {
                this.djm(lni2.bdto);
                this.bccn.bff(true);
                break;
            }
            case 513: {
                this.djm(lni2.bdto);
                this.bccn.bfd(false);
                break;
            }
            case 514: {
                this.djm(lni2.bdto);
                this.bccn.oyz();
                break;
            }
            case 516: {
                this.djm(lni2.bdto);
                this.bccn.bfe(false);
                break;
            }
            case 517: {
                this.djm(lni2.bdto);
                this.bccn.oza();
                break;
            }
            case 519: {
                this.djm(lni2.bdto);
                this.bccn.bff(false);
                break;
            }
            case 520: {
                this.djm(lni2.bdto);
                this.bccn.ozb();
                break;
            }
            case 522: {
                this.djm(lni2.bdto);
                int n = lni2.bdtn >> 16;
                if ((n /= 120) == 0) break;
                this.bccn.def(n);
                break;
            }
            case 81: 
            case 269: 
            case 270: 
            case 271: 
            case 642: {
                if (lhy.aab(this.bccn) == null) break;
                lhy.aac(this.bccn).aab(lni2);
                break;
            }
        }
        this.bccn.bccg = null;
    }

    private void djm(int n) {
        int n2 = n & 0xFFFF;
        int n3 = n >> 16;
        float f = SFDarkfallConfig.bpjc;
        n2 = (int)((float)n2 / f);
        n3 = (int)((float)n3 / f);
        if (n2 == this.bccn.bcce && n3 == this.bccn.bccf) {
            return;
        }
        this.bccn.bcce = n2;
        this.bccn.bccf = n3;
        this.bccn.abm(new SFPoint(n2, n3));
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aac((lni)object);
    }
}

