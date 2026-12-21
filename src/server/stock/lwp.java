// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class lwp
extends esw
implements cuf,
lug {
    private byk aCH;
    private azv lzT;
    private lug aCz = null;
    private cuf gWa = null;
    private aoy aCw = null;
    private mar lzU = null;

    public lwp(byk byk2) {
        this.aCH = byk2;
    }

    public void c(azv azv2) {
        this.lzT = azv2;
        assert (this.lzT.Hj());
        isj isj2 = (isj)this.MessageDelegator.a(24065, this.getGUID(), bvd.cWK);
        isj2.jse = true;
        isj2.Position = this.lzT.Hl();
        isj2.Rotation = this.lzT.Hm();
        isj2.ResourceType = this.lzT.br();
        isj2.dBa = true;
        isj2.eu(this.getGUID());
        this.MessageDelegator.w(isj2);
    }

    public boolean bSv() {
        return this.lzU != null;
    }

    public void a(jdr jdr2) {
        if (jdr2.jwH == null) {
            jdr2.jwH = new bur();
        }
        if (this.bSv()) {
            this.lzU.b(jdr2.jwH);
        } else {
            dkh.c(5, "SFPlayerVillageControlPointManager", "save(): isAllLoaded() is false for " + this.bzN());
        }
    }

    public void b(jdr jdr2) {
        assert (this.bSv());
        assert (this.lzU != null);
        this.lzU.a(jdr2.jwH);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24066: {
                this.a((krl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public int xx() {
        return this.aCH.xx();
    }

    public int xv() {
        return this.aCH.xv();
    }

    public String bzN() {
        return this.aCH.Zv();
    }

    public SFGUID Zw() {
        return this.aCH.Zw();
    }

    private void a(krl krl2) {
        this.lzU = krl2.cfm();
        this.lzU.a(this);
        this.lzU.c(this);
        this.lzU.c(this);
        this.MessageDelegator.a(this.lzU);
        this.lzU.jo();
        this.lzU.kg("Free Village Control Point");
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

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        return false;
    }
}

