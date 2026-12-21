// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

class jai
implements Runnable {
    private final DecimalFormat csJ;
    private String evF = "";
    final /* synthetic */ drj Ly;

    public jai(drj drj2) {
        this.Ly = drj2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        this.csJ = new DecimalFormat("###.####", decimalFormatSymbols);
        this.csJ.setMinimumIntegerDigits(3);
        this.csJ.setMinimumFractionDigits(5);
    }

    @Override
    public void run() {
        Object object;
        double d2;
        try {
            Thread.sleep(500L);
        }
        catch (Exception exception) {
            dkh.c(5, this.getClass().getName(), "playSfxList() :" + exception);
        }
        act.ahC = d2 = (double)System.currentTimeMillis() - 16.6666;
        int n2 = drj.c(this.Ly).getSelectedIndex();
        if (n2 < 0) {
            n2 = 0;
        }
        int n3 = 0;
        for (int i2 = n2; i2 < drj.a(this.Ly).size(); ++i2) {
            object = (cgl)drj.a(this.Ly).get(i2);
            Integer n4 = lut.Q(((cgl)object).dDB);
            if (n4 == -1) {
                dkh.c(5, this.getClass().getName(), "run() : could nor find special effect" + ((cgl)object).dDB);
                continue;
            }
            SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)hsj.bvN().get(n4);
            double d3 = ((cgl)object).Duration;
            if (d3 == 0.0) {
                d3 = sFSpecialEffect.getDuration();
            }
            if (d3 < 0.0) {
                d3 = 3.0;
            }
            gky gky2 = (gky)drj.d(this.Ly).g(4097);
            gky2.wu(116);
            SFVector3 sFVector3 = new SFVector3(0.0f, 0.0f, -((cgl)object).lB);
            sFVector3.add(drj.e(this.Ly));
            gky2.setPosition(sFVector3);
            drj.d(this.Ly).a(gky2);
            azl azl2 = new azl(((cgl)object).toString(), 1.0);
            jlp jlp2 = (jlp)drj.d(this.Ly).g(4124);
            jlp2.hD(bvd.cVT);
            jlp2.jKb = azl2;
            drj.d(this.Ly).a(jlp2);
            double d4 = ((double)System.currentTimeMillis() - d2) / 1000.0;
            String string = this.csJ.format(d4);
            azl.brx = "[ " + string + " ] <-- Timestamp";
            ++n3;
            String string2 = "";
            if (((cgl)object).DisplayName.length() > 0) {
                string2 = ((cgl)object).DisplayName + " ";
            }
            string2 = string2 + ((cgl)object).dDB;
            this.evF = this.evF + n3 + " " + string + " \"" + string2 + "\" 0 -1.0\n";
            lip lip2 = (lip)drj.d(this.Ly).g(4117);
            lip2.hD(bvd.cVT);
            lip2.l(bvd.cVT);
            if (sFSpecialEffect.getDuration() < 0.0) {
                lip2.setDuration(d3);
            } else {
                lip2.setDuration(sFSpecialEffect.getDuration());
            }
            lip2.oN(true);
            lip2.oM(false);
            lip2.s(drj.atm());
            lip2.mJ(drj.atn());
            lip2.setTargetPosition(drj.ato());
            lip2.setSourcePosition(drj.atp());
            lip2.ab(n4);
            drj.d(this.Ly).a(lip2);
            try {
                int n5 = drj.f(this.Ly).getValue() * 1000;
                Thread.sleep((long)(d3 * 1000.0 + (double)n5));
            }
            catch (InterruptedException interruptedException) {
                dkh.c(5, this.getClass().getName(), "run() :" + interruptedException);
            }
            if (!drj.g(this.Ly)) break;
        }
        drj.a(this.Ly, false);
        azl.brx = "";
        act.ahC = -1.0;
        String string = hip.igT + "xml-files/worldbuilder/sfx_player_time_markers.txt";
        if (drj.h(this.Ly) != null) {
            string = hip.igT + "xml-files/" + "worldbuilder" + "/" + "SfxTimeStamps_" + drj.h(this.Ly) + ".txt";
        }
        object = new jtz(string);
        kqo.c((jtz)object, this.evF);
    }
}

