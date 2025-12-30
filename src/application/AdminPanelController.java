package application;

import java.io.File;
import java.net.URL;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;

import dao.KitapDao;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.*;
import javafx.scene.input.MouseEvent;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import model.Kitap;
import util.TableUtil;

public class AdminPanelController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button buton_ekle;

    @FXML
    private Button buton_guncelle;

    @FXML
    private Button buton_resimac;

    @FXML
    private Button buton_sil;

    @FXML
    private TableColumn<Kitap, String> clm_ad;

    @FXML
    private TableColumn<Kitap, Integer> clm_id;

    @FXML
    private TableColumn<Kitap, String> clm_isbn;

    @FXML
    private TableColumn<Kitap, String> clm_resim;

    @FXML
    private TableColumn<Kitap, String> clm_yazar;

    @FXML
    private TableColumn<Kitap, Integer> clm_yil;

    @FXML
    private ImageView img_resim;

    @FXML
    private TableView<Kitap> tablo;

    @FXML
    private TextField tf_isbn;

    @FXML
    private TextField tf_kitapad;

    @FXML
    private TextField tf_yazar;

    @FXML
    private TextField tf_yil;

    @FXML
    void buton_ekle_click(ActionEvent event) {
    	String kitapAdi = tf_kitapad.getText().trim();
        String yazar = tf_yazar.getText().trim();
        String isbn = tf_isbn.getText().trim();
        String yilStr = tf_yil.getText().trim();
        
        if (kitapAdi.isEmpty() || yazar.isEmpty() || isbn.isEmpty() || yilStr.isEmpty() || img_resim.getImage() == null) {
            JOptionPane.showMessageDialog(null, "Lütfen tüm alanları ve resmi doldurun!", "Uyarı", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int yil;
        try {
            yil = Integer.parseInt(yilStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Yıl sadece rakam olmalı!", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Resmi klasöre kaydet
        String dosyaAdi = isbn + ".png"; // örnek olarak ISBN ile kaydediyoruz
        String kaydedilenResimAdi = util.ResimUtil.kaydet(img_resim.getImage(), dosyaAdi);
        if (kaydedilenResimAdi == null) {
            JOptionPane.showMessageDialog(null, "Resim kaydedilemedi!", "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Kitap nesnesi oluştur
        model.Kitap kitap = new model.Kitap(kitapAdi, yazar, isbn, yil, kaydedilenResimAdi);

        // DAO ile veritabanına ekle
        //CRUD  Create create read update delete
        KitapDao dao = new KitapDao();
        boolean eklemeBasarili = dao.kitapEkle(kitap);
        if (eklemeBasarili) {
            JOptionPane.showMessageDialog(null, "Kitap başarıyla eklendi!");
           // tabloVeriYukle(); // tabloyu güncelleyen metod
            TableUtil.tabloGuncelle(tablo);
            tf_kitapad.clear();
            tf_yazar.clear();
            tf_isbn.clear();
            tf_yil.clear();
            img_resim.setImage(null);
        } else {
            JOptionPane.showMessageDialog(null, "Kitap eklenemedi!", "Hata", JOptionPane.ERROR_MESSAGE);
        }
    }

    @FXML
    void buton_guncelle_click(ActionEvent event) {

        Kitap seciliKitap = tablo.getSelectionModel().getSelectedItem();

        if (seciliKitap == null) {
            JOptionPane.showMessageDialog(null,
                    "Lütfen güncellenecek kitabı seçiniz!",
                    "Uyarı",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        String kitapAdi = tf_kitapad.getText().trim();
        String yazar = tf_yazar.getText().trim();
        String isbn = tf_isbn.getText().trim();
        String yilStr = tf_yil.getText().trim();

        if (kitapAdi.isEmpty() || yazar.isEmpty() || isbn.isEmpty() || yilStr.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "Lütfen tüm alanları doldurun!",
                    "Uyarı",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int yil;
        try {
            yil = Integer.parseInt(yilStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Yıl sadece rakam olmalıdır!",
                    "Hata",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 📌 Resim kontrolü
        String resimAdi = seciliKitap.getResim(); // varsayılan

        if (img_resim.getImage() != null) {
            resimAdi = util.ResimUtil.kaydet(img_resim.getImage(), isbn + ".png");
        }

        // 📌 Güncellenecek kitap
        Kitap guncelKitap = new Kitap(
                seciliKitap.getKitapId(), // ID çok önemli
                kitapAdi,
                yazar,
                isbn,
                yil,
                resimAdi
        );

        KitapDao kitapDao = new KitapDao();
        boolean guncellendi = kitapDao.kitapGuncelle(guncelKitap);

        if (guncellendi) {
            JOptionPane.showMessageDialog(null, "Kitap başarıyla güncellendi");
            TableUtil.tabloGuncelle(tablo);
            formTemizle();
        } else {
            JOptionPane.showMessageDialog(null,
                    "Kitap güncellenemedi!",
                    "Hata",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
String filePath="";
    @FXML
    void buton_resimac_click(ActionEvent event) {
    	// FileChooser oluşturuluyor
        FileChooser fileChooser = new FileChooser();
        
        // Yalnızca resim dosyalarına izin ver
        FileChooser.ExtensionFilter imageFilter = new FileChooser.ExtensionFilter("Resim Dosyaları", "*.jpg", "*.png", "*.gif", "*.bmp");
        fileChooser.getExtensionFilters().add(imageFilter);
        
        // Dosya seçme penceresini aç
        Stage stage = (Stage) buton_resimac.getScene().getWindow();
        File file = fileChooser.showOpenDialog(stage);

        // Eğer dosya seçildiyse
        if (file != null) {
            try {
                // Seçilen dosyadan bir Image nesnesi oluşturuluyor
            	Image image = new Image(file.toURI().toString());
            	
                // Seçilen dosyanın yolunu tutalım
                 filePath = file.getAbsolutePath();
                
                // resim ImageView'ine resmi yüklüyoruz
                if (img_resim != null) {
                    img_resim.setImage(image);  // ImageView içinde görüntüle
                } else {
                    System.out.println("Resim ImageView öğesi null!");
                }

               
            } catch (Exception e) {
                e.printStackTrace();
                // Hata durumunda bir mesaj gösterilebilir
            }
        }
    }

    @FXML
    void buton_sil_click(ActionEvent event) {
    	
    	    Kitap seciliKitap = tablo.getSelectionModel().getSelectedItem();

    	    if (seciliKitap == null) {
    	        JOptionPane.showMessageDialog(null,
    	                "Lütfen silinecek kitabı seçiniz!",
    	                "Uyarı",
    	                JOptionPane.WARNING_MESSAGE);
    	        return;
    	    }

    	    int cevap = JOptionPane.showConfirmDialog(
    	            null,
    	            "Seçilen kitap silinsin mi?",
    	            "Onay",
    	            JOptionPane.YES_NO_OPTION
    	    );

    	    if (cevap != JOptionPane.YES_OPTION) {
    	        return;
    	    }

    	    KitapDao kitapDao = new KitapDao();
    	    boolean silindi = kitapDao.kitapSil(seciliKitap.getKitapId());

    	    if (silindi) {
    	        JOptionPane.showMessageDialog(null, "Kitap başarıyla silindi");
    	        TableUtil.tabloGuncelle(tablo);
    	        formTemizle();
    	    } else {
    	        JOptionPane.showMessageDialog(null,
    	                "Kitap silinemedi!",
    	                "Hata",
    	                JOptionPane.ERROR_MESSAGE);
    	    }
    	

    }
    public int tiklananId;//global
    @FXML
    void tablo_clicked(MouseEvent event) {
    	  Kitap tiklananKitap = tablo.getSelectionModel().getSelectedItem();
    	  tiklananId = tiklananKitap.getKitapId();
    	    tf_kitapad.setText(tiklananKitap.getKitapAd());
    	    tf_yazar.setText(tiklananKitap.getYazar());
    	    tf_isbn.setText(tiklananKitap.getIsbn());
    	    tf_yil.setText(String.valueOf(tiklananKitap.getYil()));
    	    String filePath = "file:///" + "C:\\Users\\nmacit\\eclipse-workspace\\Kutuphane\\src\\kitapresimleri\\" + tiklananKitap.getResim();
        	Image image = new Image(filePath);
        	img_resim.setImage(image);
    }

    @FXML
    void initialize() {
    	clm_id.setCellValueFactory(new PropertyValueFactory<>("kitapId"));
    	clm_ad.setCellValueFactory(new PropertyValueFactory<>("kitapAd"));
    	clm_yazar.setCellValueFactory(new PropertyValueFactory<>("yazar"));
    	clm_isbn.setCellValueFactory(new PropertyValueFactory<>("isbn"));
    	clm_yil.setCellValueFactory(new PropertyValueFactory<>("yil"));
    	clm_resim.setCellValueFactory(new PropertyValueFactory<>("resim"));
    	TableUtil.tabloGuncelle(tablo);
        assert buton_ekle != null : "fx:id=\"buton_ekle\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert buton_guncelle != null : "fx:id=\"buton_guncelle\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert buton_resimac != null : "fx:id=\"buton_resimac\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert buton_sil != null : "fx:id=\"buton_sil\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert clm_ad != null : "fx:id=\"clm_ad\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert clm_id != null : "fx:id=\"clm_id\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert clm_isbn != null : "fx:id=\"clm_isbn\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert clm_resim != null : "fx:id=\"clm_resim\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert clm_yazar != null : "fx:id=\"clm_yazar\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert clm_yil != null : "fx:id=\"clm_yil\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert img_resim != null : "fx:id=\"img_resim\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert tablo != null : "fx:id=\"tablo\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert tf_isbn != null : "fx:id=\"tf_isbn\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert tf_kitapad != null : "fx:id=\"tf_kitapad\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert tf_yazar != null : "fx:id=\"tf_yazar\" was not injected: check your FXML file 'AdminPanel.fxml'.";
        assert tf_yil != null : "fx:id=\"tf_yil\" was not injected: check your FXML file 'AdminPanel.fxml'.";

    }
    private void formTemizle() {
        tf_kitapad.clear();
        tf_yazar.clear();
        tf_isbn.clear();
        tf_yil.clear();
        img_resim.setImage(null);
    }
}
