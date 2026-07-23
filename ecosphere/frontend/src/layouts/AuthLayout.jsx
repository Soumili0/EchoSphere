import React from 'react'
import { Outlet } from 'react-router-dom'
import { Box, Paper, Typography } from '@mui/material'
import { Nature as EcoIcon } from '@mui/icons-material'

export default function AuthLayout() {
  return (
    <Box sx={{
      minHeight: '100vh', display: 'flex', alignItems: 'center', justifyContent: 'center',
      background: 'linear-gradient(135deg, #1b5e20 0%, #1565c0 100%)', p: 2,
    }}>
      <Box sx={{ width: '100%', maxWidth: 440 }}>
        <Box sx={{ textAlign: 'center', mb: 4, color: 'white' }}>
          <EcoIcon sx={{ fontSize: 48, mb: 1 }} />
          <Typography variant="h4" fontWeight={800} letterSpacing={1}>EcoSphere</Typography>
          <Typography variant="body2" sx={{ opacity: 0.85, mt: 0.5 }}>ESG Management Platform</Typography>
        </Box>
        <Paper elevation={6} sx={{ p: 4, borderRadius: 3 }}>
          <Outlet />
        </Paper>
      </Box>
    </Box>
  )
}
