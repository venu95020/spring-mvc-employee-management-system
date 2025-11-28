
 <%@ taglib uri="http://www.springframework.org/tags/form" prefix="cd" %>  
<h1 style ="color:red;text-align:center;"> employee registration page</h1>
<cd:form modelAttribute = "emp">
<table align ="center"bgcolor="cyan">

<tr>
<td>employee name</td>
<td><cd:input  path ="empname"/></td>
</tr>
<tr>
<td>employee desg</td>
<td><cd:input  path ="job"/></td>
</tr>
<tr>
<td> employee salary</td>
<td><cd:input path ="salary"/></td>
</tr>
<tr>
<td> dept no</td>
<td><cd:input path ="deptno"/></td>
</tr>
<tr>
<td><input type ="submit" value ="submit"></td>
<td><input type ="reset" value ="cancel"></td>
</tr>


</table>
</cd:form>