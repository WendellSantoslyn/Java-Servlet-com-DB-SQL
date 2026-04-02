package br.com.agenda.servlet;

import br.com.agenda.servlet.conexao.ConnectionFactory;
import br.com.agenda.servlet.dao.ContatoPac;
import br.com.agenda.servlet.modelo.PacienteAdd;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Pacientes extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
        throws IOException, ServletException {
    
        PrintWriter out = response.getWriter();
        request.setCharacterEncoding("UTF-8");
        String Nome = request.getParameter("Nome");
        String RG = request.getParameter("RG");
        String CPF = request.getParameter("CPF");
        String Endereco = request.getParameter("Endereco");
        String Telefone = request.getParameter("Telefone");
        String Nascimento = request.getParameter("Nascimento");

        ConnectionFactory CF = new ConnectionFactory();

        PacienteAdd paciente = new PacienteAdd();

        paciente.setNome(Nome);
        paciente.setRG(RG);
        paciente.setCPF(CPF);
        paciente.setEndereco(Endereco);
        paciente.setTelefone(Telefone);
        paciente.setNascimento(Nascimento);

        ContatoPac dao;
        try {
            dao = new ContatoPac(CF.getConnection());
            dao.adiciona(paciente);
        } catch (SQLException ex) {
            Logger.getLogger(Pacientes.class.getName()).log(Level.SEVERE, null, ex);
        }
        request.setCharacterEncoding("UTF-8");

        out.println("<html>");
        out.println("<body>");
        out.println("contato " + paciente.getNome() + " adicionado com sucesso!");
        out.println("</body>");
        out.println("</html>");
    }
}