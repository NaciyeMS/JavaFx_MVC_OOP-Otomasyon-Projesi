package util;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableView;
import model.Kitap;
import config.DatabaseConnection;

public class TableUtil {
	
	public static void tabloGuncelle(TableView<Kitap> tablo) {
    ObservableList<Kitap> kitapListesi = FXCollections.observableArrayList();
//collection
    Connection conn = DatabaseConnection.getConnection();
    String query = "SELECT * FROM kitaplar";
    // Kitaplar tablosu

    try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(query)) {

        while (rs.next()) {
            // Kitap nesnesini oluşturuyoruz
            Kitap kitap = new Kitap(
                    rs.getInt("kitapId"),
                    rs.getString("kitapAd"),
                    rs.getString("yazar"),
                    rs.getString("isbn"),
                    rs.getInt("yil"),
                    rs.getString("resim")
                    
            );
            System.out.println("Kitap adı: " + rs.getString("kitapAd"));
            kitapListesi.add(kitap);
        }

        // Debug: kaç kayıt geldi
        System.out.println("Veritabanından gelen kitap sayısı: " + kitapListesi.size());

    } catch (SQLException e) {
        e.printStackTrace();
    }

    // TableView'e veriyi set et
    tablo.setItems(kitapListesi);
    
    }

}
