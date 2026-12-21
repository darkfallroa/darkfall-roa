// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.market;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFVector3;

public class SFMarketConstants {
    private final hpj exe = new hpj();
    public static kwy exf = new kxa(new jze().awip, sjj.cwcj, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public static kwy exg = new kxa(new jze().awip, sjj.cwcg, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public static kwy exh = new kxa(new jze().awip, sjj.cwca, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public static kwy exi = new kxa(new jze().awip, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public static kwy exj = new kxa(new jze().awin, sjj.cwcc, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP);
    public static kwy exk = new kxa(new jze().awin, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public static kwy exl = new kxa(new jze().awjb, jze.awku, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public static kwy exm = new kxa(new jze().awix, jze.awlx, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    public static kwy exn = new kwz(new jze().awic, sjj.cwbz, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.TOP, true);
    public static kwy exo = new kxa(new jze().awij, new SFColorRGBA(1.0f, 1.0f, 1.0f), SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE);
    private SFColorRGBA exp = new SFColorRGBA(0.4f, 0.4f, 0.4f);
    public final ium exq;
    public final ium exr;
    public final ium exs;
    public static final boolean ext = false;
    public static final boolean exu = false;
    public static final BigDecimal exv = new BigDecimal(".03");
    public static final BigDecimal exw = new BigDecimal(".02");
    public static final BigDecimal exx = new BigDecimal(".001");
    public static final int exy = 30;
    public static final int atqa = 25;
    public static final int ckmk = 500;
    public static final int clik = 600;
    public hry exz;
    public static final int eya = 0;
    public static final int eyb = 1;
    public static final int eyc = 0;
    public static final int eyd = 1;
    public static final int eye = 2;
    public static final long eyf = 10000L;

    public SFMarketConstants() {
        this.exq = new ium(this.exe.amyh, this.exp, this.exe.amyj, new SFColorRGBA(0.0f, 0.6f, 0.0f));
        this.exr = new ium(this.exe.amyh, this.exp, this.exe.amyj, new SFColorRGBA(0.8f, 0.8f, 0.0f));
        this.exs = new ium(this.exe.amyh, this.exp, this.exe.amyj, new SFColorRGBA(0.8f, 0.0f, 0.0f));
    }

    public static BigDecimal aaa(SFVector3 sFVector3, String string, BigDecimal bigDecimal) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4 = new BigDecimal("0.01");
        int n = SFMarketConstants.aae(sFVector3, string);
        if (n < 0) {
            return bigDecimal4;
        }
        if (n < 1) {
            n = 1;
        }
        if ((bigDecimal3 = bigDecimal.multiply(bigDecimal2 = exx.multiply(new BigDecimal(n)))).compareTo(bigDecimal4) < 0) {
            bigDecimal3 = bigDecimal4;
        }
        return bigDecimal3;
    }

    public static int aae(SFVector3 sFVector3, String string) {
        SFVector3 sFVector32;
        SFVector3 sFVector33 = sFVector32 = string != null ? SFDarkfallConfig.bqr(string.toLowerCase()) : null;
        if (sFVector32 == null) {
            nhv.aav(5, "SFMarketConstants", "distanceKm() Invalid TileID provided: '" + string + "'");
            return -1;
        }
        if (sFVector3 == null) {
            return -1;
        }
        sFVector32.x += 480.0f;
        sFVector32.y += 500.0f;
        sFVector32.z += 480.0f;
        return (int)Math.floor(sFVector3.distanceLength(sFVector32) / 1000.0f);
    }

    public static BigDecimal aaa(BigDecimal bigDecimal) {
        BigDecimal bigDecimal2 = exx.multiply(new BigDecimal(30));
        return bigDecimal.multiply(bigDecimal2);
    }

    public static String aab(BigDecimal bigDecimal) {
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        DecimalFormat decimalFormat = new DecimalFormat("#,##0.00", decimalFormatSymbols);
        return decimalFormat.format(bigDecimal);
    }

    public static kwy aip(int n) {
        switch (n) {
            case 1: {
                return exf;
            }
        }
        return exg;
    }
}

