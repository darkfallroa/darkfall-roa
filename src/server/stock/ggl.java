// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.stateobject.SFStateObjectConstants$CompositeStateObjectTypes;
import spenefett.util.SFGUID;

public class ggl {
    private final int hjU;
    private final kez aFA;
    private exv MessageDelegator;
    private Map hjV = kvs.cgz();
    private List hjW = kvs.Il(5);
    private int hjX = 0;
    private List hjY = kvs.Il(5);

    public ggl(kez kez2) {
        this.aFA = kez2;
        this.hjU = 50;
    }

    public final void setMessageDelegator(exv exv2) {
        this.MessageDelegator = exv2;
    }

    public final void vZ(int n2) {
        if (!this.hjY.isEmpty()) {
            Iterator iterator = this.hjY.iterator();
            while (iterator.hasNext()) {
                jtt jtt2 = (jtt)iterator.next();
                gct gct2 = this.aFA.cn(jtt2.aHp);
                if (gct2 == null) continue;
                iterator.remove();
                this.a(jtt2);
            }
        }
        if (this.hjX <= n2) {
            this.wa(n2);
            this.hjX += this.hjU;
        }
    }

    public final void a(flj flj2) {
        switch (flj2.caC()) {
            case 20993: {
                this.a((ayb)flj2);
                break;
            }
            case 20995: {
                this.a((jiv)flj2);
                break;
            }
            case 20996: {
                this.a((jtt)flj2);
                break;
            }
            default: {
                return;
            }
        }
    }

    private void wa(int n2) {
        if (this.hjV.isEmpty()) {
            return;
        }
        for (imu imu2 : this.hjV.values()) {
            djn djn2;
            int n3;
            int n4;
            List list;
            enm[] enmArray;
            imu2.g(n2, this.hjW);
            if (this.hjW.isEmpty()) {
                if (imu2.bGB()) {
                    imu2.aS(this.hjW);
                    enmArray = new enm[this.hjW.size()];
                    this.hjW.toArray(enmArray);
                    this.hjW.clear();
                    list = imu2.bGA();
                    n4 = list.size();
                    for (n3 = 0; n3 < n4; ++n3) {
                        djn2 = (djn)list.get(n3);
                        if (djn2.esQ) continue;
                        this.a(djn2.bT, imu2.bGz(), enmArray);
                        djn2.esQ = true;
                    }
                }
            } else {
                enmArray = new enm[this.hjW.size()];
                this.hjW.toArray(enmArray);
                this.hjW.clear();
                list = imu2.bGA();
                n4 = list.size();
                for (n3 = 0; n3 < n4; ++n3) {
                    djn2 = (djn)list.get(n3);
                    if (djn2.esQ) {
                        this.a(djn2.bT, imu2.bGz(), enmArray);
                        continue;
                    }
                    imu2.aS(this.hjW);
                    enm[] enmArray2 = new enm[this.hjW.size()];
                    this.hjW.toArray(enmArray2);
                    this.hjW.clear();
                    this.a(djn2.bT, imu2.bGz(), enmArray2);
                    djn2.esQ = true;
                }
            }
            imu2.mi(false);
        }
    }

    private void a(ayb ayb2) {
        SFStateObjectConstants$CompositeStateObjectTypes sFStateObjectConstants$CompositeStateObjectTypes = ayb2.Gp();
        if (sFStateObjectConstants$CompositeStateObjectTypes == null) {
            return;
        }
        switch (sFStateObjectConstants$CompositeStateObjectTypes) {
            case CONQUEST_RABBIT_INFO: {
                if (ayb2.bp == null) {
                    dkh.c(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(CRI) MeshObjectGUID is null.");
                    return;
                }
                if (ayb2.boW == null) {
                    dkh.c(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(CRI) TitleCollectionGUID is null.");
                    return;
                }
                gct gct2 = this.aFA.cn(ayb2.bp);
                if (gct2 == null) {
                    dkh.c(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(CRI) MeshStateObject " + ayb2.bp + " was not found.");
                    return;
                }
                gct gct3 = this.aFA.cn(ayb2.boW);
                if (gct3 == null) {
                    dkh.c(5, "SFCompositeStateObjectManager", "handleCompositeCreateRequest(CRI) TitleCollectionStateObject " + ayb2.boW + " was not found.");
                    return;
                }
                imu imu2 = new imu(sFStateObjectConstants$CompositeStateObjectTypes);
                imu2.Dr(ayb2.ac());
                imu2.setGUID(this.MessageDelegator.DT());
                imu2.mj(true);
                imu2.a(gct2, 5);
                imu2.a(gct3, 1);
                imu2.a(gct3, 2);
                imu2.a(gct3, 3);
                imu2.a(gct3, 4);
                if (ayb2.boX != null) {
                    int n2 = ayb2.boX.length;
                    for (int i2 = 0; i2 < n2; ++i2) {
                        imu2.ka(ayb2.boX[i2]);
                    }
                }
                this.hjV.put(imu2.getGUID(), imu2);
                this.d(ayb2.cC(), ayb2.ac(), imu2.getGUID());
                break;
            }
            case PARTY_MEMBER_INFO: {
                if (ayb2.bp == null) {
                    return;
                }
                if (ayb2.OB == null) {
                    return;
                }
                if (ayb2.boW == null) {
                    return;
                }
                gct gct4 = this.aFA.cn(ayb2.bp);
                if (gct4 == null) {
                    return;
                }
                gmv gmv2 = (gmv)this.aFA.cn(ayb2.OB);
                if (gmv2 == null) {
                    return;
                }
                gct gct5 = this.aFA.cn(ayb2.boW);
                if (gct5 == null) {
                    return;
                }
                imu imu3 = new imu(sFStateObjectConstants$CompositeStateObjectTypes);
                imu3.Dr(ayb2.ac());
                imu3.setGUID(this.MessageDelegator.DT());
                imu3.mj(false);
                imu3.a(gmv2, 352);
                imu3.a(gct4, 5);
                imu3.a(gct5, 1);
                imu3.a(gct5, 2);
                imu3.a(gct5, 3);
                imu3.a(gct5, 4);
                if (ayb2.boX != null) {
                    int n3 = ayb2.boX.length;
                    for (int i3 = 0; i3 < n3; ++i3) {
                        imu3.ka(ayb2.boX[i3]);
                    }
                }
                this.hjV.put(imu3.getGUID(), imu3);
                this.d(ayb2.cC(), ayb2.ac(), imu3.getGUID());
                break;
            }
            default: {
                return;
            }
        }
    }

    private void a(jiv jiv2) {
        if (jiv2.jva == null) {
            return;
        }
        imu imu2 = (imu)this.hjV.remove(jiv2.jva);
        if (imu2 == null) {
            return;
        }
        if (imu2.bGC()) {
            List list = imu2.bGA();
            int n2 = list.size();
            for (int i2 = 0; i2 < n2; ++i2) {
                djn djn2 = (djn)list.get(i2);
                if (!djn2.esQ || !imu2.bGC()) continue;
                this.hQ(djn2.bT);
            }
        }
    }

    private void a(jtt jtt2) {
        if (jtt2.jva == null) {
            return;
        }
        imu imu2 = (imu)this.hjV.get(jtt2.jva);
        if (imu2 == null) {
            return;
        }
        switch (jtt2.RV) {
            case 1: {
                if (jtt2.aHp == null) {
                    return;
                }
                gct gct2 = this.aFA.cn(jtt2.aHp);
                if (gct2 == null) {
                    this.hjY.add(jtt2);
                    return;
                }
                imu2.f(gct2);
                break;
            }
            case 2: {
                if (jtt2.boX == null) {
                    return;
                }
                int n2 = jtt2.boX.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    imu2.ka(jtt2.boX[i2]);
                }
                break;
            }
            case 4: {
                if (jtt2.boX == null) {
                    return;
                }
                int n3 = jtt2.boX.length;
                for (int i3 = 0; i3 < n3; ++i3) {
                    imu2.kb(jtt2.boX[i3]);
                    if (!imu2.bGC()) continue;
                    this.hQ(jtt2.boX[i3]);
                }
                break;
            }
            default: {
                return;
            }
        }
    }

    private void d(SFGUID sFGUID, int n2, SFGUID sFGUID2) {
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        jme jme2 = (jme)this.MessageDelegator.a(20994, this.aFA.getGUID(), sFGUID);
        jme2.bu = n2;
        jme2.jva = sFGUID2;
        this.MessageDelegator.w(jme2);
    }

    private void hQ(SFGUID sFGUID) {
        assert (sFGUID != null);
        cvo cvo2 = (cvo)this.MessageDelegator.a(11065, this.aFA.getGUID(), sFGUID);
        cvo2.jse = true;
        this.MessageDelegator.w(cvo2);
    }

    private void a(SFGUID sFGUID, int n2, enm[] enmArray) {
        assert (sFGUID != null);
        assert (enmArray != null);
        assert (enmArray.length > 0);
        qb qb2 = (qb)this.MessageDelegator.a(11009, this.aFA.getGUID(), sFGUID);
        qb2.jse = true;
        qb2.Lh = n2;
        qb2.Li = enmArray;
        this.MessageDelegator.w(qb2);
    }
}

