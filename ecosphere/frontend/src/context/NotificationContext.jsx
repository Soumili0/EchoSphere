import React, { createContext, useContext, useState, useEffect, useCallback } from 'react'
import { notificationApi } from '../services/api'
import { useAuth } from './AuthContext'

const NotificationContext = createContext(null)

export function NotificationProvider({ children }) {
  const { isAuthenticated } = useAuth()
  const [unreadCount, setUnreadCount] = useState(0)

  const fetchUnread = useCallback(async () => {
    if (!isAuthenticated) return
    try {
      const res = await notificationApi.getUnreadCount()
      setUnreadCount(res.data.data.unreadCount)
    } catch {}
  }, [isAuthenticated])

  useEffect(() => {
    fetchUnread()
    const interval = setInterval(fetchUnread, 30000)
    return () => clearInterval(interval)
  }, [fetchUnread])

  const clearUnread = () => setUnreadCount(0)

  return (
    <NotificationContext.Provider value={{ unreadCount, fetchUnread, clearUnread }}>
      {children}
    </NotificationContext.Provider>
  )
}

export const useNotifications = () => useContext(NotificationContext)
