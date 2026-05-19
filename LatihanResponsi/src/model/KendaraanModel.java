package model;

public class KendaraanModel {
    private int id;
    private String platNomor;
    private String jenis;
    private String merk;

    public KendaraanModel(int id, String platNomor, String jenis, String merk) {
        this.id = id;
        this.platNomor = platNomor;
        this.jenis = jenis;
        this.merk = merk;
    }

    public int getId() {
        return id;
    }

    public String getPlatNomor() {
        return platNomor;
    }

    public String getJenis() {
        return jenis;
    }

    public String getMerk() {
        return merk;
    }
}