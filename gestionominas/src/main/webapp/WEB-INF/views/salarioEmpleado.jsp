<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Salario Empleado</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/salarioEmpleado.css">
</head>
<body>

    <form action="${pageContext.request.contextPath}/empresa" method="post">
        <input type="hidden" name="accion" value="mostrar">
        <p>
            <label>DNI:<br>
                <input type="text" name="dni" value="<c:out value='${empleado.dni}'/>" required>
            </label>
        </p>

        <button type="submit">Mostrar</button>
        <a href="${pageContext.request.contextPath}/">Cancelar</a>
    </form>
    </br>

    <c:if test="${not empty nomina}">
        <table class="tabla">
            <tr>
                <th>EmpleadoDNI</th>
                <th>Salario</th>
            </tr>
            <tr>
                <td>${nomina.empleado_dni}</td>
                <td>${nomina.sueldo} €</td>
            </tr>
        </table>
    </c:if>

</body>
</html>