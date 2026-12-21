// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.ai.SFAIMoveMessage;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class bje
extends bja {
    private static final int juh = 0;
    private static final int jui = 1;
    private static final int juj = 2;
    private static final int juk = 3;
    private static final int jul = 4;
    private static final int jum = 5;
    private static final int jun = 6;
    private static final int juo = 7;
    private static final int jup = 8;
    private static final int juq = 9;
    private static final int jur = 10;
    private static final SFChatCommandParameter[] jus = new SFChatCommandParameter[]{new SFChatCommandParameter("param1", SFChatCommandParameter$TYPE.STRING, true, nfb.bqgi)};
    private static final SFChatCommandParameter[] jut = new SFChatCommandParameter[]{new SFChatCommandParameter("type", SFChatCommandParameter$TYPE.STRING, false, nfb.bqgn), new SFChatCommandParameter("value", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqgo)};
    private static final SFChatCommandParameter[] juu = new SFChatCommandParameter[]{new SFChatCommandParameter("type", SFChatCommandParameter$TYPE.STRING, false, nfb.bqgn), new SFChatCommandParameter("value", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqgo)};
    private static final SFChatCommandParameter[] juv = new SFChatCommandParameter[]{new SFChatCommandParameter("mode", SFChatCommandParameter$TYPE.STRING, false, nfb.bqgr), new SFChatCommandParameter("direction", SFChatCommandParameter$TYPE.STRING, false, nfb.bqgs), new SFChatCommandParameter("distance", SFChatCommandParameter$TYPE.FLOAT, true, nfb.bqgt)};
    private static final SFChatCommandParameter[] juw = new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.FLOAT, false, nfb.bqgu)};
    private static final SFChatCommandParameter[] jux = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] juy = new SFChatCommandParameter[]{new SFChatCommandParameter("friendly", SFChatCommandParameter$TYPE.BOOLEAN, false, nfb.bqgv)};
    private static final SFChatCommandParameter[] juz = new SFChatCommandParameter[0];
    private boolean Initialized;
    private SFGUID jva;
    private SFGUID eiy;
    private Object jvb;

    public bje() {
        super(jtu);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.ADMIN, 0, "ai_test", nfb.bqgh, jus);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 1, "ai_die", nfb.bqgw, jux);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 2, "ai_move", nfb.bqhb, juv);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 3, "ai_rotate", nfb.bqhc, juw);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 4, "ai_global_config", nfb.bqgz, jut);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 5, "ai_global_property", nfb.bqhc, juu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 6, "ai_config", nfb.bqgz, jut);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 7, "ai_property", nfb.bqhc, juu);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 8, "ai_befriend", nfb.bqgx, juy);
        this.aaa(SFPlayerAccessLevelType.ADMIN, 9, "ai_judas", nfb.bqgy, juz);
    }

    private SFGUID bsf() {
        cho cho2 = (cho)this.MessageDelegator.kbw().kbs().aad(net.bpbf);
        SFGUID sFGUID = cho2.fvw();
        if (sFGUID == null) {
            return null;
        }
        return sFGUID;
    }

    private void aaa(ett ett2) {
        if (ett2.jva == null) {
            return;
        }
        this.jva = ett2.jva;
        this.eiy = ett2.eiy;
        this.jvb = ett2.dgh;
    }

    @Override
    protected final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected final void aab(int n, Object[] objectArray, String string) {
        switch (n) {
            case 0: {
                this.aaj(objectArray);
                return;
            }
            case 1: {
                this.dtc();
                return;
            }
            case 2: {
                this.aag(objectArray);
                return;
            }
            case 3: {
                this.aaf(objectArray);
                return;
            }
            case 6: {
                this.aad(objectArray);
                return;
            }
            case 7: {
                this.aae(objectArray);
                return;
            }
            case 4: {
                this.aah(objectArray);
                return;
            }
            case 5: {
                this.aai(objectArray);
                return;
            }
            case 8: {
                this.aac(objectArray);
                return;
            }
            case 9: {
                this.dtb();
                return;
            }
        }
        super.aab(n, objectArray, string);
    }

    private void dtb() {
        SFGUID sFGUID = this.bsf();
        if (sFGUID == null) {
            this.aac(new nly("Nothing targeted!"));
            return;
        }
        elg elg2 = (elg)this.aag(13328, sFGUID);
        this.aaj(elg2);
    }

    private void aac(Object[] objectArray) {
        SFGUID sFGUID = this.bsf();
        if (sFGUID == null) {
            this.aac(new nly("Nothing targeted!"));
            return;
        }
        boolean bl = ((nek)objectArray[0]).rzh();
        ela ela2 = (ela)this.aag(13327, sFGUID);
        ela2.afmt = this.jva;
        ela2.afmu = bl;
        this.aaj(ela2);
    }

    private void aad(Object[] objectArray) {
        SFGUID sFGUID = this.bsf();
        if (sFGUID == null) {
            this.aac(new nly("Nothing targeted!"));
            return;
        }
        ele ele2 = (ele)this.aag(13322, sFGUID);
        int n = ele.aug((String)objectArray[0]);
        boolean bl = ((nek)objectArray[1]).rzh();
        ele2.ConfigType = n;
        ele2.afmx = bl;
        this.aaj(ele2);
    }

    private void aae(Object[] objectArray) {
        SFGUID sFGUID = this.bsf();
        if (sFGUID == null) {
            this.aac(new nly("Nothing targeted!"));
            return;
        }
        ell ell2 = (ell)this.aag(13326, sFGUID);
        int n = ell.auj((String)objectArray[0]);
        float f = ((nfu)objectArray[1]).sbe();
        ell2.pti = n;
        ell2.afnf = f;
        this.aaj(ell2);
    }

    private void aaf(Object[] objectArray) {
        SFGUID sFGUID = this.bsf();
        if (sFGUID == null) {
            this.aac(new nly("Nothing targeted!"));
            return;
        }
        float f = ((nfu)objectArray[0]).sbe();
        eln eln2 = (eln)this.aag(13324, sFGUID);
        eln2.afnh = f;
        this.aaj(eln2);
    }

    private void aag(Object[] objectArray) {
        SFGUID sFGUID = this.bsf();
        if (sFGUID == null) {
            this.aac(new nly("Nothing targeted!"));
            return;
        }
        float f = 5.0f;
        int n = SFAIMoveMessage.auh((String)objectArray[0]);
        int n2 = SFAIMoveMessage.aui((String)objectArray[1]);
        if (objectArray.length > 2) {
            f = ((nfu)objectArray[2]).sbe();
        }
        SFAIMoveMessage sFAIMoveMessage = (SFAIMoveMessage)this.aag(13323, sFGUID);
        sFAIMoveMessage.afnb = n;
        sFAIMoveMessage.afnc = n2;
        sFAIMoveMessage.avy = f;
        this.aaj(sFAIMoveMessage);
    }

    private void aah(Object[] objectArray) {
        fem fem2 = (fem)this.aag(16648, this.jva);
        fem2.ConfigType = ele.aug((String)objectArray[0]);
        fem2.afmx = ((nek)objectArray[1]).rzh();
        this.aaj(fem2);
    }

    private void aai(Object[] objectArray) {
        feo feo2 = (feo)this.aag(16650, this.jva);
        feo2.pti = ell.auj((String)objectArray[0]);
        feo2.afnf = ((nfu)objectArray[1]).sbe();
        this.aaj(feo2);
    }

    private void dtc() {
        SFGUID sFGUID = this.bsf();
        if (sFGUID == null) {
            this.aac(new nly("Nothing targeted!"));
            return;
        }
        elf elf2 = (elf)this.aag(13316, sFGUID);
        this.aaj(elf2);
    }

    private void aaj(Object[] objectArray) {
        SFGUID sFGUID = this.bsf();
        if (sFGUID == null) {
            this.aac(new nly("Nothing targeted!"));
            return;
        }
        elx elx2 = (elx)this.aag(13313, sFGUID);
        elx2.auk((String)objectArray[0]);
        this.aaj(elx2);
    }
}

