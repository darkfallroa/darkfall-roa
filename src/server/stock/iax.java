// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class iax
extends jxq {
    private String fG = null;
    private String dYY = null;
    private SFVector3 aHb = null;
    private float aHc = 0.0f;
    private SFGUID kb = null;
    int iIo = 0;

    public iax() {
        super(true);
        this.dc(0);
        this.ObjectType = 100;
    }

    @Override
    public void dc(int n2) {
        if (this.tb() > n2) {
            int n3 = this.tb() - n2;
            Iterator iterator = this.Rs.keySet().iterator();
            for (int i2 = 0; iterator.hasNext() && i2 < n3; ++i2) {
                SFGUID sFGUID = (SFGUID)iterator.next();
                kle kle2 = (kle)this.MessageDelegator.a(17422, this.getGUID(), sFGUID);
                kle2.cmm = 2;
                kle2.qo = this.fG;
                kle2.abW = this.dYY;
                kle2.kzw = null;
                kle2.aNd = this.kb;
                kle2.azg = this.ta();
                this.MessageDelegator.w(kle2);
                iterator.remove();
            }
        }
        super.dc(n2);
    }

    @Override
    public void tW(int n2) {
        for (SFGUID sFGUID : this.Rs.values()) {
            kle kle2 = (kle)this.MessageDelegator.a(17422, this.getGUID(), sFGUID);
            kle2.cmm = n2;
            kle2.qo = this.fG;
            kle2.abW = this.dYY;
            kle2.kzw = null;
            kle2.aNd = this.kb;
            kle2.azg = this.ta();
            this.MessageDelegator.w(kle2);
        }
        this.Rs.clear();
    }

    public List ni(SFGUID sFGUID) {
        Map map2 = this.cvV();
        if (map2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = kvs.cgy();
        for (Map.Entry entry : map2.entrySet()) {
            SFGUID sFGUID2 = (SFGUID)entry.getKey();
            SFGUID sFGUID3 = (SFGUID)entry.getValue();
            if (sFGUID3 == null || !sFGUID3.equals(sFGUID)) continue;
            arrayList.add(sFGUID2);
        }
        return arrayList;
    }

    @Override
    public int w(SFGUID sFGUID, int n2) {
        int n3 = this.aR(sFGUID);
        if (n3 == 13) {
            kle kle2 = (kle)this.MessageDelegator.a(17422, this.getGUID(), sFGUID);
            kle2.cmm = n2;
            kle2.qo = this.fG;
            kle2.abW = this.dYY;
            kle2.kzw = null;
            kle2.aNd = this.kb;
            kle2.azg = this.ta();
            this.MessageDelegator.w(kle2);
        }
        return n3;
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (this.iIo != 0) {
            csv csv2 = (csv)this.MessageDelegator.a(12036, this.getGUID(), bvd.cVY);
            csv2.dYY = this.dYY;
            csv2.fG = this.fG;
            csv2.RV = this.iIo;
            this.MessageDelegator.w(csv2);
            this.iIo = 0;
        }
    }

    @Override
    public int ta() {
        return 3;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gWa == null || !this.gWa.a(sFMessageBase, this)) {
            super.receiveMessage(sFMessageBase);
        }
    }

    public String bAH() {
        return this.dYY;
    }

    public void jF(String string) {
        if (this.dYY == null) {
            if (string == null) {
                return;
            }
            this.dYY = string;
            this.iIo |= 2;
        } else {
            if (this.dYY.equals(string)) {
                return;
            }
            this.dYY = string;
            this.iIo |= 2;
        }
    }

    public String pe() {
        return this.fG;
    }

    public void bp(String string) {
        if (this.fG == null) {
            this.fG = string;
        } else {
            if (this.fG.equals(string)) {
                return;
            }
            this.iIo |= 1;
        }
    }

    public SFVector3 zl() {
        return this.aHb;
    }

    public void E(SFVector3 sFVector3) {
        assert (sFVector3 != null);
        this.aHb = sFVector3;
    }

    public float zn() {
        return this.aHc;
    }

    public void bp(float f2) {
        this.aHc = f2;
    }

    public SFGUID el() {
        return this.kb;
    }

    public void r(SFGUID sFGUID) {
        this.kb = sFGUID;
    }
}

