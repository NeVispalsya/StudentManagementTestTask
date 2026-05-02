package com.stt.studenttesttask.service;

import com.stt.studenttesttask.entity.Group;
import com.stt.studenttesttask.repository.GroupRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GroupService {
    private final GroupRepository groupRepository;

    public GroupService(GroupRepository groupRepository) {
        this.groupRepository = groupRepository;
    }

    public Long createGroup(String name,String nameFaculty){
        Group group = new Group();
        group.setName(name);
        group.setNameFaculty(nameFaculty);
        return groupRepository.save(group).getId();
    }

    public void deleteGroup(Long id){
        groupRepository.deleteById(id);
    }

    public Long updateGroup(Long id,String name,String nameFaculty){
        Group group = groupRepository.findById(id).orElseThrow();
        group.setName(name);
        group.setNameFaculty(nameFaculty);
        return groupRepository.save(group).getId();
    }

    public List<Group> getAllGroup(){
        return groupRepository.findAll();
    }

    public Group findGroupById(Long id){
        return groupRepository.findById(id).orElseThrow();
    }
}
