package com.system;

import java.util.List;
public interface ChallanService {
    List <Challanfield> getAllChallanInformation();
    void saveChallanData(Challanfield challan_save);
    Challanfield getChallanDataById(long id);
    void deleteChallanDataById(long id);
}
@Service
public class ChallanService {
    // ... @Autowired ChallanRepository

    public List<Challan> getChallansByVehicleNumber(String vehicleNumber) {
        return challanRepository.findByVehicleNumberIgnoreCase(vehicleNumber);
    }

    public Challan getChallanById(Long id) {
        return challanRepository.findById(id).orElse(null);
    }

    public void updatePaymentStatus(Long id) {
        Challan challan = getChallanById(id);
        if (challan != null) {
            challan.setPaymentStatus("PAID");
            challanRepository.save(challan);
        }
    }
}