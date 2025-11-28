 <%@ taglib uri="http://www.springframework.org/tags/form" prefix="frm" %> 
 
 <h1 style= "color:red;text-align:center">update employee</h1>
 <frm:form modelAttribute = "emp">
 <table align ="center" bgcolor="cyan">
 <tr>
 <td>employee number</td>
 <td><frm:input path="empno" readonly="true"/></td>
 </tr>
 <tr>
 <td>employee name</td>
 <td><frm:input path="empname"/></td>
 </tr>
 <tr>
 <td>employee desg</td>
 <td><frm:input path="job"/></td>
 </tr>
 <tr>
 <td>employee salary</td>
 <td><frm:input path="salary"/></td>
 </tr>
 <tr>
 <td>dept no</td>
 <td><frm:input path="deptno"/></td>
 </tr>
 <tr>
 <td><input type ="submit"value = "updateemployee"></td>
 <td><input type ="reset"value = "cancel"></td>
 </tr> 
 </table>

 </frm:form>