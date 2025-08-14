import express from 'express';
import { createServer } from 'node:http';
import { fileURLToPath } from 'node:url';
import { dirname, join } from 'node:path';
import { Server } from 'socket.io';

var app = express();
var server = createServer(app);
var io = new Server(server);

var __dirname = dirname(fileURLToPath(import.meta.url));

app.use(express.static(__dirname));

app.get('/', (req, res) => {
  res.sendFile(join(__dirname, 'benutzername3.html'));
});

app.get('/chat', (req, res) => {
  res.sendFile(join(__dirname, 'index3.html'));
});

io.on('connection', (socket) => {
  console.log('a user connected');

  socket.on('join', (username) => {
    socket.username = username;
    io.emit('user joined', username);
    console.log(`${username} joined the chat`);
  });

  socket.on('chat message', (data) => {
    io.emit('chat message', data);
    console.log(`${data.user}: ${data.message}`);
  });

  socket.on('disconnect', () => {
    if (socket.username) {
      io.emit('user left', socket.username);
      console.log(`${socket.username} disconnected`);
    }
  });
});

server.listen(4400, () => {
  console.log('server running at http://localhost:4400');
});
