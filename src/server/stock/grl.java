// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class grl
extends esw {
    private Map hCa = kvs.cgz();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 24842: {
                this.a((ggm)sFMessageBase);
                break;
            }
            case 24843: {
                this.a((hyn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ggm ggm2) {
        SFGUID sFGUID = ggm2.adm;
        SFVector3 sFVector3 = ggm2.dHD;
        SFVector3 sFVector32 = ggm2.hkb;
        int n2 = ggm2.LZ;
        switch (n2) {
            case 1: {
                if (!this.hCa.containsKey(sFGUID)) {
                    this.hCa.put(sFGUID, new gms(sFVector3, sFVector32));
                    break;
                }
                dkh.c(5, "SFFortressesGlobalManager", "handleFortressSystemRegisterMessage() Fortress with GUID " + sFGUID + " Already Has Been Registered.");
                break;
            }
            case 2: {
                gms gms2 = (gms)this.hCa.remove(sFGUID);
                if (gms2 != null) break;
                dkh.c(5, "SFFortressesGlobalManager", "handleFortressSystemRegisterMessage() Fortress with GUID " + sFGUID + " Is Not Registered.");
                break;
            }
            default: {
                assert (false) : " Reason :" + n2 + " From GUID " + ggm2.cC();
                break;
            }
        }
    }

    private void a(hyn hyn2) {
        jrc jrc2 = (jrc)this.MessageDelegator.a(24844, this.getGUID(), hyn2.cC());
        this.MessageDelegator.a(hyn2, jrc2);
        if (!this.hCa.isEmpty()) {
            SFGUID[] sFGUIDArray = new SFGUID[this.hCa.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.hCa.size()];
            SFVector3[] sFVector3Array2 = new SFVector3[this.hCa.size()];
            int n2 = 0;
            for (Map.Entry entry : this.hCa.entrySet()) {
                SFGUID sFGUID = (SFGUID)entry.getKey();
                SFVector3 sFVector3 = (SFVector3)((gms)entry.getValue()).fGI;
                SFVector3 sFVector32 = (SFVector3)((gms)entry.getValue()).fGJ;
                sFGUIDArray[n2] = sFGUID;
                sFVector3Array[n2] = sFVector3;
                sFVector3Array2[n2] = sFVector32;
                ++n2;
            }
            jrc2.dFA = sFGUIDArray;
            jrc2.jOs = sFVector3Array;
            jrc2.jOt = sFVector3Array2;
        }
        this.MessageDelegator.w(jrc2);
    }
}

