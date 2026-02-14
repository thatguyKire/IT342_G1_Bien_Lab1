import { useState } from 'react'
import './App.css'
import Login from './components/Login'
import Register from './components/Register'
import Dashboard from './components/Dashboard'

function App() {
  const [currentPage, setCurrentPage] = useState('login') // 'login', 'register', 'dashboard'
  const [isAuthenticated, setIsAuthenticated] = useState(false)
  const [userData, setUserData] = useState(null)

  const handleLoginSuccess = (userInfo) => {
    setUserData(userInfo)
    setIsAuthenticated(true)
    setCurrentPage('dashboard')
  }

  const handleLogout = () => {
    setUserData(null)
    setIsAuthenticated(false)
    setCurrentPage('login')
  }

  const navigateToRegister = () => {
    setCurrentPage('register')
  }

  const navigateToLogin = () => {
    setCurrentPage('login')
  }

  return (
    <>
      {!isAuthenticated ? (
        <>
          {currentPage === 'login' && (
            <Login onLoginSuccess={handleLoginSuccess} onNavigateToRegister={navigateToRegister} />
          )}
          {currentPage === 'register' && (
            <Register onRegisterSuccess={navigateToLogin} onNavigateToLogin={navigateToLogin} />
          )}
        </>
      ) : (
        <Dashboard userData={userData} onLogout={handleLogout} />
      )}
    </>
  )
}

export default App
