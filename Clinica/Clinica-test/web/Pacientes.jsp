<%-- 
    Document   : Pacientes
    Created on : 05/04/2024, 14:29:08
    Author     : Lab06Aluno
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Paciente - Cadastro</title>
    </head>
    <body>
        <ul>
            <li><a href="index.html">Home</a></li>
        </ul>
        <h1>Cadastrar Paciente</h1>
        <form action="Pacientes" method="POST">
            Nome: <input type="text" name="Nome"><br>
            CPF: <input type="text" name="CPF"><br>
            RG: <input type="text" name="RG"><br>
            Endereço: <input type="text" name="Endereco"><br>
            Telefone: <input type="text" name="Telefone"><br>
            Nascimento: <input type="text" name="Nascimento"><br>
            <input type="submit" value="Cadastrar">
        </form>
    </body>
</html>
