// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;

class dmb
implements Runnable {
    private String evF = "";
    private final DecimalFormat csJ;
    final /* synthetic */ drj Ly;

    public dmb(drj drj2) {
        this.Ly = drj2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        this.csJ = new DecimalFormat("###.####", decimalFormatSymbols);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        double d2;
        this.csJ.setMinimumIntegerDigits(3);
        this.csJ.setMinimumFractionDigits(5);
        act.ahC = d2 = -1.0;
        if (drj.i(this.Ly).getModel().getSize() == 0) {
            return;
        }
        int n2 = 1;
        int n3 = drj.i(this.Ly).getModel().getSize();
        block9: for (int i2 = 0; i2 < n3; ++i2) {
            Object object;
            String string = (String)drj.i(this.Ly).getModel().getElementAt(i2);
            drj.a(this.Ly, string);
            if (drj.j(this.Ly) == null) {
                return;
            }
            while (!drj.k(this.Ly).dY()) {
            }
            drj.a(this.Ly, (bdf)drj.k(this.Ly));
            try {
                Thread.sleep(500L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (d2 < 0.0) {
                act.ahC = d2 = (double)System.currentTimeMillis() - 16.6666;
            }
            int n4 = 0;
            while (n4 < drj.j(this.Ly).length) {
                if (!drj.g(this.Ly)) break block9;
                object = null;
                String[] stringArray = drj.j(this.Ly);
                synchronized (stringArray) {
                    if (drj.k(this.Ly) == null) {
                        break;
                    }
                    object = drj.j(this.Ly)[n4];
                }
                ++n4;
                dkh.c(0, this.getClass().getSimpleName(), "run() playing: " + (String)object);
                int n5 = byg.eL((String)object);
                if (n5 == -1) {
                    dkh.c(4, "AnimPlayer", "run() Invalid state = " + (String)object);
                    continue;
                }
                hb hb2 = drj.k(this.Ly).bEa().FF(n5);
                if (hb2 == null) continue;
                String string2 = hb2.getSetName();
                float f2 = hb2.fl();
                jgp jgp2 = (jgp)drj.d(this.Ly).g(7425);
                jgp2.jzv = n5;
                jgp2.hD(drj.k(this.Ly).getGUID());
                drj.d(this.Ly).a(jgp2);
                double d3 = ((double)System.currentTimeMillis() - d2) / 1000.0;
                this.a(n2, d3, string + "-" + (String)object);
                ++n2;
                try {
                    int n6 = drj.f(this.Ly).getValue() * 1000;
                    n6 = (int)(f2 * 1000.0f) + n6;
                    dkh.c(0, this.getClass().getSimpleName(), "run() Sleeping time = " + n6);
                    Thread.sleep(n6);
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                }
            }
            if (drj.k(this.Ly) != null) {
                object = (aon)drj.d(this.Ly).g(1027);
                ((aon)object).bT = drj.k(this.Ly).getGUID();
                ((SFMessageBase)object).hD(drj.k(this.Ly).getGUID());
                ((aon)object).aMl = aon.aMk;
                drj.d(this.Ly).a((SFMessageBase)object);
                drj.a(this.Ly, null);
            }
            if (this.Ly.aCb != null) {
                object = (aon)drj.d(this.Ly).g(1027);
                ((aon)object).bT = this.Ly.aCb.getGUID();
                ((SFMessageBase)object).hD(this.Ly.aCb.getGUID());
                ((aon)object).aMl = aon.aMk;
                drj.d(this.Ly).a((SFMessageBase)object);
                this.Ly.aCb = null;
            }
            try {
                Thread.sleep(3000L);
                continue;
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        drj.a(this.Ly, false);
        azl.brx = "";
        act.ahC = -1.0;
        System.out.println("Finished Playing Anims");
        act.ahC = -1.0;
        String string = hip.igT + "xml-files/worldbuilder/animation_player_time_markers.txt";
        if (drj.l(this.Ly) != null) {
            string = hip.igT + "xml-files/" + "worldbuilder" + "/" + "AnimationTimeStamps_" + drj.l(this.Ly) + ".txt";
        }
        jtz jtz2 = new jtz(string);
        kqo.c(jtz2, this.evF);
    }

    private void a(int n2, double d2, String string) {
        String string2 = this.csJ.format(d2);
        azl.brx = "[ " + string2 + " ] <-- Timestamp";
        String string3 = "" + n2 + " " + string2 + " \"" + string + "\"" + " 0 -1.0";
        this.evF = this.evF + string3 + "\n";
        System.out.println(string3);
    }

    private boolean gE(String string) {
        if (drj.k(this.Ly) == null) {
            return false;
        }
        List list = drj.k(this.Ly).bEa().bSQ();
        for (hb hb2 : list) {
            int n2 = hb2.fk();
            if (hb2.getSetName().toLowerCase() != string.toLowerCase()) continue;
            return true;
        }
        return false;
    }
}

