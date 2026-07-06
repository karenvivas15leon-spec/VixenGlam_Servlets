<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>VixenGlam - Registro</title>
    <style>
        body { font-family: sans-serif; background-color: #f4f4f9; padding: 20px; }
        .container { max-width: 400px; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); margin: 0 auto; }
        h2 { text-align: center; color: #333; }
        label { display: block; margin-top: 10px; color: #555; }
        input, select { width: 100%; padding: 8px; margin-top: 5px; border: 1px solid #ddd; border-radius: 4px; box-sizing: border-box; }
        button { width: 100%; padding: 10px; background-color: #28a745; color: white; border: none; border-radius: 4px; margin-top: 15px; cursor: pointer; }
        button:hover { background-color: #218838; }
    </style>
</head>
<body>

<div class="container">
    <h2>VixenGlam Cosméticos</h2>
    <p style="text-align: center; color: #777;">Registro de Ingredientes Químicos</p>
    
    <form action="IngredienteServlet" method="POST">
        <label>Nombre Químico:</label>
        <input type="text" name="nombre_quimico" required placeholder="Ej. Ácido Salicílico">

        <label>Función Cosmética:</label>
        <input type="text" name="funcion" required placeholder="Ej. Exfoliante">

        <label>pH Teórico:</label>
        <input type="number" step="0.1" name="ph_teorico" required placeholder="Ej. 3.5">

        <label>Stock (Gramos):</label>
        <input type="number" step="0.01" name="stock_gramos" required placeholder="Ej. 500.0">

        <label>Proveedor:</label>
        <input type="text" name="proveedor" required placeholder="Ej. Químicos Bogotá">

        <button type="submit">Guardar Ingrediente</button>
    </form>
</div>

</body>
</html>
