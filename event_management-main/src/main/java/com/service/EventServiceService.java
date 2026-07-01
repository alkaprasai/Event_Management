package com.service;

import com.dao.ServiceDAO;
import com.model.ServiceModel;
import java.util.List;
//
public class EventServiceService {

    private final ServiceDAO serviceDAO = new ServiceDAO();

    public List<ServiceModel> getAllServices() {
        return serviceDAO.getAllServices();
    }

    public ServiceModel findById(int serviceId) {
        return serviceDAO.findById(serviceId);
    }

    public void save(ServiceModel service) {
        if (service.getServiceId() > 0) {
            serviceDAO.update(service);
        } else {
            serviceDAO.insert(service);
        }
    }

    public void deleteService(int serviceId) {
        serviceDAO.delete(serviceId);
    }

    public List<ServiceModel> searchServices(String keyword) {
        return serviceDAO.searchServices(keyword);
    }
}