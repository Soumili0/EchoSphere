import React, { createContext, useContext, useState, useEffect, useCallback } from 'react'
import { authApi } from '../services/api'

const AuthContext = createContext(null)

export function AuthProvider({ children }) {
  const [user, setUser] = useState(null)
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    const stored = localStorage.getItem('ecosphere_user')
    if (stored) {
      try { setUser(JSON.parse(stored)) } catch { localStorage.removeItem('ecosphere_user') }
    }
    setLoading(false)
  }, [])

  const login = useCallback(async (email, password) => {
    const res = await authApi.login({ email, password })
    const data = res.data.data
    localStorage.setItem('ecosphere_access_token', data.accessToken)
    localStorage.setItem('ecosphere_refresh_token', data.refreshToken)
    const userInfo = {
      id: data.userId, employeeId: data.employeeId, email: data.email,
      fullName: data.fullName, role: data.role, departmentId: data.departmentId,
      departmentName: data.departmentName, avatarUrl: data.avatarUrl, xpPoints: data.xpPoints,
    }
    localStorage.setItem('ecosphere_user', JSON.stringify(userInfo))
    setUser(userInfo)
    return data
  }, [])

  const logout = useCallback(async () => {
    const refreshToken = localStorage.getItem('ecosphere_refresh_token')
    try { if (refreshToken) await authApi.logout({ refreshToken }) } catch {}
    localStorage.removeItem('ecosphere_access_token')
    localStorage.removeItem('ecosphere_refresh_token')
    localStorage.removeItem('ecosphere_user')
    setUser(null)
  }, [])

  const updateUser = useCallback((updates) => {
    setUser(prev => {
      const updated = { ...prev, ...updates }
      localStorage.setItem('ecosphere_user', JSON.stringify(updated))
      return updated
    })
  }, [])

  const value = {
    user, loading, login, logout, updateUser,
    isAuthenticated: !!user,
    isAdmin: user?.role === 'SUPER_ADMIN' || user?.role === 'ADMIN',
    isEsgManager: user?.role === 'ESG_MANAGER',
    isHrManager: user?.role === 'HR_MANAGER',
    isAuditor: user?.role === 'AUDITOR',
  }
  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

export const useAuth = () => {
  const ctx = useContext(AuthContext)
  if (!ctx) throw new Error('useAuth must be used within AuthProvider')
  return ctx
}
