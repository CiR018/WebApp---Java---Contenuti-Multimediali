<%@ page contentType="text/html;charset=UTF-8" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>

        <!DOCTYPE html>
        <html lang="it">

        <head>
            <meta charset="UTF-8">
            <meta name="viewport" content="width=device-width, initial-scale=1.0">
            <title>Login</title>
        </head>


        <body>
            <h1>Accedi</h1>
            <c:if test="${not empty errore}">
                <p>
                    <c:out value="${errore}" />
                </p>
            </c:if>


            <form action="${pageContext.request.contextPath}/login" method="post">
                <label for="username">Username </label><input type="text" name="username">
                <label for="password">Password </label><input type="password" name="password">
                <button type="submit">Accedi</button>

            </form>

        </body>

        </html>