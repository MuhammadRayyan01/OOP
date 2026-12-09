/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package frontend;

    import java.awt.Color;
    import java.util.Arrays;
    import javax.swing.UIManager;

/**
 *
 * @author rayyan
 */
public class DarkTheme {
     public static void apply() {
            Color bgDark     = new Color(30, 30, 30);      // latar utama (hitam abu)
            Color bgInput    = new Color(45, 45, 48);      // latar textfield & tabel
            Color bgDisabled = new Color(38, 38, 40);      // latar field non-aktif (ID)
            Color bgButton   = new Color(60, 60, 65);      // latar tombol
            Color bgHeader   = new Color(40, 40, 44);      // latar header tabel
            Color accent     = new Color(0, 122, 204);     // warna baris terpilih
            Color textLight  = new Color(230, 230, 230);   // warna teks utama
            Color textMuted  = new Color(160, 160, 160);   // warna teks non-aktif
            Color borderCol  = new Color(75, 75, 80);      // warna garis tabel

            // Panel, ScrollPane, & Dialog (JOptionPane)
            UIManager.put("Panel.background", bgDark);
            UIManager.put("Viewport.background", bgInput);
            UIManager.put("ScrollPane.background", bgDark);
            UIManager.put("OptionPane.background", bgDark);
            UIManager.put("OptionPane.messageForeground", textLight);

            // Label
            UIManager.put("Label.foreground", textLight);

            // TextField
            UIManager.put("TextField.background", bgInput);
            UIManager.put("TextField.foreground", textLight);
            UIManager.put("TextField.caretForeground", textLight);
            UIManager.put("TextField.inactiveBackground", bgDisabled);
            UIManager.put("TextField.inactiveForeground", textMuted);

            // Button
            UIManager.put("Button.background", bgButton);
            UIManager.put("Button.foreground", textLight);
            UIManager.put("Button.select", accent);
            UIManager.put("Button.focus", borderCol);
            UIManager.put("Button.gradient", Arrays.asList(0f, 0f, bgButton, bgButton, bgButton));

            // ComboBox & Dropdown (untuk FrmBuku)
            UIManager.put("ComboBox.background", bgInput);
            UIManager.put("ComboBox.foreground", textLight);
            UIManager.put("ComboBox.selectionBackground", accent);
            UIManager.put("ComboBox.selectionForeground", Color.WHITE);
            UIManager.put("List.background", bgInput);
            UIManager.put("List.foreground", textLight);
            UIManager.put("List.selectionBackground", accent);
            UIManager.put("List.selectionForeground", Color.WHITE);

            // Table & Header
            UIManager.put("Table.background", bgInput);
            UIManager.put("Table.foreground", textLight);
            UIManager.put("Table.gridColor", borderCol);
            UIManager.put("Table.selectionBackground", accent);
            UIManager.put("Table.selectionForeground", Color.WHITE);
            UIManager.put("TableHeader.background", bgHeader);
            UIManager.put("TableHeader.foreground", textLight);
        }
    }


