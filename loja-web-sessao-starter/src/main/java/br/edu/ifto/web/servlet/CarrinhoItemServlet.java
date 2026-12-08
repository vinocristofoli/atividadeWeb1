package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.ProdutoMemoriaRepository;
import br.edu.ifto.web.model.CarrinhoCompras;
import br.edu.ifto.web.model.ItemCarrinho;
import br.edu.ifto.web.model.Produto;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/carrinho/itens")
public class CarrinhoItemServlet extends HttpServlet {
    private final ProdutoMemoriaRepository produtoRepository = new ProdutoMemoriaRepository();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        CarrinhoCompras cart = (CarrinhoCompras) session.getAttribute("carrinho");

        if (cart == null) {
            cart = new CarrinhoCompras();
            session.setAttribute("carrinho", cart);
        }

        request.setAttribute("items", cart.getItens());
        request.setAttribute("totalQuantidade", cart.getTotalQuantidade());
        request.setAttribute("valorTotal", cart.getTotal());
        request.getRequestDispatcher("/WEB-INF/views/carrinho.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");
        String acao = request.getParameter("acao");

        HttpSession session = request.getSession();
        CarrinhoCompras cart = (CarrinhoCompras) session.getAttribute("carrinho");
        if (cart == null) {
            cart = new CarrinhoCompras();
            session.setAttribute("carrinho", cart);
        }

        if (idStr != null && !idStr.isEmpty()) {
            int id = Integer.parseInt(idStr);

            if ("remover".equalsIgnoreCase(acao)) {
                cart.removeItem(id);
            } else {
                Produto produto = produtoRepository.buscarPorId(id);
                if (produto != null) {
                    cart.addItem(new ItemCarrinho(produto, 1));
                }
            }
        }

        response.sendRedirect(request.getContextPath() + "/carrinho/itens");
    }
}