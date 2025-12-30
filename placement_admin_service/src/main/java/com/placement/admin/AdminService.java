
package com.placement.admin;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class AdminService {

    private final AdminRepository repository;

    public AdminService(AdminRepository repository) {
        this.repository = repository;
    }

    public Admin addAdmin(Admin admin) {
        return repository.save(admin);
    }

    public List<Admin> getAllAdmins() {
        return repository.findAll();
    }

    public Admin getAdminById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteAdmin(Long id) {
        repository.deleteById(id);
    }
}
