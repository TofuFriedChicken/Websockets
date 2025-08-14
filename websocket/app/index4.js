import express from 'express';
import { createServer } from 'node:http';
import { fileURLToPath } from 'node:url';
import { dirname, join } from 'node:path';
import { Server } from 'socket.io';

var app = express();
var server = createServer(app);
var io = new Server(server);

var __dirname = dirname(fileURLToPath(import.meta.url));

app.get('/', (req, res) => {
  res.sendFile(join(__dirname, 'index2.html'));
});

io.on('connection', (socket) => {
  console.log('a user connected');

  socket.on('join', (username) => {
    socket.username = username;
    io.emit('user joined', username);
    console.log(`${username} joined the chat`);
  });

  socket.on('chat message', (msg) => {
    io.emit('chat message', msg);
    console.log('message: ' + msg);
    
    socket.on('disconnect', () => {
  console.log('user disconnected');



  });
});
});


server.listen(7700, () => {
  console.log('server running at http://localhost:7700');
});
