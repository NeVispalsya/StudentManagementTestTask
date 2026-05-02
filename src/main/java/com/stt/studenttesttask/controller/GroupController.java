package com.stt.studenttesttask.controller;

import com.stt.studenttesttask.service.GroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/group")
@RequiredArgsConstructor
public class GroupController {
    private final GroupService groupService;
    @PostMapping("/create")
    public String createGroup(@RequestParam String name,
                              @RequestParam String nameFaculty) {
        groupService.createGroup(name, nameFaculty);
        return "redirect:/group/all";
    }
    @GetMapping("/create-page")
    public String showCreatePage() {
        return "create-group";
    }
    @GetMapping("/all")
    public String getAllGroups(Model model) {
        model.addAttribute("groups", groupService.getAllGroup());
        return "all-groups";
    }
    @PostMapping("/update")
    public String updateGroup(@RequestParam Long id,
                              @RequestParam String name,
                              @RequestParam String nameFaculty){
        groupService.updateGroup(id,name,nameFaculty);
        return "redirect:/group/all";
    }
    @PostMapping("/delete")
    public String deleteGroup(@RequestParam Long id){
        groupService.deleteGroup(id);
        return "redirect:/group/all";
    }
    @GetMapping("/edit-page")
    public String showEditPage(@RequestParam Long id, Model model) {
        model.addAttribute("group", groupService.findGroupById(id));
        return "edit-group";
    }
}
