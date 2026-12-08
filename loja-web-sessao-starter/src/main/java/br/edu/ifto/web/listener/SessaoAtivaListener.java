package br.edu.ifto.web.listener;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

public class SessaoAtivaListener implements HttpSessionListener {
    @Override
    public void sessionCreated(HttpSessionEvent event) {
        atualizarContador(event.getSession().getServletContext(), 1);
    }

    @Override
    public void sessionDestroyed(HttpSessionEvent event) {
        atualizarContador(event.getSession().getServletContext(), -1);
    }

    private void atualizarContador(ServletContext context, int alteracao) {
        synchronized (context) {
            Object valorAtual = context.getAttribute("sessoesAtivas");
            int sessoesAtivas = valorAtual instanceof Number
                ? ((Number) valorAtual).intValue()
                : 0;
            context.setAttribute("sessoesAtivas", Math.max(0, sessoesAtivas + alteracao));
        }
    }
}
