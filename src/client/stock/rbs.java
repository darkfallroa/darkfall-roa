// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import spenefett.input.gamelogic.camera.SFCameraKeyframePath;
import spenefett.input.gamelogic.camera.SFCameraKeyframePath$Easing;
import spenefett.input.gamelogic.camera.SFDirectorCamera;
import spenefett.input.gamelogic.camera.SFDirectorCamera$Mode;
import spenefett.util.SFVector3;

public class rbs {
    private final SFDirectorCamera ckyy;
    private final File ckyz;
    private boolean ckza = false;

    public rbs(SFDirectorCamera sFDirectorCamera, File file) {
        this.ckyy = sFDirectorCamera;
        this.ckyz = file;
    }

    public boolean wdx() {
        return this.ckza;
    }

    public List aag(String string, String string2, String string3, String string4) {
        String string5;
        ArrayList arrayList = ner.rzj();
        this.ckza = false;
        String string6 = string5 = string == null ? "" : string.trim().toLowerCase();
        if (string5.equals("help") || string5.isEmpty()) {
            arrayList.add(nfb.clbr);
            arrayList.add(nfb.clbs);
            arrayList.add(nfb.clbt);
            arrayList.add(nfb.clbu);
            arrayList.add(nfb.clbv);
            return arrayList;
        }
        if (string5.equals("on")) {
            if (this.ckyy.wdm()) {
                arrayList.add(nfb.clag);
            } else {
                this.aaa(arrayList, nfb.clai);
            }
            return arrayList;
        }
        if (string5.equals("off")) {
            this.ckyy.cqy();
            arrayList.add(nfb.clah);
            return arrayList;
        }
        if (!this.ckyy.isEnabled()) {
            this.aaa(arrayList, nfb.claj);
            return arrayList;
        }
        rbt rbt2 = this.ckyy.wdg();
        SFCameraKeyframePath sFCameraKeyframePath = this.ckyy.wdh();
        Float f = rbs.cgo(string2);
        if (string5.equals("speed")) {
            if (this.aaa((List)arrayList, string2, f)) {
                rbt2.setSpeed(f.floatValue());
                this.aaa((List)arrayList, "speed", rbt2.Speed);
            }
        } else if (string5.equals("accel")) {
            if (this.aaa((List)arrayList, string2, f)) {
                rbt2.ckzl = rbt.bey(f.floatValue());
                this.aaa((List)arrayList, "accel", rbt2.ckzl);
            }
        } else if (string5.equals("decel")) {
            if (this.aaa((List)arrayList, string2, f)) {
                rbt2.ckzm = rbt.bey(f.floatValue());
                this.aaa((List)arrayList, "decel", rbt2.ckzm);
            }
        } else if (string5.equals("look")) {
            if (this.aaa((List)arrayList, string2, f)) {
                rbt2.ckzn = rbt.bey(f.floatValue());
                this.aaa((List)arrayList, "look", rbt2.ckzn);
            }
        } else if (string5.equals("roll")) {
            this.ckyy.wdo();
            this.aaa((List)arrayList, "roll", 0.0f);
        } else if (string5.equals("key")) {
            this.aaa(arrayList, sFCameraKeyframePath, string2, string3);
        } else if (string5.equals("duration")) {
            if (this.aaa((List)arrayList, string2, f)) {
                sFCameraKeyframePath.setDuration(f.floatValue());
                this.aaa((List)arrayList, "duration", sFCameraKeyframePath.getDuration());
            }
        } else if (string5.equals("ease")) {
            String string7 = string2 == null ? "" : string2.toLowerCase();
            sFCameraKeyframePath.aaa(string7.equals("linear") ? SFCameraKeyframePath$Easing.LINEAR : SFCameraKeyframePath$Easing.SMOOTH);
            arrayList.add(nfb.clar.aad(new nly("ease"), rbs.cgn(sFCameraKeyframePath.wcu().name().toLowerCase())));
        } else if (string5.equals("loop")) {
            sFCameraKeyframePath.axr(rbs.abk(string2, sFCameraKeyframePath.lhl()));
            arrayList.add(nfb.clar.aad(new nly("loop"), rbs.cgn(sFCameraKeyframePath.lhl() ? "on" : "off")));
        } else if (string5.equals("play")) {
            if (this.ckyy.wda()) {
                arrayList.add(nfb.claw);
            } else {
                this.aaa(arrayList, nfb.clak);
            }
        } else if (string5.equals("pause")) {
            this.ckyy.wdb();
            arrayList.add(nfb.clax);
        } else if (string5.equals("stop") || string5.equals("free")) {
            this.ckyy.stop();
            arrayList.add(nfb.clay);
        } else if (string5.equals("save")) {
            this.aaa((List)arrayList, sFCameraKeyframePath, string2);
        } else if (string5.equals("load")) {
            this.aah(arrayList, string2);
        } else if (string5.equals("paths")) {
            List list = rbr.aaj(this.ckyz);
            StringBuilder stringBuilder = new StringBuilder();
            for (int i = 0; i < list.size(); ++i) {
                if (i > 0) {
                    stringBuilder.append(", ");
                }
                stringBuilder.append((String)list.get(i));
            }
            arrayList.add(nfb.clbo.aad(new nly(stringBuilder.length() == 0 ? "-" : stringBuilder.toString())));
        } else if (string5.equals("orbit")) {
            float f2;
            float f3;
            float f4 = rbs.aai(string2, 8.0f);
            if (this.ckyy.abm(f4, f3 = rbs.aai(string3, 2.0f), f2 = rbs.aai(string4, 15.0f))) {
                this.aic(arrayList);
            } else {
                this.aaa(arrayList, nfb.clal);
            }
        } else if (string5.equals("follow")) {
            float f5;
            float f6 = rbs.aai(string2, 6.0f);
            if (this.ckyy.acf(f6, f5 = rbs.aai(string3, 2.0f))) {
                this.aic(arrayList);
            } else {
                this.aaa(arrayList, nfb.clal);
            }
        } else if (string5.equals("target")) {
            boolean bl;
            boolean bl2 = bl = "self".equalsIgnoreCase(string2) ? this.ckyy.wds() : this.ckyy.wdt();
            if (bl) {
                arrayList.add(nfb.clar.aad(new nly("target"), rbs.cgn(this.ckyy.fiq())));
            } else {
                this.aaa(arrayList, nfb.clal);
            }
        } else if (string5.equals("hud")) {
            this.ckyy.bvc(!rbs.abk(string2, !this.ckyy.wdj()));
            arrayList.add(nfb.clar.aad(new nly("hud"), rbs.cgn(this.ckyy.wdj() ? "off" : "on")));
        } else if (string5.equals("self")) {
            this.ckyy.bve(!rbs.abk(string2, !this.ckyy.wdk()));
            arrayList.add(nfb.clar.aad(new nly("self"), rbs.cgn(this.ckyy.wdk() ? "off" : "on")));
        } else if (string5.equals("fov")) {
            if (this.aaa((List)arrayList, string2, f)) {
                this.aaa((List)arrayList, "fov", this.ckyy.bev(f.floatValue()));
            }
        } else if (string5.equals("farplane")) {
            if (this.aaa((List)arrayList, string2, f)) {
                this.aaa((List)arrayList, "farplane", this.ckyy.bew(f.floatValue()));
            }
        } else if (string5.equals("status")) {
            arrayList.add(nfb.clbp.aad(rbs.cgn(this.ckyy.wdf().name().toLowerCase()), new nlp(rbt2.Speed), new nlp(rbt2.ckzl), new nlp(rbt2.ckzm), new nlp(rbt2.ckzn), new nls(sFCameraKeyframePath.size()), new nlp(sFCameraKeyframePath.getDuration()), rbs.cgn(this.ckyy.fiq())));
        } else if (string5.equals("reset")) {
            this.ckyy.wdp();
            arrayList.add(nfb.clbq);
        } else {
            this.aaa(arrayList, nfb.clao.aad(new nly(string5)));
        }
        return arrayList;
    }

    private void aaa(List list, SFCameraKeyframePath sFCameraKeyframePath, String string, String string2) {
        String string3;
        String string4 = string3 = string == null ? "add" : string.toLowerCase();
        if (string3.equals("add")) {
            int n = this.ckyy.wdq();
            if (n < 0) {
                this.aaa(list, nfb.clam);
            } else {
                list.add(nfb.clas.aad(new nls(n), new nls(sFCameraKeyframePath.size())));
            }
        } else if (string3.equals("undo")) {
            if (sFCameraKeyframePath.wct()) {
                list.add(nfb.clat);
            } else {
                this.aaa(list, nfb.clak);
            }
        } else if (string3.equals("clear")) {
            sFCameraKeyframePath.clear();
            list.add(nfb.clau);
        } else if (string3.equals("list")) {
            for (int i = 0; i < sFCameraKeyframePath.size(); ++i) {
                rbq rbq2 = sFCameraKeyframePath.eru(i);
                SFVector3 sFVector3 = rbq2.ckws;
                String string5 = String.format("%.1f %.1f %.1f", Float.valueOf(sFVector3.x), Float.valueOf(sFVector3.y), Float.valueOf(sFVector3.z));
                list.add(nfb.clav.aad(new nls(i), new nly(string5), new nlp(rbq2.ckwu), new nlp(rbq2.ckwv)));
            }
            if (sFCameraKeyframePath.size() == 0) {
                this.aaa(list, nfb.clak);
            }
        } else if (string3.equals("hold")) {
            Float f = rbs.cgo(string2);
            if (sFCameraKeyframePath.size() == 0) {
                this.aaa(list, nfb.clak);
            } else if (this.aaa(list, string2, f)) {
                sFCameraKeyframePath.eru((int)(sFCameraKeyframePath.size() - 1)).ckwv = f.floatValue() < 0.0f ? 0.0f : f.floatValue();
                this.aaa(list, "hold", sFCameraKeyframePath.eru((int)(sFCameraKeyframePath.size() - 1)).ckwv);
            }
        } else {
            this.aaa(list, nfb.clao.aad(new nly("key " + string3)));
        }
    }

    private void aaa(List list, SFCameraKeyframePath sFCameraKeyframePath, String string) {
        File file = rbr.aab(this.ckyz, string);
        if (file == null) {
            this.aaa(list, nfb.clan);
            return;
        }
        try {
            rbr.aaa(sFCameraKeyframePath, file);
            list.add(nfb.clbm.aad(new nly(string)));
        }
        catch (IOException iOException) {
            this.aaa(list, nfb.claq.aad(new nly(string)));
        }
    }

    private void aah(List list, String string) {
        File file = rbr.aab(this.ckyz, string);
        if (file == null) {
            this.aaa(list, nfb.clan);
            return;
        }
        if (this.ckyy.wdf() == SFDirectorCamera$Mode.PLAYBACK) {
            this.aaa(list, nfb.clam);
            return;
        }
        try {
            SFCameraKeyframePath sFCameraKeyframePath = rbr.aak(file);
            SFCameraKeyframePath sFCameraKeyframePath2 = this.ckyy.wdh();
            sFCameraKeyframePath2.clear();
            for (int i = 0; i < sFCameraKeyframePath.size(); ++i) {
                sFCameraKeyframePath2.aaa(sFCameraKeyframePath.eru(i));
            }
            sFCameraKeyframePath2.setDuration(sFCameraKeyframePath.getDuration());
            sFCameraKeyframePath2.aaa(sFCameraKeyframePath.wcu());
            sFCameraKeyframePath2.axr(sFCameraKeyframePath.lhl());
            list.add(nfb.clbn.aad(new nly(string), new nls(sFCameraKeyframePath2.size())));
        }
        catch (IOException iOException) {
            this.aaa(list, nfb.claq.aad(new nly(string)));
        }
    }

    private void aic(List list) {
        list.add(nfb.claz.aad(rbs.cgn(this.ckyy.wdf().name().toLowerCase())));
        SFVector3 sFVector3 = this.ckyy.fuw();
        SFVector3 sFVector32 = this.ckyy.getCameraPosition();
        list.add(nfb.clba.aad(rbs.cgn(this.ckyy.fiq()), new nly(sFVector3 != null ? String.format("%.1f %.1f %.1f", Float.valueOf(sFVector3.x), Float.valueOf(sFVector3.y), Float.valueOf(sFVector3.z)) : "?"), new nly(sFVector32 != null ? String.format("%.1f %.1f %.1f", Float.valueOf(sFVector32.x), Float.valueOf(sFVector32.y), Float.valueOf(sFVector32.z)) : "?")));
    }

    private void aaa(List list, String string, float f) {
        list.add(nfb.clar.aad(new nly(string), new nlp(f)));
    }

    private static nlg cgn(String string) {
        if (string == null) {
            return nfb.clbf;
        }
        if (string.equals("on")) {
            return nfb.clbb;
        }
        if (string.equals("off")) {
            return nfb.clbc;
        }
        if (string.equals("self")) {
            return nfb.clbd;
        }
        if (string.equals("selected")) {
            return nfb.clbe;
        }
        if (string.equals("none")) {
            return nfb.clbf;
        }
        if (string.equals("free")) {
            return nfb.clbg;
        }
        if (string.equals("orbit")) {
            return nfb.clbh;
        }
        if (string.equals("follow")) {
            return nfb.clbi;
        }
        if (string.equals("playback")) {
            return nfb.clbj;
        }
        if (string.equals("linear")) {
            return nfb.clbk;
        }
        if (string.equals("smooth")) {
            return nfb.clbl;
        }
        return new nly(string);
    }

    private void aaa(List list, nlg nlg2) {
        this.ckza = true;
        list.add(nlg2);
    }

    private boolean aaa(List list, String string, Float f) {
        if (f != null) {
            return true;
        }
        this.aaa(list, nfb.clap.aad(new nly(string == null ? "" : string)));
        return false;
    }

    private static Float cgo(String string) {
        if (string == null || string.trim().isEmpty()) {
            return null;
        }
        try {
            float f = Float.parseFloat(string.trim());
            return Float.isNaN(f) || Float.isInfinite(f) ? null : Float.valueOf(f);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }

    private static float aai(String string, float f) {
        Float f2 = rbs.cgo(string);
        return f2 == null ? f : f2.floatValue();
    }

    private static boolean abk(String string, boolean bl) {
        if (string == null) {
            return bl;
        }
        String string2 = string.trim().toLowerCase();
        if (string2.equals("on") || string2.equals("1") || string2.equals("true") || string2.equals("show")) {
            return true;
        }
        if (string2.equals("off") || string2.equals("0") || string2.equals("false") || string2.equals("hide")) {
            return false;
        }
        return bl;
    }
}

