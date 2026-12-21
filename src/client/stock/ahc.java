// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.util.SFGUID;

public class ahc {
    private final int dgm;
    private final alg dgn;
    private ekm MessageDelegator;
    private Map dgo = ner.rzk();
    private List dgp = ner.dwb(5);
    private int dgq = 0;
    private static final int anwm = 5;
    private int anwy = 0;
    private List dgr = ner.dwb(5);

    public ahc(alg alg2) {
        this.dgn = alg2;
        this.dgm = 50;
    }

    public final void aaa(ekm ekm2) {
        this.MessageDelegator = ekm2;
    }

    public final void afj(int n) {
        if (!this.dgr.isEmpty()) {
            Iterator iterator = this.dgr.iterator();
            while (iterator.hasNext()) {
                fex fex2 = (fex)iterator.next();
                awk awk2 = this.dgn.aet(fex2.ahco);
                if (awk2 == null) continue;
                iterator.remove();
                this.aaa(fex2);
            }
        }
        if (this.dgq <= n) {
            this.afk(n);
            this.dgq += this.dgm;
        }
    }

    public final void aaa(feu feu2) {
        switch (feu2.kor()) {
            case 20993: {
                this.aaa((fes)feu2);
                break;
            }
            case 20995: {
                this.aaa((few)feu2);
                break;
            }
            case 20996: {
                this.aaa((fex)feu2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void afk(int n) {
        boolean bl;
        if (this.dgo.isEmpty()) {
            return;
        }
        boolean bl2 = bl = this.anwy <= n;
        if (bl) {
            this.anwy = n + 5 * this.dgm;
        }
        for (aup aup2 : this.dgo.values()) {
            if (aup2.can() == SFStateObjectConstants$CompositeStateObjectTypes.PARTY_LINK_LEADER_INFO && !bl && !aup2.car()) continue;
            aup2.aaa(n, this.dgp);
            if (this.dgp.isEmpty()) {
                if (aup2.car()) {
                    aup2.aaw(this.dgp);
                    var5_5 = new asq[this.dgp.size()];
                    this.dgp.toArray(var5_5);
                    this.dgp.clear();
                    var6_6 = aup2.caq();
                    var8_8 = var6_6.size();
                    for (var7_7 = 0; var7_7 < var8_8; ++var7_7) {
                        var9_9 = (awx)var6_6.get(var7_7);
                        if (var9_9.has) continue;
                        this.aaa(var9_9.har, aup2.cao(), var5_5);
                        var9_9.has = true;
                    }
                }
            } else {
                var5_5 = new asq[this.dgp.size()];
                this.dgp.toArray(var5_5);
                this.dgp.clear();
                var6_6 = aup2.caq();
                var8_8 = var6_6.size();
                for (var7_7 = 0; var7_7 < var8_8; ++var7_7) {
                    var9_9 = (awx)var6_6.get(var7_7);
                    if (var9_9.has) {
                        this.aaa(var9_9.har, aup2.cao(), var5_5);
                        continue;
                    }
                    aup2.aaw(this.dgp);
                    asq[] asqArray = new asq[this.dgp.size()];
                    this.dgp.toArray(asqArray);
                    this.dgp.clear();
                    this.aaa(var9_9.har, aup2.cao(), asqArray);
                    var9_9.has = true;
                }
            }
            aup2.aez(false);
        }
    }

    private void aaa(fes fes2) {
        SFStateObjectConstants$CompositeStateObjectTypes sFStateObjectConstants$CompositeStateObjectTypes = fes2.kxd();
        if (sFStateObjectConstants$CompositeStateObjectTypes == null) {
            return;
        }
        switch (sFStateObjectConstants$CompositeStateObjectTypes) {
            case CONQUEST_RABBIT_INFO: {
                if (fes2.dho == null) {
                    nhv.aav(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(CRI) MeshObjectGUID is null.");
                    return;
                }
                if (fes2.drz == null) {
                    nhv.aav(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(CRI) TitleCollectionGUID is null.");
                    return;
                }
                awk awk2 = this.dgn.aet(fes2.dho);
                if (awk2 == null) {
                    nhv.aav(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(CRI) MeshStateObject " + String.valueOf(fes2.dho) + " was not found.");
                    return;
                }
                awk awk3 = this.dgn.aet(fes2.drz);
                if (awk3 == null) {
                    nhv.aav(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(CRI) TitleCollectionStateObject " + String.valueOf(fes2.drz) + " was not found.");
                    return;
                }
                aup aup2 = new aup(sFStateObjectConstants$CompositeStateObjectTypes);
                aup2.alp(fes2.hqo());
                aup2.setGUID(this.MessageDelegator.kbu());
                aup2.afa(true);
                aup2.aac(awk2, 5);
                aup2.aac(awk3, 1);
                aup2.aac(awk3, 2);
                aup2.aac(awk3, 3);
                aup2.aac(awk3, 4);
                aup2.aac(awk3, 6);
                aup2.aac(awk3, 7);
                if (fes2.ahck != null) {
                    int n = fes2.ahck.length;
                    for (int i = 0; i < n; ++i) {
                        aup2.aie(fes2.ahck[i]);
                    }
                }
                this.dgo.put(aup2.cap(), aup2);
                this.aaa(fes2.aej(), fes2.hqo(), aup2.cap());
                break;
            }
            case PARTY_LINK_LEADER_INFO: {
                if (fes2.dho == null) {
                    nhv.aav(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(PLL) MeshObjectGUID is null.");
                    return;
                }
                awk awk4 = this.dgn.aet(fes2.dho);
                if (awk4 == null) {
                    nhv.aav(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(PLL) MeshStateObject " + String.valueOf(fes2.dho) + " was not found.");
                    return;
                }
                aup aup3 = new aup(sFStateObjectConstants$CompositeStateObjectTypes);
                aup3.alp(fes2.hqo());
                aup3.setGUID(this.MessageDelegator.kbu());
                aup3.afa(true);
                aup3.aac(awk4, 5);
                if (fes2.ahck != null) {
                    int n = fes2.ahck.length;
                    for (int i = 0; i < n; ++i) {
                        aup3.aie(fes2.ahck[i]);
                    }
                }
                this.dgo.put(aup3.cap(), aup3);
                this.aaa(fes2.aej(), fes2.hqo(), aup3.cap());
                break;
            }
            case PARTY_MEMBER_INFO: {
                int n;
                if (fes2.dho == null) {
                    return;
                }
                if (fes2.eiy == null) {
                    return;
                }
                if (fes2.drz == null) {
                    return;
                }
                awk awk5 = this.dgn.aet(fes2.dho);
                if (awk5 == null) {
                    return;
                }
                aws aws2 = (aws)this.dgn.aet(fes2.eiy);
                if (aws2 == null) {
                    return;
                }
                awk awk6 = this.dgn.aet(fes2.drz);
                if (awk6 == null) {
                    return;
                }
                aup aup4 = new aup(sFStateObjectConstants$CompositeStateObjectTypes);
                aup4.alp(fes2.hqo());
                aup4.setGUID(this.MessageDelegator.kbu());
                aup4.afa(false);
                aup4.aaa(aws2, 352);
                aup4.aaa(aws2, 400);
                aup4.aaa(aws2, 384);
                aup4.aac(awk5, 5);
                aup4.aac(awk6, 1);
                aup4.aac(awk6, 2);
                aup4.aac(awk6, 3);
                aup4.aac(awk6, 4);
                aup4.aac(awk6, 6);
                aup4.aac(awk6, 7);
                aup4.aab(aws2, 4103);
                for (n = 1; n <= 7; ++n) {
                    aup4.aab(aws2, qsz.elk(n));
                }
                if (fes2.ahck != null) {
                    int n2 = fes2.ahck.length;
                    for (n = 0; n < n2; ++n) {
                        aup4.aie(fes2.ahck[n]);
                    }
                }
                this.dgo.put(aup4.cap(), aup4);
                this.aaa(fes2.aej(), fes2.hqo(), aup4.cap());
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(few few2) {
        if (few2.qsr == null) {
            return;
        }
        aup aup2 = (aup)this.dgo.remove(few2.qsr);
        if (aup2 == null) {
            return;
        }
        if (aup2.cas()) {
            List list = aup2.caq();
            int n = list.size();
            for (int i = 0; i < n; ++i) {
                awx awx2 = (awx)list.get(i);
                if (!awx2.has || !aup2.cas()) continue;
                this.acx(awx2.har);
            }
        }
    }

    private void aaa(fex fex2) {
        if (fex2.qsr == null) {
            return;
        }
        aup aup2 = (aup)this.dgo.get(fex2.qsr);
        if (aup2 == null) {
            return;
        }
        switch (fex2.afnn) {
            case 1: {
                if (fex2.ahco == null) {
                    return;
                }
                awk awk2 = this.dgn.aet(fex2.ahco);
                if (awk2 == null) {
                    this.dgr.add(fex2);
                    return;
                }
                aup2.aal(awk2);
                break;
            }
            case 2: {
                if (fex2.ahck == null) {
                    return;
                }
                int n = fex2.ahck.length;
                for (int i = 0; i < n; ++i) {
                    aup2.aie(fex2.ahck[i]);
                }
                break;
            }
            case 4: {
                if (fex2.ahck == null) {
                    return;
                }
                int n = fex2.ahck.length;
                for (int i = 0; i < n; ++i) {
                    aup2.aif(fex2.ahck[i]);
                    if (!aup2.cas()) continue;
                    this.acx(fex2.ahck[i]);
                }
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(SFGUID sFGUID, int n, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        fet fet2 = (fet)this.MessageDelegator.aap(20994, this.dgn.getGUID(), sFGUID);
        fet2.nhn = n;
        fet2.qsr = sFGUID2;
        this.MessageDelegator.abd(fet2);
    }

    private void acx(SFGUID sFGUID) {
        assert (sFGUID != null);
        gws gws2 = (gws)this.MessageDelegator.aap(11065, this.dgn.getGUID(), sFGUID);
        gws2.acom = true;
        this.MessageDelegator.abd(gws2);
    }

    private void aaa(SFGUID sFGUID, int n, asq[] asqArray) {
        assert (sFGUID != null);
        assert (asqArray != null);
        assert (asqArray.length > 0);
        gwt gwt2 = (gwt)this.MessageDelegator.aap(11009, this.dgn.getGUID(), sFGUID);
        gwt2.acom = true;
        gwt2.gqs = n;
        gwt2.ajzz = asqArray;
        this.MessageDelegator.abd(gwt2);
    }
}

