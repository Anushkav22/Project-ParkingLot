package org.parkinglot.DTO;

import org.parkinglot.models.VehicleType;

public class IssueTicketRequestDto {
    private String vehicleNumber;
    private String ownerName;
    private VehicleType vehicleType;
    private long gateID;
    private long operatorID;

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public long getGateID() {
        return gateID;
    }

    public void setGateID(long gateID) {
        this.gateID = gateID;
    }

    public long getOperatorID() {
        return operatorID;
    }

    public void setOperatorID(long operatorID) {
        this.operatorID = operatorID;
    }
}
