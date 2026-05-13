package com.billing.demo.system.Service;


import com.billing.demo.system.Repository.BillItemRepository;
import com.billing.demo.system.model.BillItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillItemService {
    @Autowired
    private BillItemRepository repo;

    public void saveItem(BillItem item){
        repo.save(item);
    }
    public List<BillItem>getAllItems(){
        return repo.findAll();
    }

}
