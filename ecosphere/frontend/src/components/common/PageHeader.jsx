import React from 'react'
import { Box, Typography, Breadcrumbs, Link } from '@mui/material'
import { useNavigate } from 'react-router-dom'

export default function PageHeader({ title, subtitle, breadcrumbs = [], action }) {
  const navigate = useNavigate()
  return (
    <Box sx={{ mb: 3 }}>
      {breadcrumbs.length > 0 && (
        <Breadcrumbs sx={{ mb: 1 }}>
          {breadcrumbs.map((b, i) => (
            i < breadcrumbs.length - 1
              ? <Link key={i} component="button" variant="body2" onClick={() => navigate(b.path)} underline="hover" color="inherit">{b.label}</Link>
              : <Typography key={i} variant="body2" color="text.primary">{b.label}</Typography>
          ))}
        </Breadcrumbs>
      )}
      <Box sx={{ display: 'flex', alignItems: 'center', justifyContent: 'space-between', flexWrap: 'wrap', gap: 2 }}>
        <Box>
          <Typography variant="h5" fontWeight={700}>{title}</Typography>
          {subtitle && <Typography variant="body2" color="text.secondary" mt={0.5}>{subtitle}</Typography>}
        </Box>
        {action && <Box>{action}</Box>}
      </Box>
    </Box>
  )
}
