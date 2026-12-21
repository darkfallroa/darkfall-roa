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

public class azl
extends esw
implements lct {
    private final double brt;
    private double bru;
    private SFGUID brv;
    private SFGUID brw;
    private String bD;
    public static String brx = "";

    public azl(String string, double d2) {
        this.bD = string;
        this.brt = d2;
    }

    @Override
    public void initialize() {
        this.bru = this.MessageDelegator.yx().TotalTime;
        gsw gsw2 = (gsw)this.MessageDelegator.ef(259);
        gsw2.xu(1);
        gsw2.i(this.GUID);
        gsw2.c(this.GUID);
        gsw2.kL(false);
        gsw2.n(new SFRectangle(0, 0, 50, 50));
        gsw2.setColor(new SFColorRGBA(1.0f, 0.0f, 0.0f));
        gsw2.mP(true);
        gsw2.mN(false);
        gsw2.setPosition(new SFVector2(2.0f, 70.0f));
        gsw2.ey(false);
        gsw2.setRotation(0.0f);
        gsw2.setRotationCenter(new SFVector3());
        gsw2.setZPos(0.0f);
        gsw2.setVisible(true);
        gsw2.setScaling(new SFVector2(4.0f, 4.0f));
        gsw2.setTextureName("white_sprite.dds");
        gsw2.setUseRotation(false);
        gsw2.setUseScaling(true);
        this.MessageDelegator.a(gsw2);
        SFVector2 sFVector2 = new SFVector2(30.0f, 70.0f);
        this.brv = this.MessageDelegator.DT();
        iuc iuc2 = new iuc();
        iuc2.setGUID(this.brv);
        iuc2.setColor(SFColorRGBA.BRIGHT_WHITE);
        iuc2.cw(act.agw);
        iuc2.lC(this.bD);
        iuc2.setRectStop(new SFVector2(1024.0f, 50.0f));
        iuc2.setPosition(sFVector2);
        iuc2.setDisplayMethod(1);
        iuc2.setVisible(true);
        iuc2.setZ(10.0f);
        this.MessageDelegator.a(iuc2);
        if (!brx.isEmpty()) {
            sFVector2 = new SFVector2(2.0f, 130.0f);
            this.brw = this.MessageDelegator.DT();
            iuc2 = new iuc();
            iuc2.setGUID(this.brw);
            iuc2.setColor(SFColorRGBA.BRIGHT_WHITE);
            iuc2.cw(act.agw);
            iuc2.lC(brx);
            iuc2.setRectStop(new SFVector2(1024.0f, 50.0f));
            iuc2.setPosition(sFVector2);
            iuc2.setDisplayMethod(1);
            iuc2.setVisible(true);
            iuc2.setZ(10.0f);
            this.MessageDelegator.a(iuc2);
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime > this.bru + this.brt) {
            this.MessageDelegator.bv(this.GUID);
        }
    }

    @Override
    public void cleanUp() {
        gsw gsw2 = (gsw)this.MessageDelegator.ef(259);
        gsw2.xu(2);
        gsw2.i(this.GUID);
        gsw2.c(this.GUID);
        gsw2.mP(false);
        gsw2.mN(false);
        gsw2.ey(false);
        this.MessageDelegator.a(gsw2);
        this.MessageDelegator.bv(this.brv);
        if (this.brw != null) {
            this.MessageDelegator.bv(this.brw);
        }
    }
}

