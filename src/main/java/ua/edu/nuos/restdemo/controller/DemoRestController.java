package ua.edu.nuos.restdemo.controller;

import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ua.edu.nuos.restdemo.dto.GroupDto;
import ua.edu.nuos.restdemo.model.Group;
import ua.edu.nuos.restdemo.service.GroupService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/rest")
public class DemoRestController {
    private GroupService groupService;

    // Create - Add new group
    @PostMapping("/add")
    public Group createSubject(@RequestBody GroupDto group) {
        return groupService.createFromDto(group);
    }

    // Read - Get all groups
    @GetMapping("/groups")
    public ResponseEntity<@NonNull List<GroupDto>> getAllGroups() {
        List<GroupDto> groups = groupService.getAllGroupsDto();
        return new ResponseEntity<>(groups, HttpStatus.OK);
    }

    // Update - Edit existing group
    @PutMapping("/groups/update/{id}")
    public GroupDto updateGroup(@PathVariable Integer id, @RequestBody GroupDto group) {
        return groupService.updateGroup(id, group.getName(), group.getMajor());
    }

    // Delete - Remove group by ID
    @DeleteMapping("/groups/delete/{id}")
    public ResponseEntity<Void> deleteGroup(@PathVariable Integer id) {
        groupService.deleteGroupById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}


/*
json

 */