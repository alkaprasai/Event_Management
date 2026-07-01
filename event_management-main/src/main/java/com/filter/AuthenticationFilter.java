package com.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import java.io.IOException;


@WebFilter({
        "/Booknow",
        "/payment",
        "/paymentHold",
        "/success",
        "/Profile",
        "/ProfileEdit",
        "/Activity",
        "/UpdateProfile"
})
public class AuthenticationFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        // Convert generic servlet request/response
        // into HTTP specific objects
        HttpServletRequest req =
                (HttpServletRequest) request;

        HttpServletResponse res =
                (HttpServletResponse) response;

        // Get existing session without creating new session
        HttpSession session =
                req.getSession(false);

        // Allow request only if user is logged in
        if (session != null
                && session.getAttribute("user") != null) {

            // Continue requested page/servlet
            chain.doFilter(request, response);

        } else {

            // Redirect unauthenticated users to login page
            res.sendRedirect(
                    req.getContextPath() + "/Login"
            );
        }
    }
}