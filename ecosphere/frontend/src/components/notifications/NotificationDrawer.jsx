import React, { useEffect, useState } from 'react'
import {
  Drawer, Box, Typography, IconButton, List, ListItem, Divider,
  Chip, CircularProgress, Tooltip,
} from '@mui/material'
import { Close, DoneAll, FiberManualRecord, Delete } from '@mui/icons-material'
import { notificationApi } from '../../services/api'
import { useNotifications } from '../../context/NotificationContext'
import { formatDistanceToNow } from 'date-fns'

const TYPE_COLOR = {
  BADGE_UNLOCK: 'warning', CSR_APPROVAL: 'success', CHALLENGE_APPROVAL: 'info',
  POLICY_REMINDER: 'secondary', COMPLIANCE_ISSUE: 'error',
  REWARD_REDEMPTION: 'primary', GENERAL: 'default',
}

export default function NotificationDrawer({ open, onClose }) {
  const [notifications, setNotifications] = useState([])
  const [loading, setLoading] = useState(false)
  const { fetchUnread, clearUnread } = useNotifications()

  useEffect(() => { if (open) loadNotifications() }, [open])

  const loadNotifications = async () => {
    setLoading(true)
    try {
      const res = await notificationApi.list({ page: 0, size: 30 })
      setNotifications(res.data.data.content || [])
    } finally { setLoading(false) }
  }

  const markRead = async (id) => {
    await notificationApi.markRead(id)
    setNotifications(n => n.map(x => x.id === id ? { ...x, isRead: true } : x))
    fetchUnread()
  }

  const markAllRead = async () => {
    await notificationApi.markAllRead()
    setNotifications(n => n.map(x => ({ ...x, isRead: true })))
    clearUnread()
  }

  const deleteNotification = async (id) => {
    await notificationApi.delete(id)
    setNotifications(n => n.filter(x => x.id !== id))
    fetchUnread()
  }

  return (
    <Drawer anchor="right" open={open} onClose={onClose}
      PaperProps={{ sx: { width: { xs: '100%', sm: 400 } } }}>
      <Box sx={{ p: 2, display: 'flex', alignItems: 'center', justifyContent: 'space-between',
        borderBottom: '1px solid rgba(0,0,0,0.1)' }}>
        <Typography variant="h6" fontWeight={700}>Notifications</Typography>
        <Box>
          <Tooltip title="Mark all read">
            <IconButton onClick={markAllRead}><DoneAll /></IconButton>
          </Tooltip>
          <IconButton onClick={onClose}><Close /></IconButton>
        </Box>
      </Box>
      {loading ? (
        <Box sx={{ display: 'flex', justifyContent: 'center', p: 4 }}><CircularProgress size={32} /></Box>
      ) : notifications.length === 0 ? (
        <Box sx={{ p: 4, textAlign: 'center' }}>
          <Typography color="text.secondary">No notifications yet</Typography>
        </Box>
      ) : (
        <List disablePadding sx={{ overflowY: 'auto' }}>
          {notifications.map(n => (
            <React.Fragment key={n.id}>
              <ListItem alignItems="flex-start"
                onClick={() => !n.isRead && markRead(n.id)}
                sx={{ cursor: !n.isRead ? 'pointer' : 'default',
                  bgcolor: n.isRead ? 'transparent' : 'action.hover',
                  '&:hover': { bgcolor: 'action.hover' }, pr: 6 }}
                secondaryAction={
                  <IconButton edge="end" size="small" onClick={() => deleteNotification(n.id)}>
                    <Delete fontSize="small" />
                  </IconButton>
                }
              >
                <Box sx={{ width: '100%' }}>
                  <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 0.5 }}>
                    {!n.isRead && <FiberManualRecord sx={{ fontSize: 10, color: 'primary.main' }} />}
                    <Chip label={n.type?.replace('_', ' ')} size="small"
                      color={TYPE_COLOR[n.type] || 'default'} sx={{ fontSize: 10 }} />
                    <Typography variant="caption" color="text.secondary" sx={{ ml: 'auto' }}>
                      {n.createdAt ? formatDistanceToNow(new Date(n.createdAt), { addSuffix: true }) : ''}
                    </Typography>
                  </Box>
                  <Typography variant="body2" fontWeight={n.isRead ? 400 : 600}>{n.title}</Typography>
                  <Typography variant="caption" color="text.secondary">{n.message}</Typography>
                </Box>
              </ListItem>
              <Divider />
            </React.Fragment>
          ))}
        </List>
      )}
    </Drawer>
  )
}
