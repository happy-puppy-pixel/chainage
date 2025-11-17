<jsp:useBean id="etudiantBean" type="javabean.Etudiant" scope="request" />

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Résultat</title>
</head>
<body>
    <h2>Résultat de l'étudiant</h2>
    Nom: <jsp:getProperty name="etudiantBean" property="nom" /><br><br>
    Prénom: <jsp:getProperty name="etudiantBean" property="prenom" /><br><br>
    Note: <jsp:getProperty name="etudiantBean" property="note" />
    <a href="index.jsp"></a>
</body>
</html>
