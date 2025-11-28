package ua.edu.nuos.restdemo.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.nuos.restdemo.components.Mapper;
import ua.edu.nuos.restdemo.dto.GroupDto;
import ua.edu.nuos.restdemo.model.Group;
import ua.edu.nuos.restdemo.repository.GroupRepository;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final Mapper mapper;

    public List<Group> getAllGroups() {
        return groupRepository.findAll();
    }

    public void saveGroup(String name, String major) {
        groupRepository.save(new Group(name, major));
    }

    public void deleteGroupById(Integer id) {
        groupRepository.deleteById(id);
    }

    public GroupDto updateGroup(Integer id, String name, String major) {
        groupRepository.findById(id).ifPresent(group -> {
           group.setName(name);
           group.setMajor(major);
           groupRepository.save(group);
        });
        return mapper.toGroupDto(groupRepository.findById(id).orElse(new Group()));
    }

    public Optional<Group> findById(Integer id) {
        return groupRepository.findById(id);
    }

    public List<GroupDto> getAllGroupsDto() {
        return getAllGroups().stream().map(mapper::toGroupDto).toList();
    }

    public Group createFromDto(GroupDto group) {
        Group g = new Group(group.getName(), group.getMajor());
        return groupRepository.save(g);
    }
}
