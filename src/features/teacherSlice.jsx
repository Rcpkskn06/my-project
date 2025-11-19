import { createSlice, createAsyncThunk } from "@reduxjs/toolkit";
import axios from "axios";

const API = "http://localhost:8080/teachers";

export const fetchTeachers = createAsyncThunk("teacher/fetch", async () => {
  const res = await axios.get(API);
  return res.data;
});

export const addTeacher = createAsyncThunk("teacher/add", async (data) => {
  const res = await axios.post(API, data);
  return res.data;
});

export const deleteTeacher = createAsyncThunk("teacher/delete", async (id) => {
  await axios.delete(`${API}/${id}`);
  return id;
});

const teacherSlice = createSlice({
  name: "teacher",
  initialState: { teachers: [], loading: false },
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(fetchTeachers.pending, (state) => { state.loading = true; })
      .addCase(fetchTeachers.fulfilled, (state, action) => {
        state.teachers = action.payload;
        state.loading = false;
      })
      .addCase(addTeacher.fulfilled, (state, action) => {
        state.teachers.push(action.payload);
      })
      .addCase(deleteTeacher.fulfilled, (state, action) => {
        state.teachers = state.teachers.filter(t => t.teacherId !== action.payload);
      });
  }
});

export default teacherSlice.reducer;