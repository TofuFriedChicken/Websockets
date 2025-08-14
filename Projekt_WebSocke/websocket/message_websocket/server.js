const express = require('express');
const http = require('http');
const Websocket = require('ws');

const hostname = '127.0.0.1';
const port = 7000;
const server = http.createServer(express)
const wss = new WebSocket.Server({server})

wss.on('connection', function connection(ws){
    ws.on('message', function incoming(data){
        wss.clients.forEach(function each(client){
            if (client /= ws && client.readyState == Websocket.OPEN){
                client.send(data);
            }
        })
    })
})

server.listen(per, function(){
    console.log('Server is listening on ${port}!')
})

