import React from "react";
import { BrowserRouter, Routes, Route } from "react-router-dom";
import TeacherPage from "./pages/TeacherPage.jsx";
import TeacherDetailPage from "./pages/TeacherDetailPage.jsx";

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<TeacherPage />} />
        <Route path="/teacher/:id" element={<TeacherDetailPage />} />
      </Routes>
    </BrowserRouter>
  );
}

export default App;
