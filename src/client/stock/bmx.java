// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import spenefett.gamelogic.framework.object.city.SFCityServer;
import spenefett.gamelogic.framework.object.city.SFCityServer$InvulnerableState;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class bmx
extends bnb
implements cgj {
    private static final double lar = 30.0;
    private final SFCityServer las;
    private int lat = -1;
    private int lau = -1;
    private double lav = 0.0;
    private SFCityServer$InvulnerableState law = SFCityServer$InvulnerableState.Active;

    public bmx(SFCityServer sFCityServer) {
        this.las = sFCityServer;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 13945: {
                this.aac((fak)sFMessageBase);
            }
        }
        super.receiveMessage(sFMessageBase);
    }

    private void aac(fak fak2) {
        this.lat = fak2.agoq;
        this.lau = fak2.agor;
        this.ecu();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.lav + 30.0 <= sFGameTime.TotalTime) {
            this.lav = sFGameTime.TotalTime;
            this.ecu();
        }
    }

    private void ecu() {
        boolean bl = this.aaa(new Date());
        boolean bl2 = this.eca();
        if (bl) {
            if (!this.law.equals((Object)SFCityServer$InvulnerableState.Active)) {
                this.law = SFCityServer$InvulnerableState.Active;
            }
        } else if (bl2) {
            if (!this.law.equals((Object)SFCityServer$InvulnerableState.Invulnerable)) {
                this.law = SFCityServer$InvulnerableState.Invulnerable;
            }
        } else if (!this.law.equals((Object)SFCityServer$InvulnerableState.Inactive)) {
            this.law = SFCityServer$InvulnerableState.Inactive;
        }
        this.las.ebb();
    }

    @Override
    public boolean eca() {
        if (this.lat == -1) {
            return false;
        }
        Calendar calendar = Calendar.getInstance(ntt.bvrh);
        int n = calendar.get(11);
        int n2 = (this.lat + 6) % 24;
        if (this.lat < n2) {
            return n >= this.lat && n < n2;
        }
        return n >= this.lat || n < n2;
    }

    public boolean aaa(Date date) {
        if (this.lau == -1) {
            return false;
        }
        Calendar calendar = Calendar.getInstance(ntt.bvrh);
        calendar.setTime(date);
        int n = calendar.get(11);
        int n2 = (this.lau + 6) % 24;
        if (this.lau < n2) {
            return n >= this.lau && n < n2;
        }
        return n >= this.lau || n < n2;
    }

    @Override
    public long ebs() {
        Calendar calendar = Calendar.getInstance();
        long l = this.ecw();
        calendar.setTimeInMillis(l);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(calendar.getTimeInMillis());
        calendar2.add(10, 6);
        long l2 = this.aaa(calendar.getTimeInMillis(), calendar2.getTimeInMillis());
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTimeInMillis(l2);
        boolean bl = this.aaa(calendar3.getTime());
        if (!bl) {
            return -1L;
        }
        return calendar3.getTimeInMillis();
    }

    @Override
    public int ecv() {
        long l = this.ecw();
        if (l == -1L) {
            return -1;
        }
        long l2 = Calendar.getInstance(ntt.bvrh).getTimeInMillis();
        return (int)((l - l2) / 1000L);
    }

    public long ecw() {
        if (this.lau == -1) {
            return -1L;
        }
        Calendar calendar = Calendar.getInstance(ntt.bvrh);
        Calendar calendar2 = Calendar.getInstance(ntt.bvrh);
        calendar2.set(11, this.lau);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        if (calendar.getTimeInMillis() < calendar2.getTimeInMillis()) {
            return calendar2.getTimeInMillis();
        }
        calendar2.add(10, 24);
        return calendar2.getTimeInMillis();
    }

    private long aaa(long l, long l2) {
        long l3 = l;
        long l4 = l2;
        long l5 = l3 + (long)(new Random().nextFloat() * (float)(l4 - l3 - 1L));
        return l5;
    }

    @Override
    public boolean eby() {
        return this.lat != -1;
    }

    @Override
    public SFCityServer$InvulnerableState ecx() {
        return this.law;
    }
}

