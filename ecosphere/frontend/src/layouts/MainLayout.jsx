import React, { useState } from 'react'
import { Outlet } from 'react-router-dom'
import { Box, Toolbar, useMediaQuery, useTheme } from '@mui/material'
import Sidebar from '../components/layout/Sidebar'
import Topbar from '../components/layout/Topbar'

const DRAWER_WIDTH = 260

export default function MainLayout() {
  const theme = useTheme()
  const isMobile = useMediaQuery(theme.breakpoints.down('md'))
  const [sidebarOpen, setSidebarOpen] = useState(!isMobile)

  return (
    <Box sx={{ display: 'flex', minHeight: '100vh' }}>
      <Sidebar open={sidebarOpen} drawerWidth={DRAWER_WIDTH} onClose={() => setSidebarOpen(o => !o)} />
      <Box component="main" sx={{
        flexGrow: 1, minWidth: 0, display: 'flex', flexDirection: 'column',
        ml: { md: sidebarOpen ? `${DRAWER_WIDTH}px` : 0 },
        transition: theme.transitions.create('margin', {
          easing: theme.transitions.easing.sharp,
          duration: theme.transitions.duration.leavingScreen,
        }),
      }}>
        <Topbar onMenuClick={() => setSidebarOpen(o => !o)} />
        <Toolbar />
        <Box sx={{ p: { xs: 2, md: 3 }, flexGrow: 1 }}>
          <Outlet />
        </Box>
      </Box>
    </Box>
  )
}
