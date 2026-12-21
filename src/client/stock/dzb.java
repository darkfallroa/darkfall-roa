// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFDarkfallConfig;

public class dzb {
    private boolean Initialized = false;
    private duw znh = null;
    private List aaqw = null;
    private List aaqv = null;
    private List aaqx = null;

    public dzb(duw duw2) {
        this.znh = duw2;
    }

    public void cleanUp() {
        this.Initialized = false;
        this.aaqw = null;
        this.aaqv = null;
        this.aaqx = null;
    }

    public void initialize() {
        assert (!this.Initialized);
        if (!SFDarkfallConfig.sal() || SFDarkfallConfig.saf() || !this.znh.ano()) {
            // empty if block
        }
        if (!this.znh.ano()) {
            Object object;
            int n;
            int n2;
            if (this.aaqx != null) {
                n2 = this.aaqx.size();
                for (n = 0; n < n2; ++n) {
                    object = (dzd)this.aaqx.get(n);
                    this.znh.aai(((dzd)object).grl(), ((dzd)object).kfe());
                }
            }
            if (this.aaqw != null) {
                n2 = this.aaqw.size();
                for (n = 0; n < n2; ++n) {
                    object = (dyw)this.aaqw.get(n);
                    dyx dyx2 = ((dyw)object).kex();
                    this.znh.aab(dyx2.grl(), dyx2.gra(), ((dyw)object).grb()[0]);
                }
            }
            if (this.aaqv != null) {
                n2 = this.aaqv.size();
                for (n = 0; n < n2; ++n) {
                    object = (dyz)this.aaqv.get(n);
                    this.znh.aaa(((dyz)object).grl(), ((dyz)object).gtz(), ((dyz)object).gty(), ((dyz)object).gra());
                    if (((dyz)object).grh() == null) continue;
                    this.znh.aaa(((dyz)object).grl(), ((dyz)object).gra(), ((dyz)object).grh());
                }
            }
        }
        this.Initialized = true;
    }

    public void aaa(dyw dyw2) {
        if (dyw2 == null) {
            return;
        }
        if (this.aaqw == null) {
            this.aaqw = ner.dwb(2);
        }
        dyx dyx2 = dyw2.kex();
        int n = this.aaa(dyx2);
        dyw dyw3 = null;
        if (n >= 0) {
            dyw3 = (dyw)this.aaqw.remove(n);
        }
        this.aaqw.add(dyw2);
        if (this.znh.ano()) {
            if (dyw3 == null) {
                // empty if block
            }
        } else {
            if (!this.Initialized) {
                return;
            }
            this.znh.aab(dyx2.grl(), dyx2.gra(), dyw2.grb()[0]);
        }
    }

    public void aab(dyz dyz2) {
        if (dyz2 == null) {
            return;
        }
        assert (dyz2.grl() >= 0);
        assert (dyz2.gra() >= 0);
        if (this.aaqv == null) {
            this.aaqv = ner.dwb(2);
        }
        int n = this.afm(dyz2.grl(), dyz2.gra());
        dyz dyz3 = null;
        if (n >= 0) {
            dyz3 = (dyz)this.aaqv.remove(n);
        }
        this.aaqv.add(dyz2);
        if (this.znh.ano()) {
            if (dyz3 == null) {
                // empty if block
            }
        } else {
            if (!this.Initialized) {
                return;
            }
            this.znh.aaa(dyz2.grl(), dyz2.gtz(), dyz2.gty(), dyz2.gra());
            if (dyz2.grh() != null) {
                this.znh.aaa(dyz2.grl(), dyz2.gra(), dyz2.grh());
            }
        }
    }

    public void aaa(dzd dzd2) {
        if (dzd2 == null) {
            return;
        }
        if (this.aaqx == null) {
            this.aaqx = ner.dwb(4);
        }
        int n = this.cgt(dzd2.grl());
        dzd dzd3 = null;
        if (n >= 0) {
            dzd3 = (dzd)this.aaqx.remove(n);
        }
        this.aaqx.add(dzd2);
        if (this.znh.ano()) {
            if (dzd3 == null) {
                // empty if block
            }
        } else {
            if (!this.Initialized) {
                return;
            }
            this.znh.aai(dzd2.grl(), dzd2.kfe());
        }
    }

    public void aac(dyz dyz2) {
        if (dyz2 == null) {
            return;
        }
        assert (dyz2.grl() >= 0);
        assert (dyz2.gra() >= 0);
        int n = this.afm(dyz2.grl(), dyz2.gra());
        if (n < 0) {
            return;
        }
        dyz dyz3 = (dyz)this.aaqv.remove(n);
        if (!this.znh.ano()) {
            // empty if block
        }
    }

    public void aab(int n, int n2, dyy dyy2) {
        if (n < 0) {
            return;
        }
        if (n2 < 0) {
            return;
        }
        if (dyy2 == null) {
            return;
        }
        int n3 = this.afm(n, n2);
        if (n3 < 0) {
            return;
        }
        dyz dyz2 = (dyz)this.aaqv.get(n3);
        if (dyz2.grh() == null) {
            dyz2.aaa(dyy2);
        } else {
            if ((dyy2.fmf() & 1) > 0) {
                dyz2.grh().aaa(dyy2.key());
            }
            if ((dyy2.fmf() & 2) > 0) {
                dyz2.grh().aab(dyy2.kez());
            }
            if ((dyy2.fmf() & 4) > 0) {
                dyz2.grh().abu(dyy2.ghz());
            }
        }
        if (!this.znh.ano()) {
            this.znh.aaa(dyz2.grl(), dyz2.gra(), dyz2.grh());
        }
    }

    private int aaa(dyx dyx2) {
        assert (this.aaqw != null);
        assert (dyx2 != null);
        int n = this.aaqw.size();
        for (int i = 0; i < n; ++i) {
            dyw dyw2 = (dyw)this.aaqw.get(i);
            if (!dyw2.kex().equals(dyx2)) continue;
            return i;
        }
        return -1;
    }

    private int afm(int n, int n2) {
        assert (this.aaqv != null);
        assert (n >= 0);
        assert (n2 >= 0);
        int n3 = this.aaqv.size();
        for (int i = 0; i < n3; ++i) {
            dyz dyz2 = (dyz)this.aaqv.get(i);
            if (dyz2.grl() != n) continue;
            if (dyz2.gty()) {
                return i;
            }
            if (dyz2.gra() != n2) continue;
            return i;
        }
        return -1;
    }

    private int cgt(int n) {
        assert (this.aaqx != null);
        assert (n >= 0);
        int n2 = this.aaqx.size();
        for (int i = 0; i < n2; ++i) {
            dzd dzd2 = (dzd)this.aaqx.get(i);
            if (dzd2.grl() != n) continue;
            return i;
        }
        return -1;
    }
}

