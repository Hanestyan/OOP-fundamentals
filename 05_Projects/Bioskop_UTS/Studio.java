public class Studio{
    private int nomorStudio;
    private int kapasitas;

    public Studio(int nomor, int kapasitas){
        this.nomorStudio = nomor;
        this.kapasitas = kapasitas;
    }

    public int getNomor(){
        return nomorStudio;
    }

    public int getKapasitas(){
        return kapasitas;
    }
}