<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:choose>
<c:when test="${!empty empList}">
<h1 style = "color:red,text-align:center">employees report</h1>
<table border ="1" align ="center" bgcolor:"cyan">
<tr style ="color:red"><th>empno</th><th>empname</th><th>job</th><th>salary</th><th>deptno</th>
<c:forEach var = "emp" items = "${empList}">
<tr style = "color:red">
<td>${emp.empno}</td>
<td>${emp.empname}</td>
<td>${emp.job}</td>
<td>${emp.salary}</td>
<td>${emp.deptno}</td>
<td><a href = "emp_edit?no=${emp.empno}">edit</a></td>
<td><a href = "emp_delete?no=${emp.empno}" onclick ="return confirm('do you want to delete the employee')">delete</a></td>
</tr>

</c:forEach>

</table>
</c:when>
<c:otherwise>
<h1 style ="color:red";text-align:"center">employee not found</h1>
</c:otherwise>
</c:choose>
<center>
<a href="${pageContext.request.contextPath}/emp_add"> add employee</a>
<a href="${pageContext.request.contextPath}/">home</a>
</center>
<h2 style = "color:green;text-align:center">${resultmsg}</h2>