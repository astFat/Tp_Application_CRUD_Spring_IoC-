<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Nouveau Client</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: Arial, sans-serif; background: #f5f5f5; }
        
        .header {
            background: #4682b4;
            color: white;
            padding: 20px;
        }
        
        .container {
            max-width: 600px;
            margin: 40px auto;
            background: white;
            padding: 40px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        label {
            display: block;
            margin-bottom: 8px;
            font-weight: bold;
        }
        
        input[type="text"],
        input[type="number"] {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
        }
        
        .btn {
            padding: 10px 20px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 14px;
            margin-right: 10px;
        }
        
        .btn-primary {
            background: #4682b4;
            color: white;
        }
    </style>
</head>
<body>
    <div class="header">
        <h1>Nouveau Client</h1>
    </div>
    
    <div class="container">
        <form action="clients" method="post">
            <input type="hidden" name="action" value="save">
            
            <div class="form-group">
                <label>id Client :</label>
                <input type="text" readonly style="background: #f5f5f5;">
            </div>
            
            <div class="form-group">
                <label>Nom Client :</label>
                <input type="text" name="nom" required>
            </div>
            
            <div class="form-group">
                <label>Prénom Client :</label>
                <input type="text" name="prenom" required>
            </div>
            
            <div class="form-group">
                <label>Age :</label>
                <input type="number" name="age" min="18" required>
            </div>
            
            <button type="submit" class="btn btn-primary">Ajouter</button>
        </form>
    </div>
</body>
</html>