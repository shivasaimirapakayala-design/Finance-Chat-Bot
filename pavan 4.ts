import React from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import LoginComponent from "../components/LoginComponent";
import DashboardComponent from "../components/DashboardComponent";

const App = () => {
  const username = localStorage.getItem("username");
  return (
    <Router>
      <Routes>
        <Route path="/" element={<LoginComponent />} />
        <Route path="/dashboard" element={<DashboardComponent username={username} />} />
      </Routes>
    </Router>
  );
};

export default App;
