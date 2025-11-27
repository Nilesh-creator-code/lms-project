import React from 'react'
import './App.css'
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { AuthProvider } from './context/AuthContext.jsx'


function App() {
  return (
    <AuthProvider>
      <BrowserRouter>
      <h1>Welcome to the lms </h1>
      </BrowserRouter>
    </AuthProvider>
  )
}

export default App
