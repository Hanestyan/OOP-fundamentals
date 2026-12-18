public class MotorListrik extends UnitKendaraan(){
    private int kapasitasBaterai;
    @Override
    public MotorListrik(String kode, double tarif, int kapasitas){
        super(kode, tarif);
        this.kapasitasBaterai = kapasitas;
    }
}
