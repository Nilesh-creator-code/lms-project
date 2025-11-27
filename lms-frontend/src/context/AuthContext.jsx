import React, { createContext, useContext, useEffect, useState } from 'react'

const AuthContext = createContext()

const ADMIN_CREDENTIAL = { email: 'admin@lms.com', password: 'admin123' }

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null)
  const [requests, setRequests] = useState([])

  useEffect(() => {
    const s = localStorage.getItem('lms_user')
    const r = localStorage.getItem('lms_requests')
    if (s) setUser(JSON.parse(s))
    if (r) setRequests(JSON.parse(r))
  }, [])

  useEffect(() => {
    localStorage.setItem('lms_requests', JSON.stringify(requests))
  }, [requests])

  function login({ role, email, password }) {
    // Admin must use exact admin credential
    if (role === 'admin') {
      if (email === ADMIN_CREDENTIAL.email && password === ADMIN_CREDENTIAL.password) {
        const u = { role: 'admin', email }
        setUser(u)
        localStorage.setItem('lms_user', JSON.stringify(u))
        return { ok: true }
      }
      return { ok: false, message: 'Invalid admin credentials' }
    }

    // For students and teachers accept any non-empty credentials
    if (!email || !password) return { ok: false, message: 'Enter email and password' }
    const u = { role, email }
    setUser(u)
    localStorage.setItem('lms_user', JSON.stringify(u))
    return { ok: true }
  }

  function logout() {
    setUser(null)
    localStorage.removeItem('lms_user')
  }

  function addRequest({ title, author, requestedBy }) {
    const newReq = {
      id: Date.now().toString(),
      title,
      author,
      requestedBy,
      status: 'pending',
      createdAt: new Date().toISOString(),
    }
    setRequests((s) => [newReq, ...s])
    return newReq
  }

  function updateRequest(id, patch) {
    setRequests((s) => s.map((r) => (r.id === id ? { ...r, ...patch } : r)))
  }

  return (
    <AuthContext.Provider value={{ user, login, logout, requests, addRequest, updateRequest }}>
      {children}
    </AuthContext.Provider>
  )
}

export function useAuth() {
  return useContext(AuthContext)
}

export default AuthContext
