package br.com.erp.configuration;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;

import br.com.erp.context.TenantContext;

public class TenantRoutingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        
    	HttpServletRequest r = (HttpServletRequest) req;
        String header = r.getHeader("X-Tenant");
        
        try {
        
        	TenantContext.setTenantId(header != null && !header.isBlank() ? header : "admin");
            chain.doFilter(req, res);
        } finally {
            
        	TenantContext.clear();
        }
    }
}