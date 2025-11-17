<jsp:useBean id="etudiantBean" class="javabean.Etudiant" scope="request" />
<jsp:setProperty name="etudiantBean" property="*"  />

<%
    request.setAttribute("etudiantBean", etudiantBean);
    RequestDispatcher dispatcher = request.getRequestDispatcher("TraitementServlet");
    dispatcher.forward(request, response);
%>
