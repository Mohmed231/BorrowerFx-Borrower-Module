/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BorrworFx;
import java.util.ArrayList;
import java.util.List;


/**
 *
 * @author Ueser
 */
class Borrower {
        private String name;
    private String matricNumber;
    private List<BorrowingRequest> requests;

    public Borrower(String name, String matricNumber) {
        this.name = name;
        this.matricNumber = matricNumber;
        this.requests = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getMatricNumber() {
        return matricNumber;
    }

    public BorrowingRequest makeRequest(Equipment item) {
        if (item == null || !item.isAvailable()) {
            return null;
        }
        BorrowingRequest request = new BorrowingRequest(this, item);
        requests.add(request);
        return request;
    }

    public boolean cancelRequest(BorrowingRequest request) {
        if (request != null && requests.contains(request)) {
            return request.cancel();
        }
        return false;
    }

    public List<BorrowingRequest> getRequests() {
        return requests;
    }

}
