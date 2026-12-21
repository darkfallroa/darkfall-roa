// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class dzl
extends cgf {
    private Map aarg = ner.rzk();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 24842: {
                this.aaa((fnb)sFMessageBase);
                break;
            }
            case 24843: {
                this.aaa((fmz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(fnb fnb2) {
        SFGUID sFGUID = fnb2.lzm;
        SFVector3 sFVector3 = fnb2.lzn;
        SFVector3 sFVector32 = fnb2.ahtt;
        int n = fnb2.agoz;
        switch (n) {
            case 1: {
                if (!this.aarg.containsKey(sFGUID)) {
                    this.aarg.put(sFGUID, new nhz(sFVector3, sFVector32));
                    break;
                }
                nhv.aav(5, "SFFortressesGlobalManager", "handleFortressSystemRegisterMessage() Fortress with GUID " + String.valueOf(sFGUID) + " Already Has Been Registered.");
                break;
            }
            case 2: {
                nhz nhz2 = (nhz)this.aarg.remove(sFGUID);
                if (nhz2 != null) break;
                nhv.aav(5, "SFFortressesGlobalManager", "handleFortressSystemRegisterMessage() Fortress with GUID " + String.valueOf(sFGUID) + " Is Not Registered.");
                break;
            }
            default: {
                assert (false) : " Reason :" + n + " From GUID " + String.valueOf(fnb2.aej());
                break;
            }
        }
    }

    private void aaa(fmz fmz2) {
        fna fna2 = (fna)this.MessageDelegator.aap(24844, this.getGUID(), fmz2.aej());
        this.MessageDelegator.aab(fmz2, fna2);
        if (!this.aarg.isEmpty()) {
            SFGUID[] sFGUIDArray = new SFGUID[this.aarg.size()];
            SFVector3[] sFVector3Array = new SFVector3[this.aarg.size()];
            SFVector3[] sFVector3Array2 = new SFVector3[this.aarg.size()];
            int n = 0;
            for (Map.Entry entry : this.aarg.entrySet()) {
                SFGUID sFGUID = (SFGUID)entry.getKey();
                SFVector3 sFVector3 = (SFVector3)((nhz)entry.getValue()).bszv;
                SFVector3 sFVector32 = (SFVector3)((nhz)entry.getValue()).bszw;
                sFGUIDArray[n] = sFGUID;
                sFVector3Array[n] = sFVector3;
                sFVector3Array2[n] = sFVector32;
                ++n;
            }
            fna2.abuk = sFGUIDArray;
            fna2.ahto = sFVector3Array;
            fna2.ahtp = sFVector3Array2;
        }
        this.MessageDelegator.abd(fna2);
    }
}

