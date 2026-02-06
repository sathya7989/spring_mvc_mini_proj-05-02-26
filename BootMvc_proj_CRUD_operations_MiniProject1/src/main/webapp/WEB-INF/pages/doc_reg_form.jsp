<%@ page isELIgnored="false"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm"%>
<h1 style="align-items: center">
	<img src="images/penguin.jpg " style="margin-left: 300px">ENTER_CHESKO
</h1>

<frm:form action="add" modelAttribute="docVO">
	<table align="center" bgcolor="cyan">

		<tr>
			<th>Odiyamma Bunty</th>
		</tr>

		<!-- <tr>
			<td>ID</td>
			<td><input type="text" name="doc_id"></td>
		</tr> -->

		<tr>
			<td>name</td>
			<td><input type="text" name="doc_name"></td>
		</tr>

		<tr>
			<td>addrs</td>
			<td><input type="text" name="doc_addrs"></td>
		</tr>

		<tr>
			<td>specialization</td>
			<td><input type="text" name="doc_specialization"></td>
		</tr>

		<tr>
			<td>salary</td>
			<td><input type="text" name="doc_sal"></td>

		</tr>
		<tr>
		<td><input type="submit" value="enter"></td>
		<td><input type="reset" name="cancle"></td>
		</tr>
<!-- #User clicks ENTER
#→ Form data collected
#→ HTTP POST request sent
#→ Controller @PostMapping method called -->

	</table>

</frm:form>
<h1 style="align-items: center">
	<img src="images/bird.jpg " style="margin-left: 700px">
</h1>