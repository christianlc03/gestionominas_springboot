<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Formulario de producto</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/formulario.css">
</head>
<body>

    <h1>
        <c:choose>
            <c:when test="${empleado != null}">Editar producto</c:when>
            <c:otherwise>Filtrar empleado</c:otherwise>
        </c:choose>
    </h1>

    <form action="${pageContext.request.contextPath}/empleado/filtrar" method="post">
        <input type="hidden" name="id" value="${empleado.id}">

        <p>
            <label>Introduce el DNI del empleado:<br>
                <input type="text" name="dni_empleado" optional>
            </label>
        </p>

        <button type="submit">Guardar</button>
        <a href="${pageContext.request.contextPath}/">Cancelar</a>
    </form>

</body>
</html>