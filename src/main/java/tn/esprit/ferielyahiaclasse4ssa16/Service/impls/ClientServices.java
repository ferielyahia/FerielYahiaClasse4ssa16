package tn.esprit.ferielyahiaclasse4ssa16.Service.impls;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.ferielyahiaclasse4ssa16.Domain.Client;
import tn.esprit.ferielyahiaclasse4ssa16.Repository.IClientRepository;
import tn.esprit.ferielyahiaclasse4ssa16.Service.IClientService;
import java.util.List;
@Service
@RequiredArgsConstructor
public class ClientServices implements IClientService {
    private final IClientRepository clientRepository;
    @Override
    public Client addClient(Client client) {return clientRepository.save(client);}
    @Override
    public Client updateClient(Client client) {return clientRepository.save(client);}
    @Override
    public void deleteClient(Long id) {clientRepository.deleteById(id);}
    @Override
    public Client getClientById(Long id) {return clientRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Client not found"));}
    @Override
    public List<Client> getAllClients() {return clientRepository.findAll();}
}