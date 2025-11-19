import React, { useEffect, useState } from "react";
import axios from "axios";

function TeacherDetailPage({ teacherId, navigate }) {
  const [teacher, setTeacher] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  useEffect(() => {
    if (!teacherId) return;

    // Backend URL'ini kendi Spring Boot API adresine göre değiştir
    axios
      .get(`http://localhost:8080/api/teachers/${teacherId}`)
      .then((res) => {
        setTeacher(res.data);
        setLoading(false);
      })
      .catch((err) => {
        console.error(err);
        setError("Öğretmen detayları yüklenirken bir hata oluştu.");
        setLoading(false);
      });
  }, [teacherId]);

  if (loading) return <p>Yükleniyor...</p>;
  if (error) return <p>{error}</p>;
  if (!teacher) return <p>Öğretmen bulunamadı</p>;

  return (
    <div style={{ padding: "20px" }}>
      <h1>Teacher Detail Page</h1>
      <p><strong>ID:</strong> {teacher.id}</p>
      <p><strong>Ad:</strong> {teacher.name}</p>
      <h3>Öğrenciler</h3>
      {teacher.students && teacher.students.length > 0 ? (
        <ul>
          {teacher.students.map((student) => (
            <li key={student.id}>
              {student.fullName} - {student.classRoom} - Not: {student.grade}
            </li>
          ))}
        </ul>
      ) : (
        <p>Öğrenci bulunamadı.</p>
      )}
      <button onClick={() => navigate("/")}>Geri</button>
    </div>
  );
}
export default TeacherDetailPage;


