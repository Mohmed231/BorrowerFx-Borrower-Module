/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BorrworFx;

/**
 *
 * @author Ueser
 */
class BorrowingRequest {

   private Borrower borrower;
    private Equipment equipment;
    private String status;

    public BorrowingRequest(Borrower borrower, Equipment equipment) {
        this.borrower = borrower;
        this.equipment = equipment;
        this.status = "PENDING";
    }

    public Borrower getBorrower() {
        return borrower;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public String getStatus() {
        return status;
    }

    public boolean cancel() {
        if ("PENDING".equals(this.status)) {
            this.status = "CANCELLED";
            this.equipment.setAvailable(true);
            return true;
        }
        return false;
    }

    public void approve() {
        this.status = "APPROVED";
        this.equipment.setAvailable(false);
    }

    public void reject() {
        this.status = "REJECTED";
        this.equipment.setAvailable(true);
    }
}



