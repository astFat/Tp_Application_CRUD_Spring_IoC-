<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Liste des Clients</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: Arial, sans-serif; background: #f5f5f5; }
        
        .header {
            background: #4682b4;
            color: white;
            padding: 20px;
            text-align: left;
        }
        
        .container {
            max-width: 1200px;
            margin: 20px auto;
            background: white;
            padding: 30px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        
        .search-bar {
            display: flex;
            gap: 10px;
            margin-bottom: 20px;
            align-items: center;
        }
        
        .search-bar label {
            font-weight: bold;
        }
        
        .search-bar input {
            padding: 8px 12px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
            width: 300px;
        }
        
        .btn {
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
            text-decoration: none;
            display: inline-block;
        }
        
        .btn-primary {
            background: #4682b4;
            color: white;
        }
        
        .btn-warning {
            background: #f0ad4e;
            color: white;
        }
        
        .btn-success {
            background: #5cb85c;
            color: white;
        }
        
        .btn-danger {
            background: #d9534f;
            color: white;
        }
        
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }
        
        th, td {
            padding: 12px;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        
        th {
            background: #f8f9fa;
            font-weight: bold;
        }
        
        tr:hover {
            background: #f8f9fa;
        }
    </style>
</head>
<body>
    <div class="header">
        <h1>Liste des Clients</h1>
    </div>
    
    <div class="container">
        <div class="search-bar">
            <label>Client :</label>
            <form action="clients" method="get" style="display: flex; gap: 10px; flex: 1;">
                <input type="hidden" name="action" value="search">
                <input type="text" name="motCle" placeholder="Rechercher..." value="${motCle}">
                <button type="submit" class="btn btn-primary">Chercher</button>
            </form>
            <a href="clients?action=add" class="btn btn-warning">Nouveau Client</a>
        </div>
        
        <table>
            <thead>
                <tr>
                    <th>id</th>
                    <th>nom</th>
                    <th>prenom</th>
                    <th>age</th>
                    <th></th>
                </tr>
            </thead>
            <tbody>
                <c:forEach items="${clients}" var="c">
                    <tr>
                        <td>${c.id}</td>
                        <td>${c.nom}</td>
                        <td>${c.prenom}</td>
                        <td>${c.age}</td>
                        <td>
                            <a href="clients?action=edit&id=${c.id}" class="btn btn-success">Editer</a>
                            <a href="clients?action=delete&id=${c.id}" 
                               class="btn btn-danger"
                               onclick="return confirm('Voulez-vous vraiment supprimer ce client ?')">
                               Supprimer
                            </a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>