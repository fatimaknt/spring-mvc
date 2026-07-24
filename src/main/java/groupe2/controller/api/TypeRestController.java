package groupe2.controller.api;


import groupe2.entity.Type;
import groupe2.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/types")
public class TypeRestController {

    @Autowired
    private TypeService typeService;

    @GetMapping
    public List<Type> getAll() {
        return typeService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Type> getById(@PathVariable("id") Long id) {
        Type type = typeService.findById(id);
        if (type != null) {
            return ResponseEntity.ok(type);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Type> create(@RequestBody Type type) {
        Type saved = typeService.save(type);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Type> update(@PathVariable("id") Long id, @RequestBody Type type) {
        Type existing = typeService.findById(id);
        if (existing != null) {
            type.setId(id);
            Type saved = typeService.save(type);
            return ResponseEntity.ok(saved);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        Type type = typeService.findById(id);
        if (type != null) {
            typeService.delete(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
