package model;

public class Kitap {

    private int kitapId;
    private String kitapAd;
    private String yazar;
    private String isbn;
    private int yil;
    private String resim;

    // Constructor
    public Kitap(int kitapId, String kitapAd, String yazar, String isbn, int yil, String resim) {
        this.kitapId = kitapId;
        this.kitapAd = kitapAd;
        this.yazar = yazar;
        this.isbn = isbn;
        this.yil = yil;
        this.resim = resim;
    }
    public Kitap( String kitapAd, String yazar, String isbn, int yil, String resim) {
      
        this.kitapAd = kitapAd;
        this.yazar = yazar;
        this.isbn = isbn;
        this.yil = yil;
        this.resim = resim;
    }

    // Getter ve Setter metodları
    // Getterlar
    public int getKitapId() { return kitapId; }
    public String getKitapAd() { return kitapAd; }
    public String getYazar() { return yazar; }
    public String getIsbn() { return isbn; }
    public int getYil() { return yil; }
    public String getResim() { return resim; }
    
    public void setKitapId(int kitapId) {
        this.kitapId = kitapId;
    }
    public void setKitapAd(String kitapAd) {
        this.kitapAd = kitapAd;
    }
    public void setYazar(String yazar) {
        this.yazar = yazar;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    

    public void setYil(int yil) {
        this.yil = yil;
    }

  
    public void setResim(String resim) {
        this.resim = resim;
    }
}
