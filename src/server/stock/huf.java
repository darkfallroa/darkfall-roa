// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class huf
extends esw {
    private final asd jM;
    private Map izX = kvs.cgz();

    public huf(asd asd2) {
        this.jM = asd2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24837: {
                this.a((cki)sFMessageBase);
                break;
            }
            case 24838: {
                this.a((akc)sFMessageBase);
                break;
            }
            case 24840: {
                this.a((bmf)sFMessageBase);
                break;
            }
            case 24847: {
                this.a((lie)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(cki cki2) {
        bxt bxt2;
        assert (cki2.adm != null);
        bxt bxt3 = bxt2 = cki2.dHC == null ? null : this.jM.bQ(cki2.dHC);
        if (cki2.LZ == 1) {
            if (bxt2 != null) {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_RE_CAPTURED_CLAN, bxt2.YQ(), bxt2.YU(), new fsj(cki2.dHB));
            } else {
                fsj fsj2 = new fsj("Unknown");
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_RE_CAPTURED_CLAN, fsj2, fsj2, new fsj(cki2.dHB));
            }
            this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_GLOBAL, this.jM.CW(), new fsj(cki2.dHB));
            if (bxt2 != null) {
                this.a(cki2, bxt2);
            }
        } else if (cki2.LZ == 3) {
            assert (!this.izX.containsKey(cki2.adm));
            iao iao2 = new iao();
            iao2.jB(cki2.adm);
            iao2.cm(cki2.dHD);
            iao2.no(cki2.dHB);
            iao2.nj("Unknown");
            iao2.h(cki2.dHE);
            this.izX.put(cki2.adm, iao2);
        } else {
            assert (!this.izX.containsKey(cki2.adm));
            iao iao3 = new iao();
            iao3.jB(cki2.adm);
            iao3.cm(cki2.dHD);
            iao3.no(cki2.dHB);
            iao3.h(cki2.dHE);
            if (bxt2 != null) {
                iao3.nj(bxt2.YR());
            } else {
                iao3.nj("Unknown");
            }
            if (bxt2 != null) {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_CLAN, bxt2.YQ(), bxt2.YU(), new fsj(cki2.dHB));
            } else {
                fsj fsj3 = new fsj("Unknown");
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_CLAN, fsj3, fsj3, new fsj(cki2.dHB));
            }
            this.izX.put(cki2.adm, iao3);
            this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_GLOBAL, this.jM.CW(), new fsj(cki2.dHB));
            if (bxt2 != null) {
                this.a(cki2, bxt2);
            }
        }
    }

    private void a(lie lie2) {
        if (lie2.ResourceTypes == null || lie2.aMt == null) {
            assert (false);
            return;
        }
        if (lie2.ResourceTypes.length == 0 || lie2.aMt.length == 0) {
            assert (false);
            return;
        }
        if (lie2.ResourceTypes.length != lie2.aMt.length) {
            assert (false);
            return;
        }
        iao iao2 = this.jm(lie2.bm);
        hbe hbe2 = null;
        fsj fsj2 = new fsj(this.jM.oP());
        if (iao2 == null) {
            assert (false);
            hbe2 = new fsj("Unknown");
        } else {
            hbe2 = iao2.bAx();
        }
        jot[] jotArray = new jot[lie2.ResourceTypes.length];
        for (int i2 = 0; i2 < lie2.ResourceTypes.length; ++i2) {
            this.jM.y(lie2.ResourceTypes[i2], lie2.aMt[i2]);
            hbe hbe3 = lft.Jo(lie2.ResourceTypes[i2]);
            fsj fsj3 = new fsj(Integer.toString(lie2.aMt[i2]));
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_REWARD, hbe2, fsj2, fsj3, hbe3);
            jotArray[i2] = new jot(lie2.ResourceTypes[i2], lie2.aMt[i2], true);
        }
        aaa aaa2 = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
        aaa2.L = this.jM.getGUID();
        aaa2.dT = hbe2.h();
        aaa2.ObjectType = 1;
        aaa2.abF = jotArray;
        this.MessageDelegator.w(aaa2);
    }

    private void a(akc akc2) {
        assert (akc2.adm != null);
        assert (this.izX.containsKey(akc2.adm));
        if (!this.izX.containsKey(akc2.adm)) {
            return;
        }
        iao iao2 = (iao)this.izX.remove(akc2.adm);
        assert (iao2 != null);
        if (akc2.aDX == 1) {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_LOST_TIMEOUT_CLAN, new fsj(iao2.bAw()));
        } else if (akc2.aDX == 2) {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_LOST_TO_OTHER_CLAN_CLAN, new fsj(iao2.bAw()), new fsj(akc2.aDY));
            this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_FORTRESS_SYSTEM_CAPTURED_FROM_CLAN_GLOBAL, new fsj(iao2.bAw()), this.jM.CW(), new fsj(akc2.aDY));
        } else assert (false) : "Unknown reason";
    }

    private void a(bmf bmf2) {
        dts dts2 = (dts)this.MessageDelegator.a(24841, this.getGUID(), bmf2.cC());
        this.MessageDelegator.a(bmf2, dts2);
        if (!this.izX.isEmpty()) {
            SFGUID[] sFGUIDArray = new SFGUID[this.izX.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.izX.size()];
            String[] stringArray = new String[this.izX.size()];
            String[] stringArray2 = new String[this.izX.size()];
            ffn[] ffnArray = new ffn[this.izX.size()];
            int n2 = 0;
            for (Map.Entry entry : this.izX.entrySet()) {
                sFGUIDArray[n2] = (SFGUID)entry.getKey();
                sFVector3Array[n2] = ((iao)entry.getValue()).bAv();
                stringArray[n2] = ((iao)entry.getValue()).bAw();
                stringArray2[n2] = ((iao)entry.getValue()).bzO();
                ffn ffn2 = new ffn();
                ffn2.cKs = ((iao)entry.getValue()).bAy().toArray(new SFVector3[((iao)entry.getValue()).bAy().size()]);
                ffnArray[n2] = ffn2;
            }
            dts2.eEm = stringArray2;
            dts2.eEn = ffnArray;
            dts2.eEj = sFGUIDArray;
            dts2.eEl = stringArray;
            dts2.eEk = sFVector3Array;
        }
        this.MessageDelegator.w(dts2);
    }

    private void a(cki cki2, bxt bxt2) {
        kfu kfu2 = (kfu)this.MessageDelegator.a(3604, this.getGUID(), bvd.cZm);
        kfu2.adm = cki2.adm;
        kfu2.dHB = cki2.dHB;
        kfu2.dHD = cki2.dHD;
        kfu2.iHk = bxt2.YR();
        kfu2.dHE = cki2.dHE;
        kfu2.O = bxt2.YP().ordinal();
        kfu2.kS = bxt2.getAlignment();
        kfu2.kX = bxt2.uw();
        kfu2.kY = bxt2.uy();
        kfu2.deD = bxt2.YO();
        kfu2.kV = bxt2.us();
        kfu2.kW = bxt2.ut();
        kfu2.L = this.jM.getGUID();
        kfu2.K = this.jM.oP();
        kfu2.LZ = cki2.LZ;
        this.MessageDelegator.w(kfu2);
    }

    private iao jm(SFGUID sFGUID) {
        return (iao)this.izX.get(sFGUID);
    }

    public void ee() {
        for (SFGUID sFGUID : this.izX.keySet()) {
            joh joh2 = (joh)this.MessageDelegator.a(24848, this.getGUID(), sFGUID);
            joh2.L = this.jM.getGUID();
            this.MessageDelegator.w(joh2);
        }
        this.izX.clear();
    }
}

