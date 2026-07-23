import React from 'react'
import { Card, CardContent, Box, Typography, Skeleton } from '@mui/material'

export default function StatCard({ title, value, subtitle, icon, color = 'primary.main', loading }) {
  return (
    <Card sx={{ height: '100%' }}>
      <CardContent sx={{ p: 3 }}>
        <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start' }}>
          <Box sx={{ flex: 1 }}>
            <Typography variant="body2" color="text.secondary" fontWeight={500} mb={1}>{title}</Typography>
            {loading
              ? <Skeleton width={80} height={40} />
              : <Typography variant="h4" fontWeight={800} color={color}>{value}</Typography>
            }
            {subtitle && (
              <Typography variant="caption" color="text.secondary" mt={0.5} display="block">{subtitle}</Typography>
            )}
          </Box>
          <Box sx={{
            bgcolor: color, borderRadius: 2, p: 1.5, color: 'white',
            ml: 2, display: 'flex', alignItems: 'center', justifyContent: 'center', opacity: 0.85,
          }}>
            {icon}
          </Box>
        </Box>
      </CardContent>
    </Card>
  )
}
