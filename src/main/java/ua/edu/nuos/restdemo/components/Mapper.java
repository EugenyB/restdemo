package ua.edu.nuos.restdemo.components;

import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.ApplicationScope;
import ua.edu.nuos.restdemo.dto.GroupDto;
import ua.edu.nuos.restdemo.model.Group;

@Component
@ApplicationScope
public class Mapper {
    public GroupDto toGroupDto(Group g) {
        return new GroupDto(g.getId(), g.getName(), g.getMajor());
    }

    public Group fromGroupDto(GroupDto g) {
        Group group = new Group(g.getName(), g.getMajor());
        group.setId(g.getId());
        return group;
    }
}
