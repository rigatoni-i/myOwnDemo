package com.mydemo.myOwnDemo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class WebContoller {

    private TaskRepo taskRepo;

    public WebContoller(TaskRepo taskRepo) {
        this.taskRepo = taskRepo;
    }

//    home page: show all tasks
    @GetMapping("/")
    public String home(Model model) {
        List<Task> tasks = taskRepo.findAll();
        model.addAttribute("tasks", tasks);
        model.addAttribute("newTask", new Task());
        return "home"; // corresponds to home.html
    }

//    handle new task submission
    @PostMapping("/add")
    public String addTask(@ModelAttribute("newTask") Task task) {
        taskRepo.save(task);
        return "redirect:/";
    }

//    --------------------------------------
// ✅ Optional: delete task (matches the delete link in HTML)
@GetMapping("/delete/{id}")
public String deleteTask(@PathVariable("id") int id) {
    taskRepo.deleteById(id);
    return "redirect:/";
}

    // ✅ Optional: complete task (if you want a button for that later)
    @PostMapping("/completeTask")
    public String completeTask(@RequestParam("id") int id) {
        Task task = taskRepo.findById(id).orElse(null);
        if (task != null) {
            task.setDone("yes"); // or task.setDone(true) if boolean
            taskRepo.save(task);
        }
        return "redirect:/";
    }
    // --------------------------------------

    public String itWorks() {
        return "WebController is working!";
    }

}
