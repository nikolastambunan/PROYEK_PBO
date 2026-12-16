package aspirasi;

import aspirasi.controller.AspirasiController;
import aspirasi.controller.AspirasiController.ModePeran;
import aspirasi.dao.AspirasiDaoJdbc;
import aspirasi.model.AspirasiDao;
import aspirasi.model.AspirasiService;
import aspirasi.view.AspirasiView;
import aspirasi.view.ViewKonsol;

public class MainMahasiswa {
    public static void main(String[] args) {
        AspirasiDao dao = new AspirasiDaoJdbc();
        AspirasiService service = new AspirasiService(dao);
        AspirasiView view = new ViewKonsol(System.in, System.out);

        new AspirasiController(service, view, ModePeran.MAHASISWA).jalankan();
    }
}
