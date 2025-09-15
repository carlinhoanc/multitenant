package br.com.erp.tenant.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.erp.tenant.dto.TarefaDashboardDTO;
import br.com.erp.tenant.repository.TarefaRepository;

@Service
public class DashboardService {

	@Autowired
	private TarefaRepository tarefaRepo;

    public TarefaDashboardDTO gerarDashboard() {
        return new TarefaDashboardDTO(
            tarefaRepo.totalPorCategoria(),
            tarefaRepo.totalPorUsuario(),
            tarefaRepo.totalPorStatus()
        );
    }
}
