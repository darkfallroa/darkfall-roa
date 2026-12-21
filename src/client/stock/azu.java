// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.enchantment.SFEnchantmentInfoItemAlteration;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class azu {
    public int ID;
    public String aai = "";
    public String ResourceName = "";
    public String hii = "";
    public int ResourceType = 0;
    public int hij = 0;
    public float hik = 0.0f;
    public int gjm = 0;
    public String hil = "0";
    public long him = 0L;
    public afm[] caq = null;
    public long hin = 0L;
    private hsc hio;
    private int hip = -1;
    public boolean Active;
    Map car = ner.rzk();

    public hsc cib() {
        if (this.hio == null) {
            this.cic();
        }
        return this.hio;
    }

    private void cic() {
        cdi cdi2 = new cdi();
        cdi2.aai(this.ResourceType);
        cdi2.akx(this.gjm);
        if (this.caq != null) {
            for (afm afm2 : this.caq) {
                cdi2.aag(afm2);
            }
        }
        cem cem2 = new cem();
        cem2.aab(cdi2);
        cdi2.aab(cem2);
        hry hry2 = hry.cxk(this.ResourceType);
        hrv hrv2 = ((SFGuiItemClass)hry2).aaa(null, SFGUID.DUMMY_GUID);
        hrv2.aaa(cdi2.fnq());
        this.hio = (hsc)hrv2;
    }

    public void aab(afm afm2) {
        if (!SFDarkfallConfig.sal()) {
            return;
        }
        if (!this.car.containsKey(afm2.getType())) {
            this.car.put(afm2.getType(), afm2);
        }
    }

    public void aaa(aft aft2) {
        if (!this.car.containsKey(aft2.getType())) {
            this.car.put(aft2.getType(), aft2);
            if (aft2.getEnchantmentInfo() instanceof SFEnchantmentInfoItemAlteration) {
                SFEnchantmentInfoItemAlteration sFEnchantmentInfoItemAlteration = (SFEnchantmentInfoItemAlteration)aft2.getEnchantmentInfo();
                float f = aft2.aog();
                afu afu2 = (afu)this.car.get(sFEnchantmentInfoItemAlteration.AttributeType);
                if (afu2 != null) {
                    afu2.aak(afu2.aom() + f);
                }
            }
        }
    }

    public void cid() {
        if (!SFDarkfallConfig.sal()) {
            return;
        }
        this.caq = this.car.values().toArray(new afm[0]);
    }

    public int cie() {
        return this.hip;
    }

    public void aos(int n) {
        this.hip = n;
    }
}

