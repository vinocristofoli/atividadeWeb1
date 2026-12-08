
package br.edu.ifto.web.servlet;

import br.edu.ifto.web.model.CarrinhoCompras;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/carrinho")
public class CarrinhoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        CarrinhoCompras cart = (CarrinhoCompras) session.getAttribute("carrinho");

        if (cart != null) {
            // Seta o carrinho no escopo da requisição
            request.setAttribute("carrinho", cart);
            request.setAttribute("totalQuantidade", cart.getTotalQuantidade());
            request.setAttribute("valorTotal", cart.getTotal());
            request.getRequestDispatcher("/WEB-INF/views/carrinho.jsp").forward(request, response);
        } else {
            response.sendRedirect("produtos");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        CarrinhoCompras cart = (CarrinhoCompras) session.getAttribute("carrinho");

        if (cart != null) {
            cart.clear();
        }

        response.setStatus(HttpServletResponse.SC_NO_CONTENT);
    }
}