package model;

public class SopirModel {
    private int id;
    private String nama;
    private String noSim;
    private String noHp;

    public SopirModel(int id, String nama, String noSim, String noHp) {
        this.id = id;
        this.nama = nama;
        this.noSim = noSim;
        this.noHp = noHp;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getNoSim() {
        return noSim;
    }

    public String getNoHp() {
        return noHp;
    }
}