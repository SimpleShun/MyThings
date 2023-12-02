<?php
// Your logic to fetch data
$data = array('message' => 'Hello from the server!');
header('Content-Type: application/json');
echo json_encode($data);