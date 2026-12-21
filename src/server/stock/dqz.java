// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class dqz
extends esw
implements cuf {
    private final jnz aio;
    private List eAL = kvs.cgy();

    public dqz(jnz jnz2) {
        this.aio = jnz2;
    }

    public void b(String string, SFGUID sFGUID) {
        for (gmk gmk2 : this.eAL) {
            gmk2.jw(string);
        }
    }

    public void asS() {
        if (!this.aio.bSU().V()) {
            return;
        }
        List list = this.aio.bSU().W();
        assert (!list.isEmpty());
        for (gyu gyu2 : list) {
            ceq ceq2 = (ceq)this.MessageDelegator.a(25089, this.getGUID(), bvd.cWO);
            ceq2.S(gyu2.br());
            ceq2.setPosition(gyu2.Hl());
            ceq2.setRotation(gyu2.Hm());
            ceq2.ep(true);
            ceq2.eu(this.getGUID());
            this.MessageDelegator.w(ceq2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 25090: {
                this.a((eqq)sFMessageBase);
            }
        }
    }

    private void a(eqq eqq2) {
        assert (eqq2.aGU() != null);
        gmk gmk2 = eqq2.aGU();
        gmk2.a(this);
        gmk2.jo();
        this.MessageDelegator.a(gmk2);
        this.eAL.add(gmk2);
        if (this.aio.aRN() != null && this.aio.aRO() != null) {
            gmk2.jw(this.aio.aRO());
        }
    }

    @Override
    public boolean a(SFMessageBase sFMessageBase, esw esw2) {
        if (!(esw2 instanceof gmk)) {
            return false;
        }
        switch (sFMessageBase.caC()) {
            case 25092: {
                this.a((jzk)sFMessageBase, (gmk)esw2);
                return true;
            }
        }
        return false;
    }

    private void a(jzk jzk2, gmk gmk2) {
        epu epu2 = (epu)this.MessageDelegator.a(25093, gmk2.getGUID(), jzk2.cC());
        this.MessageDelegator.a(jzk2, epu2);
        epu2.L = this.aio.aRN();
        epu2.K = this.aio.aRO();
        this.MessageDelegator.w(epu2);
    }
}

