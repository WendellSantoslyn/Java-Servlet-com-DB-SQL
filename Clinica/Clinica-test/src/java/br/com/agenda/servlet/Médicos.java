package br.com.agenda.servlet;

import br.com.agenda.servlet.conexao.ConnectionFactory;
import br.com.agenda.servlet.dao.ContatoMed;
import br.com.agenda.servlet.modelo.MédicoAdd;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Médicos extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
        throws IOException, ServletException {
    
        PrintWriter out = response.getWriter();
        request.setCharacterEncoding("UTF-8");
        String Nome = request.getParameter("Nome");
        String CRM = request.getParameter("CRM");
        double Salario = Double.parseDouble(request.getParameter("Salario"));
        String Especialidade = request.getParameter("Especialidade");

        ConnectionFactory CF = new ConnectionFactory();

        MédicoAdd medicos = new MédicoAdd();

        medicos.setNome(Nome);
        medicos.setCRM(CRM);
        medicos.setSalario(Salario);
        medicos.setEspecialidade(Especialidade);

        ContatoMed dao;
        try {
            dao = new ContatoMed(CF.getConnection());
            dao.adiciona(medicos);
        } catch (SQLException ex) {
            Logger.getLogger(Médicos.class.getName()).log(Level.SEVERE, null, ex);
        }
        request.setCharacterEncoding("UTF-8");

        out.println("<html>");
        out.println("<body>");
        out.println("Registro " + medicos.getNome() + " adicionado com sucesso!");
        out.println("</body>");
        out.println("</html>");

    }
}