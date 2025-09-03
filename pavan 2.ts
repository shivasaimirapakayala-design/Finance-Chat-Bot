import React, { useState, useEffect } from "react";

const DashboardComponent = ({ username }) => {
  const [messages, setMessages] = useState([]);
  const [input, setInput] = useState("");

  useEffect(() => {
    fetch(`http://localhost:8080/api/chat/history/${username}`)
      .then((res) => res.json())
      .then((data) => setMessages(data));
  }, [username]);

  const sendMessage = async () => {
    const response = await fetch("http://localhost:8080/api/chat", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ username, message: input }),
    });
    const data = await response.json();
    setMessages([...messages, { role: "user", text: input }, { role: "bot", text: data.reply }]);
    setInput("");
  };

  return (
    <div>
      <h1>Welcome {username}</h1>
      <div>
        {messages.map((msg, i) => (
          <p key={i}><b>{msg.role}:</b> {msg.text}</p>
        ))}
      </div>
      <input value={input} onChange={(e) => setInput(e.target.value)} />
      <button onClick={sendMessage}>Send</button>
    </div>
  );
};

export default DashboardComponent;
