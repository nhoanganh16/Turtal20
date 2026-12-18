public class KiemDaDoTuoiHopLe {
    public boolean kiemTraTuoiHL(int tuoi){
        if(tuoi < 18 || tuoi > 60){
            throw new IllegalArgumentException("Do tuoi hop le tu 18 -> 60");
        }
        return true;
    }
}
