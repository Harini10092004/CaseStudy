package services;

import entities.Admin;
import java.util.*;

public class AdminService {
    private List<Admin> admins = new ArrayList<>();

    public void addAdmin(Admin a) { admins.add(a); }
    public List<Admin> getAllAdmins() { return admins; }
}
