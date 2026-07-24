<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page isELIgnored="false" %>


<form action="${pageContext.request.contextPath}/product" method="post">
    <input type="text" hidden="" name="id" value="${product.id}">

    <label for="Libelle">Libelle</label>
    <input type="text" name="libelle" value ="${product.libelle}" />

    <label for="">Prix</label>
    <input type="number" name="prix" value ="${product.prix}" />

    <!-- select du type type -->
    <label for="type">Type</label>
    <select name="type.id" required>
        <option value="">Selectionner un type</option>
        <c:forEach var="type" items="${types}">
            <option value="${type.id}" ${product.type.id == type.id ? 'selected' : ''}>
                    ${type.nom}
            </option>
        </c:forEach>
    </select>

    <button type="submit">Enregistrer</button>
</form>