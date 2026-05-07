package crud;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    // This list acts as our temporary database
    List<Student> students = new ArrayList<>();

    // TAB 1: The Main Menu (Landing Page)
    @GetMapping("/")
    public String menu() {
        return "menu";
    }

    // TAB 2: The Add Student Form
    @GetMapping("/add-page")
    public String addPage() {
        return "add_student";
    }

    // ACTION: Add logic -> Then jump to View Tab
    @GetMapping("/add")
    public String add(@RequestParam int adno, @RequestParam String name, @RequestParam String address) {
        students.add(new Student(adno, name, address));
        return "redirect:/view-all"; 
    }

    // TAB 3: The View/Delete/Update List
    @GetMapping("/view-all")
    public String viewAll(Model model) {
        model.addAttribute("students", students);
        return "view_students";
    }

    // TAB 4: The Update Form (Pre-filled)
    @GetMapping("/update-page")
    public String updatePage(@RequestParam int adno, Model model) {
        Student student = students.stream()
                .filter(s -> s.getAdno() == adno)
                .findFirst()
                .orElse(null);
        model.addAttribute("student", student);
        return "update_student";
    }

    // ACTION: Update logic -> Then jump back to View Tab
    @GetMapping("/update")
    public String update(@RequestParam int adno, @RequestParam String name, @RequestParam String address) {
        for (Student s : students) {
            if (s.getAdno() == adno) {
                s.setName(name);
                s.setAddress(address);
                break;
            }
        }
        return "redirect:/view-all";
    }

    // ACTION: Delete logic -> Then refresh View Tab
    @GetMapping("/delete")
    public String delete(@RequestParam int adno) {
        students.removeIf(s -> s.getAdno() == adno);
        return "redirect:/view-all";
    }
}