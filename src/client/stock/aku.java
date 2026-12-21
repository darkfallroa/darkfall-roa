// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import spenefett.gamelogic.framework.clientcontrol.SFOpusVoiceNative;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public final class aku {
    private static final aku eny = new aku();
    public static boolean enz = false;
    private static final long eoa = 20L;
    private static final long cliu = 2000L;
    private static final long ckak = 5000L;
    private static final int ckal = 24;
    private static final byte[] eob = new byte[]{-34, -83, -66, -17};
    private final byte[] eoc = new byte[1276];
    private final int[] eod = new int[3];
    private final byte[] eoe = new byte[1276];
    private final int[] eof = new int[2];
    private final long[] eog = new long[1];
    private volatile boolean eoh;
    private volatile boolean eoi;
    private volatile boolean eoj;
    private volatile boolean ckan;
    private volatile boolean ckbg;
    private volatile int ckbq = 50;
    private volatile boolean ckbu;
    private final Map ckbv = Collections.synchronizedMap(new HashMap());
    private volatile boolean eok;
    private volatile njj eol;
    private ScheduledExecutorService eom;
    private ScheduledExecutorService ckbx;
    private int ckby;
    private volatile boolean akwj;
    private volatile int eon;
    private volatile long eoo;
    private volatile long eop;
    private volatile long eoq;
    private volatile long eor;
    private volatile long eos;
    private volatile boolean eot;
    private volatile String eou;
    private volatile int eov = 80;
    private volatile int eow = 80;
    private volatile int eox = 24000;
    private volatile int eoy = -1;
    private volatile akx eoz;
    private volatile long epa;
    private volatile boolean epb;
    private volatile boolean alpo;
    public static final int ckct = 10;
    public static final int ckdg = 0;
    public static final int ckdl = 200;
    private final Map ckdr = Collections.synchronizedMap(new HashMap());
    private final Map ckds = Collections.synchronizedMap(new HashMap());
    private boolean ckdt = false;
    private final Set alpp = Collections.newSetFromMap(Collections.synchronizedMap(new HashMap()));
    private final Set alvv = Collections.newSetFromMap(Collections.synchronizedMap(new HashMap()));
    private final LinkedHashMap atcx = new LinkedHashMap();
    private boolean atcy = false;

    private aku() {
    }

    public static aku bgw() {
        return eny;
    }

    public void aaa(njj njj2) {
        this.eol = njj2;
        this.bhl();
    }

    public boolean nsc() {
        return (this.eoh || this.alpo) && !this.eoi && this.eok;
    }

    public void nsd() {
        this.alpo = !this.alpo;
        SFOpusVoiceNative.setPushToTalkActive(this.nsc());
        this.bhl();
    }

    public boolean wbs() {
        return this.alpo;
    }

    public void adx(boolean bl) {
        boolean bl2 = this.eoh;
        this.eoh = bl;
        if (bl != bl2) {
            SFOpusVoiceNative.setPushToTalkActive(this.nsc());
            this.bhl();
        }
    }

    public boolean bgx() {
        return this.eoh;
    }

    public void ady(boolean bl) {
        boolean bl2 = this.eoi;
        this.eoi = bl;
        if (bl != bl2) {
            SFOpusVoiceNative.setPushToTalkActive(this.nsc());
            this.bhl();
            this.wld();
        }
    }

    public boolean bgy() {
        return this.eoi;
    }

    public void bgz() {
        this.ady(!this.eoi);
    }

    public void adz(boolean bl) {
        this.eoj = bl;
        SFOpusVoiceNative.setAllMuted(bl);
    }

    public boolean bha() {
        return this.eoj;
    }

    public void bhb() {
        this.adz(!this.eoj);
    }

    public void bfx(boolean bl) {
        this.ckan = bl;
        this.wld();
    }

    public void setVoiceActivation(boolean bl, int n) {
        this.ckbg = bl;
        this.ckbq = n;
        this.wld();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void aab(boolean bl, int[] nArray) {
        this.ckbu = bl;
        Set set2 = ner.rzl();
        if (nArray != null) {
            for (int i = 0; i < nArray.length; ++i) {
                set2.add(nArray[i]);
            }
        }
        Map map2 = this.ckbv;
        synchronized (map2) {
            Iterator iterator = this.ckbv.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = iterator.next();
                if (set2.contains(entry.getKey())) continue;
                SFOpusVoiceNative.setSpeakerFlat((Long)entry.getValue(), false);
                iterator.remove();
            }
            for (Integer n : set2) {
                if (this.ckbv.containsKey(n)) continue;
                long l = this.eup(n).getGUID();
                SFOpusVoiceNative.setSpeakerFlat(l, true);
                this.ckbv.put(n, l);
            }
        }
        this.wld();
    }

    public boolean wlc() {
        if (!this.ckbu || !this.eok || this.eoi) {
            return false;
        }
        return this.ckan || SFOpusVoiceNative.isVoiceActivationOpen();
    }

    public SFGUID eup(int n) {
        SFGUID sFGUID = alb.bib().eur(n);
        return sFGUID != null ? sFGUID : net.dwn(n);
    }

    private void wld() {
        boolean bl = this.eok && !this.eoi;
        SFOpusVoiceNative.setPartyCallActive(this.ckbu);
        SFOpusVoiceNative.setPartyPushToTalkActive(bl && this.ckan);
        SFOpusVoiceNative.setVoiceActivation(bl && this.ckbg, this.ckbq);
    }

    private synchronized void wle() {
        if (this.ckdt) {
            return;
        }
        this.ckdt = true;
        try {
            for (String[] stringArray : rvq.csef.slf()) {
                int n;
                try {
                    n = Integer.parseInt(stringArray[1]);
                }
                catch (NumberFormatException numberFormatException) {
                    continue;
                }
                n = aku.euq(n);
                if (n == 100) continue;
                this.ckdr.put(stringArray[0], n);
                long l = 0L;
                try {
                    l = stringArray[2] == null ? 0L : Long.parseLong(stringArray[2]);
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                if (l == 0L) continue;
                this.ckds.put(l, n);
                SFOpusVoiceNative.setSpeakerVolume(l, (float)n / 100.0f);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static int euq(int n) {
        if (n < 0) {
            return 0;
        }
        if (n > 200) {
            return 200;
        }
        return n;
    }

    public int bty(SFGUID sFGUID) {
        this.wle();
        String string = aku.bsv(sFGUID);
        if (string == null) {
            return 100;
        }
        Integer n = (Integer)this.ckdr.get(string);
        return n == null ? 100 : n;
    }

    public void abd(SFGUID sFGUID, int n) {
        this.wle();
        String string = aku.bsv(sFGUID);
        if (string == null) {
            return;
        }
        n = aku.euq(n);
        long l = sFGUID.getGUID();
        if (n == 100) {
            this.ckdr.remove(string);
            this.ckds.remove(l);
        } else {
            this.ckdr.put(string, n);
            this.ckds.put(l, n);
        }
        SFOpusVoiceNative.setSpeakerVolume(l, (float)n / 100.0f);
        try {
            rvq.csef.aab(string, n, l);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public void ade(SFGUID sFGUID, int n) {
        this.abd(sFGUID, this.bty(sFGUID) + n * 10);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void wbt() {
        if (this.atcy) {
            return;
        }
        this.atcy = true;
        try {
            for (String[] stringArray : rba.cksl.slf()) {
                if (stringArray[0] == null) continue;
                this.alpp.add(stringArray[0]);
                long l = 0L;
                try {
                    l = stringArray[2] == null ? 0L : Long.parseLong(stringArray[2]);
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
                LinkedHashMap linkedHashMap = this.atcx;
                synchronized (linkedHashMap) {
                    if (!this.atcx.containsKey(stringArray[0])) {
                        this.atcx.put(stringArray[0], new rav(null, stringArray[1], stringArray[0], l));
                    }
                }
                if (l == 0L) continue;
                this.alvv.add(l);
                SFOpusVoiceNative.setSpeakerMuted(l, true);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public List wbu() {
        this.wbt();
        LinkedHashMap linkedHashMap = this.atcx;
        synchronized (linkedHashMap) {
            return new ArrayList(this.atcx.values());
        }
    }

    private static String bsv(SFGUID sFGUID) {
        if (sFGUID == null) {
            return null;
        }
        return sFGUID.getObjectSpaceGUID() + ":" + sFGUID.getObjectGUID();
    }

    public void abz(SFGUID sFGUID, boolean bl) {
        this.aaa(sFGUID, bl, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void aaa(SFGUID sFGUID, boolean bl, String string) {
        String string2 = aku.bsv(sFGUID);
        if (string2 == null) {
            return;
        }
        if (bl) {
            this.alpp.add(string2);
        } else {
            this.alpp.remove(string2);
        }
        String string3 = null;
        LinkedHashMap linkedHashMap = this.atcx;
        synchronized (linkedHashMap) {
            if (bl) {
                rav rav2 = (rav)this.atcx.get(string2);
                String string4 = string != null && string.length() > 0 ? string : (rav2 != null ? rav2.atcz : null);
                this.atcx.put(string2, new rav(sFGUID, string4, string2, sFGUID.getGUID()));
                string3 = string4;
            } else {
                this.atcx.remove(string2);
            }
        }
        try {
            if (bl) {
                rba.cksl.aaa(string2, string3, sFGUID.getGUID());
            } else {
                rba.cksl.cgk(string2);
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        long l = sFGUID.getGUID();
        if (bl) {
            this.alvv.add(l);
        } else {
            this.alvv.remove(l);
        }
        SFOpusVoiceNative.setSpeakerMuted(l, bl);
    }

    public void bsw(SFGUID sFGUID) {
        this.abo(sFGUID, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void aad(String string, long l) {
        if (string == null) {
            return;
        }
        this.alpp.remove(string);
        LinkedHashMap linkedHashMap = this.atcx;
        synchronized (linkedHashMap) {
            this.atcx.remove(string);
        }
        if (l != 0L) {
            this.alvv.remove(l);
            SFOpusVoiceNative.setSpeakerMuted(l, false);
        }
        try {
            rba.cksl.cgk(string);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public void abo(SFGUID sFGUID, String string) {
        this.aaa(sFGUID, !this.bsx(sFGUID), string);
    }

    public boolean bsx(SFGUID sFGUID) {
        this.wbt();
        String string = aku.bsv(sFGUID);
        return string != null && this.alpp.contains(string);
    }

    public boolean bsy(SFGUID sFGUID) {
        if (this.bsx(sFGUID)) {
            return true;
        }
        return this.bsz(sFGUID);
    }

    private boolean bsz(SFGUID sFGUID) {
        String string = aku.bsv(sFGUID);
        if (string == null) {
            return false;
        }
        try {
            Map map2 = cij.fys().fyz();
            if (map2 == null) {
                return false;
            }
            for (SFGUID sFGUID2 : map2.keySet()) {
                if (!string.equals(aku.bsv(sFGUID2))) continue;
                return true;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    public synchronized void aea(boolean bl) {
        if (this.eok == bl) {
            return;
        }
        this.eok = bl;
        if (bl) {
            this.bhh();
            SFOpusVoiceNative.startCapture();
            this.wlf();
        } else {
            SFOpusVoiceNative.setPushToTalkActive(false);
            SFOpusVoiceNative.stopCapture();
        }
        this.bhl();
        this.wld();
    }

    public boolean bhc() {
        return this.eok;
    }

    public void aie(int n) {
        if (n < 0) {
            n = 0;
        }
        if (n > 100) {
            n = 100;
        }
        this.eov = n;
        SFOpusVoiceNative.setMasterVolume((float)n / 100.0f);
    }

    public void aif(int n) {
        if (n < 0) {
            n = 0;
        }
        if (n > 100) {
            n = 100;
        }
        this.eow = n;
        SFOpusVoiceNative.setMicGain((float)n / 100.0f);
    }

    public void setBitrate(int n) {
        this.eox = n;
        SFOpusVoiceNative.setBitrate(n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void bhd() {
        SFOpusVoiceNative.setMasterVolume((float)this.eov / 100.0f);
        SFOpusVoiceNative.setMicGain((float)this.eow / 100.0f);
        SFOpusVoiceNative.setBitrate(this.eox);
        Object object = this.alvv;
        synchronized (object) {
            for (Long object2 : this.alvv) {
                SFOpusVoiceNative.setSpeakerMuted(object2, true);
            }
        }
        this.wle();
        object = this.ckds;
        synchronized (object) {
            for (Map.Entry entry : this.ckds.entrySet()) {
                SFOpusVoiceNative.setSpeakerVolume((Long)entry.getKey(), (float)((Integer)entry.getValue()).intValue() / 100.0f);
            }
        }
        SFOpusVoiceNative.setAllMuted(this.eoj);
        object = this.ckbv;
        synchronized (object) {
            for (Long l : this.ckbv.values()) {
                SFOpusVoiceNative.setSpeakerFlat(l, true);
            }
        }
        this.wld();
    }

    public synchronized void adm(String string) {
        String string2;
        String string3 = string == null ? "" : string;
        String string4 = string2 = this.eou == null ? "" : this.eou;
        if (string3.equals(string2)) {
            return;
        }
        this.eou = string3;
        this.eoy = aku.adn(string3);
        if (this.eot) {
            boolean bl = this.eok;
            if (bl) {
                SFOpusVoiceNative.stopCapture();
            }
            this.bhj();
            SFOpusVoiceNative.shutdown();
            this.eot = false;
            if (this.eok) {
                this.bhh();
                SFOpusVoiceNative.startCapture();
                this.wlf();
            }
        }
    }

    private synchronized void wlf() {
        if (this.eot || !this.eok || this.akwj || this.ckbx != null) {
            return;
        }
        if (SFDarkfallConfig.bpmh != 1) {
            return;
        }
        if (!SFOpusVoiceNative.isAvailable()) {
            return;
        }
        this.ckby = 0;
        this.ckbx = Executors.newSingleThreadScheduledExecutor(new akv(this));
        this.ckbx.scheduleWithFixedDelay(new akw(this), 5000L, 5000L, TimeUnit.MILLISECONDS);
        nhv.aav(4, "SFVoiceCaptureBridge", "Voice native init failed; retrying every 5000ms");
    }

    synchronized void wlg() {
        try {
            if (this.akwj || !this.eok || this.eot) {
                this.wlh();
                return;
            }
            ++this.ckby;
            this.bhh();
            if (this.eot) {
                SFOpusVoiceNative.startCapture();
                this.bhl();
                nhv.aav(4, "SFVoiceCaptureBridge", "Voice native init succeeded on retry " + this.ckby);
                this.wlh();
            } else if (this.ckby >= 24) {
                nhv.aav(5, "SFVoiceCaptureBridge", "Voice native init still failing after " + this.ckby + " retries; voice is off until it is toggled");
                this.wlh();
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFVoiceCaptureBridge", "retryNativeInit() failed: " + String.valueOf(throwable));
        }
    }

    private synchronized void wlh() {
        if (this.ckbx == null) {
            return;
        }
        this.ckbx.shutdown();
        this.ckbx = null;
    }

    public String bhe() {
        return this.eou == null ? "" : this.eou;
    }

    private static int adn(String string) {
        if (string == null || string.length() == 0) {
            return -1;
        }
        int n = SFOpusVoiceNative.getRecordDeviceCount();
        for (int i = 0; i < n; ++i) {
            String string2 = SFOpusVoiceNative.getRecordDeviceName(i);
            if (string2 == null || !string2.equals(string)) continue;
            return i;
        }
        return -1;
    }

    public boolean aeb(boolean bl) {
        if (!bl || this.eoi) {
            return false;
        }
        return this.eoh;
    }

    public long bhf() {
        return this.eop;
    }

    public long bhg() {
        return this.eoo;
    }

    public void aaa(akx akx2) {
        this.eoz = akx2;
    }

    private synchronized void bhh() {
        if (this.eot) {
            return;
        }
        if (!SFOpusVoiceNative.isAvailable()) {
            return;
        }
        int n = this.eoy;
        if (n < 0) {
            try {
                String string = System.getProperty("sf.voice.micDevice");
                if (string != null) {
                    n = Integer.parseInt(string);
                }
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        this.eot = SFOpusVoiceNative.initialize(n);
        if (this.eot) {
            this.bhi();
            this.bhd();
        }
    }

    private void bhi() {
        try {
            long l = SFOpusVoiceNative.getUDPVoiceDirectHookPtr();
            if (l == 0L) {
                return;
            }
            nsf.sum().setUDPVoiceDirectHook(l);
            this.epb = true;
        }
        catch (Throwable throwable) {
            this.epb = false;
            nhv.aav(4, "SFVoiceCaptureBridge", "installUDPVoiceDirectHook() failed: " + String.valueOf(throwable));
        }
    }

    private void bhj() {
        this.epb = false;
        try {
            nsf.sum().setUDPVoiceDirectHook(0L);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    public boolean bhk() {
        return this.epb;
    }

    private synchronized void bhl() {
        boolean bl;
        if (SFDarkfallConfig.bpmh != 1) {
            this.bhn();
            return;
        }
        boolean bl2 = bl = this.eok && this.eot || enz && (this.eoh || this.alpo) && !this.eoi && this.eol != null;
        if (bl) {
            this.bhm();
        } else {
            this.bhn();
        }
    }

    private void bhm() {
        if (this.eom != null) {
            return;
        }
        if (this.akwj) {
            return;
        }
        this.eom = Executors.newSingleThreadScheduledExecutor(new qkk(this));
        this.eom.scheduleAtFixedRate(new qkl(this), 0L, 20L, TimeUnit.MILLISECONDS);
    }

    private void bhn() {
        if (this.eom == null) {
            return;
        }
        boolean bl = rcn.aaa(this.eom, 2000L);
        if (bl) {
            this.eom = null;
        } else {
            nhv.aav(5, "SFVoiceCaptureBridge", "stopTickLoop() voice tick still running after 2000ms; native voice teardown may race it");
        }
    }

    public synchronized void wfp() {
        this.akwj = true;
        this.wlh();
        this.bhn();
        if (this.eok) {
            SFOpusVoiceNative.stopCapture();
        }
        this.bhj();
        SFOpusVoiceNative.shutdown();
        this.eot = false;
    }

    void bho() {
        if (this.akwj) {
            return;
        }
        try {
            if (this.eot) {
                SFOpusVoiceNative.tick();
                this.bhp();
                this.bhq();
                this.bhs();
                this.bht();
            }
            if (enz && this.eoh && !this.eoi) {
                this.bhu();
            }
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFVoiceCaptureBridge", "tickOnce() failed: " + String.valueOf(throwable));
        }
    }

    private void bhp() {
        njj njj2 = this.eol;
        for (int i = 0; i < 16; ++i) {
            int n = SFOpusVoiceNative.pollEncodedFrame(this.eoc, this.eod);
            if (n <= 0) {
                return;
            }
            boolean bl = false;
            if (this.aaa(this.eoc, n, this.eod[0], this.eod[1])) {
                bl = true;
                ++this.eoq;
            }
            if (!bl && njj2 != null) {
                byte[] byArray = new byte[n];
                System.arraycopy(this.eoc, 0, byArray, 0, n);
                hff hff2 = hff.aaa(njj2.btqa, net.bozd, net.bozc, byArray, this.eod[0], (byte)this.eod[1]);
                njj2.btqb.aah(hff2);
                bl = true;
                ++this.eor;
            }
            if (!bl) continue;
            ++this.eop;
        }
    }

    private boolean aaa(byte[] byArray, int n, int n2, int n3) {
        try {
            return nsf.sum().sendVoiceUDPFrame(byArray, n, n2, n3);
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private void bhq() {
        for (int i = 0; i < 16; ++i) {
            int n = this.bhr();
            if (n <= 0) {
                return;
            }
            SFGUID sFGUID = new SFGUID(this.eog[0]);
            if (this.afs(sFGUID)) {
                this.ado("drainUDPVoiceFrames() dropping invalid UDP speaker " + String.valueOf(sFGUID));
                continue;
            }
            if (this.afr(sFGUID)) continue;
            akx akx2 = this.eoz;
            if (akx2 != null) {
                akx2.aaa(sFGUID, this.eof[0], this.eof[1], this.eoe, n);
            } else {
                alb.bib().afz(sFGUID);
                if (!this.epb) {
                    SFOpusVoiceNative.enqueueFrame(sFGUID.getGUID(), this.eof[0], this.eof[1], this.eoe, n);
                }
            }
            ++this.eos;
        }
    }

    private int bhr() {
        try {
            return nsf.sum().pollVoiceUDPFrame(this.eoe, this.eof, this.eog);
        }
        catch (Throwable throwable) {
            return 0;
        }
    }

    private boolean afr(SFGUID sFGUID) {
        if (sFGUID == null || net.dgh == null) {
            return false;
        }
        if (sFGUID.equals(net.dgh)) {
            return true;
        }
        return sFGUID.getObjectSpaceGUID() == net.dgh.getObjectSpaceGUID();
    }

    private boolean afs(SFGUID sFGUID) {
        return sFGUID == null || sFGUID.getObjectSpaceGUID() == 0 || sFGUID.getObjectGUID() == 0;
    }

    private void ado(String string) {
    }

    private void bhs() {
        for (int i = 0; i < 32; ++i) {
            long l = SFOpusVoiceNative.pollDecodedSpeaker();
            if (l == 0L) {
                return;
            }
            alb.bib().afz(new SFGUID(l));
        }
    }

    private void bht() {
        for (int i = 0; i < 8; ++i) {
            String string = SFOpusVoiceNative.pollPlaybackDebugStats();
            if (string == null || string.length() == 0) {
                return;
            }
            nhv.aav(3, "SFVoicePlayback", string);
        }
    }

    private void bhu() {
        njj njj2 = this.eol;
        if (njj2 == null) {
            return;
        }
        try {
            ++this.eon;
            hff hff2 = hff.aaa(njj2.btqa, net.bozd, net.bozc, eob, this.eon, (byte)1);
            njj2.btqb.aah(hff2);
            ++this.eoo;
        }
        catch (Throwable throwable) {
            nhv.aav(5, "SFVoiceCaptureBridge", "sendOneSyntheticFrame() failed: " + String.valueOf(throwable));
        }
    }
}

