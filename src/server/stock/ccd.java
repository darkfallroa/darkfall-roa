// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class ccd
extends hwv {
    private static final int dxg = 0;
    private static final int dxh = 1;
    private static final int dxi = 2;
    private static final int dxj = 3;
    private static final int dxk = 4;
    private static final int dxl = 5;
    private static final int dxm = 6;
    private static final int dxn = 7;
    private static final int dxo = 8;
    private static final int dxp = 9;
    private static final int Iw = 10;
    private static final aan[] aEw = new aan[]{new aan("param1", SFChatCommandParameter$TYPE.STRING, true, eab.eOX)};
    private static final aan[] dxq = new aan[]{new aan("type", SFChatCommandParameter$TYPE.STRING, false, eab.ePc), new aan("value", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.ePd)};
    private static final aan[] dxr = new aan[]{new aan("type", SFChatCommandParameter$TYPE.STRING, false, eab.ePc), new aan("value", SFChatCommandParameter$TYPE.FLOAT, false, eab.ePd)};
    private static final aan[] dxs = new aan[]{new aan("mode", SFChatCommandParameter$TYPE.STRING, false, eab.ePg), new aan("direction", SFChatCommandParameter$TYPE.STRING, false, eab.ePh), new aan("distance", SFChatCommandParameter$TYPE.FLOAT, true, eab.ePi)};
    private static final aan[] dxt = new aan[]{new aan("amount", SFChatCommandParameter$TYPE.FLOAT, false, eab.ePj)};
    private static final aan[] dxu = new aan[0];
    private static final aan[] dxv = new aan[]{new aan("friendly", SFChatCommandParameter$TYPE.BOOLEAN, false, eab.ePk)};
    private static final aan[] dxw = new aan[0];
    private boolean Initialized;
    private SFGUID Ix;
    private SFGUID OB;
    private Object dxx;

    public ccd() {
        super(iDE);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                this.a((lzl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.ADMIN, 0, "ai_test", eab.eOW, aEw);
        this.a(SFPlayerAccessLevelType.ADMIN, 1, "ai_die", eab.ePl, dxu);
        this.a(SFPlayerAccessLevelType.ADMIN, 2, "ai_move", eab.ePq, dxs);
        this.a(SFPlayerAccessLevelType.ADMIN, 3, "ai_rotate", eab.ePr, dxt);
        this.a(SFPlayerAccessLevelType.ADMIN, 4, "ai_global_config", eab.ePo, dxq);
        this.a(SFPlayerAccessLevelType.ADMIN, 5, "ai_global_property", eab.ePr, dxr);
        this.a(SFPlayerAccessLevelType.ADMIN, 6, "ai_config", eab.ePo, dxq);
        this.a(SFPlayerAccessLevelType.ADMIN, 7, "ai_property", eab.ePr, dxr);
        this.a(SFPlayerAccessLevelType.ADMIN, 8, "ai_befriend", eab.ePm, dxv);
        this.a(SFPlayerAccessLevelType.ADMIN, 9, "ai_judas", eab.ePn, dxw);
    }

    private SFGUID aj() {
        hiv hiv2 = (hiv)this.MessageDelegator.aKm().bkz().br(bvd.cWV);
        SFGUID sFGUID = hiv2.bqR();
        if (sFGUID == null) {
            return null;
        }
        return sFGUID;
    }

    private void a(lzl lzl2) {
        if (lzl2.Ix == null) {
            return;
        }
        this.Ix = lzl2.Ix;
        this.OB = lzl2.OB;
        this.dxx = lzl2.my;
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        switch (n2) {
            case 0: {
                this.m(objectArray);
                return;
            }
            case 1: {
                this.abz();
                return;
            }
            case 2: {
                this.j(objectArray);
                return;
            }
            case 3: {
                this.i(objectArray);
                return;
            }
            case 6: {
                this.g(objectArray);
                return;
            }
            case 7: {
                this.h(objectArray);
                return;
            }
            case 4: {
                this.k(objectArray);
                return;
            }
            case 5: {
                this.l(objectArray);
                return;
            }
            case 8: {
                this.f(objectArray);
                return;
            }
            case 9: {
                this.aby();
                return;
            }
        }
        super.a(n2, objectArray, string);
    }

    private void aby() {
        SFGUID sFGUID = this.aj();
        if (sFGUID == null) {
            this.m(new lns("Nothing targeted!"));
            return;
        }
        eof eof2 = (eof)this.n(13328, sFGUID);
        this.a(eof2);
    }

    private void f(Object[] objectArray) {
        SFGUID sFGUID = this.aj();
        if (sFGUID == null) {
            this.m(new lns("Nothing targeted!"));
            return;
        }
        boolean bl2 = ((hnz)objectArray[0]).booleanValue();
        hlk hlk2 = (hlk)this.n(13327, sFGUID);
        hlk2.ioC = this.Ix;
        hlk2.hUm = bl2;
        this.a(hlk2);
    }

    private void g(Object[] objectArray) {
        SFGUID sFGUID = this.aj();
        if (sFGUID == null) {
            this.m(new lns("Nothing targeted!"));
            return;
        }
        ah ah2 = (ah)this.n(13322, sFGUID);
        int n2 = ah.b((String)objectArray[0]);
        boolean bl2 = ((hnz)objectArray[1]).booleanValue();
        ah2.ConfigType = n2;
        ah2.aS = bl2;
        this.a(ah2);
    }

    private void h(Object[] objectArray) {
        SFGUID sFGUID = this.aj();
        if (sFGUID == null) {
            this.m(new lns("Nothing targeted!"));
            return;
        }
        cwq cwq2 = (cwq)this.n(13326, sFGUID);
        int n2 = cwq.gg((String)objectArray[0]);
        float f2 = ((koz)objectArray[1]).floatValue();
        cwq2.efk = n2;
        cwq2.efl = f2;
        this.a(cwq2);
    }

    private void i(Object[] objectArray) {
        SFGUID sFGUID = this.aj();
        if (sFGUID == null) {
            this.m(new lns("Nothing targeted!"));
            return;
        }
        float f2 = ((koz)objectArray[0]).floatValue();
        ciy ciy2 = (ciy)this.n(13324, sFGUID);
        ciy2.dGu = f2;
        this.a(ciy2);
    }

    private void j(Object[] objectArray) {
        SFGUID sFGUID = this.aj();
        if (sFGUID == null) {
            this.m(new lns("Nothing targeted!"));
            return;
        }
        float f2 = 5.0f;
        int n2 = dag.gj((String)objectArray[0]);
        int n3 = dag.gk((String)objectArray[1]);
        if (objectArray.length > 2) {
            f2 = ((koz)objectArray[2]).floatValue();
        }
        dag dag2 = (dag)this.n(13323, sFGUID);
        dag2.ND = n2;
        dag2.ekE = n3;
        dag2.lB = f2;
        this.a(dag2);
    }

    private void k(Object[] objectArray) {
        fff fff2 = (fff)this.n(16648, this.Ix);
        fff2.ConfigType = ah.b((String)objectArray[0]);
        fff2.aS = ((hnz)objectArray[1]).booleanValue();
        this.a(fff2);
    }

    private void l(Object[] objectArray) {
        fmn fmn2 = (fmn)this.n(16650, this.Ix);
        fmn2.efk = cwq.gg((String)objectArray[0]);
        fmn2.efl = ((koz)objectArray[1]).floatValue();
        this.a(fmn2);
    }

    private void abz() {
        SFGUID sFGUID = this.aj();
        if (sFGUID == null) {
            this.m(new lns("Nothing targeted!"));
            return;
        }
        ilj ilj2 = (ilj)this.n(13316, sFGUID);
        this.a(ilj2);
    }

    private void m(Object[] objectArray) {
        SFGUID sFGUID = this.aj();
        if (sFGUID == null) {
            this.m(new lns("Nothing targeted!"));
            return;
        }
        fhf fhf2 = (fhf)this.n(13313, sFGUID);
        fhf2.iR((String)objectArray[0]);
        this.a(fhf2);
    }
}

