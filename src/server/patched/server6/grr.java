
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;

public class grr
extends Canvas {
    protected int biV() {

        return dfhost.MiscBridge.biV(this);
    }

    protected String biW() {



        return dfhost.MiscBridge.biW(this);

    }

    public grr() {
        this.setBackground(Color.black);
    }

    private int biX() {
        return this.biV();
    }

    private String biY() {
        return this.biW();
    }

    @Override
    public void paint(Graphics graphics) {
    }
}
