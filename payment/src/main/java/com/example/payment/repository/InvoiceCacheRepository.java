package com.example.payment.repository;

import com.example.payment.cache.InvoiceCache;
import com.example.payment.model.Invoice;
import com.example.payment.util.ApiResponse;
import org.springframework.data.repository.CrudRepository;

public interface InvoiceCacheRepository
        extends CrudRepository<InvoiceCache, Long> {

}
