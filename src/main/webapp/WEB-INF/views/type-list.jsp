<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>

<a href="${pageContext.request.contextPath}/type/new">Ajouter un type</a>

<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Nom</th>
        <th>Description</th>
        <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="type" items="${types}">
        <tr>
            <td>${type.id}</td>
            <td>${type.nom}</td>
            <td>${type.description}</td>
            <td>
                <a href="${pageContext.request.contextPath}/type/edit/${type.id}">Modifier</a>
                <a href="${pageContext.request.contextPath}/type/delete/${type.id}" onclick="return confirm('Confirmer la suppression ?')">Supprimer</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>