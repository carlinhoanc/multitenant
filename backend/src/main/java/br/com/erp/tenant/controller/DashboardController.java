package br.com.erp.tenant.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.erp.tenant.dto.TarefaDashboardDTO;
import br.com.erp.tenant.service.DashboardService;
import br.com.erp.tenant.service.PermissaoService;
import br.com.erp.tenant.service.PermissaoService.PermissaoValidacao;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

	@Autowired
    private DashboardService dashboardService;
    
	@Autowired
	private PermissaoService permissaoService;

    @GetMapping("/tarefas")
    public TarefaDashboardDTO getDashboardTarefas() {
        
    	permissaoService.validar("tarefa", PermissaoValidacao::ver);
        
        return dashboardService.gerarDashboard();
    }
}
