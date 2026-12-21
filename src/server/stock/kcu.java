// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class kcu
extends esw
implements lct {
    private final jnz aio;
    private frf aip;
    private List kjv = kvs.cgy();
    private int geU = 0;
    private Set kjw = kvs.cgA();
    private LinkedList exA = kvs.cgD();

    public kcu(jnz jnz2) {
        this.aio = jnz2;
    }

    public void b(String string, SFGUID sFGUID) {
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 8451: {
                this.c((jnx)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.bXe();
    }

    private void bXe() {
        if (this.exA.isEmpty()) {
            return;
        }
        Iterator iterator = this.exA.iterator();
        while (iterator.hasNext()) {
            aje aje2 = (aje)iterator.next();
            if (!aje2.bu().isReadyToRun() || !this.aip.bu().isReadyToRun()) continue;
            aje2.j(this.aip.getGUID());
            aje2.F(this.aip.bu().Jr());
            aje2.K(this.aip.bu().getGUID());
            iterator.remove();
            aje2.iX();
            aje2.jc();
            this.kjw.add(aje2);
        }
    }

    public final void b(frf frf2) {
        this.aip = frf2;
    }

    public void bXf() {
        assert (this.aip != null);
        String string = this.aip.getResourceName();
        string = string.replace(" Base", " Cannon");
        int n2 = hsj.bvJ().getType(string);
        assert (n2 > 0);
        Map map2 = ezk.iG(this.aip.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n3 = ezk.iF("AttachPoint Fortress Gun 01");
        if (n3 >= 0) {
            dqc dqc2;
            for (int i2 = 0; i2 < 10 && (dqc2 = (dqc)map2.get(stringArray[n3 + i2])) != null; ++i2) {
                this.geU = i2 + 1;
            }
        } else assert (false);
        assert (this.geU > 0);
        khv khv2 = (khv)this.MessageDelegator.a(8449, this.getGUID(), bvd.cWv);
        khv2.S(n2);
        khv2.Hk(this.geU);
        khv2.nH(false);
        khv2.ep(true);
        khv2.eu(this.getGUID());
        this.MessageDelegator.w(khv2);
    }

    private void c(jnx jnx2) {
        assert (jnx2.bSM() != null);
        assert (jnx2.bSM().length > 0);
        for (int i2 = 0; i2 < jnx2.bSM().length; ++i2) {
            assert (jnx2.bSM()[i2] != null);
            assert (jnx2.bSM()[i2] instanceof aje);
            aje aje2 = (aje)jnx2.bSM()[i2];
            bdf bdf2 = aje2.bbb();
            aje2.j(this.aip.getGUID());
            aje2.F(this.aip.bu().Jr());
            aje2.K(this.aip.bu().getGUID());
            bdf2.setPosition(this.aip.bu().getPosition());
            bdf2.setRotation(this.aip.bu().getRotation());
            aje2.b(bdf2);
            this.MessageDelegator.a(aje2);
            this.exA.add(aje2);
        }
        this.b(jnx2.bSM());
    }

    private void b(guh[] guhArray) {
        assert (this.aip.bu() != null);
        Map map2 = ezk.iG(this.aip.bu().getFileName());
        assert (map2 != null);
        String[] stringArray = ezk.aLb();
        int n2 = ezk.iF("AttachPoint Fortress Gun 01");
        int n3 = ezk.iF("AttachPoint Fortress Gun 01 Player");
        assert (n3 >= 0);
        for (int i2 = 0; i2 < guhArray.length; ++i2) {
            dqc dqc2 = (dqc)map2.get(stringArray[n2 + i2]);
            dqc dqc3 = (dqc)map2.get(stringArray[n3 + i2]);
            assert (dqc2 != null);
            assert (dqc3 != null);
            guh guh2 = guhArray[i2];
            guh2.m(dqc2.kD());
            jei jei2 = new jei(dqc2.getRotation());
            guh2.a(jei2);
            guh2.bR(dqc3.kD());
            guh2.L(new jei(dqc3.getRotation()));
        }
    }
}

