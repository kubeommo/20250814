<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>부서</title>
</head>
<body>
<form action="update">
<input type="hidden" name="deptno" value="${dto.deptno}" />
<input type="text" name="dname" value="${dto.dname}" />
<input type="text" name="loc" value="${dto.loc}" />
<input type="submit" />
</form>
</body>
</html>