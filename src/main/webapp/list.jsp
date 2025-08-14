<%@page import="dto.DeptDTO"%>
<%@page import="java.util.List"%>
<%@page import="dao.DeptDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<style>
	ul {
	    list-style-type: none;
	    margin: 0;
	    padding: 0;
	    overflow: hidden;
	    background-color: rgb(53,94,169);
	    /* background-color:  #999 ; */
	}
	li {
	    float: left;
	}
	li a, .dropbtn {
	    display: inline-block;
	    color: white;
	    text-align: center;
	    padding: 14px 16px;
	    text-decoration: none;
	}
	li a:hover, .dropdown:hover .dropbtn {
	    /* background-color: red; */
	    background-color: #6799FF;
	}
	li.dropdown {
	    display: inline-block;
	}
	li a.active, a.active:hover{
	    /* background-color: #4CAF50; */
	    background-color: #6799FF;
	}
	.dropdown-content {
	    display: none;
	    position: absolute;
	    background-color: #f9f9f9;
	    min-width: 160px;
	    box-shadow: 0px 8px 16px 0px rgba(0,0,0,0.2);
	    z-index: 1;
	}
	.dropdown-content a {
	    color: black;
	    padding: 12px 16px;
	    text-decoration: none;
	    display: block;
	    text-align: left;
	}
	.dropdown-content a:hover {background-color: #f1f1f1}
	.dropdown:hover .dropdown-content {
	    display: block;
	}
</style>
</head>
<body>
<body>
	<ul>
		  <li><a href="#home">Home</a></li>
		  <li><a href="#mail">부서</a></li>
		  <li><a href="#cafe">사원</a></li>
		  <li><a href="#blog">블로그</a></li>

		  <li style="float:right"><a class="active" href="#login">로그인</a></li>
	</ul>


<table>
<c:forEach var="dto" items="${list}">
	<tr>
	<td><a href="updateForm?deptno=${dto.deptno}">${dto.deptno}</a></td><td>${dto.dname}</td><td><button type="button" onclick="location.href='delete?num=${dto.dname}' ">삭제</button></td>
	</tr>
</c:forEach>
</table>
<button type="button" onclick="location.href='insertForm' ">글쓰기</button>
</body>
</html>