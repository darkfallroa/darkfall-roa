// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import com.jgraph.graph.BasicMarqueeHandler;
import com.jgraph.graph.CellView;
import com.jgraph.graph.GraphConstants;
import com.jgraph.graph.Port;
import com.jgraph.graph.PortView;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import java.util.Map;
import javax.swing.SwingUtilities;

public class bpd
extends BasicMarqueeHandler {
    protected Point start;
    protected Point cKi;
    protected PortView cKj;
    protected PortView cKk;
    final /* synthetic */ eut cEy;

    public bpd(eut eut2) {
        this.cEy = eut2;
    }

    public boolean isForceMarqueeEvent(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            return true;
        }
        this.cKj = this.b(mouseEvent.getPoint());
        if (this.cKj != null && this.cEy.isPortsVisible()) {
            return true;
        }
        return super.isForceMarqueeEvent(mouseEvent);
    }

    public void mousePressed(MouseEvent mouseEvent) {
        if (SwingUtilities.isRightMouseButton(mouseEvent)) {
            Point point = this.cEy.fromScreen(mouseEvent.getPoint());
            Object object = this.cEy.getFirstCellForLocation(point.x, point.y);
        } else if (this.cKj != null && !mouseEvent.isConsumed() && this.cEy.isPortsVisible()) {
            this.start = this.cEy.toScreen(this.cKj.getLocation(null));
            this.cKk = this.cKj;
            mouseEvent.consume();
        } else {
            super.mousePressed(mouseEvent);
        }
    }

    public void mouseDragged(MouseEvent mouseEvent) {
        if (this.start != null && !mouseEvent.isConsumed()) {
            Graphics graphics = this.cEy.getGraphics();
            this.a(Color.black, this.cEy.getBackground(), graphics);
            this.cKj = this.c(mouseEvent.getPoint());
            this.cKi = this.cKj != null ? this.cEy.toScreen(this.cKj.getLocation(null)) : this.cEy.snap(mouseEvent.getPoint());
            this.a(this.cEy.getBackground(), Color.black, graphics);
            mouseEvent.consume();
        }
        super.mouseDragged(mouseEvent);
    }

    public PortView b(Point point) {
        Point point2 = this.cEy.fromScreen(new Point(point));
        return this.cEy.getPortViewAt(point2.x, point2.y);
    }

    protected PortView c(Point point) {
        Object object = this.cEy.getFirstCellForLocation(point.x, point.y);
        dkh.print("Getting Cell: " + object);
        int n2 = this.cEy.getModel().getChildCount(object);
        for (int i2 = 0; i2 < n2; ++i2) {
            Object object2 = this.cEy.getModel().getChild(object, i2);
            object2 = this.cEy.getGraphLayoutCache().getMapping(object2, false);
            if (!(object2 instanceof PortView) || object2 == this.cKk) continue;
            return (PortView)object2;
        }
        dkh.print("No Portview found for Cell: " + object);
        return this.b(point);
    }

    public void mouseReleased(MouseEvent mouseEvent) {
        if (mouseEvent != null && !mouseEvent.isConsumed() && this.cKj != null && this.cKk != null && this.cKk != this.cKj) {
            dkh.print("<> MouseReleased: Connecting FirstPort[" + this.cKk.getParentView().getCell() + "] and port[" + this.cKj.getParentView().getCell() + "]");
            dkh.print("<> MouseReleased: Connecting FirstPort[" + this.cKk.getClass().getName() + "] and port[" + this.cKj.getClass().getName() + "]");
            this.cEy.a((Port)this.cKk.getCell(), (Port)this.cKj.getCell());
            mouseEvent.consume();
        } else {
            this.cEy.repaint();
        }
        this.cKj = null;
        this.cKk = null;
        this.cKi = null;
        this.start = null;
        super.mouseReleased(mouseEvent);
    }

    public void mouseMoved(MouseEvent mouseEvent) {
        if (mouseEvent != null && this.b(mouseEvent.getPoint()) != null && !mouseEvent.isConsumed() && this.cEy.isPortsVisible()) {
            this.cEy.setCursor(new Cursor(12));
            mouseEvent.consume();
        }
        super.mouseReleased(mouseEvent);
    }

    protected void a(Color color, Color color2, Graphics graphics) {
        graphics.setColor(color);
        graphics.setXORMode(color2);
        this.a(this.cEy.getGraphics());
        if (this.cKk != null && this.start != null && this.cKi != null) {
            graphics.drawLine(this.start.x, this.start.y, this.cKi.x, this.cKi.y);
        }
    }

    protected void a(Graphics graphics) {
        if (this.cKj != null) {
            boolean bl2 = GraphConstants.getOffset((Map)this.cKj.getAttributes()) != null;
            Rectangle rectangle = bl2 ? this.cKj.getBounds() : this.cKj.getParentView().getBounds();
            rectangle = this.cEy.toScreen(new Rectangle(rectangle));
            rectangle.setBounds(rectangle.x - 3, rectangle.y - 3, rectangle.width + 6, rectangle.height + 6);
            this.cEy.getUI().paintCell(graphics, (CellView)this.cKj, rectangle, true);
        }
    }
}

