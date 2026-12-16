<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
 pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Menú de Opciones</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/index.css">
</head>
<body>
  <h1>Nominas</h1>
  <table border="1">
  <tr>
    <td><a href="/empleados">Listar empleados</a></td>
  </tr>
  <tr>
    <td><a href="/empleado/filtrar">Mostrar salario de un empleado</a></td>
  </tr>
  <tr>
      <td><a href="/empleado/editar">Modificar los datos de un empleado</a></td>
    </tr>
    <tr>
      <td>
        <form action="${pageContext.request.contextPath}/logout" method="post">
          <input type="hidden" name="${_csrf.parameterName}" value="${_csrf.token}"/>
            <input type="submit" value="Sign Out"/>
        </form>
      </td>
    </tr>
</table>
</body>
</html>
<% //yhhhhh %>
<%-- empleados?opcion=listar --%>