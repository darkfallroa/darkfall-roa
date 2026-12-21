// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.render.videooptions;

import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.render.videooptions.SFVideoResolutionOptions$DisplayModeEnum;
import spenefett.gui.spenefett.SFApplicationWindow;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.jni.SFJNStub;

public class SFVideoResolutionOptions
extends ddg {
    public static final char ttp = 'x';
    public static final char ttq = '@';
    public static final char ttr = ';';
    public static final int tts = 1024;
    public static final int ttt = 768;
    public static final int ttu = 60;
    public static final String ttv = Integer.toString(1024) + "x" + Integer.toString(768) + "@" + Integer.toString(60);
    private String ttw = ttv;
    public static final String ttx = ttv + ";";
    private String tty = ttx;
    protected int ttz = 100;
    public static final SFVideoResolutionOptions$DisplayModeEnum tua = SFVideoResolutionOptions$DisplayModeEnum.Borderless;
    private SFVideoResolutionOptions$DisplayModeEnum tub = tua;

    @Override
    public void aaa(dbk dbk2) {
        dcv dcv2;
        dcv dcv3;
        boolean bl = false;
        int n = dbk2.ibk().sti();
        if (n != this.ttz) {
            this.ttz = n;
            SFDarkfallConfig.bpjc = (float)this.ttz / 100.0f;
            qzo.ckkp.eqi(n);
            SFJNStub.setGUIScaling(SFDarkfallConfig.bpjc, true);
            bl = true;
        }
        boolean bl2 = false;
        if (dbk2.ibj().sss() != this.iea()) {
            this.aaa((SFVideoResolutionOptions$DisplayModeEnum)dbk2.ibj().sss());
            this.idx();
            bl2 = true;
        }
        if (!this.aaa(dcv3 = SFVideoResolutionOptions.apu(dbk2.ibh().suf()), dcv2 = SFVideoResolutionOptions.apu(this.ttw), false)) {
            this.apr(dbk2.ibh().suf());
            this.aaj(dcv3.tog, dcv3.toh, dcv3.toi);
            bl2 = true;
        }
        if (bl && !bl2) {
            this.aaj(dcv3.tog, dcv3.toh, dcv3.toi);
        }
        if (bl || bl2) {
            SFApplicationWindow.pwo();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.ibh().buc(this.ttw);
        dbk2.ibi().buc(this.tty);
        dbk2.ibj().aaa(this.iea());
        this.ttz = (int)(SFDarkfallConfig.bpjc * 100.0f);
        dbk2.ibk().eag(this.ttz);
    }

    private void idx() {
        mer mer2 = this.dvu();
        mer2.dmu(32);
        mer2.dmy(this.iea().ordinal());
        this.MessageDelegator.aab(mer2);
    }

    private void aaj(int n, int n2, int n3) {
        mer mer2 = this.dvu();
        mer2.dmu(16);
        mer2.dmv(n);
        mer2.dmw(n2);
        this.MessageDelegator.aab(mer2);
    }

    private boolean aaa(dcv dcv2, dcv dcv3, boolean bl) {
        if (dcv2.toh != dcv3.toh) {
            return false;
        }
        if (dcv2.tog != dcv3.tog) {
            return false;
        }
        return !bl || dcv2.toi == dcv3.toi;
    }

    public String idy() {
        return this.ttw;
    }

    public void apr(String string) {
        this.ttw = string;
    }

    public String idz() {
        return this.tty;
    }

    public void aps(String string) {
        this.tty = string;
    }

    public SFVideoResolutionOptions$DisplayModeEnum iea() {
        return this.tub;
    }

    public void aaa(SFVideoResolutionOptions$DisplayModeEnum sFVideoResolutionOptions$DisplayModeEnum) {
        this.tub = sFVideoResolutionOptions$DisplayModeEnum;
    }

    public static SFVideoResolutionOptions$DisplayModeEnum bpo(int n) {
        switch (n) {
            case 0: {
                return SFVideoResolutionOptions$DisplayModeEnum.Windowed;
            }
            case 1: {
                return SFVideoResolutionOptions$DisplayModeEnum.Borderless;
            }
            case 2: {
                return SFVideoResolutionOptions$DisplayModeEnum.Fullscreen;
            }
        }
        return null;
    }

    public static String acu(List list) {
        StringBuilder stringBuilder = new StringBuilder();
        for (dcv dcv2 : list) {
            stringBuilder.append(SFVideoResolutionOptions.aak(dcv2.tog, dcv2.toh, dcv2.toi));
            stringBuilder.append(';');
        }
        return stringBuilder.toString();
    }

    public static String aak(int n, int n2, int n3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n);
        stringBuilder.append('x');
        stringBuilder.append(n2);
        stringBuilder.append('@');
        stringBuilder.append(n3);
        return stringBuilder.toString();
    }

    public static List apt(String string) {
        ArrayList arrayList = ner.rzj();
        int n = 0;
        int n2 = string.indexOf(59, n);
        assert (n2 >= 0);
        while (n2 > 0) {
            String string2 = string.substring(n, n2);
            arrayList.add(string2);
            n = n2 + 1;
            if (n >= string.length()) break;
            n2 = string.indexOf(59, n);
        }
        return arrayList;
    }

    public static List acv(List list) {
        ArrayList arrayList = ner.dwb(list.size());
        for (String string : list) {
            dcv dcv2 = SFVideoResolutionOptions.apu(string);
            if (dcv2 != null) {
                arrayList.add(dcv2);
                continue;
            }
            assert (false);
        }
        return arrayList;
    }

    public static int aaa(List list, String string, boolean bl) {
        List list2 = SFVideoResolutionOptions.acv(list);
        dcv dcv2 = SFVideoResolutionOptions.apu(string);
        return SFVideoResolutionOptions.aaa(list2, dcv2, bl);
    }

    public static int aaa(List list, dcv dcv2, boolean bl) {
        int n = 0;
        for (dcv dcv3 : list) {
            if (dcv3.toh != dcv2.toh) {
                ++n;
                continue;
            }
            if (dcv3.tog != dcv2.tog) {
                ++n;
                continue;
            }
            if (bl && dcv3.toi != dcv2.tog) {
                ++n;
                continue;
            }
            return n;
        }
        return -1;
    }

    public static dcv apu(String string) {
        int n = string.indexOf(120);
        if (n < 0) {
            assert (false);
            return null;
        }
        dcv dcv2 = new dcv();
        String string2 = string.substring(0, n).trim();
        try {
            dcv2.tog = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFVideoResolutionOptions", "getDisplayModeFromString() Could not parse this string: " + string2);
            dcv2.tog = 1024;
        }
        assert (++n < string.length());
        int n2 = string.indexOf(64);
        if (n2 < 0) {
            assert (false);
            return null;
        }
        assert (n2 > n);
        string2 = string.substring(n, n2).trim();
        try {
            dcv2.toh = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFVideoResolutionOptions", "getDisplayModeFromString() Could not parse this string: " + string2);
            dcv2.toh = 768;
        }
        n = n2;
        assert (++n < string.length());
        n2 = string.length();
        assert (n2 > n);
        string2 = string.substring(n, n2).trim();
        try {
            dcv2.toi = Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFVideoResolutionOptions", "getDisplayModeFromString() Could not parse this string: " + string2);
            dcv2.toi = 60;
        }
        return dcv2;
    }
}

