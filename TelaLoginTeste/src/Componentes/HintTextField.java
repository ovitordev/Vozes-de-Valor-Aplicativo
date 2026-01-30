/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Componentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JTextField;

public class HintTextField extends JTextField {

    public Font gainFont = new Font("Segoe UI", Font.PLAIN, 12);
    public Font hintFont = new Font("Segoe UI", Font.ITALIC, 12);
    public Color gainColor = new Color(0, 0, 0);
    public Color hintColor = new Color(140, 140, 140);
    public String Hint;
    
    public Font getHintFont() {
        return hintFont;
    }

    public Font getGainFont() {
        return gainFont;
    }

    public void setGainFont(Font gainFont) {
        this.gainFont = gainFont;
    }

    public Color getGainColor() {
        return gainColor;
    }

    public void setGainColor(Color gainColor) {
        this.gainColor = gainColor;
    }

    public Color getHintColor() {
        return hintColor;
    }

    public void setHintColor(Color hintColor) {
        this.hintColor = hintColor;
    }

    public void setHintFont(Font hintFont) {
        this.hintFont = hintFont;
    }
    
    public String getHint() {
        return Hint;
    }

    public void setHint(String Hint) {
        this.Hint = Hint;
    }

    public final void Reset() {
        setText(Hint);
        setFont(hintFont);
        setForeground(hintColor);
    }

    public HintTextField() {
        super();
        
        Reset();

        this.addFocusListener(new FocusAdapter() {

            @Override
            public void focusGained(FocusEvent e) {
                if (getText().equals(Hint)) {
                    setText("");
                    setFont(gainFont);
                    setForeground(gainColor);
                } else {
                    setText(getText());
                    setFont(gainFont);
                    setForeground(gainColor);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (getText().equals(Hint) || getText().length() == 0) {
                    Reset();
                } else {
                    setText(getText());
                    setFont(gainFont);
                    setForeground(gainColor);
                }
            }
        });
    }
}
