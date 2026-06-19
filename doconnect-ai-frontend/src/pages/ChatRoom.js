import { useEffect, useState, useRef } from "react";
import SockJS from "sockjs-client";
import { Client } from "@stomp/stompjs";
import Navbar from "../components/Navbar";

function ChatRoom() {

  const [messages, setMessages] = useState([]);
  const [message, setMessage] = useState("");

  const clientRef = useRef(null);

  useEffect(() => {

    const socket = new SockJS("http://localhost:8080/chat");

    const client = new Client({
      webSocketFactory: () => socket,
      reconnectDelay: 5000,

      onConnect: () => {

        console.log("Connected to WebSocket");

        client.subscribe("/topic/messages", (msg) => {

          const receivedMessage = JSON.parse(msg.body);

          setMessages((prev) => [
            ...prev,
            receivedMessage
          ]);
        });
      },

      onStompError: (frame) => {
        console.error(frame);
      }
    });

    client.activate();

    clientRef.current = client;

    return () => {
      client.deactivate();
    };

  }, []);

  const sendMessage = () => {

    if (!message.trim()) return;

    const chatMessage = {
      sender: "Mallikharjun",
      content: message
    };

    clientRef.current.publish({
      destination: "/app/chat",
      body: JSON.stringify(chatMessage)
    });

    setMessage("");
  };

  return (
    <>
      <Navbar />

      <div className="container mt-4">

        <h1>Real-Time Discussion Chat</h1>

        <div
          className="card p-3"
          style={{
            height: "400px",
            overflowY: "auto"
          }}
        >
          {messages.map((msg, index) => (
            <div key={index}>
              <strong>{msg.sender}: </strong>
              {msg.content}
            </div>
          ))}
        </div>

        <div className="mt-3">

          <input
            type="text"
            className="form-control"
            placeholder="Type your message..."
            value={message}
            onChange={(e) =>
              setMessage(e.target.value)
            }
          />

          <button
            className="btn btn-primary mt-2"
            onClick={sendMessage}
          >
            Send
          </button>

        </div>

      </div>
    </>
  );
}

export default ChatRoom;