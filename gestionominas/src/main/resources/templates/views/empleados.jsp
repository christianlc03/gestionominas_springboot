<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Productos</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/empleados.css">
</head>
<body>

    <h1>Listado de empleados</h1>

    <table class="tabla">
        <tr>
            <th>Nombre</th>
            <th>DNI</th>
            <th>Sexo</th>
            <th>Categoria</th>
            <th>Anios trabajados</th>
        </tr>
        <c:forEach var="p" items="${empleados}">
            <tr>
                <td>${p.nombre}</td>
                <td>${p.dni}</td>
                <td>${p.sexo}</td>
                <td>${p.categoria}</td>
                <td>${p.anyos}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/empresa?accion=editar&id=${p.id}">Editar</a>

                    <form action="${pageContext.request.contextPath}/productos" method="post"
                          style="display:inline"
                          onsubmit="return confirm('¿Seguro que quieres borrar este producto?');">
                        <input type="hidden" name="accion" value="borrar">
                        <input type="hidden" name="id" value="${p.id}">
                        <button type="submit">Borrar</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <p><a href="${pageContext.request.contextPath}/">Volver al inicio</a></p>

</body>
</html>