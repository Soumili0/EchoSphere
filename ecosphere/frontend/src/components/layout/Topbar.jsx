import React, { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import {
  AppBar, Toolbar, IconButton, Typography, Box, Badge, Avatar,
  Menu, MenuItem, Divider, ListItemIcon, Tooltip,
} from '@mui/material'
import { Menu as MenuIcon, Notifications, Person, Settings, Logout, EmojiEvents } from '@mui/icons-material'
import { useAuth } from '../../context/AuthContext'
import { useNotifications } from '../../context/NotificationContext'
import NotificationDrawer from '../notifications/NotificationDrawer'

export default function Topbar({ onMenuClick }) {
  const navigate = useNavigate()
  const { user, logout } = useAuth()
  const { unreadCount } = useNotifications()
  const [anchorEl, setAnchorEl] = useState(null)
  const [notifOpen, setNotifOpen] = useState(false)

  const handleLogout = async () => {
    setAnchorEl(null)
    await logout()
    navigate('/login')
  }

  return (
    <>
      <AppBar position="fixed" elevation={0} sx={{
        bgcolor: 'white', color: 'text.primary',
        borderBottom: '1px solid rgba(0,0,0,0.08)', zIndex: t => t.zIndex.drawer + 1,
      }}>
        <Toolbar>
          <IconButton onClick={onMenuClick} edge="start" sx={{ mr: 2 }}><MenuIcon /></IconButton>
          <Typography variant="h6" fontWeight={700} color="primary" sx={{ flexGrow: 1 }}>
            EcoSphere
          </Typography>
          <Box sx={{ display: 'flex', alignItems: 'center', mr: 2, gap: 0.5,
            bgcolor: 'warning.light', px: 1.5, py: 0.5, borderRadius: 10 }}>
            <EmojiEvents sx={{ fontSize: 18, color: 'warning.dark' }} />
            <Typography variant="body2" fontWeight={700} color="warning.dark">
              {user?.xpPoints ?? 0} XP
            </Typography>
          </Box>
          <Tooltip title="Notifications">
            <IconButton onClick={() => setNotifOpen(true)}>
              <Badge badgeContent={unreadCount} color="error" max={99}>
                <Notifications />
              </Badge>
            </IconButton>
          </Tooltip>
          <Tooltip title="Account">
            <IconButton onClick={e => setAnchorEl(e.currentTarget)} sx={{ ml: 1 }}>
              <Avatar src={user?.avatarUrl} sx={{ width: 36, height: 36, bgcolor: 'primary.main' }}>
                {user?.fullName?.[0]}
              </Avatar>
            </IconButton>
          </Tooltip>
          <Menu anchorEl={anchorEl} open={Boolean(anchorEl)} onClose={() => setAnchorEl(null)}
            transformOrigin={{ horizontal: 'right', vertical: 'top' }}
            anchorOrigin={{ horizontal: 'right', vertical: 'bottom' }}
            PaperProps={{ sx: { mt: 1, minWidth: 180 } }}>
            <Box sx={{ px: 2, py: 1 }}>
              <Typography variant="body2" fontWeight={600}>{user?.fullName}</Typography>
              <Typography variant="caption" color="text.secondary">{user?.email}</Typography>
            </Box>
            <Divider />
            <MenuItem onClick={() => { setAnchorEl(null); navigate('/profile') }}>
              <ListItemIcon><Person fontSize="small" /></ListItemIcon>Profile
            </MenuItem>
            <MenuItem onClick={() => { setAnchorEl(null); navigate('/settings') }}>
              <ListItemIcon><Settings fontSize="small" /></ListItemIcon>Settings
            </MenuItem>
            <Divider />
            <MenuItem onClick={handleLogout} sx={{ color: 'error.main' }}>
              <ListItemIcon><Logout fontSize="small" color="error" /></ListItemIcon>Logout
            </MenuItem>
          </Menu>
        </Toolbar>
      </AppBar>
      <NotificationDrawer open={notifOpen} onClose={() => setNotifOpen(false)} />
    </>
  )
}
