package br.edu.ifto.web.servlet;

import br.edu.ifto.web.dao.UsuarioDAO;
import br.edu.ifto.web.model.Usuario;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("usuarioLogado") != null) {
            response.sendRedirect(request.getContextPath() + "/");
            return;
        }

        request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String acao = request.getParameter("acao");

        if ("cadastrar".equalsIgnoreCase(acao)) {
            processarCadastro(request, response);
        } else {
            processarLogin(request, response);
        }
    }

    private void processarLogin(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        Usuario usuario = usuarioDAO.buscarPorEmailESenha(email, senha).orElse(null);

        if (usuario != null) {
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuario);
            response.sendRedirect(request.getContextPath() + "/");
        } else {
            request.setAttribute("erro", "E-mail ou senha inválidos.");
            request.setAttribute("emailAnterior", email);
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }

    private void processarCadastro(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        if (nome == null || nome.trim().isEmpty() || email == null || email.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            request.setAttribute("erroCadastro", "Preencha todos os campos obrigatórios.");
            request.setAttribute("abaAtiva", "cadastrar");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }

        Usuario novoUsuario = new Usuario(nome.trim(), email.trim(), senha);
        Usuario usuarioCadastrado = usuarioDAO.cadastrar(novoUsuario).orElse(null);

        if (usuarioCadastrado != null) {
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioCadastrado);
            response.sendRedirect(request.getContextPath() + "/");
        } else {
            request.setAttribute("erroCadastro", "Este e-mail já está cadastrado.");
            request.setAttribute("nomeAnterior", nome);
            request.setAttribute("emailAnteriorCadastro", email);
            request.setAttribute("abaAtiva", "cadastrar");
            request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
        }
    }
}