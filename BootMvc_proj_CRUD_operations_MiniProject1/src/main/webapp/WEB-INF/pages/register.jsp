
<%@ page isELIgnored="false" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<h1 style="color:pink;text-align:center">OK-U-CAN-REG-NOW</h1>
<form:form>
<table align="center" bgcolor="green">
<tr>
	<th>id</th><th>name</th><th>addrs</th><th>spcl</th><th>sal</th>
</tr>
<c:forEach var="vo" items="${VO_obj}">
<tr>
<td>${vo.doc_id }</td>
<td>${vo.doc_name }</td>
<td>${vo.doc_addrs }</td>
<td>${vo.doc_specialization}</td>
<td>${vo.doc_sal }</td>
	
</tr>


</c:forEach>


</table>

</form:form>


<h1 style="color:red;text-align:center">${methResMsg }</h1>

<h1 style="color:green;text-align:center"><a href="add">ADD-DOC-DEATILS<img src="images/doctorlogo.jpg" style="width:100px;height:100px"/></a></h1>

<h1 style="color:green;text-align:center"><a href="./home">HOME</a></h1>
