package vn.edu.eaut.lab8.bean;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import vn.edu.eaut.lab8.model.SinhVien;
import vn.edu.eaut.lab8.repository.SinhVienRepository;

import java.io.Serializable;
import java.util.List;

@Named("sinhVienBean")
@SessionScoped
public class SinhVienBean implements Serializable {

    private SinhVien sinhVien = new SinhVien();
    private final SinhVienRepository repository = new SinhVienRepository();
    private String keyword = "";

    public String save() {
        if (sinhVien.getId() == 0) {
            repository.add(sinhVien);
            addMessage("Thành công", "Đã thêm sinh viên");
        } else {
            repository.update(sinhVien);
            addMessage("Thành công", "Đã cập nhật sinh viên");
        }

        sinhVien = new SinhVien();
        return "sinhvien-list?faces-redirect=true";
    }

    public String edit(int id) {
        SinhVien sv = repository.findById(id);
        if (sv != null) {
            sinhVien = new SinhVien(
                    sv.getId(),
                    sv.getMaSinhVien(),
                    sv.getHoTen(),
                    sv.getEmail(),
                    sv.getLop()
            );
        }
        return "sinhvien-form?faces-redirect=true";
    }

    public void delete(int id) {
        repository.delete(id);
        addMessage("Thành công", "Đã xóa sinh viên");
    }

    private void addMessage(String summary, String detail) {
        FacesContext.getCurrentInstance().addMessage(
                null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, summary, detail)
        );
    }

    public List<SinhVien> getDsSinhVien() {
        return repository.search(keyword);
    }

    public SinhVien getSinhVien() { return sinhVien; }
    public void setSinhVien(SinhVien sinhVien) { this.sinhVien = sinhVien; }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
}
