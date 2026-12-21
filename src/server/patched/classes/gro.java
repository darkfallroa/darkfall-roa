// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class gro {
    private final evm hCg;
    private final boolean hCh;
    private Map hCi = kvs.cgz();
    private cir nj = new cir();
    private List hCj = kvs.Il((int)5);
    private int hCk = 1;
    private static dux si = hsj.bvG();
    private boolean hCl = false;

    public gro(evm evm2) {
        this.hCg = evm2;
        this.hCh = this.hCg.axn() instanceof drx;
    }

    public boolean if(SFGUID sFGUID) {
        return this.hCi.containsKey(sFGUID);
    }

    public boolean ig(SFGUID sFGUID) {
        klw klw2 = (klw)this.hCi.get(sFGUID);
        if (klw2 == null) {
            return false;
        }
        return klw2.eta.btN();
    }

    public void doTick(SFGameTime sFGameTime) {
        drx drx2;
        if (this.hCh && !(drx2 = (drx)this.hCg.axn()).iH().LI().isAlive()) {
            return;
        }
        this.S(sFGameTime);
        this.hCl = false;
    }

    public klw ih(SFGUID sFGUID) {
        return (klw)this.hCi.get(sFGUID);
    }

    public boolean h(igd igd2) {
        if (igd2 == null) {
            dkh.c((int)5, (String)"SFModifierManager", (String)"registerModifier() Modifier to register is null.");
            return false;
        }
        if (igd2.bDA() <= 0.0 && !igd2.btN()) {
            dkh.c((int)5, (String)"SFModifierManager", (String)"registerModifier() ExpirationTime of modifier is invalid.");
            return false;
        }
        if (igd2.bDJ() && igd2.bDB() <= 0) {
            dkh.c((int)5, (String)"SFModifierManager", (String)"registerModifier() NumberOfTicks of modifier is invalid.");
            return false;
        }
        if (this.hCi.containsKey(igd2.getGUID())) {
            dkh.c((int)5, (String)"SFModifierManager", (String)("registerModifier() Modifier with GUID=" + igd2.getGUID() + " is already registered."));
            igd igd3 = ((klw)this.hCi.get((Object)igd2.getGUID())).eta;
            dkh.c((int)5, (String)"SFModifierManager", (String)("registerModifier() Current: " + igd3));
            dkh.c((int)5, (String)"SFModifierManager", (String)("registerModifier() New: " + igd2));
            return false;
        }
        klw klw2 = new klw();
        klw2.kzT = this.biU();
        klw2.eta = igd2;
        klw2.StartTime = this.hCg.axn().getMessageDelegator().yx().TotalTime;
        if (igd2 instanceof dsr) {
            dsr dsr2 = (dsr)igd2;
            if (dsr2.bDB() > 0) {
                if (dsr2.btN()) {
                    klw2.kzU = 0;
                    klw2.kzV = 1.0f / (float)(dsr2.bDB() + 1);
                    klw2.kzW = klw2.StartTime + klw2.kzV;
                } else {
                    klw2.kzU = igd2.bDB();
                    klw2.kzV = igd2.bDA() / (double)(klw2.kzU + 1);
                    klw2.kzW = klw2.StartTime + klw2.kzV;
                }
            } else if (dsr2.btN()) {
                klw2.kzU = 0;
                klw2.kzV = 0.0;
                klw2.kzW = -2.0;
            } else {
                klw2.kzU = 0;
                klw2.kzV = igd2.bDA();
                klw2.kzW = klw2.StartTime + klw2.kzV;
            }
        } else if (igd2.btN()) {
            klw2.kzU = 0;
            klw2.kzV = 0.0;
            klw2.kzW = -2.0;
        } else {
            klw2.kzU = 0;
            klw2.kzV = igd2.bDA();
            klw2.kzW = klw2.StartTime + klw2.kzV;
        }
        this.hCi.put(igd2.getGUID(), klw2);
        if (!klw2.btN()) {
            this.nj.a(klw2.kzW, (Object)klw2);
        }
        this.hCg.a(igd2, klw2.kzT);
        return true;
    }

    public void z(SFGUID sFGUID, int n) {
        if (sFGUID == null) {
            dkh.c((int)5, (String)"SFModifierManager", (String)"removeMeleePowerEffect() CauseObjectGUID is null.");
            return;
        }
        if (n <= 0) {
            dkh.c((int)5, (String)"SFModifierManager", (String)"removeMeleePowerEffect() SessionID is invalid.");
            return;
        }
        if (this.hCi.isEmpty()) {
            return;
        }
        Iterator iterator = this.hCi.values().iterator();
        while (iterator.hasNext()) {
            bxz bxz2;
            klw klw2 = (klw)iterator.next();
            if (klw2.eta.bDH() || !(klw2.eta instanceof bxz) || !si.isDescendant((bxz2 = (bxz)klw2.eta).es(), mk.uv) || bxz2.bDC().equals((Object)sFGUID) && bxz2.BO() == n) continue;
            iterator.remove();
            if (!klw2.btN()) {
                assert (klw2.kzW > 0.0);
                klw klw3 = (klw)this.nj.b(klw2.kzW, (Object)klw2);
                if (klw3 == null) {
                    dkh.c((int)5, (String)"SFModifierManager", (String)("removeMeleePowerEffect() Could not find timer for modifier " + bxz2.getGUID()));
                    assert (false);
                }
            }
            this.hCg.b((igd)bxz2, klw2.kzT);
            if (!(bxz2 instanceof dsr)) continue;
            this.hCg.a((dsr)bxz2, bxz2.DY());
        }
    }

    public void biR() {
        this.dfClearDowned(0);
    }

    public void xf(int n) {
        if (n < 0) {
            dkh.c((int)5, (String)"SFModifierManager", (String)"removeModifiersFromAttribute() AttributeType is invalid.");
            return;
        }
        if (this.hCi.isEmpty()) {
            return;
        }
        if (n > 0) {
            // empty if block
        }
        Iterator iterator = this.hCi.values().iterator();
        while (iterator.hasNext()) {
            klw klw2 = (klw)iterator.next();
            if (klw2.eta.bDH()) continue;
            if (!(klw2.eta instanceof bxz)) {
                dkh.c((int)5, (String)"SFModifierManager", (String)("removeModifiersFromAttribute() Modifier is not an attributemodifier: " + klw2.eta.getClass().getName()));
                continue;
            }
            bxz bxz2 = (bxz)klw2.eta;
            if (n > 0 && bxz2.DY() != n) continue;
            iterator.remove();
            if (!klw2.btN()) {
                assert (klw2.kzW > 0.0);
                klw klw3 = (klw)this.nj.b(klw2.kzW, (Object)klw2);
                if (klw3 == null) {
                    this.hCl = true;
                }
            }
            this.hCg.b((igd)bxz2, klw2.kzT);
            if (bxz2 instanceof cfs) {
                this.hCg.a((cfs)bxz2, bxz2.DY());
                continue;
            }
            if (bxz2 instanceof dsr) {
                this.hCg.a((dsr)bxz2, bxz2.DY());
                continue;
            }
            dkh.c((int)5, (String)"SFModifierManager", (String)("removeModifiersFromAttribute() Unhandled modifiertype: " + bxz2.getClass().getName()));
        }
    }

    public void biS() {
        if (this.hCi.isEmpty()) {
            return;
        }
        Iterator iterator = this.hCi.values().iterator();
        while (iterator.hasNext()) {
            klw klw2;
            klw klw3 = (klw)iterator.next();
            if (klw3.eta.bDH()) continue;
            iterator.remove();
            if (!klw3.btN()) {
                assert (klw3.kzW > 0.0);
                klw2 = (klw)this.nj.b(klw3.kzW, (Object)klw3);
                if (klw2 == null) {
                    dkh.c((int)5, (String)"SFModifierManager", (String)("removeModifiersOnDeath() Could not find timer for modifier " + klw3.eta.getGUID()));
                    assert (false);
                }
            }
            this.hCg.b(klw3.eta, klw3.kzT);
            if (klw3.eta instanceof cfs) {
                klw2 = (cfs)klw3.eta;
                this.hCg.a((cfs)klw2, klw2.DY());
            }
            if (!(klw3.eta instanceof dsr)) continue;
            klw2 = (dsr)klw3.eta;
            this.hCg.a((dsr)klw2, klw2.DY());
        }
    }

    public void xg(int n) {
        if (n <= 0) {
            dkh.c((int)5, (String)"SFModifierManager", (String)"removeModifiersWithEffect() EffectType is invalid.");
            return;
        }
        if (this.hCi.isEmpty()) {
            return;
        }
        Iterator iterator = this.hCi.values().iterator();
        while (iterator.hasNext()) {
            bxz bxz2;
            klw klw2 = (klw)iterator.next();
            if (klw2.eta.bDH() || !(klw2.eta instanceof bxz) || !si.isDescendant((bxz2 = (bxz)klw2.eta).es(), n)) continue;
            iterator.remove();
            if (!klw2.btN()) {
                assert (klw2.kzW > 0.0);
                klw klw3 = (klw)this.nj.b(klw2.kzW, (Object)klw2);
                if (klw3 == null) {
                    dkh.c((int)5, (String)"SFModifierManager", (String)("removeModifiersWithEffect() Could not find timer for modifier " + bxz2.getGUID()));
                    assert (false);
                }
            }
            this.hCg.b((igd)bxz2, klw2.kzT);
            if (!(bxz2 instanceof dsr)) continue;
            this.hCg.a((dsr)bxz2, bxz2.DY());
        }
    }

    public void biT() {
        if (this.hCi.isEmpty()) {
            return;
        }
        for (klw klw2 : this.hCi.values()) {
            dsr dsr2;
            if (!(klw2.eta instanceof dsr) || (dsr2 = (dsr)klw2.eta).DY() != 352 || dsr2.bDH() || si.isDescendant(dsr2.es(), mk.ue)) continue;
            dsr2.fd(0.0f);
            if (dsr2.bDJ()) continue;
            dsr2.ff(0.0f);
        }
    }

    public bxz ii(SFGUID sFGUID) {
        klw klw2 = (klw)this.hCi.remove(sFGUID);
        if (klw2 == null) {
            dkh.c((int)5, (String)"SFModifierManager", (String)("unregisterModifier() No timer mapped to ModifierGUID " + sFGUID));
            return null;
        }
        if (!klw2.btN()) {
            assert (klw2.kzW > 0.0);
            klw klw3 = (klw)this.nj.b(klw2.kzW, (Object)klw2);
            if (klw3 == null) {
                dkh.c((int)5, (String)"SFModifierManager", (String)("unregisterModifier() Could not find timer for modifier " + sFGUID));
                assert (false);
            }
        }
        this.hCg.b(klw2.eta, klw2.kzT);
        return (bxz)klw2.eta;
    }

    private void S(SFGameTime sFGameTime) {
        List list = this.nj.W(sFGameTime.TotalTime);
        if (list == null) {
            return;
        }
        this.hCj.clear();
        for (klw klw2 : list) {
            if (klw2.eta instanceof dsr) {
                dsr dsr2 = (dsr)klw2.eta;
                dsr2.xc();
                if (dsr2.btN()) {
                    klw2.kzW = sFGameTime.TotalTime + klw2.kzV;
                    this.nj.a(klw2.kzW, (Object)klw2);
                    this.hCg.c(dsr2);
                } else if (klw2.kzU == 0) {
                    this.hCj.add(dsr2);
                } else {
                    --klw2.kzU;
                    klw2.kzW = sFGameTime.TotalTime + klw2.kzV;
                    this.nj.a(klw2.kzW, (Object)klw2);
                    this.hCg.c(dsr2);
                }
                if (!this.hCl) continue;
                return;
            }
            this.hCj.add(klw2.eta);
        }
        int n = this.hCj.size();
        for (int i = 0; i < n; ++i) {
            this.c((igd)this.hCj.get(i));
            if (!this.hCl) continue;
            return;
        }
    }

    private void c(igd igd2) {
        klw klw2 = (klw)this.hCi.remove(igd2.getGUID());
        if (klw2 == null) {
            dkh.c((int)5, (String)"SFModifierManager", (String)("handleModifierTimedOut() Could not find modifier " + igd2.getGUID()));
            assert (false);
            return;
        }
        if (igd2 instanceof dsr && igd2.bDJ()) {
            dsr dsr2 = (dsr)igd2;
            dsr2.fd(dsr2.aue() - dsr2.auf());
        }
        this.hCg.c(igd2);
        this.hCg.b(klw2.eta, klw2.kzT);
    }

    private int biU() {
        int n = this.hCk++;
        return n;
    }

    public void BL() {
        dkh.c((int)1, (String)"SFModifierManager", (String)("dumpContent() Dumps the content for object " + this.hCg.axn().getGUID()));
        dkh.c((int)1, (String)"SFModifierManager", (String)"dumpContent() ModifierGUIDToTimerMap:");
        for (Map.Entry entry : this.hCi.entrySet()) {
            dkh.c((int)0, (String)"SFModifierManager", (String)("dumpContent() Modifier=" + entry.getKey()));
            dkh.c((int)0, (String)"SFModifierManager", (String)("dumpContent() Timer=" + entry.getValue()));
        }
        dkh.c((int)1, (String)"SFModifierManager", (String)"dumpContent() ");
        dkh.c((int)1, (String)"SFModifierManager", (String)"dumpContent() TimeToTimerMap:");
        this.nj.BL();
    }

    private void dfClearDowned(int n) {
        if (n < 0) {
            dkh.c((int)5, (String)"SFModifierManager", (String)"removeModifiersFromAttribute() AttributeType is invalid.");
            return;
        }
        if (this.hCi.isEmpty()) {
            return;
        }
        if (n > 0) {
            // empty if block
        }
        Iterator iterator = this.hCi.values().iterator();
        while (iterator.hasNext()) {
            klw klw2 = (klw)iterator.next();
            if (DfRoa64Food.keepWhileDowned(klw2.eta)) continue;
            if (!(klw2.eta instanceof bxz)) {
                dkh.c((int)5, (String)"SFModifierManager", (String)("removeModifiersFromAttribute() Modifier is not an attributemodifier: " + klw2.eta.getClass().getName()));
                continue;
            }
            bxz bxz2 = (bxz)klw2.eta;
            if (n > 0 && bxz2.DY() != n) continue;
            iterator.remove();
            if (!klw2.btN()) {
                assert (klw2.kzW > 0.0);
                klw klw3 = (klw)this.nj.b(klw2.kzW, (Object)klw2);
                if (klw3 == null) {
                    this.hCl = true;
                }
            }
            this.hCg.b((igd)bxz2, klw2.kzT);
            if (bxz2 instanceof cfs) {
                this.hCg.a((cfs)bxz2, bxz2.DY());
                continue;
            }
            if (bxz2 instanceof dsr) {
                this.hCg.a((dsr)bxz2, bxz2.DY());
                continue;
            }
            dkh.c((int)5, (String)"SFModifierManager", (String)("removeModifiersFromAttribute() Unhandled modifiertype: " + bxz2.getClass().getName()));
        }
    }
}

