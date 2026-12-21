// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class ofc
implements Runnable {
    private final DecimalFormat bwzg;
    private String bwzd = "";
    final /* synthetic */ oen bwzh;

    public ofc(oen oen2) {
        this.bwzh = oen2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        this.bwzg = new DecimalFormat("###.####", decimalFormatSymbols);
        this.bwzg.setMinimumIntegerDigits(3);
        this.bwzg.setMinimumFractionDigits(5);
    }

    @Override
    public void run() {
        Object object;
        double d;
        try {
            Thread.sleep(500L);
        }
        catch (Exception exception) {
            nhv.aav(5, this.getClass().getName(), "playSfxList() :" + String.valueOf(exception));
        }
        SFWorldbuilderGlobals.bvyv = d = (double)System.currentTimeMillis() - 16.6666;
        int n = this.bwzh.bwxt.getSelectedIndex();
        if (n < 0) {
            n = 0;
        }
        int n2 = 0;
        for (int i = n; i < this.bwzh.bwyh.size(); ++i) {
            object = (oih)this.bwzh.bwyh.get(i);
            Integer n3 = SFSpecialEffectConstants.ago(((oih)object).bxgh);
            if (n3 == -1) {
                nhv.aav(5, this.getClass().getName(), "run() : could nor find special effect" + ((oih)object).bxgh);
                continue;
            }
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)SFGamelogicInfo.jde().get(n3);
            double d2 = ((oih)object).Duration;
            if (d2 == 0.0) {
                d2 = sFSpecialEffect.getDuration();
            }
            if (d2 < 0.0) {
                d2 = 3.0;
            }
            hge hge2 = (hge)this.bwzh.bwdk.aac(4097);
            hge2.cvj(116);
            SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, -((oih)object).avy);
            sFVector3.add(this.bwzh.bwyi);
            hge2.setPosition(sFVector3);
            this.bwzh.bwdk.aaa(hge2);
            cjk cjk2 = new cjk(((oih)object).toString(), 1.0);
            hfy hfy2 = (hfy)this.bwzh.bwdk.aac(4124);
            hfy2.bfa(net.boyu);
            hfy2.aknb = cjk2;
            this.bwzh.bwdk.aaa(hfy2);
            double d3 = ((double)System.currentTimeMillis() - d) / 1000.0;
            String string = this.bwzg.format(d3);
            cjk.pom = "[ " + string + " ] <-- Timestamp";
            ++n2;
            Object object2 = "";
            if (((oih)object).DisplayName.length() > 0) {
                object2 = ((oih)object).DisplayName + " ";
            }
            object2 = (String)object2 + ((oih)object).bxgh;
            this.bwzd = this.bwzd + n2 + " " + string + " \"" + (String)object2 + "\" 0 -1.0\n";
            hhb hhb2 = (hhb)this.bwzh.bwdk.aac(4117);
            hhb2.bfa(net.boyu);
            hhb2.aal(net.boyu);
            if (sFSpecialEffect.getDuration() < 0.0) {
                hhb2.ahc(d2);
            } else {
                hhb2.ahc(sFSpecialEffect.getDuration());
            }
            hhb2.baj(true);
            hhb2.bai(false);
            hhb2.bea(oen.bwym);
            hhb2.bjx(oen.bwyl);
            hhb2.ahr(oen.bwyo);
            hhb2.ahq(oen.bwyn);
            hhb2.cwf(n3);
            this.bwzh.bwdk.aaa(hhb2);
            try {
                int n4 = this.bwzh.bwyb.getValue() * 1000;
                Thread.sleep((long)(d2 * 1000.0 + (double)n4));
            }
            catch (InterruptedException interruptedException) {
                nhv.aav(5, this.getClass().getName(), "run() :" + String.valueOf(interruptedException));
            }
            if (!this.bwzh.bwyg) break;
        }
        this.bwzh.bwyg = false;
        cjk.pom = "";
        SFWorldbuilderGlobals.bvyv = -1.0;
        String string = SFDarkfallConfig.bprh + "xml-files/worldbuilder/sfx_player_time_markers.txt";
        if (this.bwzh.bwyj != null) {
            string = SFDarkfallConfig.bprh + "xml-files/worldbuilder/SfxTimeStamps_" + this.bwzh.bwyj + ".txt";
        }
        object = new lqo(string);
        lqq.aab((lqo)object, this.bwzd);
    }
}

