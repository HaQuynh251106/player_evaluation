package com.example.player_evaluation.controller;

import com.example.player_evaluation.entity.Indexer;
import com.example.player_evaluation.entity.Player;
import com.example.player_evaluation.entity.PlayerIndex;
import com.example.player_evaluation.repository.IndexerRepository;
import com.example.player_evaluation.repository.PlayerIndexRepository;
import com.example.player_evaluation.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PlayerController {

    @Autowired private PlayerRepository playerRepo;
    @Autowired private IndexerRepository indexerRepo;
    @Autowired private PlayerIndexRepository piRepo;

    // Câu 3: Đọc và hiển thị toàn bộ
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("indexers", indexerRepo.findAll());
        model.addAttribute("playerDetails", piRepo.getAllPlayerDetails());
        return "index";
    }

    // Câu 2 & Câu 6: Validate, Connect DB và Insert
    @PostMapping("/add")
    public String addPlayer(@RequestParam String name, @RequestParam String age,
                            @RequestParam Integer indexId, @RequestParam Float value,
                            RedirectAttributes ra) {

        Indexer idx = indexerRepo.findById(indexId).orElse(null);
        if (idx == null) return "redirect:/";

        // Validate trước khi lưu
        if (idx.getValueMin() == null || idx.getValueMax() == null) {
            ra.addFlashAttribute("error", "Lỗi: Dữ liệu chỉ số trong DB chưa được cấu hình (NULL)!");
            return "redirect:/";
        }

        if (value < idx.getValueMin() || value > idx.getValueMax()) {
            ra.addFlashAttribute("error", "Giá trị phải từ " + idx.getValueMin() + " đến " + idx.getValueMax());
            return "redirect:/";
        }

        // Lưu bảng player trước
        Player p = new Player();
        p.setName(name);
        p.setFullName(name); // Tạm lấy giống name
        p.setAge(age);
        p.setIndexer(idx);
        playerRepo.save(p);

        // Lấy ID vừa tạo để lưu bảng player_index
        PlayerIndex pi = new PlayerIndex();
        pi.setPlayer(p);
        pi.setIndexer(idx);
        pi.setValue(value);
        piRepo.save(pi);

        ra.addFlashAttribute("success", "Thêm mới thành công!");
        return "redirect:/";
    }

    // Câu 5: Delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        PlayerIndex pi = piRepo.findById(id).orElse(null);
        if (pi != null) {
            Integer pId = pi.getPlayer().getPlayerId();
            // Xóa bảng con trước, bảng cha sau để tránh lỗi khóa ngoại
            piRepo.delete(pi);
            playerRepo.deleteById(pId);
            ra.addFlashAttribute("success", "Xóa thành công!");
        }
        return "redirect:/";
    }

    // 1. Hàm load dữ liệu cũ lên form
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        PlayerIndex pi = piRepo.findById(id).orElse(null);
        model.addAttribute("editItem", pi); // Gửi đối tượng đang sửa sang HTML
        model.addAttribute("indexers", indexerRepo.findAll());
        model.addAttribute("playerDetails", piRepo.getAllPlayerDetails());
        return "index";
    }

    // 2. Hàm xử lý lưu dữ liệu sau khi sửa
    @PostMapping("/update")
    public String updatePlayer(@RequestParam Integer id, // ID của player_index
                               @RequestParam String name, @RequestParam String age,
                               @RequestParam Integer indexId, @RequestParam Float value,
                               RedirectAttributes ra) {

        PlayerIndex pi = piRepo.findById(id).orElse(null);
        if (pi == null) return "redirect:/";

        Indexer idx = indexerRepo.findById(indexId).orElse(null);

        // Vẫn phải validate như lúc Add (Câu 6)
        if (value < idx.getValueMin() || value > idx.getValueMax()) {
            ra.addFlashAttribute("error", "Lỗi: Giá trị không hợp lệ cho " + idx.getName());
            return "redirect:/edit/" + id;
        }

        // Cập nhật bảng Player
        Player p = pi.getPlayer();
        p.setName(name);
        p.setAge(age);
        p.setIndexer(idx);
        playerRepo.save(p);

        // Cập nhật bảng PlayerIndex
        pi.setIndexer(idx);
        pi.setValue(value);
        piRepo.save(pi);

        ra.addFlashAttribute("success", "Cập nhật thành công!");
        return "redirect:/";
    }
}