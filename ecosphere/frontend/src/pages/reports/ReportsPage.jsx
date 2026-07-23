import React, { useState } from 'react'
import {
  Box, Card, CardContent, Grid, Typography, Button, Divider, CircularProgress, Alert,
} from '@mui/material'
import { Download, TableChart, BarChart } from '@mui/icons-material'
import { reportApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'

function downloadBlob(data, filename, type) {
  const url = window.URL.createObjectURL(new Blob([data], { type }))
  const a = document.createElement('a')
  a.href = url
  a.download = filename
  a.click()
  window.URL.revokeObjectURL(url)
}

export default function ReportsPage() {
  const [loading, setLoading] = useState({})
  const [error, setError] = useState('')

  const run = async (key, fn, filename, type) => {
    setLoading(l => ({ ...l, [key]: true }))
    setError('')
    try {
      const res = await fn()
      downloadBlob(res.data, filename, type)
    } catch { setError('Failed to generate report. Please try again.') }
    finally { setLoading(l => ({ ...l, [key]: false })) }
  }

  const reports = [
    {
      group: 'Environmental',
      color: '#2e7d32',
      icon: <BarChart />,
      items: [
        { key: 'envExcel', label: 'Carbon Transactions – Excel', fn: () => reportApi.envExcel({}), file: 'environmental-report.xlsx', type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' },
        { key: 'envCsv',   label: 'Carbon Transactions – CSV',   fn: () => reportApi.envCsv({}),   file: 'environmental-report.csv', type: 'text/csv' },
      ],
    },
    {
      group: 'Department Scores',
      color: '#1565c0',
      icon: <TableChart />,
      items: [
        { key: 'deptExcel', label: 'Dept ESG Scores – Excel', fn: () => reportApi.deptScoreExcel({}), file: 'dept-scores.xlsx', type: 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet' },
      ],
    },
    {
      group: 'Gamification',
      color: '#e65100',
      icon: <TableChart />,
      items: [
        { key: 'lbCsv', label: 'XP Leaderboard – CSV', fn: () => reportApi.leaderboardCsv(), file: 'leaderboard.csv', type: 'text/csv' },
      ],
    },
  ]

  return (
    <Box>
      <PageHeader title="Reports" subtitle="Download ESG reports in Excel and CSV formats"
        breadcrumbs={[{ label: 'Reports', path: '/reports' }]} />
      {error && <Alert severity="error" sx={{ mb: 3 }}>{error}</Alert>}
      <Grid container spacing={3}>
        {reports.map(group => (
          <Grid item xs={12} md={4} key={group.group}>
            <Card>
              <CardContent>
                <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 2 }}>
                  <Box sx={{ color: group.color }}>{group.icon}</Box>
                  <Typography variant="h6" fontWeight={700}>{group.group}</Typography>
                </Box>
                <Divider sx={{ mb: 2 }} />
                {group.items.map(item => (
                  <Button key={item.key} fullWidth variant="outlined" startIcon={
                    loading[item.key] ? <CircularProgress size={16} /> : <Download />
                  } disabled={loading[item.key]}
                    onClick={() => run(item.key, item.fn, item.file, item.type)}
                    sx={{ mb: 1, justifyContent: 'flex-start' }}>
                    {item.label}
                  </Button>
                ))}
              </CardContent>
            </Card>
          </Grid>
        ))}
      </Grid>
    </Box>
  )
}
