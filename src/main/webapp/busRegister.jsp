<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Add Bus</title>
<link rel="stylesheet" href="style/form.css">
</head>
<body>

<form class="form-card" action="busInfo" method="post">
    <h2>🚍 Add New Bus</h2>
    <p class="subtitle">Enter the bus and route details.</p>

    <div class="grid">
        <div>
            <label for="id">Bus ID</label>
            <input type="text" id="id" name="id" placeholder="e.g. 1" required>
        </div>
        <div>
            <label for="number">Bus Number</label>
            <input type="text" id="number" name="number" placeholder="e.g. IND123-A1" required>
        </div>

        <div>
            <label for="route_id">Route ID</label>
            <input type="text" id="route_id" name="route_id" placeholder="e.g. 1" required>
        </div>
        <div>
            <label for="route_name">Route Name</label>
            <input type="text" id="route_name" name="route_name" placeholder="e.g. City - College" required>
        </div>

        <div>
            <label for="startpoint">Start Point</label>
            <input type="text" id="startpoint" name="startpoint" placeholder="Start point" required>
        </div>
        <div>
            <label for="endpoint">End Point</label>
            <input type="text" id="endpoint" name="endpoint" placeholder="End point" required>
        </div>

        <div class="full">
            <label for="scheduletime">Scheduled Arrival Time</label>
            <input type="time" id="scheduletime" name="scheduletime" required>
        </div>
    </div>

    <button type="submit">Add Bus</button>
    <a class="back-link" href="admin.jsp">&larr; Back to dashboard</a>
</form>

</body>
</html>