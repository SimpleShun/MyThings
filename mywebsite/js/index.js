const http = require('http');
const fs = require('fs');
const path = require('path');

// Create a server
const server = http.createServer((req, res) => {
  // Set the content type as HTML
  res.writeHead(200, { 'Content-Type': 'text/html' });

  // Check if the requested URL is for the root path
  if (req.url === '/' && req.method === 'GET') {
    // Read the content of index.html file
    const filePath = path.join(__dirname, '../html/index.html');
    fs.readFile(filePath, 'utf8', (err, content) => {
      if (err) {
        res.writeHead(500);
        res.end('Error loading HTML file');
      } else {
        // Send the HTML content as the response
        res.end(content);
      }
    });
  } else {
    // Respond with a not found message for other endpoints
    res.writeHead(404, { 'Content-Type': 'text/plain' });
    res.end('Endpoint not found');
  }
});

// Define the port to listen on
const PORT = process.env.PORT || 3000;

// Start the server and listen on the defined port
server.listen(PORT, () => {
  console.log(`Server is running on port ${PORT}`);
});
