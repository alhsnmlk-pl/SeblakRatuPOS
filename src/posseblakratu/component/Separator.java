/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package posseblakratu.component;
import javax.swing.*;
import java.awt.*;
/**
 *
 * @author Al
 */


public class Separator extends JSeparator {

    public Separator() {
        super();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setColor(new Color(200, 200, 200));

        float[] dash = {5f, 5f}; // panjang garis, jarak kosong
        g2.setStroke(new BasicStroke(
                1,
                BasicStroke.CAP_BUTT,
                BasicStroke.JOIN_MITER,
                10,
                dash,
                0
        ));

        int y = getHeight() / 2;

        g2.drawLine(
                0,
                y,
                getWidth(),
                y
        );

        g2.dispose();
    }
}
