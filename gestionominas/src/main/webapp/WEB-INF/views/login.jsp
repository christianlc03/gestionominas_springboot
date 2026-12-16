<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/login.css">
</head>
<body>
    <h1>Iniciar sesión</h1>

    <c:if test="${param.error != null}">
        <p style="color:red">Usuario o contraseña incorrectos</p>
    </c:if>
    <c:if test="${param.logout != null}">
        <p>Has cerrado sesión</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/login" method="post">
        <input type="text" name="username" placeholder="Usuario" required>
        <input type="password" name="password" placeholder="Contraseña" required>

        <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}">

        <button type="submit">Entrar</button>
    </form>
</body>
</html>
