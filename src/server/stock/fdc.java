// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class fdc
extends esw {
    private final asd jM;
    private Map cKb = kvs.cgz();

    public fdc(asd asd2) {
        this.jM = asd2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24068: {
                this.a((ipn)sFMessageBase);
                break;
            }
            case 24070: {
                this.a((got)sFMessageBase);
                break;
            }
            case 24069: {
                this.a((uh)sFMessageBase);
                break;
            }
            case 24071: {
                this.a((iag)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ipn ipn2) {
        assert (ipn2.RZ != null);
        bxt bxt2 = this.jM.bQ(ipn2.dHC);
        if (ipn2.LZ == 1) {
            hzp hzp2 = (hzp)this.cKb.get(ipn2.RZ);
            assert (hzp2 != null);
            if (bxt2 != null) {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_RE_CAPTURED_CLAN, bxt2.YQ(), bxt2.YU(), new fsj(ipn2.iHj));
                if (hzp2 != null) {
                    hzp2.nj(bxt2.YR());
                    hzp2.jv(bxt2.YO());
                }
            } else {
                fsj fsj2 = new fsj("Unknown");
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_RE_CAPTURED_CLAN, fsj2, fsj2, new fsj(ipn2.iHj));
                if (hzp2 != null) {
                    hzp2.nj("Unknown");
                    hzp2.jv(null);
                }
            }
            this.a(ipn2, bxt2);
        } else if (ipn2.LZ == 3) {
            assert (!this.cKb.containsKey(ipn2.RZ));
            hzp hzp3 = new hzp();
            hzp3.gq(ipn2.RZ);
            hzp3.cl(ipn2.iHh);
            hzp3.Bx(ipn2.iHi);
            hzp3.By(ipn2.RY);
            hzp3.ni(ipn2.iHj);
            if (bxt2 == null) {
                hzp3.nj("Unknown");
                hzp3.jv(ipn2.dHC);
            } else {
                hzp3.nj(bxt2.YR());
                hzp3.jv(bxt2.YO());
            }
            this.cKb.put(ipn2.RZ, hzp3);
        } else {
            assert (!this.cKb.containsKey(ipn2.RZ));
            hzp hzp4 = new hzp();
            hzp4.gq(ipn2.RZ);
            hzp4.cl(ipn2.iHh);
            hzp4.Bx(ipn2.iHi);
            hzp4.By(ipn2.RY);
            hzp4.ni(ipn2.iHj);
            if (bxt2 != null) {
                hzp4.nj(bxt2.YR());
                hzp4.jv(bxt2.YO());
            } else {
                hzp4.nj("Unknown");
                hzp4.jv(null);
            }
            if (bxt2 != null) {
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_CLAN, bxt2.YQ(), bxt2.YU(), new fsj(ipn2.iHj));
            } else {
                fsj fsj3 = new fsj("Unknown");
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_CLAN, fsj3, fsj3, new fsj(ipn2.iHj));
            }
            this.cKb.put(ipn2.RZ, hzp4);
            this.jM.b(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_CAPTURED_GLOBAL, this.jM.CW(), new fsj(ipn2.iHj));
            this.a(hzp4);
            this.a(ipn2, bxt2);
        }
    }

    private void a(ipn ipn2, bxt bxt2) {
        int n2 = hip.bba;
        int n3 = hip.bbb;
        String string = "'" + eml.ic(ipn2.iHj) + "'";
        long l2 = this.jM.getGUID().getGUID();
        String string2 = "'" + this.jM.oP() + "'";
        String string3 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        float f2 = ipn2.iHh.x;
        float f3 = ipn2.iHh.y;
        float f4 = ipn2.iHh.z;
        String string4 = hip.ca(ipn2.iHh);
        String string5 = string4 == null ? "'Invalid Position'" : "'" + string4 + "'";
        int n4 = bxt2 != null ? bxt2.YO().getObjectSpaceGUID() : -1;
        String string6 = "call updateClanControlPointsTables(" + n2 + "," + n3 + "," + l2 + "," + string2 + "," + string + "," + n4 + "," + f2 + "," + f3 + "," + f4 + "," + string5 + "," + string3 + ")";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string6);
        this.MessageDelegator.b(bck2);
    }

    private void a(got got2) {
        assert (got2.RZ != null);
        assert (this.cKb.containsKey(got2.RZ));
        if (!this.cKb.containsKey(got2.RZ)) {
            return;
        }
        hzp hzp2 = (hzp)this.cKb.remove(got2.RZ);
        assert (hzp2 != null);
        this.b(hzp2);
        if (got2.aDX == 1) {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_LOST_TIMEOUT_CLAN, new fsj(hzp2.bzN()));
        } else if (got2.aDX == 2) {
            this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_LOST_TO_OTHER_CLAN_CLAN, new fsj(hzp2.bzN()), new fsj(got2.aDY));
        } else assert (false) : "Unknown reason";
    }

    private void a(uh uh2) {
        assert (this.cKb.containsKey(uh2.RZ));
        hzp hzp2 = (hzp)this.cKb.get(uh2.RZ);
        if (hzp2 == null) {
            return;
        }
        switch (uh2.RV) {
            case 2: {
                hzp2.Bx(uh2.RX);
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_HOUSE_NUMBER_UPDATE_CLAN, new fsj(Integer.toString(uh2.RX)), new fsj(hzp2.bzN()));
                break;
            }
            case 4: {
                hzp2.By(uh2.RY);
                break;
            }
            case 1: {
                Object object;
                Object object2;
                bxt bxt2 = this.jM.bQ(hzp2.bzP());
                int n2 = uh2.RW;
                int n3 = 0;
                if (bxt2 != null && (n3 = uh2.RW - (n2 = uh2.RW / 2)) < 0) {
                    n3 = 0;
                }
                this.jM.y(lft.las, n2);
                this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_TAXES_CLAN, new fsj(Integer.toString(n2)), new fsj(hzp2.bzN()));
                if (n3 > 0) {
                    object2 = (ceu)this.MessageDelegator.a(7955, this.getGUID(), bxt2.YO());
                    object = new int[]{lft.las};
                    int[] nArray = new int[]{n3};
                    object2.ResourceTypes = object;
                    object2.aMt = nArray;
                    object2.dBA = null;
                    this.MessageDelegator.w((SFMessageBase)object2);
                    this.jM.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_TAXES_FOR_CAPTURER_CLAN, new fsj(Integer.toString(n3)), new fsj(hzp2.bzN()), bxt2.YU());
                    heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bxt2.YO());
                    hbe[] hbeArray = new hbe[]{new fsj(Integer.toString(n3)), new fsj(hzp2.bzN())};
                    heu2.aKO = hbeArray;
                    heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CONTROL_POINT_TAXES_PERSONAL);
                    this.MessageDelegator.w(heu2);
                }
                object2 = new jot[]{new jot(lft.las, n2, true)};
                object = (aaa)this.MessageDelegator.a(3585, this.getGUID(), bvd.cZm);
                object.L = this.jM.getGUID();
                object.dT = hzp2.bzN();
                object.ObjectType = 2;
                object.abF = object2;
                this.MessageDelegator.w((SFMessageBase)object);
                break;
            }
            case 3: {
                break;
            }
            case 5: {
                break;
            }
            default: {
                assert (false) : "Unknown type: " + uh2.RV;
                break;
            }
        }
    }

    public void aNh() {
        for (hzp hzp2 : this.cKb.values()) {
            SFGUID sFGUID = hzp2.bzP();
            if (sFGUID == null || !hzp2.bzO().equals("Unknown")) continue;
            bxt bxt2 = this.jM.bQ(sFGUID);
            if (bxt2 == null) {
                hzp2.jv(null);
                continue;
            }
            hzp2.nj(bxt2.YR());
        }
    }

    private void a(iag iag2) {
        aho aho2 = (aho)this.MessageDelegator.a(24072, this.getGUID(), iag2.cC());
        this.MessageDelegator.a(iag2, aho2);
        if (this.cKb.isEmpty()) {
            this.MessageDelegator.w(aho2);
            return;
        }
        aho2.axw = new String[this.cKb.size()];
        aho2.axs = new SFGUID[this.cKb.size()];
        aho2.axv = new String[this.cKb.size()];
        aho2.axt = new SFVector3[this.cKb.size()];
        aho2.axu = new int[this.cKb.size()];
        int n2 = 0;
        for (hzp hzp2 : this.cKb.values()) {
            aho2.axw[n2] = hzp2.bzO();
            aho2.axs[n2] = hzp2.aIA();
            aho2.axv[n2] = hzp2.bzN();
            aho2.axt[n2] = hzp2.bzK();
            aho2.axu[n2] = hzp2.bzL();
            ++n2;
        }
        this.MessageDelegator.w(aho2);
    }

    private void a(hzp hzp2) {
        assert (hzp2 != null);
        dvf dvf2 = (dvf)this.MessageDelegator.a(24073, this.jM.getGUID(), bvd.cYB);
        dvf2.eHH = new String[1];
        dvf2.eHH[0] = hzp2.bzN();
        dvf2.eHG = new SFVector3[1];
        dvf2.eHG[0] = hzp2.bzK();
        dvf2.eHF = 1;
        this.jM.n(dvf2);
    }

    private void b(hzp hzp2) {
        dvf dvf2 = (dvf)this.MessageDelegator.a(24073, this.jM.getGUID(), bvd.cYB);
        dvf2.eHH = new String[1];
        dvf2.eHH[0] = hzp2.bzN();
        dvf2.eHG = new SFVector3[1];
        dvf2.eHG[0] = hzp2.bzK();
        dvf2.eHF = 2;
        this.jM.n(dvf2);
    }

    private void l(bxt bxt2) {
        Object object2;
        if (this.cKb.isEmpty()) {
            return;
        }
        SFVector3[] sFVector3Array = new SFVector3[this.cKb.size()];
        String[] stringArray = new String[this.cKb.size()];
        int n2 = 0;
        for (Object object2 : this.cKb.values()) {
            sFVector3Array[n2] = ((hzp)object2).bzK();
            stringArray[n2] = ((hzp)object2).bzN();
            ++n2;
        }
        dvf dvf2 = (dvf)this.MessageDelegator.a(24073, this.jM.getGUID(), bvd.cYB);
        object2 = new SFGUID(bxt2.uD(), dvf2.alC().getObjectSpaceGUID(), dvf2.alC().getObjectGUID());
        dvf2.hD((SFGUID)object2);
        dvf2.eHH = stringArray;
        dvf2.eHG = sFVector3Array;
        dvf2.eHF = 1;
        this.MessageDelegator.w(dvf2);
    }

    private void m(bxt bxt2) {
        dvf dvf2 = (dvf)this.MessageDelegator.a(24073, this.jM.getGUID(), bvd.cYB);
        SFGUID sFGUID = new SFGUID(bxt2.uD(), dvf2.alC().getObjectSpaceGUID(), dvf2.alC().getObjectGUID());
        dvf2.hD(sFGUID);
        dvf2.eHF = 3;
        this.MessageDelegator.w(dvf2);
    }

    public void c(bxt bxt2) {
        if (bxt2.uC()) {
            this.l(bxt2);
        }
    }

    public void d(bxt bxt2) {
        if (!bxt2.uC()) {
            return;
        }
        this.m(bxt2);
    }

    public void a(bxt bxt2) {
        if (!bxt2.uC()) {
            return;
        }
        this.l(bxt2);
    }

    public void ee() {
        for (SFGUID sFGUID : this.cKb.keySet()) {
            fwb fwb2 = (fwb)this.MessageDelegator.a(24074, this.getGUID(), sFGUID);
            fwb2.L = this.jM.getGUID();
            this.MessageDelegator.w(fwb2);
        }
        this.cKb.clear();
    }
}

