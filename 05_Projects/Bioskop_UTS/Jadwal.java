public class Jadwal{
    private String jamTayang;
    private Film film;
    private Studio studio;

    public Jadwal(String jam, Film film, Studio studio){
        this.jamTayang = jam;
        this.film = film;
        this.studio = studio;
    }

    public String getInfoJadwal(){
        return "Jadwal: " + jamTayang + ", Film: " + film.getJudul() + ", Studio: " + studio.getNomor();
    }
}