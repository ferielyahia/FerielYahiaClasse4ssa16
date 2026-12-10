package tn.esprit.ferielyahiaclasse4ssa16.web.contoller;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Client;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IClientService;
import java.util.List;
@RestController
@RequiredArgsConstructor
@Tag(name = "Client Feriel", description = "gestion: clients")
@RequestMapping("client")
public class ClientRestController {
    private final IClientService clientService;
    @PostMapping("add")
    Client addClient(@RequestBody Client client) {return clientService.addClient(client);}
    @GetMapping("get/{id}")
    Client getClient(@PathVariable Long id) {return clientService.getClientById(id);}
    @PutMapping("{id}")
    Client updateClient(@RequestBody Client client, @PathVariable Long id) {return clientService.updateClient(client);}
    @DeleteMapping("{id}")
    void deleteClient(@PathVariable Long id) {clientService.deleteClient(id);}
    @GetMapping("getAll")
    List<Client> getAllClients() {return clientService.getAllClients();}
}