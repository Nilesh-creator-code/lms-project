import React from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function Navbar() {
  const { user, logout } = useAuth()
  const navigate = useNavigate()

  function doLogout() {
    logout()
    navigate('/login')
  }

  return (
    <nav className="nav">
      <div className="brand">LMS</div>
      <div className="links">
        {user && user.role === 'student' && <Link to="/student">Student</Link>}
        {user && user.role === 'teacher' && <Link to="/teacher">Teacher</Link>}
        {user && user.role === 'admin' && <Link to="/admin">Admin</Link>}
        {user ? (
          <button onClick={doLogout} className="link-btn">
            Logout
          </button>
        ) : (
          <Link to="/login">Login</Link>
        )}
      </div>
    </nav>
  )
}
