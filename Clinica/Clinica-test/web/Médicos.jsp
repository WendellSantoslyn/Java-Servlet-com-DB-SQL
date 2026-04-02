<%-- 
    Document   : Médicos
    Created on : 05/04/2024, 13:29:26
    Author     : Lab06Aluno
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Médicos - Cadastro</title>
    </head>
    <body>
        <ul>
            <li><a href="index.html">Home</a></li>
        </ul>
        
        <h1>Cadastrar Médico: </h1>
        <form action="Médicos" method="POST">
            Nome: <input type="text" name="Nome"><br>
            CRM: <input type="text" name="CRM"><br>
            Salário: <input type="text" name="Salario"><br>
            Especialidade: <select name="Especialidade">
                <option value="Cirurgião Geral">Cirurgião Geral</option>
                <option value="Pediatra">Pediatra</option>
                <option value="Dermatologista">Dermatologista</option>
                <option value="Endocrinologista">Endocrinologista</option>
                <option value="Radioterapeuta">Radioterapeuta</option>
            </select>
            
            <input type="submit" value="Cadastrar">
        </form>
    </body>
</html>
