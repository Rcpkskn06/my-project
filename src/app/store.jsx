import { configureStore } from "@reduxjs/toolkit";
import teacherReducer from "../features/teacherSlice";

export const store = configureStore({
  reducer: {
    teacher: teacherReducer,
  },
});

export default store;

