// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFRectangle;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;
import spenefett.worldbuilder.SFWorldbuilderGlobals;

public class cjk
extends cgf
implements cgj {
    private final double poi;
    private double poj;
    private SFGUID pok;
    private SFGUID pol;
    private String gnq;
    public static String pom = "";

    public cjk(String string, double d) {
        this.gnq = string;
        this.poi = d;
    }

    @Override
    public void initialize() {
        this.poj = this.MessageDelegator.fcs().TotalTime;
        mlv mlv2 = (mlv)this.MessageDelegator.aae(259);
        mlv2.dsn(1);
        mlv2.blu(this.GUID);
        mlv2.ahm(this.GUID);
        mlv2.bng(false);
        mlv2.aar(new SFRectangle(0, 0, 50, 50));
        mlv2.acn(new SFColorRGBA(1.0f, 0.0f, 0.0f));
        mlv2.avf(true);
        mlv2.bls(false);
        mlv2.aao(new SFVector2(2.0f, 70.0f));
        mlv2.bjk(false);
        mlv2.axa(0.0f);
        mlv2.ain(new SFVector3());
        mlv2.setZPos(0.0f);
        mlv2.setVisible(true);
        mlv2.aan(new SFVector2(4.0f, 4.0f));
        mlv2.bly("white_sprite.dds");
        mlv2.bnf(false);
        mlv2.bne(true);
        this.MessageDelegator.aaa(mlv2);
        SFVector2 sFVector2 = new SFVector2(30.0f, 70.0f);
        this.pok = this.MessageDelegator.kbu();
        dha dha2 = new dha();
        dha2.setGUID(this.pok);
        dha2.setColor(SFColorRGBA.BRIGHT_WHITE);
        dha2.bas(SFWorldbuilderGlobals.bvwq);
        dha2.aqo(this.gnq);
        dha2.setRectStop(new SFVector2(1024.0f, 50.0f));
        dha2.setPosition(sFVector2);
        dha2.setDisplayMethod(1);
        dha2.setVisible(true);
        dha2.setZ(10.0f);
        this.MessageDelegator.aaa(dha2);
        if (!pom.isEmpty()) {
            sFVector2 = new SFVector2(2.0f, 130.0f);
            this.pol = this.MessageDelegator.kbu();
            dha2 = new dha();
            dha2.setGUID(this.pol);
            dha2.setColor(SFColorRGBA.BRIGHT_WHITE);
            dha2.bas(SFWorldbuilderGlobals.bvwq);
            dha2.aqo(pom);
            dha2.setRectStop(new SFVector2(1024.0f, 50.0f));
            dha2.setPosition(sFVector2);
            dha2.setDisplayMethod(1);
            dha2.setVisible(true);
            dha2.setZ(10.0f);
            this.MessageDelegator.aaa(dha2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime > this.poj + this.poi) {
            this.MessageDelegator.aoi(this.GUID);
        }
    }

    @Override
    public void cleanUp() {
        mlv mlv2 = (mlv)this.MessageDelegator.aae(259);
        mlv2.dsn(2);
        mlv2.blu(this.GUID);
        mlv2.ahm(this.GUID);
        mlv2.avf(false);
        mlv2.bls(false);
        mlv2.bjk(false);
        this.MessageDelegator.aaa(mlv2);
        this.MessageDelegator.aoi(this.pok);
        if (this.pol != null) {
            this.MessageDelegator.aoi(this.pol);
        }
    }
}

