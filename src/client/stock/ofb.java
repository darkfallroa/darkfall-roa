// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

class ofb
implements Runnable {
    private String bwzd = "";
    private final DecimalFormat bwze;
    final /* synthetic */ oen bwzf;

    public ofb(oen oen2) {
        this.bwzf = oen2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols();
        decimalFormatSymbols.setDecimalSeparator('.');
        this.bwze = new DecimalFormat("###.####", decimalFormatSymbols);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    @Override
    public void run() {
        double d;
        this.bwze.setMinimumIntegerDigits(3);
        this.bwze.setMinimumFractionDigits(5);
        SFWorldbuilderGlobals.bvyv = d = -1.0;
        if (this.bwzf.bwxl.getModel().getSize() == 0) {
            return;
        }
        int n = 1;
        int n2 = this.bwzf.bwxl.getModel().getSize();
        block8: for (int i = 0; i < n2; ++i) {
            Object object;
            String string = (String)this.bwzf.bwxl.getModel().getElementAt(i);
            this.bwzf.bvv(string);
            if (this.bwzf.bwyf == null) {
                return;
            }
            while (!this.bwzf.bwyc.gas()) {
            }
            this.bwzf.aaf(this.bwzf.bwyc);
            try {
                Thread.sleep(500L);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
            if (d < 0.0) {
                SFWorldbuilderGlobals.bvyv = d = (double)System.currentTimeMillis() - 16.6666;
            }
            int n3 = 0;
            while (n3 < this.bwzf.bwyf.length) {
                if (!this.bwzf.bwyg) break block8;
                object = null;
                String[] stringArray = this.bwzf.bwyf;
                // MONITORENTER : this.bwzf.bwyf
                if (this.bwzf.bwyc == null) {
                    // MONITOREXIT : stringArray
                    break;
                }
                object = this.bwzf.bwyf[n3];
                // MONITOREXIT : stringArray
                ++n3;
                nhv.aav(0, this.getClass().getSimpleName(), "run() playing: " + (String)object);
                int n4 = nnk.btt((String)object);
                if (n4 == -1) {
                    nhv.aav(4, "AnimPlayer", "run() Invalid state = " + (String)object);
                    continue;
                }
                nnh nnh2 = this.bwzf.bwyc.gcj().dzd(n4);
                if (nnh2 == null) continue;
                String string2 = nnh2.getSetName();
                float f = nnh2.sok();
                enh enh2 = (enh)this.bwzf.bwdk.aac(7425);
                enh2.pou = n4;
                enh2.bfa(this.bwzf.bwyc.getGUID());
                this.bwzf.bwdk.aaa(enh2);
                double d2 = ((double)System.currentTimeMillis() - d) / 1000.0;
                this.aaa(n, d2, string + "-" + (String)object);
                ++n;
                try {
                    int n5 = this.bwzf.bwyb.getValue() * 1000;
                    n5 = (int)(f * 1000.0f) + n5;
                    nhv.aav(0, this.getClass().getSimpleName(), "run() Sleeping time = " + n5);
                    Thread.sleep(n5);
                }
                catch (InterruptedException interruptedException) {
                    interruptedException.printStackTrace();
                }
            }
            if (this.bwzf.bwyc != null) {
                object = (gdg)this.bwzf.bwdk.aac(1027);
                ((gdg)object).eer = this.bwzf.bwyc.getGUID();
                ((SFMessageBase)object).bfa(this.bwzf.bwyc.getGUID());
                ((gdg)object).aiuz = gdg.aiuy;
                this.bwzf.bwdk.aaa((SFMessageBase)object);
                this.bwzf.bwyc = null;
            }
            if (this.bwzf.bwye != null) {
                object = (gdg)this.bwzf.bwdk.aac(1027);
                ((gdg)object).eer = this.bwzf.bwye.getGUID();
                ((SFMessageBase)object).bfa(this.bwzf.bwye.getGUID());
                ((gdg)object).aiuz = gdg.aiuy;
                this.bwzf.bwdk.aaa((SFMessageBase)object);
                this.bwzf.bwye = null;
            }
            try {
                Thread.sleep(3000L);
                continue;
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        this.bwzf.bwyg = false;
        cjk.pom = "";
        SFWorldbuilderGlobals.bvyv = -1.0;
        System.out.println("Finished Playing Anims");
        SFWorldbuilderGlobals.bvyv = -1.0;
        String string = SFDarkfallConfig.bprh + "xml-files/worldbuilder/animation_player_time_markers.txt";
        if (this.bwzf.bwyk != null) {
            string = SFDarkfallConfig.bprh + "xml-files/worldbuilder/AnimationTimeStamps_" + this.bwzf.bwyk + ".txt";
        }
        lqo lqo2 = new lqo(string);
        lqq.aab(lqo2, this.bwzd);
    }

    private void aaa(int n, double d, String string) {
        String string2 = this.bwze.format(d);
        cjk.pom = "[ " + string2 + " ] <-- Timestamp";
        String string3 = n + " " + string2 + " \"" + string + "\" 0 -1.0";
        this.bwzd = this.bwzd + string3 + "\n";
        System.out.println(string3);
    }

    private boolean bvw(String string) {
        if (this.bwzf.bwyc == null) {
            return false;
        }
        List list = this.bwzf.bwyc.gcj().sow();
        for (nnh nnh2 : list) {
            int n = nnh2.soi();
            if (nnh2.getSetName().toLowerCase() != string.toLowerCase()) continue;
            return true;
        }
        return false;
    }
}

