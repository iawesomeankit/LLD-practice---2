package services;

import java.util.ArrayList;
import java.util.List;
import models.ExpenseGroup;
import models.User;

public class GroupService {
    private List<ExpenseGroup> groups = new ArrayList<>();

    public ExpenseGroup createGroup(String groupName, User owner, List<User> members) {
        ExpenseGroup group = new ExpenseGroup(groupName, owner, new ArrayList<>(members));
        groups.add(group);
        return group;
    }

    public void addMember(ExpenseGroup group, User user) {
        if (!group.getMembers().contains(user)) {
            group.addMembers(user);
        }
    }

    public void removeMember(ExpenseGroup group, User user) {
        group.removeMembers(user);
    }

    public List<ExpenseGroup> getAllGroups() {
        return groups;
    }
}
