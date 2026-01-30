/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Componentes;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.JPasswordField;

public class HintPasswordField extends JPasswordField {

    public Font gainFont = new Font("Segoe UI", Font.PLAIN, 12);
    public Font hintFont = new Font("Segoe UI", Font.ITALIC, 12);
    public Color gainColor = new Color(0, 0, 0);
    public Color hintColor = new Color(140, 140, 140);
    public String Hint;
    public boolean EchoCharOn = true;

    public String getHint() {
        return Hint;
    }
    
    public void setHint(String Hint) {
        this.Hint = Hint;
    }

    public Font getGainFont() {
        return gainFont;
    }

    public void setGainFont(Font gainFont) {
        this.gainFont = gainFont;
    }

    public Font getHintFont() {
        return hintFont;
    }

    public void setHintFont(Font hintFont) {
        this.hintFont = hintFont;
    }
    
    public final void Reset() {
        setText(Hint);
        setFont(hintFont);
        setForeground(hintColor);
        setEchoChar((char) 0);
    }
    public void EchoCharOn(boolean EchoCharOn){
        if(EchoCharOn){
            setEchoChar('*');
        }else{
            setEchoChar((char) 0);
        }
    }
    public HintPasswordField() {
        super();
        Reset();
        this.addFocusListener(new FocusAdapter() {

            @Override
            public void focusGained(FocusEvent e) {
                if (new String(getPassword()).trim().equals(Hint)) {
                    setText("");
                    setFont(gainFont);
                    setForeground(gainColor);
                    EchoCharOn(EchoCharOn);   
                } else {
                    setText(new String(getPassword()).trim());
                    setFont(gainFont);
                    setForeground(gainColor);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (new String(getPassword()).trim().equals(Hint) || new String(getPassword()).trim().length() == 0) {
                    setText(Hint);
                    setFont(hintFont);
                    setForeground(hintColor);
                    setEchoChar((char) 0);
                } else {
                    setText(new String(getPassword()).trim());
                    setFont(gainFont);
                    setForeground(gainColor);
                }
            }
        });
    }
}
