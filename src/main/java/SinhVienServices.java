import java.util.ArrayList;
import java.util.List;

public class SinhVienServices {
    private List<SinhVien> listSV =  new ArrayList<>();

    private void validate(SinhVien sv){
        if(sv == null){
            throw new IllegalArgumentException("Sinh Vien khong duoc bo trong");
        }
        if(sv.getMaSV() == null || sv.getMaSV().trim().isEmpty()){
            throw new IllegalArgumentException("Ma Sinh Vien khong duoc bo trong");
        }
        if(sv.getTenSV() == null || sv.getTenSV().trim().isEmpty()){
            throw new IllegalArgumentException("Ten Sinh Vien khong duoc bo trong");
        }
        if(sv.getTuoi() <= 0){
            throw new IllegalArgumentException("Tuoi duoc bo trong");
        }
        if(sv.getDiemTrungBinh() < 0.0f || sv.getDiemTrungBinh() > 10.0f){
            throw new IllegalArgumentException("Diem Trung binh tu 0.0 -> 10.0");
        }
        if (sv.getKyHoc() <= 0) {
            throw new IllegalArgumentException("KyHoc duoc bo trong");
        }
        if(sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Chuyen Nganh duoc bo trong");
        }
    }
        public boolean addSinhVien(SinhVien sv){
        validate(sv);
        listSV.add(sv);
        return true;
        }
        public boolean updateSinhVien(SinhVien sv){
        validate(sv);
        for(SinhVien sv1 : listSV){
            if(sv1.getMaSV().equals(sv.getMaSV())){
                sv1.setTenSV(sv1.getTenSV());
                sv1.setTuoi(sv1.getTuoi());
                sv1.setDiemTrungBinh(sv1.getDiemTrungBinh());
                sv1.setKyHoc(sv1.getKyHoc());
                sv1.setKyHoc(sv1.getKyHoc());
                return true;
            }
        }
        throw new IllegalArgumentException("Khong tim thay ma sv de sua");
        }
}
