package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.PedidoDAO;
import br.edu.ifto.web.model.CarrinhoCompras;
import br.edu.ifto.web.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(urlPatterns = {"/checkout", "/pedidos"})
public class PedidoServlet extends HttpServlet {
    private final PedidoDAO pedidoDAO = new PedidoDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if ("/checkout".equals(request.getServletPath())) {
            CarrinhoCompras carrinho = (CarrinhoCompras) session.getAttribute("carrinho");
            if (carrinho == null || carrinho.getItens().isEmpty()) {
                response.sendRedirect(request.getContextPath() + "/carrinho/itens");
                return;
            }

            request.setAttribute("usuario", session.getAttribute("usuarioLogado"));
            request.setAttribute("items", carrinho.getItens());
            request.setAttribute("totalQuantidade", carrinho.getTotalQuantidade());
            request.setAttribute("valorTotal", carrinho.getTotal());
            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
            return;
        }

        Object pedidoConfirmado = session.getAttribute("pedidoConfirmado");
        if (!(pedidoConfirmado instanceof Long pedidoId)) {
            response.sendRedirect(request.getContextPath() + "/checkout");
            return;
        }

        session.removeAttribute("pedidoConfirmado");
        request.setAttribute("pedidoId", pedidoId);
        request.getRequestDispatcher("/WEB-INF/views/pedido-confirmado.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        CarrinhoCompras carrinho = (CarrinhoCompras) session.getAttribute("carrinho");
        if (carrinho == null || carrinho.getItens().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/checkout");
            return;
        }

        try {
            long pedidoId = pedidoDAO.registrarPedido(usuario.getId(), carrinho.getItens());
            carrinho.clear();
            session.setAttribute("pedidoConfirmado", pedidoId);
            response.sendRedirect(request.getContextPath() + "/pedidos");
        } catch (RuntimeException e) {
            getServletContext().log("Falha ao confirmar o pedido.", e);
            request.setAttribute("erroPedido", "Não foi possível confirmar a compra. O carrinho foi mantido.");
            request.setAttribute("usuario", usuario);
            request.setAttribute("items", carrinho.getItens());
            request.setAttribute("totalQuantidade", carrinho.getTotalQuantidade());
            request.setAttribute("valorTotal", carrinho.getTotal());
            request.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(request, response);
        }
    }
}
