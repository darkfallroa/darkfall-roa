// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.attribute.SFAttributeTypes$AttributeBlockingTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class ajh
extends esw
implements cuf,
lug {
    private byk aCH;
    private List aCI;
    private Map aCJ = kvs.cgz();
    private Map aCK = kvs.cgz();
    private Map aCL = kvs.cgz();
    private Map aCM = kvs.cgz();
    private Map aCN = kvs.cgz();
    private static final int aCO = 1;
    private static final int aCP = 10000;
    private static final int aCQ = 500000;
    private static final int aCR = 1000000;
    private int aCS = 1000000;
    private int aCT = 1;
    private int aCU = 500000;
    private jdr aCV = null;

    public ajh(byk byk2) {
        this.aCH = byk2;
    }

    public boolean xt() {
        return this.aCJ.size() == this.aCI.size();
    }

    public boolean xu() {
        if (this.aCV == null) {
            return true;
        }
        if (this.aCV.jwG == null) {
            return true;
        }
        if (this.aCV.jwG.length == 0) {
            return true;
        }
        return this.aCK.size() == this.aCV.jwG.length;
    }

    public int xv() {
        return this.aCK.size();
    }

    public int xw() {
        return this.aCJ.size();
    }

    public void a(jdr jdr2) {
        jdr2.jwG = new idv[this.aCK.size()];
        int n2 = 0;
        for (fxj fxj2 : this.aCK.values()) {
            if (jdr2.jwG[n2] == null) {
                jdr2.jwG[n2] = new idv();
            }
            fxj2.b(jdr2.jwG[n2]);
            ++n2;
        }
    }

    public void b(jdr jdr2) {
        assert (this.xt());
        assert (this.aCI != null);
        this.aCV = jdr2;
        if (this.aCV.jwG == null) {
            return;
        }
        for (int i2 = 0; i2 < jdr2.jwG.length; ++i2) {
            idv idv2 = jdr2.jwG[i2];
            if (idv2 == null) {
                assert (false);
                continue;
            }
            for (fxj fxj2 : this.aCJ.values()) {
                if (!fxj2.aXZ().aj().equals(idv2.iLX)) continue;
                don don2 = (don)this.MessageDelegator.a(23809, this.getGUID(), bvd.cWJ);
                don2.j(this.aCU);
                don2.Position = fxj2.bu().getPosition();
                don2.Rotation = fxj2.bu().getRotation();
                don2.ResourceType = fxj2.aXZ().br();
                don2.dBa = true;
                don2.dBb = this.getGUID();
                this.MessageDelegator.w(don2);
                this.aCN.put(this.aCU, new gms(idv2, fxj2));
                ++this.aCU;
            }
        }
    }

    public int xx() {
        return this.xv() + this.xw();
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        switch (sFMessageBase.caC()) {
            default: 
        }
        return false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 23810: {
                this.a((fyw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void u(List list) {
        this.aCI = list;
        for (azv azv2 : this.aCI) {
            assert (azv2.Hk());
            int n2 = azv2.getBase();
            assert (n2 > 0);
            if (n2 <= 0) continue;
            don don2 = (don)this.MessageDelegator.a(23809, this.getGUID(), bvd.cWJ);
            don2.j(this.aCT);
            don2.Position = azv2.Hl();
            don2.Rotation = azv2.Hm();
            don2.ResourceType = n2;
            don2.dBa = true;
            don2.dBb = this.getGUID();
            this.MessageDelegator.w(don2);
            this.aCL.put(this.aCT, azv2);
            ++this.aCT;
        }
    }

    private void a(fyw fyw2) {
        assert (fyw2.bso != null);
        assert (fyw2.gZD != null);
        if (fyw2.bso == null || fyw2.gZD == null) {
            return;
        }
        fxj fxj2 = fyw2.aYP();
        fxj2.c(this);
        fxj2.c(this);
        fxj2.a(this);
        if (!s) {
            ajh ajh2 = this;
            if (ajh2.aCH.Zx() == null) {
                throw new AssertionError();
            }
        }
        if (fyw2.ac() >= 1 && fyw2.ac() < 10000) {
            azv azv2 = (azv)this.aCL.remove(fyw2.ac());
            assert (azv2 != null);
            fxj2.b(azv2);
            fxj2.jl(true);
            ajh ajh3 = this;
            fxj2.a(ajh3.aCH.Zx());
            fxj2.jo();
            this.aCJ.put(fxj2.getGUID(), fxj2);
            this.MessageDelegator.a(fxj2);
        } else if (fyw2.ac() > 10000 && fyw2.ac() < 1000000) {
            gms gms2 = (gms)this.aCN.remove(fyw2.ac());
            assert (gms2 != null);
            idv idv2 = (idv)gms2.fGI;
            fxj fxj3 = (fxj)gms2.fGJ;
            assert (this.aCJ.containsKey(fxj3.getGUID()));
            this.aCJ.remove(fxj3.getGUID());
            djc djc2 = (djc)this.MessageDelegator.a(23811, this.getGUID(), bvd.cWJ);
            djc2.dGZ = true;
            djc2.bso = fxj3.getGUID();
            this.MessageDelegator.w(djc2);
            this.MessageDelegator.bv(fxj3.getGUID());
            fxj fxj4 = fxj2;
            fxj4.b(fxj3.aXZ());
            fxj4.jl(false);
            ajh ajh4 = this;
            fxj4.a(ajh4.aCH.Zx());
            fxj4.jo();
            this.MessageDelegator.a(fxj2);
            this.aCK.put(fxj4.getGUID(), fxj4);
            fxj4.a(idv2);
        } else {
            assert (fyw2.ac() >= 1000000);
            gms gms3 = (gms)this.aCM.remove(fyw2.ac());
            assert (gms3 != null);
            iiw iiw2 = (iiw)gms3.fGI;
            fxj fxj5 = (fxj)gms3.fGJ;
            assert (this.aCJ.containsKey(fxj5.getGUID()));
            this.aCJ.remove(fxj5.getGUID());
            djc djc3 = (djc)this.MessageDelegator.a(23811, this.getGUID(), bvd.cWJ);
            djc3.dGZ = true;
            djc3.bso = fxj5.getGUID();
            this.MessageDelegator.w(djc3);
            this.MessageDelegator.bv(fxj5.getGUID());
            fxj fxj6 = fxj2;
            fxj6.b(fxj5.aXZ());
            fxj6.jl(false);
            ajh ajh5 = this;
            fxj6.a(ajh5.aCH.Zx());
            fxj6.jo();
            this.MessageDelegator.a(fxj2);
            this.aCK.put(fxj6.getGUID(), fxj6);
            fxj6.b(iiw2);
        }
    }

    public void a(iiw iiw2, fxj fxj2) {
        assert (fxj2.bu() != null);
        don don2 = (don)this.MessageDelegator.a(23809, this.getGUID(), bvd.cWJ);
        don2.j(this.aCS);
        don2.Position = fxj2.bu().getPosition();
        don2.Rotation = fxj2.bu().getRotation();
        don2.ResourceType = fxj2.aXZ().br();
        don2.dBa = true;
        don2.dBb = this.getGUID();
        this.MessageDelegator.w(don2);
        this.aCM.put(this.aCS, new gms(iiw2, fxj2));
        ++this.aCS;
    }

    protected void a(gcu gcu2, boolean bl2) {
        bka bka2 = (bka)gcu2.aup().js(352);
        assert (bka2 != null);
        if (bl2) {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_ALL_CHANGES);
        } else {
            bka2.a(SFAttributeTypes$AttributeBlockingTypes.BLOCK_NOTHING);
        }
    }

    private void a(fwj fwj2) {
    }

    private void b(fwj fwj2) {
        cjx cjx2 = (cjx)this.MessageDelegator.a(19459, this.getGUID(), bvd.cWJ);
        cjx2.ex(true);
        cjx2.aw(fwj2.getGUID());
        this.MessageDelegator.w(cjx2);
    }

    @Override
    public void b(gcu gcu2) {
    }

    @Override
    public boolean b(gcu gcu2, efr efr2) {
        return true;
    }

    @Override
    public void a(gcu gcu2, efr efr2) {
    }
}

