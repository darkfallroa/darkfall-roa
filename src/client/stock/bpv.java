// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class bpv
extends bps {
    private ngd mdm = null;

    public bpv() {
        this.ObjectType = 38;
        this.mcr = 3;
        this.mdm = new ngd();
    }

    public bpv(ngl ngl2) {
        this.ObjectType = 38;
        this.mcr = 3;
        this.mdm = new ngd(ngl2);
    }

    public void aga(float f) {
        if (this.mdm != null) {
            this.mdm.ain(f);
        }
    }

    public void aac(ngl ngl2) {
        boolean bl;
        if (this.mdm != null && (bl = this.mdm.aal(ngl2))) {
            SFObject sFObject = null;
            Iterator iterator = this.mct.iterator();
            while (iterator.hasNext()) {
                sFObject = (SFObject)iterator.next();
                if (this.mdm.blo(sFObject.getGUID())) continue;
                iterator.remove();
                this.aaj(sFObject);
            }
        }
    }

    public void ajc(boolean bl) {
        if (this.mdm != null) {
            this.mdm.ajc(bl);
        }
    }

    public ngl esx() {
        if (this.mdm != null) {
            return this.mdm.esx();
        }
        return null;
    }

    public float esz() {
        if (this.mdm != null) {
            return (float)this.mdm.sfi();
        }
        return 0.0f;
    }

    public ngd eta() {
        return this.mdm;
    }

    @Override
    public void setPosition(SFVector3 sFVector3) {
        this.Position = sFVector3;
        if (this.mdm != null) {
            this.mdm.ajy(this.Position);
        }
    }

    public void setRotation(SFVector3 sFVector3) {
        this.aab(sFVector3);
    }

    @Override
    public void aaa(SFObject sFObject) {
        if (this.mcw.containsKey(sFObject.getGUID())) {
            return;
        }
        duy duy2 = null;
        if (sFObject instanceof duy) {
            duy2 = (duy)sFObject;
            sFObject = duy2.jss();
            ngl ngl2 = duy2.jsr();
            this.aaa(sFObject, ngl2);
        } else {
            this.aaa(sFObject, null);
        }
    }

    private void aaa(SFObject sFObject, ngl ngl2) {
        if (sFObject != null && (sFObject instanceof duw || sFObject instanceof cgf)) {
            cgf cgf2 = (cgf)sFObject;
            cgf2.addObserverObject(this.GUID);
            if (ngl2 == null) {
                SFVector3 sFVector3;
                ngl2 = this.mdm.sfb();
                if (sFObject instanceof bbj && (ngl2 = this.mdm.ajw(sFVector3 = ((bbj)((Object)sFObject)).getPosition())) == null) {
                    ngl2 = this.mdm.sfb();
                }
            }
            if (ngl2 != null && this.Position != null) {
                if (cgf2 instanceof duw && this.mcz) {
                    ((duw)cgf2).setPosition(this.mdm.aaj(ngl2));
                } else if (cgf2 instanceof bps && this.mcz) {
                    ((bps)cgf2).setPosition(this.mdm.aaj(ngl2));
                } else if (cgf2 instanceof bbj && this.mcz) {
                    ((bbj)((Object)cgf2)).setPosition(this.mdm.aaj(ngl2));
                }
                this.mct.add(sFObject);
                this.mcw.put(sFObject.getGUID(), sFObject);
                this.mdm.aaa(ngl2, sFObject.getGUID());
                if (this.Initialized && this.MessageDelegator != null) {
                    this.MessageDelegator.aaa(cgf2);
                    if (this.Rotation.x != 0.0f || this.Rotation.y != 0.0f || this.Rotation.z != 0.0f) {
                        this.aaa(cgf2, this.getRotation(), this.mdm.sfj());
                    }
                }
            }
        }
    }

    @Override
    public int aoi(SFGUID sFGUID) {
        SFObject sFObject = (SFObject)this.mcw.get(sFGUID);
        if (sFObject != null) {
            return this.aaj(sFObject);
        }
        return -1;
    }

    private int aaj(SFObject sFObject) {
        if (!this.mct.remove(sFObject)) {
            // empty if block
        }
        this.mdm.bnd(sFObject.getGUID());
        this.MessageDelegator.aoi(sFObject.getGUID());
        this.mcw.remove(sFObject.getGUID());
        return 0;
    }

    public SFVector3 etb() {
        return this.mdm.etb();
    }

    public List aad(ngl ngl2) {
        return this.mdm.aad(ngl2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 9474: {
                this.aaa((fdt)sFMessageBase);
                return;
            }
            case 9475: {
                this.aaa((fdu)sFMessageBase);
                return;
            }
            case 9476: {
                this.aaa((fds)sFMessageBase);
                return;
            }
            case 1025: {
                this.aaa((gda)sFMessageBase);
                return;
            }
            case 1027: {
                this.handleObjectRemoveMessage((gdg)sFMessageBase);
                return;
            }
            case 3330: {
                this.aaa((fhq)sFMessageBase);
                break;
            }
            case 6913: {
                this.aaa((gqb)sFMessageBase);
                break;
            }
            default: {
                cgf cgf2 = null;
                int n2 = this.mct.size();
                for (int i = 0; i < n2; ++i) {
                    cgf2 = (cgf)this.mct.get(i);
                    cgf2.receiveMessage(sFMessageBase);
                }
            }
        }
    }

    @Override
    protected void aaa(fhq fhq2) {
        mht mht2 = (mht)this.MessageDelegator.aae(2820);
        mht2.cnf(mht.ahld);
        mht2.aaj(new SFVector3[]{new SFVector3(this.Position)});
        mht2.ahm(fhq2.bsf());
        mht2.blu(this.GUID);
        this.MessageDelegator.aaa(mht2);
    }

    @Override
    protected void aaa(gda gda2) {
        int n = gda2.lho();
        SFVector3 sFVector3 = gda2.getRotation().shq();
        if ((n & 0x20) != 0) {
            this.aab(gda2);
            return;
        }
        if ((n & 2) != 0) {
            if (gda2.getPosition() == null) {
                gda2.setPosition(new SFVector3());
            }
            gda2.setRotation(new nir(0.0f, 0.0f, 0.0f, 1.0f));
            this.Position.add(gda2.getPosition());
        }
        if (sFVector3 != null && (sFVector3.x != 0.0f || sFVector3.y != 0.0f || sFVector3.z != 0.0f)) {
            SFVector3 sFVector32;
            if ((n & 0x20) != 0 || (n & 8) != 0) {
                sFVector32 = new SFVector3(sFVector3);
                sFVector3.x -= this.Rotation.x;
                sFVector3.y -= this.Rotation.y;
                sFVector3.z -= this.Rotation.z;
                this.aab(sFVector32);
            } else {
                this.Rotation.aco(new nir(sFVector3));
            }
            sFVector32 = null;
            int n2 = this.mct.size();
            for (int i = 0; i < n2; ++i) {
                sFVector32 = this.mct.get(i);
                if (!(sFVector32 instanceof cgf)) continue;
                this.aaa((cgf)((Object)sFVector32), this.getRotation(), this.mdm.sfj());
            }
            return;
        }
        SFVector3 sFVector33 = gda2.getPosition();
        if (sFVector33 != null && (sFVector33.x != 0.0f || sFVector33.y != 0.0f || sFVector33.z != 0.0f)) {
            cgf cgf2 = null;
            int n3 = this.mct.size();
            for (int i = 0; i < n3; ++i) {
                cgf2 = (cgf)this.mct.get(i);
                cgf2.receiveMessage(gda2);
            }
        }
    }

    private void aab(gda gda2) {
        if (gda2.lho() == 32) {
            if (gda2.lhq() == 1) {
                SFVector3 sFVector3 = new SFVector3(0.0f, this.Rotation.y, 0.0f);
                SFVector3 sFVector32 = new SFVector3(sFVector3);
                sFVector3.x -= this.Rotation.x;
                sFVector3.y -= this.Rotation.y;
                sFVector3.z -= this.Rotation.z;
                this.aab(sFVector32);
                Object var4_4 = null;
                int n = this.mct.size();
                for (int i = 0; i < n; ++i) {
                    var4_4 = this.mct.get(i);
                    if (!(var4_4 instanceof cgf)) continue;
                    this.aaa(var4_4, new nir(sFVector3), this.mdm.sfj());
                }
                return;
            }
            if (gda2.lhq() == 2 || gda2.lhq() == 3) {
                // empty if block
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void aaa(fdt fdt2) {
        if (fdt2.kws() == 3) {
            SFObject sFObject = (SFObject)this.mcw.get(fdt2.kwt());
            if (sFObject != null && sFObject instanceof bbj) {
                bbj bbj2 = (bbj)((Object)sFObject);
                SFVector3 sFVector3 = new SFVector3(bbj2.getPosition());
                ngl ngl2 = this.mdm.aaa(fdt2.kwt(), fdt2.kwv());
                SFVector3 sFVector32 = new SFVector3(this.mdm.aaj(ngl2));
                sFVector32.subtract(sFVector3);
                SFVector3 sFVector33 = fdt2.getRotation();
                gda gda2 = (gda)this.MessageDelegator.aap(1025, this.GUID, sFObject.getGUID());
                gda2.cqj(2);
                gda2.setPosition(sFVector32);
                gda2.setRotation(new nir(sFVector33));
                this.MessageDelegator.abg(gda2);
                return;
            }
            if (sFObject == null) return;
            if (!(sFObject instanceof bps)) return;
            bps bps2 = (bps)sFObject;
            SFVector3 sFVector3 = new SFVector3(bps2.getPosition());
            ngl ngl3 = this.mdm.aaa(fdt2.kwt(), fdt2.kwv());
            SFVector3 sFVector34 = new SFVector3(this.mdm.aaj(ngl3));
            sFVector34.subtract(sFVector3);
            SFVector3 sFVector35 = fdt2.getRotation();
            gda gda3 = (gda)this.MessageDelegator.aap(1025, this.GUID, bps2.getGUID());
            gda3.cqj(2);
            gda3.setPosition(sFVector34);
            gda3.setRotation(new nir(sFVector35));
            bps2.receiveMessage(gda3);
            return;
        }
        if (fdt2.kws() == 4) {
            SFObject sFObject = (SFObject)this.mcw.get(fdt2.kwt());
            if (sFObject != null && sFObject instanceof duw) {
                duw duw2 = (duw)sFObject;
                SFGUID sFGUID = this.MessageDelegator.kbu();
                duw duw3 = (duw)duw2.jsy();
                duw3.setGUID(sFGUID);
                ngl ngl4 = this.mdm.bne(fdt2.kwt());
                this.aaa((SFObject)duw3, ngl4);
                SFVector3 sFVector3 = new SFVector3(duw2.getPosition());
                ngl ngl5 = this.mdm.aaa(fdt2.kwt(), fdt2.kwv());
                SFVector3 sFVector36 = new SFVector3(this.mdm.aaj(ngl5));
                sFVector36.subtract(sFVector3);
                SFVector3 sFVector37 = fdt2.getRotation();
                gda gda4 = (gda)this.MessageDelegator.aap(1025, this.GUID, duw2.getGUID());
                gda4.cqj(2);
                gda4.setPosition(sFVector36);
                gda4.setRotation(new nir(sFVector37));
                duw2.receiveMessage(gda4);
                return;
            }
            if (sFObject == null) return;
            if (!(sFObject instanceof bps)) return;
            return;
        } else {
            if (fdt2.kws() == 5) {
                if (fdt2.esx() == null) return;
                this.aac(fdt2.esx());
                return;
            }
            if (fdt2.kws() != 6) return;
            if (fdt2.kww() == null) return;
            this.aae(fdt2.kww());
        }
    }

    private void aae(ngl ngl2) {
        if (!this.mdm.kww().equals(ngl2)) {
            this.mdm.aae(new ngl(ngl2));
        }
    }

    @Override
    public void esq() {
        SFGUID sFGUID = null;
        Object var2_2 = null;
        duw duw2 = null;
        Object var4_4 = null;
        SFVector3 sFVector3 = null;
        SFVector3 sFVector32 = null;
        int n = this.mct.size();
        for (int i = 0; i < n; ++i) {
            if (!(this.mct.get(i) instanceof duw)) continue;
            duw2 = (duw)this.mct.get(i);
            sFGUID = duw2.getGUID();
            sFVector3 = this.mdm.bnf(sFGUID);
            sFVector32 = new SFVector3(duw2.cob());
            this.aaa(sFGUID, sFVector3, sFVector32);
        }
    }

    @Override
    protected void ajb(boolean bl) {
        if (bl) {
            // empty if block
        }
        if (this.mdb != null) {
            this.MessageDelegator.aoi(this.mdb.getGUID());
        }
    }

    @Override
    public void cleanUp() {
        if (this.mdb != null) {
            this.MessageDelegator.aoi(this.mdb.getGUID());
        }
        super.cleanUp();
    }
}

