<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="com.event.model.*"%>

<%
   EventVO eventVO = (EventVO) request.getAttribute("eventVO");
%>

<html>
<head>
<meta http-equiv="X-UA-Compatible" content="IE=edge,chrome=1"/>
<title>活動資料修改 - update_event_input.jsp</title>

<style>
  table#table-1 {
	background-color: #CCCCFF;
    border: 2px solid black;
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

<style>
  table {
	width: 450px;
	background-color: white;
	margin-top: 1px;
	margin-bottom: 1px;
  }
  table, th, td {
    border: 0px solid #CCCCFF;
  }
  th, td {
    padding: 1px;
  }
</style>

</head>
<body bgcolor='white'>

<table id="table-1">
	<tr><td>
		 <h3>活動資料修改 - update_event_input.jsp</h3></td><td>
		 <h4><a href="select_page.jsp">回首頁</a></h4>
	</td></tr>
</table>

<h3>資料修改:</h3>

<%-- 錯誤表列 --%>
<c:if test="${not empty errorMsgs}">
	<font style="color:red">請修正以下錯誤:</font>
	<ul>
		<c:forEach var="message" items="${errorMsgs}">
			<li style="color:red">${message}</li>
		</c:forEach>
	</ul>
</c:if>

<FORM METHOD="post" ACTION="<%=request.getContextPath()%>/event/event.do" name="form1">
<table>
	<tr>
		<td>活動編號:</td>
		<td><%= eventVO.getEventId() %></td>
	</tr>
	<tr>
		<td>活動標題:</td>
		<td><input type="TEXT" name="title" value="<%= eventVO.getTitle()%>" size="45"/></td>
	</tr>
	<tr>
		<td>活動內容:</td>
		<td><textarea name="content" rows="3" cols="45"><%= eventVO.getContent()==null? "" : eventVO.getContent()%></textarea></td>
	</tr>
	<tr>
		<td>活動地點:</td>
		<td><input type="TEXT" name="place" value="<%= eventVO.getPlace()%>" size="45"/></td>
	</tr>
	<tr>
		<td>主辦方編號:</td>
		<td><input type="TEXT" name="organizerId" value="<%= eventVO.getOrganizerId()%>" size="45"/></td>
	</tr>
	<tr>
		<td>類型編號:</td>
		<td><input type="TEXT" name="typeId" value="<%= eventVO.getTypeId()%>" size="45"/></td>
	</tr>
	<tr>
		<td>管理員編號:</td>
		<td><input type="TEXT" name="empId" value="<%= eventVO.getEmpId()==null? "" : eventVO.getEmpId()%>" size="45"/></td>
	</tr>
	<tr>
		<td>活動狀態:</td>
		<td>
			<select name="status">
				<option value="0" <%= (eventVO.getStatus()!=null && eventVO.getStatus()==0)? "selected" : "" %>>未上架</option>
				<option value="1" <%= (eventVO.getStatus()!=null && eventVO.getStatus()==1)? "selected" : "" %>>已上架</option>
			</select>
		</td>
	</tr>
	<tr>
		<td>審核狀態:</td>
		<td>
			<select name="reviewStatus">
				<option value="0" <%= (eventVO.getReviewStatus()!=null && eventVO.getReviewStatus()==0)? "selected" : "" %>>待審核</option>
				<option value="1" <%= (eventVO.getReviewStatus()!=null && eventVO.getReviewStatus()==1)? "selected" : "" %>>通過</option>
				<option value="2" <%= (eventVO.getReviewStatus()!=null && eventVO.getReviewStatus()==2)? "selected" : "" %>>未通過</option>
			</select>
		</td>
	</tr>
	<tr>
		<td>購票開始時間:</td>
		<td><input type="datetime-local" name="startedAt" value="<%= eventVO.getStartedAt().toString().substring(0,16).replace(" ", "T") %>"></td>
	</tr>
	<tr>
		<td>購票結束時間:</td>
		<td><input type="datetime-local" name="endedAt" value="<%= eventVO.getEndedAt().toString().substring(0,16).replace(" ", "T") %>"></td>
	</tr>
	<tr>
		<td>活動舉辦時間:</td>
		<td><input type="datetime-local" name="eventAt" value="<%= eventVO.getEventAt().toString().substring(0,16).replace(" ", "T") %>"></td>
	</tr>
	<tr>
		<td>活動上架時間:</td>
		<td><input type="datetime-local" name="publishedAt" value="<%= eventVO.getPublishedAt()==null? "" : eventVO.getPublishedAt().toString().substring(0,16).replace(" ", "T") %>"></td>
	</tr>
</table>
<br>
<input type="hidden" name="eventId" value="<%= eventVO.getEventId() %>">
<input type="hidden" name="action" value="update">
<input type="submit" value="送出修改"></FORM>

</body>
</html>
