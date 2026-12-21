// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.JViewport;
import javax.swing.UIManager;
import javax.swing.border.Border;
import javax.swing.border.MatteBorder;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableModel;

public class gqi
extends JTable {
    private static final Color hAN = new Color(8235754);
    private static final Color hAO = new Color(0xE0E0E0);
    private static final Color hAP = new Color(0xC0C0C0);
    private static final Color hAQ = new Color(0xD9D9D9);
    private static final Color hAR = new Color(3435966);
    private static final Color hAS = new Color(0xD9D9D9);
    private static final Color hAT = new Color(0xACACAC);
    public static final Color hAU = new Color(240, 240, 240);

    public gqi() {
    }

    public gqi(TableModel tableModel) {
        super(tableModel);
    }

    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);
        this.b(graphics);
    }

    protected void b(Graphics graphics) {
        int n2 = this.getRowCount();
        Rectangle rectangle = graphics.getClipBounds();
        int n3 = rectangle.y + rectangle.height;
        if (n2 * this.rowHeight < n3) {
            for (int i2 = n2; i2 <= n3 / this.rowHeight; ++i2) {
                graphics.setColor(this.wX(i2));
                graphics.fillRect(rectangle.x, i2 * this.rowHeight, rectangle.width, this.rowHeight);
            }
        }
    }

    @Override
    public boolean getScrollableTracksViewportHeight() {
        if (this.getParent() instanceof JViewport) {
            JViewport jViewport = (JViewport)this.getParent();
            return jViewport.getHeight() > this.getPreferredSize().height;
        }
        return false;
    }

    protected Color wX(int n2) {
        return n2 % 2 == 0 ? this.bia() : this.getBackground();
    }

    private Color bia() {
        return hAU;
    }

    @Override
    public Component prepareRenderer(TableCellRenderer tableCellRenderer, int n2, int n3) {
        Component component = super.prepareRenderer(tableCellRenderer, n2, n3);
        boolean bl2 = this.hasFocus();
        boolean bl3 = this.isCellSelected(n2, n3);
        if (bl3) {
            component.setBackground(UIManager.getColor("Table.selectionBackground"));
            component.setForeground(UIManager.getColor("Table.selectionForeground"));
        } else {
            component.setBackground(this.wX(n2));
            component.setForeground(UIManager.getColor("Table.foreground"));
        }
        if (component instanceof JComponent) {
            JComponent jComponent = (JComponent)component;
            if (!this.getCellSelectionEnabled() && !this.isEditing()) {
                jComponent.setBorder(null);
            }
            this.a(jComponent, n2, n3);
        }
        return component;
    }

    private void a(JComponent jComponent, boolean bl2, boolean bl3) {
        Border border = bl2 ? BorderFactory.createMatteBorder(0, 0, 1, 0, bl3 ? hAN : hAO) : BorderFactory.createEmptyBorder(0, 0, 1, 0);
        if (this.getShowVerticalLines()) {
            Color color = bl3 ? (bl2 ? hAR : hAQ) : (bl2 ? hAT : hAS);
            MatteBorder matteBorder = BorderFactory.createMatteBorder(0, 0, 0, 1, color);
            border = BorderFactory.createCompoundBorder(border, matteBorder);
        }
        jComponent.setBorder(border);
    }

    private void a(JComponent jComponent, int n2, int n3) {
        String string = null;
        if (jComponent.getPreferredSize().width > this.getCellRect((int)n2, (int)n3, (boolean)false).width) {
            string = this.getValueAt(n2, n3).toString();
        }
        jComponent.setToolTipText(string);
    }

    @Override
    public Point getToolTipLocation(MouseEvent mouseEvent) {
        if (this.getToolTipText(mouseEvent) == null) {
            return null;
        }
        int n2 = this.rowAtPoint(mouseEvent.getPoint());
        int n3 = this.columnAtPoint(mouseEvent.getPoint());
        if (n2 == -1 || n3 == -1) {
            return null;
        }
        return this.getCellRect(n2, n3, false).getLocation();
    }

    @Override
    protected void configureEnclosingScrollPane() {
        super.configureEnclosingScrollPane();
    }
}

