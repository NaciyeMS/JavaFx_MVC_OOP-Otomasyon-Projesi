package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import config.DatabaseConnection;
import model.Kitap;

public class KitapDao {

    // Kitap ekleme CRUD
    public boolean kitapEkle(Kitap kitap) {
        String sql = "INSERT INTO kitaplar (kitapAd, yazar, isbn, yil, resim) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kitap.getKitapAd());
            ps.setString(2, kitap.getYazar());
            ps.setString(3, kitap.getIsbn());
            ps.setInt(4, kitap.getYil());
            ps.setString(5, kitap.getResim());

            int sonuc = ps.executeUpdate();
            return sonuc > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Kitap silme
    public boolean kitapSil(int kitapId) {
    	String sql = "DELETE FROM kitaplar WHERE kitapId = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, kitapId);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Kitap güncelleme
    public boolean kitapGuncelle(Kitap kitap) {
    	String sql = "UPDATE kitaplar SET kitapAd=?, yazar=?, isbn=?, yil=?, resim=? WHERE kitapId=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kitap.getKitapAd());
            ps.setString(2, kitap.getYazar());
            ps.setString(3, kitap.getIsbn());
            ps.setInt(4, kitap.getYil());
            ps.setString(5, kitap.getResim());
            ps.setInt(6, kitap.getKitapId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
 // Listeleme
    public List<Kitap> kitaplariGetir() {
        List<Kitap> kitapListesi = new ArrayList<>();
        String sql = "SELECT * FROM kitaplar";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Kitap k = new Kitap(
                    rs.getInt("kitapId"),
                    rs.getString("kitapAd"),
                    rs.getString("yazar"),
                    rs.getString("isbn"),
                    rs.getInt("yil"),
                    rs.getString("resim")
                );
                kitapListesi.add(k);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return kitapListesi;
    }

}
