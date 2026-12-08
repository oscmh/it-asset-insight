package com.example.assetinsight.asset;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/assets")
public class AssetController {
    private final AssetService service;
    public AssetController(AssetService service) { this.service = service; }
    @GetMapping public List<Asset> list(@RequestParam(required = false) AssetStatus status) { return service.list(status); }
    @GetMapping("/{id}") public Asset get(@PathVariable Long id) { return service.get(id); }
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Asset create(@Valid @RequestBody AssetRequest request) { return service.create(request); }
    @PutMapping("/{id}") public Asset update(@PathVariable Long id, @Valid @RequestBody AssetRequest request) { return service.update(id, request); }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) { service.delete(id); }
}
