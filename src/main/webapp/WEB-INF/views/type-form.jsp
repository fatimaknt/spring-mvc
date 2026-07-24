<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>

<form action="${pageContext.request.contextPath}/type" method="post">
    <input type="hidden" name="id" value="${type.id}">

    <label for="nom">Nom du type</label>
    <input type="text" name="nom" value="${type.nom}" required />

    <label for="description">Description</label>
    <textarea name="description">${type.description}</textarea>

    <button type="submit">Enregistrer</button>
</form>

<a href="${pageContext.request.contextPath}/type">Retour à la liste</a>