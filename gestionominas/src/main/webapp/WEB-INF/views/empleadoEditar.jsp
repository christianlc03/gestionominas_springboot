<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Empleado</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/empleadoEditar.css">
</head>
<body>


    <h1>Listado de empleados</h1>

    <form action="${pageContext.request.contextPath}/empleado/buscar" method="post">
            <input type="hidden" name="id" value="${empleado.id}">

            <p>
                <label>Introduce el DNI del empleado:<br>
                    <input type="text" name="dni_empleado" optional>
                </label>
            </p>

            <button type="submit">Guardar</button>
            <a href="${pageContext.request.contextPath}/">Cancelar</a>
        </form>


        <form action="${pageContext.request.contextPath}/empleado/${empleado.id}/modificar" method="post">
                <p>
                    <label>Nombre: <br>
                        <input type="text" name="nombre" value="${empleado.nombre}">
                    </label>
                </p>
                <p>
                    <label>DNI: <br>
                        <input type="text" name="dni" value="${empleado.dni}" readonly>
                    </label>
                </p>
                <p>
                    <label>Sexo: <br>
                        <input type="text" name="sexo" value="${empleado.sexo}">
                    </label>
                </p>
                <p>
                    <label>Categoria: <br>
                        <input type="number" name="categoria" value="${empleado.categoria}">
                    </label>
                </p>
                <p>
                    <label>Anios trabajados: <br>
                        <input type="number" name="anyos" value="${empleado.anyos}" optional>
                    </label>
                </p>

                <button type="submit">Guardar</button>
                <a href="${pageContext.request.contextPath}/">Cancelar</a>
            </form>

    <p><a href="${pageContext.request.contextPath}/">Volver al inicio</a></p>

</body>
</html>