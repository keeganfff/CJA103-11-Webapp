<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<html>
<head>
<title>Event: Home</title>

<style>
  table#table-1 {
	width: 450px;
	background-color: #CCCCFF;
	margin-top: 5px;
	margin-bottom: 10px;
    border: 3px ridge Gray;
    height: 80px;
    text-align: center;
  }
  table#table-1 h4 {
    color: red;
    display: block;
    margin-bottom: 1px;
  }
  h4 {
    color: blue;
    display: inline;
  }
</style>

</head>
<body bgcolor='white'>

<table id="table-1">
   <tr><td><h3>Event: Home</h3><h4>( MVC )</h4></td></tr>
</table>

<p>This is the Home page for Event: Home</p>

<h3>查詢:</h3>

<%-- 錯誤表列 --%>
<c:if test="${not empty errorMsgs}">
	<font style="color:red">請修正以下錯誤:</font>
	<ul>
	    <c:forEach var="message" items="${errorMsgs}">
			<li style="color:red">${message}</li>
		</c:forEach>
	</ul>
</c:if>

<ul>
  <li><a href='<%=request.getContextPath()%>/event/listAllEvent.jsp'>List</a> all Events. <br><br></li>

  <li>
    <FORM METHOD="post" ACTION="<%=request.getContextPath()%>/event/event.do" >
        <b>輸入活動編號 (如1):</b>
        <input type="text" name="eventId">
        <input type="hidden" name="action" value="getOne_For_Display">
        <input type="submit" value="送出">
    </FORM>
  </li>

  <jsp:useBean id="eventSvc" scope="page" class="com.event.model.EventService" />

  <li>
     <FORM METHOD="post" ACTION="<%=request.getContextPath()%>/event/event.do" >
       <b>選擇活動編號:</b>
       <select size="1" name="eventId">
         <c:forEach var="eventVO" items="${eventSvc.all}" >
          <option value="${eventVO.eventId}">${eventVO.eventId}
         </c:forEach>
       </select>
       <input type="hidden" name="action" value="getOne_For_Display">
       <input type="submit" value="送出">
    </FORM>
  </li>

  <li>
     <FORM METHOD="post" ACTION="<%=request.getContextPath()%>/event/event.do" >
       <b>選擇活動名稱標題:</b>
       <select size="1" name="eventId">
         <c:forEach var="eventVO" items="${eventSvc.all}" >
          <option value="${eventVO.eventId}">${eventVO.title}
         </c:forEach>
       </select>
       <input type="hidden" name="action" value="getOne_For_Display">
       <input type="submit" value="送出">
     </FORM>
  </li>
</ul>



<h3>活動新增</h3>

<ul>
  <li><a href='<%=request.getContextPath()%>/event/addEvent.jsp'>Add</a> a new Event.</li>
</ul>

</body>
</html>
