package br.com.erp.configuration;

import br.com.erp.context.TenantContext;
import br.com.erp.security.JwtService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@Component
public class TenantFilter extends OncePerRequestFilter {

    public static final String TENANT_HEADER = "X-Tenant-ID";

    private final JwtService jwtService;

    public TenantFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
    		@SuppressWarnings("null") HttpServletRequest request, 
    		@SuppressWarnings("null") HttpServletResponse response, 
    		@SuppressWarnings("null") FilterChain filterChain)
            throws ServletException, IOException {

        try {

            String tenant = request.getHeader(TENANT_HEADER);

            if ((tenant == null || tenant.isBlank())) {
                String auth = request.getHeader("Authorization");
                if (auth != null && auth.startsWith("Bearer ")) {
                    String token = auth.substring(7);

                    String tenantClaim = jwtService.extractClaimIfPresent(token, "tenant");
                    if (tenantClaim != null && !tenantClaim.isBlank()) {
                        tenant = tenantClaim;
                    }
                }
            }

            if (tenant == null || tenant.isBlank()) {
                tenant = "admin";
            }

            TenantContext.setTenantId(tenant);

            filterChain.doFilter(request, response);
        } finally {

            TenantContext.clear();
        }
    }
}
