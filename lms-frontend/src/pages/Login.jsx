import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function Login() {
  const [role, setRole] = useState('student')
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const [error, setError] = useState(null)
  const auth = useAuth()
  const navigate = useNavigate()

  async function onSubmit(e) {
    e.preventDefault()
    const res = auth.login({ role, email, password })
    if (res.ok) {
      if (role === 'admin') navigate('/admin')
      else if (role === 'teacher') navigate('/teacher')
      else navigate('/student')
    } else {
      setError(res.message || 'Login failed')
    }
  }

  return (
    <div className="page login">
      <h2>LMS Login</h2>
      <form onSubmit={onSubmit} className="card">
        <label>Role</label>
        <select value={role} onChange={(e) => setRole(e.target.value)}>
          <option value="student">Student</option>
          <option value="teacher">Teacher</option>
          <option value="admin">Admin</option>
        </select>

        <label>Email</label>
        <input value={email} onChange={(e) => setEmail(e.target.value)} />

        <label>Password</label>
        <input type="password" value={password} onChange={(e) => setPassword(e.target.value)} />

        <button type="submit">Sign in</button>
        {error && <p className="error">{error}</p>}

        <div className="note">
          <strong>Admin credential</strong>: email `admin@lms.com`, password `admin123`
        </div>
      </form>
    </div>
  )
}
