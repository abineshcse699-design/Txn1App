package TxnApplication1.controller;
//package TxnApplication1.controller;

import TxnApplication1.mongo.TxnDocument;
import TxnApplication1.repository.TxnMongoRepository;
import TxnApplication1.service.TxnQueryService;

import org.bson.Document;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/txn")
public class TxnController {

    private final TxnMongoRepository repo;
    private final TxnQueryService service;

    public TxnController(TxnMongoRepository repo, TxnQueryService service) {
        this.repo = repo;
        this.service = service;
    }

    @GetMapping
    public List<TxnDocument> getAll() {
        return repo.findAll();
    }

    @GetMapping("/status/{status}")
    public List<TxnDocument> byStatus(@PathVariable String status) {
        return repo.findByStatusCode(status);
    }

    @GetMapping("/report")
    public List<Document> report() {
        return service.report();
    }
}