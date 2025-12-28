<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ page import="com.event.model.*"%>

<%
   EventVO eventVO = (EventVO) request.getAttribute("eventVO");
%>

<html>
<head>
<title>活動資料 - listOneEvent.jsp</title>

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
	width: 600px;
	background-color: white;
	margin-top: 5px;
	margin-bottom: 5px;
  }
  table, th, td {
    border: 1px solid #CCCCFF;
  }
  th, td {
    padding: 5px;
    text-align: center;
  }
</style>

</head>
<body bgcolor='white'>

<table id="table-1">
	<tr><td>
		 <h3>活動資料 - listOneEvent.jsp</h3>
		 <h4><a href="select_page.jsp">回首頁</a></h4>
	</td></tr>
</table>

<table>
	<tr>
		<th>活動編號</th>
		<td><%= eventVO.getEventId() %></td>
	</tr>
	<tr>
		<th>活動標題</th>
		<td><%= eventVO.getTitle() %></td>
	</tr>
	<tr>
		<th>活動內容</th>
		<td><%= eventVO.getContent()==null? "" : eventVO.getContent() %></td>
	</tr>
	<tr>
		<th>活動地點</th>
		<td><%= eventVO.getPlace() %></td>
	</tr>
	<tr>
		<th>主辦方編號</th>
		<td><%= eventVO.getOrganizerId() %></td>
	</tr>
	<tr>
		<th>類型編號</th>
		<td><%= eventVO.getTypeId() %></td>
	</tr>
	<tr>
		<th>管理員編號</th>
		<td><%= eventVO.getEmpId()==null? "-" : eventVO.getEmpId() %></td>
	</tr>
	<tr>
		<th>活動狀態</th>
		<td><%= eventVO.getStatus()==0? "未上架" : "已上架" %></td>
	</tr>
	<tr>
		<th>審核狀態</th>
		<td><%= eventVO.getReviewStatus()==0? "待審核" : (eventVO.getReviewStatus()==1? "通過" : "未通過") %></td>
	</tr>
	<tr>
		<th>購票開始時間</th>
		<td><%= eventVO.getStartedAt() %></td>
	</tr>
	<tr>
		<th>購票結束時間</th>
		<td><%= eventVO.getEndedAt() %></td>
	</tr>
	<tr>
		<th>活動舉辦時間</th>
		<td><%= eventVO.getEventAt() %></td>
	</tr>
	<tr>
		<th>活動上架時間</th>
		<td><%= eventVO.getPublishedAt()==null? "-" : eventVO.getPublishedAt() %></td>
	</tr>
</table>

</body>
</html>
