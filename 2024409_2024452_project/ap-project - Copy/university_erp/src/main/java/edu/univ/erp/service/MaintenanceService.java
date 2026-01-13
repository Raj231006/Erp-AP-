package edu.univ.erp.service;

import edu.univ.erp.data.SettingsDAO;

public class MaintenanceService {

    private final SettingsDAO dao = new SettingsDAO();

    public boolean isMaintenanceOn() {
        return dao.isMaintenanceOn();
    }

    public boolean setMaintenanceMode(boolean on) {
        return dao.setMaintenance(on);
    }
}
