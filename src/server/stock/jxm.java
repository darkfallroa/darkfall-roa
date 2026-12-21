// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jxm
extends gqn {
    private fny jTP = null;

    public jxm() {
        this.ObjectType = 38;
        this.hBd = 3;
        this.jTP = new fny();
    }

    public jxm(n n2) {
        this.ObjectType = 38;
        this.hBd = 3;
        this.jTP = new fny(n2);
    }

    public void gf(float f2) {
        if (this.jTP != null) {
            this.jTP.ay(f2);
        }
    }

    public void d(n n2) {
        boolean bl2;
        if (this.jTP != null && (bl2 = this.jTP.k(n2))) {
            kof kof2 = null;
            Iterator iterator = this.hBf.iterator();
            while (iterator.hasNext()) {
                kof2 = (kof)iterator.next();
                if (this.jTP.hg(kof2.getGUID())) continue;
                iterator.remove();
                this.y(kof2);
            }
        }
    }

    public void setShowGrid(boolean bl2) {
        if (this.jTP != null) {
            this.jTP.setShowGrid(bl2);
        }
    }

    public n aCK() {
        if (this.jTP != null) {
            return this.jTP.aCK();
        }
        return null;
    }

    public float aOG() {
        if (this.jTP != null) {
            return (float)this.jTP.aRL();
        }
        return 0.0f;
    }

    public fny bVH() {
        return this.jTP;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        if (this.jTP != null) {
            this.jTP.bk(this.Position);
        }
    }

    public void setRotation(SFVector3 sFVector3) {
        this.x(sFVector3);
    }

    @Override
    public void a(kof kof2) {
        if (this.hBi.containsKey(kof2.getGUID())) {
            return;
        }
        hxq hxq2 = null;
        if (kof2 instanceof hxq) {
            hxq2 = (hxq)kof2;
            kof2 = hxq2.byV();
            n n2 = hxq2.byU();
            this.a(kof2, n2);
        } else {
            this.a(kof2, null);
        }
    }

    private void a(kof kof2, n n2) {
        if (kof2 != null && (kof2 instanceof izh || kof2 instanceof esw)) {
            esw esw2 = (esw)kof2;
            esw2.addObserverObject(this.GUID);
            if (n2 == null) {
                SFVector3 sFVector3;
                n2 = this.jTP.aRE();
                if (kof2 instanceof bnz && (n2 = this.jTP.bi(sFVector3 = ((bnz)((Object)kof2)).getPosition())) == null) {
                    n2 = this.jTP.aRE();
                }
            }
            if (n2 != null && this.Position != null) {
                if (esw2 instanceof izh && this.hBl) {
                    ((izh)esw2).setPosition(this.jTP.h(n2));
                } else if (esw2 instanceof gqn && this.hBl) {
                    ((gqn)esw2).setPosition(this.jTP.h(n2));
                } else if (esw2 instanceof bnz && this.hBl) {
                    ((bnz)((Object)esw2)).setPosition(this.jTP.h(n2));
                }
                this.hBf.add(kof2);
                this.hBi.put(kof2.getGUID(), kof2);
                this.jTP.a(n2, kof2.getGUID());
                if (this.Initialized && this.MessageDelegator != null) {
                    this.MessageDelegator.a(esw2);
                    if (this.Rotation.x != 0.0f || this.Rotation.y != 0.0f || this.Rotation.z != 0.0f) {
                        this.a(esw2, this.getRotation(), this.jTP.aRM());
                    }
                }
            }
        }
    }

    @Override
    public int bv(SFGUID sFGUID) {
        kof kof2 = (kof)this.hBi.get(sFGUID);
        if (kof2 != null) {
            return this.y(kof2);
        }
        return -1;
    }

    private int y(kof kof2) {
        if (!this.hBf.remove(kof2)) {
            // empty if block
        }
        this.jTP.hd(kof2.getGUID());
        this.MessageDelegator.bv(kof2.getGUID());
        this.hBi.remove(kof2.getGUID());
        return 0;
    }

    public SFVector3 aRD() {
        return this.jTP.aRD();
    }

    public List j(n n2) {
        return this.jTP.j(n2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 9474: {
                this.a((ehc)sFMessageBase);
                return;
            }
            case 9475: {
                this.a((khn)sFMessageBase);
                return;
            }
            case 9476: {
                this.a((hdk)sFMessageBase);
                return;
            }
            case 1025: {
                this.a((enl)sFMessageBase);
                return;
            }
            case 1027: {
                this.handleObjectRemoveMessage((aon)sFMessageBase);
                return;
            }
            case 3330: {
                this.a((iln)sFMessageBase);
                break;
            }
            case 6913: {
                this.a((ahp)sFMessageBase);
                break;
            }
            default: {
                esw esw2 = null;
                int n3 = this.hBf.size();
                for (int i2 = 0; i2 < n3; ++i2) {
                    esw2 = (esw)this.hBf.get(i2);
                    esw2.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    @Override
    protected void a(iln iln2) {
        dkg dkg2 = (dkg)this.MessageDelegator.ef(2820);
        dkg2.ob(dkg.ets);
        dkg2.d(new SFVector3[]{new SFVector3(this.Position)});
        dkg2.c(iln2.aj());
        dkg2.i(this.GUID);
        this.MessageDelegator.a(dkg2);
    }

    @Override
    protected void a(enl enl2) {
        int n2 = enl2.aEZ();
        SFVector3 sFVector3 = enl2.getRotation().bPb();
        if ((n2 & 0x20) != 0) {
            this.b(enl2);
            return;
        }
        if ((n2 & 2) != 0) {
            if (enl2.getPosition() == null) {
                enl2.setPosition(new SFVector3());
            }
            enl2.setRotation(new jei(0.0f, 0.0f, 0.0f, 1.0f));
            this.Position.add(enl2.getPosition());
        }
        if (sFVector3 != null && (sFVector3.x != 0.0f || sFVector3.y != 0.0f || sFVector3.z != 0.0f)) {
            SFVector3 sFVector32;
            if ((n2 & 0x20) != 0 || (n2 & 8) != 0) {
                sFVector32 = new SFVector3(sFVector3);
                sFVector3.x -= this.Rotation.x;
                sFVector3.y -= this.Rotation.y;
                sFVector3.z -= this.Rotation.z;
                this.x(sFVector32);
            } else {
                this.Rotation.P(new jei(sFVector3));
            }
            sFVector32 = null;
            int n3 = this.hBf.size();
            for (int i2 = 0; i2 < n3; ++i2) {
                sFVector32 = this.hBf.get(i2);
                if (!(sFVector32 instanceof esw)) continue;
                this.a((esw)((Object)sFVector32), this.getRotation(), this.jTP.aRM());
            }
            return;
        }
        SFVector3 sFVector33 = enl2.getPosition();
        if (sFVector33 != null && (sFVector33.x != 0.0f || sFVector33.y != 0.0f || sFVector33.z != 0.0f)) {
            esw esw2 = null;
            int n4 = this.hBf.size();
            for (int i3 = 0; i3 < n4; ++i3) {
                esw2 = (esw)this.hBf.get(i3);
                esw2.receiveMessage(enl2);
            }
        }
    }

    private void b(enl enl2) {
        if (enl2.aEZ() == 32) {
            if (enl2.aFb() == 1) {
                SFVector3 sFVector3 = new SFVector3(0.0f, this.Rotation.y, 0.0f);
                SFVector3 sFVector32 = new SFVector3(sFVector3);
                sFVector3.x -= this.Rotation.x;
                sFVector3.y -= this.Rotation.y;
                sFVector3.z -= this.Rotation.z;
                this.x(sFVector32);
                Object var4_4 = null;
                int n2 = this.hBf.size();
                for (int i2 = 0; i2 < n2; ++i2) {
                    var4_4 = this.hBf.get(i2);
                    if (!(var4_4 instanceof esw)) continue;
                    this.a(var4_4, new jei(sFVector3), this.jTP.aRM());
                }
                return;
            }
            if (enl2.aFb() == 2 || enl2.aFb() == 3) {
                // empty if block
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void a(ehc ehc2) {
        if (ehc2.aCG() == 3) {
            kof kof2 = (kof)this.hBi.get(ehc2.aCH());
            if (kof2 != null && kof2 instanceof bnz) {
                bnz bnz2 = (bnz)((Object)kof2);
                SFVector3 sFVector3 = new SFVector3(bnz2.getPosition());
                n n2 = this.jTP.a(ehc2.aCH(), ehc2.aCJ());
                SFVector3 sFVector32 = new SFVector3(this.jTP.h(n2));
                sFVector32.subtract(sFVector3);
                SFVector3 sFVector33 = ehc2.getRotation();
                enl enl2 = (enl)this.MessageDelegator.a(1025, this.GUID, kof2.getGUID());
                enl2.qT(2);
                enl2.setPosition(sFVector32);
                enl2.setRotation(new jei(sFVector33));
                this.MessageDelegator.y(enl2);
                return;
            }
            if (kof2 == null) return;
            if (!(kof2 instanceof gqn)) return;
            gqn gqn2 = (gqn)kof2;
            SFVector3 sFVector3 = new SFVector3(gqn2.getPosition());
            n n3 = this.jTP.a(ehc2.aCH(), ehc2.aCJ());
            SFVector3 sFVector34 = new SFVector3(this.jTP.h(n3));
            sFVector34.subtract(sFVector3);
            SFVector3 sFVector35 = ehc2.getRotation();
            enl enl3 = (enl)this.MessageDelegator.a(1025, this.GUID, gqn2.getGUID());
            enl3.qT(2);
            enl3.setPosition(sFVector34);
            enl3.setRotation(new jei(sFVector35));
            gqn2.receiveMessage(enl3);
            return;
        }
        if (ehc2.aCG() == 4) {
            kof kof3 = (kof)this.hBi.get(ehc2.aCH());
            if (kof3 != null && kof3 instanceof izh) {
                izh izh2 = (izh)kof3;
                SFGUID sFGUID = this.MessageDelegator.DT();
                izh izh3 = (izh)izh2.csD();
                izh3.setGUID(sFGUID);
                n n4 = this.jTP.he(ehc2.aCH());
                this.a((kof)izh3, n4);
                SFVector3 sFVector3 = new SFVector3(izh2.getPosition());
                n n5 = this.jTP.a(ehc2.aCH(), ehc2.aCJ());
                SFVector3 sFVector36 = new SFVector3(this.jTP.h(n5));
                sFVector36.subtract(sFVector3);
                SFVector3 sFVector37 = ehc2.getRotation();
                enl enl4 = (enl)this.MessageDelegator.a(1025, this.GUID, izh2.getGUID());
                enl4.qT(2);
                enl4.setPosition(sFVector36);
                enl4.setRotation(new jei(sFVector37));
                izh2.receiveMessage(enl4);
                return;
            }
            if (kof3 == null) return;
            if (!(kof3 instanceof gqn)) return;
            return;
        } else {
            if (ehc2.aCG() == 5) {
                if (ehc2.aCK() == null) return;
                this.d(ehc2.aCK());
                return;
            }
            if (ehc2.aCG() != 6) return;
            if (ehc2.aCL() == null) return;
            this.e(ehc2.aCL());
        }
    }

    private void e(n n2) {
        if (!this.jTP.aCL().equals(n2)) {
            this.jTP.e(new n(n2));
        }
    }

    @Override
    public void bil() {
        SFGUID sFGUID = null;
        Object var2_2 = null;
        izh izh2 = null;
        Object var4_4 = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        int n2 = this.hBf.size();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!(this.hBf.get(i2) instanceof izh)) continue;
            izh2 = (izh)this.hBf.get(i2);
            sFGUID = izh2.getGUID();
            sFVector3 = this.jTP.hf(sFGUID);
            sFVector32 = new SFVector3(izh2.uX());
            this.a(sFGUID, sFVector3, sFVector32);
        }
    }

    @Override
    protected void kK(boolean bl2) {
        if (bl2) {
            // empty if block
        }
        if (this.hBn != null) {
            this.MessageDelegator.bv(this.hBn.getGUID());
        }
    }

    @Override
    public void cleanUp() {
        if (this.hBn != null) {
            this.MessageDelegator.bv(this.hBn.getGUID());
        }
        super.cleanUp();
    }
}

