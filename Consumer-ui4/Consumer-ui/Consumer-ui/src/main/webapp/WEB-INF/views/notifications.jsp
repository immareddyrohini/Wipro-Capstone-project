<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Notifications</h2>
<table border="1">
  <tr><th>Title</th><th>Message</th><th>Date</th><th>Status</th></tr>
  <c:forEach var="n" items="${notifications}">
    <tr>
      <td>${n.title}</td>
      <td>${n.message}</td>
      <td>${n.timestamp}</td>
      <td><c:choose><c:when test="${n.isRead}">Read</c:when><c:otherwise>Unread</c:otherwise></c:choose></td>
    </tr>
  </c:forEach>
</table>
<p><a href="/songs">Back to Songs</a> | <a href="/playlists">My Playlists</a></p>
</body></html>


