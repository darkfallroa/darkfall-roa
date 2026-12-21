// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGUID;

public class cdk {
    private static final boolean onz = true;
    private cdb ooa = null;
    private Map grx = ner.rzk();
    private cem oob = null;
    private ngg ooc = null;
    protected double ood = 0.0;

    public cdk(cdb cdb2) {
        assert (cdb2 != null);
        assert (cdb2.getGUID() != null);
        this.ooa = cdb2;
        cek cek2 = new cek();
        cek2.ath(this.ooa.getGUID());
        this.oob = new cem();
        this.oob.aab(cek2);
    }

    public final Map fok() {
        return this.grx;
    }

    public final boolean fol() {
        return this.asq(this.oob.frw().getGUID());
    }

    public final boolean fom() {
        if (this.ooc == null) {
            return false;
        }
        boolean bl = this.aaa(this.oob.frw().getGUID(), this.ooc);
        if (!bl) {
            return false;
        }
        this.ooc = null;
        return true;
    }

    public final boolean fon() {
        return this.ala(false);
    }

    public final boolean ala(boolean bl) {
        if (this.ooc != null) {
            return false;
        }
        if (bl && this.foo()) {
            return false;
        }
        this.ooc = this.ass(this.oob.frw().getGUID());
        return this.ooc != null;
    }

    public final boolean aso(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (this.asq(sFGUID)) {
            return false;
        }
        cem cem2 = this.asu(sFGUID);
        if (cem2 != null) {
            assert (cem2.frw() != null);
            assert (cem2.frw() instanceof cek);
            assert (((cek)cem2.frw()).frs() == null);
            if (cem2.frx()) {
                return false;
            }
        }
        return true;
    }

    public final ngg asp(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (!this.ooa.arx(sFGUID)) {
            return null;
        }
        this.fop();
        cem cem2 = this.asu(sFGUID);
        if (cem2 == null) {
            return null;
        }
        assert (cem2.frw() != null);
        assert (cem2.frw() instanceof cek);
        cek cek2 = (cek)cem2.frw();
        if (cek2.frs() == null) {
            return null;
        }
        return cek2.frs().osf;
    }

    public final boolean foo() {
        this.fop();
        return this.oob.frx();
    }

    public final boolean asq(SFGUID sFGUID) {
        return this.aaw(sFGUID, true);
    }

    public final boolean asr(SFGUID sFGUID) {
        if (sFGUID == null) {
            return false;
        }
        if (!this.ooa.arx(sFGUID)) {
            return false;
        }
        this.fop();
        cem cem2 = (cem)this.grx.get(sFGUID);
        return cem2 != null && cem2.frw() != null && cem2.frw() instanceof cek;
    }

    public final boolean aaw(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            return false;
        }
        if (!this.ooa.arx(sFGUID)) {
            return false;
        }
        this.fop();
        cfc cfc2 = this.ooa.fmi().atj(sFGUID);
        if (cfc2 == null) {
            return false;
        }
        int n = cfc2.ftp().size();
        for (int i = 0; i < n; ++i) {
            cem cem2;
            cem cem3 = (cem)cfc2.ftp().get(i);
            SFGUID sFGUID2 = cem3.frw().getGUID();
            if (i == n - 1) {
                assert (cem3.frw() instanceof cez);
                assert (cem3.frw().getGUID().equals(this.ooa.getGUID()));
                if (!bl) break;
            }
            if ((cem2 = this.asu(sFGUID2)) == null) continue;
            assert (cem2.frw() != null);
            assert (cem2.frw().getGUID() != null);
            assert (cem2.frw() instanceof cek);
            cek cek2 = (cek)cem2.frw();
            if (cek2.frs() == null) continue;
            if (!cek2.frs().osh) {
                double d = this.ooa.getMessageDelegator().fcs().TotalTime;
                if (d < this.ood + 1.0) {
                    this.aaa(sFGUID, ((cek)cem2.frw()).frs().osf);
                    this.ood = 0.0;
                    return false;
                }
                this.ood = d;
            }
            return true;
        }
        return false;
    }

    public final boolean aaa(SFGUID sFGUID, ngg ngg2) {
        if (sFGUID == null) {
            return false;
        }
        if (ngg2 == null) {
            return false;
        }
        if (!ngg2.equals(this.ooc) && sFGUID.equals(this.ooa.getGUID())) {
            return ((cff)this.ooa.fme()).aad(ngg2);
        }
        this.fop();
        cem cem2 = this.asu(sFGUID);
        if (cem2 == null) {
            return false;
        }
        assert (cem2.frw() != null);
        assert (cem2.frw() instanceof cek);
        cek cek2 = (cek)cem2.frw();
        if (cek2.frs() == null) {
            return false;
        }
        if (!cek2.frs().osg.equals(sFGUID)) {
            return false;
        }
        if (!cek2.frs().osf.equals(ngg2)) {
            return false;
        }
        cek2.aaa(null);
        return true;
    }

    public final ngg ass(SFGUID sFGUID) {
        return this.aax(sFGUID, false);
    }

    public final ngg aax(SFGUID sFGUID, boolean bl) {
        if (sFGUID == null) {
            return null;
        }
        if (this.asq(sFGUID)) {
            return null;
        }
        cem cem2 = this.asu(sFGUID);
        if (cem2 == null) {
            cem2 = this.ast(sFGUID);
            if (cem2 == null) {
                return null;
            }
        } else {
            assert (cem2.frw() != null);
            assert (cem2.frw() instanceof cek);
            assert (((cek)cem2.frw()).frs() == null);
            if (cem2.frx()) {
                return null;
            }
        }
        cek cek2 = (cek)cem2.frw();
        cek2.aaa(new cev(sFGUID, bl));
        return cek2.frs().osf;
    }

    public final boolean aab(SFGUID sFGUID, ngg ngg2) {
        if (sFGUID == null) {
            return false;
        }
        if (ngg2 == null) {
            return false;
        }
        ngg ngg3 = this.asp(sFGUID);
        if (ngg3 == null) {
            return false;
        }
        return ngg3.equals(ngg2);
    }

    private void fop() {
        assert (this.oob != null);
        assert (this.oob.frw() != null);
        this.aaa(this.oob);
    }

    private boolean aaa(cem cem2) {
        Object object;
        assert (cem2 != null);
        assert (cem2.frw() != null);
        assert (cem2.frw() instanceof cek);
        if (cem2.frx()) {
            object = cem2.frv().iterator();
            while (object.hasNext()) {
                cem cem3 = (cem)object.next();
                boolean bl = this.aaa(cem3);
                if (!bl) continue;
                cek cek2 = (cek)cem3.frw();
                assert (!cek2.frt());
                assert (this.grx.containsKey(cek2.getGUID()));
                this.grx.remove(cem3.frw().getGUID());
                object.remove();
            }
        }
        if (((cek)(object = (cek)cem2.frw())).frt()) {
            return false;
        }
        return !cem2.frx();
    }

    private cem ast(SFGUID sFGUID) {
        assert (sFGUID != null);
        cfc cfc2 = this.ooa.fmi().atj(sFGUID);
        if (cfc2 == null) {
            return null;
        }
        cem cem2 = null;
        for (int i = 0; i < cfc2.ftp().size(); ++i) {
            cem cem3 = (cem)cfc2.ftp().get(i);
            assert (cem3.frw() != null);
            assert (cem3.frw().getGUID() != null);
            cem cem4 = this.asu(cem3.frw().getGUID());
            if (cem4 != null) {
                assert (cem2 != null);
                assert (cem2.frw() != null);
                assert (cem2.frw().getGUID() != null);
                assert (cem2.frw() instanceof cek);
                assert (((cek)cem2.frw()).frs() == null);
                cem4.aaj(cem2);
                break;
            }
            cek cek2 = new cek();
            cek2.ath(cem3.frw().getGUID());
            cem4 = new cem();
            cem4.aab(cek2);
            cek2.aab(cem4);
            this.grx.put(cek2.getGUID(), cem4);
            if (cem2 != null) {
                cem4.aaj(cem2);
            }
            cem2 = cem4;
        }
        cem cem5 = this.asu(sFGUID);
        assert (cem5 != null);
        assert (cem5.frw() != null);
        assert (cem5.frw().getGUID().equals(sFGUID));
        assert (cem5.fru() != null);
        return cem5;
    }

    private cem asu(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        if (this.oob.frw().getGUID() != null && this.oob.frw().getGUID().equals(sFGUID)) {
            return this.oob;
        }
        return (cem)this.grx.get(sFGUID);
    }
}

