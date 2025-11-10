<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 10/11/2025
  Time: 8:16
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Inicio de Sesion</title>
</head>
<body>
<h1>Inicio de Sesion</h1>
<div>
    <form action="/manejoDeCokkies/login" method="post">
        <div>
            <label for="user">Ingrese el Usuario</label>
            <input type="text" id="user" name="user" placeholder="Usuario12">
        </div>
        <div>
            <label for="password">Ingrese la Contraseña</label>
            <input type="password" id="password" name="password" placeholder="***********">
        </div>
        <div>
            <input type="submit" value="Entrar">
        </div>
    </form>

</div>

</body>
</html>
