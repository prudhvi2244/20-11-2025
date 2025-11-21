/*
 Date: 20-11-2025
 ============================
 1)toString()
 2)hashCode()
 3)equals()
 4)JDBC

Object:
============================
1)Object is a super class of all classes in java.
2)It is present in java.lang package.
3)It contains some predefined methods.
4)We can override these methods in our class.
5)We can create object of Object class.

toString():
============================
1)It is used to return string representation of object.
2)By default, it returns ClassName@hashcode.
3)We can override this method to return meaningful information about object.
4)It is defined as public String toString() in Object class.

hashCode():
============================
1)It is used to return hash code value of object.
2)It is used in hashing based collections like HashMap, HashSet etc.
3)We can override this method to provide custom hash code generation logic.
4)It is defined as public int hashCode() in Object class.


equals():
============================
1)It is used to compare two objects for equality.
2)By default, it compares memory addresses of objects.
3)We can override this method to provide custom equality logic based on object attributes.
4)internally equals() method uses == operator to compare two objects.
5)It is defined as public boolean equals(Object obj) in Object class.



JDBC ( Java Database Connectivity ):
===========================================
1)Using Variables,Arrays,Collections we can store data in our program temporarily.
2)Using Files we can store data permanently.
3)But files are not efficient to store large amount of data and to retrieve data quickly.
4)Files are less secure.
5)We cannot maintain integrity of data in files.

Database:
====================================
1)Database is an organized collection of data.
2)It is used to store large amount of data permanently.
3)we can retrieve data quickly from database.
4)Database is more secure than files.
5)We can maintain integrity of data in database.
6)We can perform complex operations on data in database easily.
7)We can use DBMS (Database Management System) to manage database.
8)We can use SQL (Structured Query Language) to perform operations on database.

=>From Java Application if we want to communicate with Files we can use java.io
=>From Java Application if we want to communicate with Database we can use java.sql and
  javax.sql

Jdbc:
==================
1)JDBC is an API (Application Programming Interface) to connect and execute query with database.
2)It is part of java.sql and javax.sql packages.
3)Using JDBC we can perform CRUD (Create, Read, Update, Delete) operations on database.
4)JDBC provides a set of classes and interfaces to interact with database.
5)JDBC is independent of database, we can use it with any database.
6)JDBC follows a standard procedure to connect and interact with database.
7)JDBC uses drivers to connect with database.

Types of JDBC Drivers:
=============================
1)JDBC-ODBC Bridge Driver(Type-1) : Uses ODBC driver to connect with database
2)Native-API Driver(Type-2) : Native Library specific to database
3)Network Protocol Driver(Type-3) : Middleware server to connect with database
4)Thin Driver(Type-4) : Pure Java driver to connect directly with database

=>In java Libraries are available in the form of JAR files.
=>To use JDBC in our program we need to add JDBC driver JAR file to our project

=>Jdbc Converts Java Calls to Database Specific Calls.

=>Jdbc throws checked exceptions, so we need to handle the exceptions using try-catch or 
throws keyword.

Standard Steps to connect Database using JDBC:
===============================================
1)Register JDBC Driver
2)Establish Connection
3)Create Statement
4)Execute Query
5)Process Result Set
6)Close Connection


important interfaces and classes in JDBC:
===========================================
1)DriverManager class
2)Connection interface
3)Statement interface
4)PreparedStatement interface
5)CallableStatement interface
6)ResultSet interface


Statement interface:
=============================
1)It is from java.sql package.
2)It is used to execute static SQL queries.
3)Statement object carries sql queries from java application to database.
4)We can create Statement object using Connection object.

=>It provides following methods to execute queries:
   1)executeQuery()  : to execute SELECT queries
   2)executeUpdate() : to execute INSERT, UPDATE, DELETE queries
   3)execute() : to execute any SQL query

*/