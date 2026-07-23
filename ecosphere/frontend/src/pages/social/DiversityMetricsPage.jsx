import React, { useEffect, useState } from 'react'
import { Box, Button, Card, Grid, CardContent, Typography, CircularProgress } from '@mui/material'
import { Add, Diversity3 } from '@mui/icons-material'
import { PieChart, Pie, Cell, Tooltip, Legend, ResponsiveContainer } from 'recharts'
import { socialApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'

const COLORS = ['#1565c0', '#e91e63', '#9c27b0']

export default function DiversityMetricsPage() {
  const [metrics, setMetrics] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    socialApi.listDiversity({}).then(res => setMetrics(res.data.data || []))
      .catch(console.error).finally(() => setLoading(false))
  }, [])

  return (
    <Box>
      <PageHeader title="Diversity Metrics" subtitle="Gender and workforce diversity statistics"
        breadcrumbs={[{ label: 'Social', path: '/social/csr-activities' }, { label: 'Diversity', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Add Metric</Button>} />
      {loading ? <Box sx={{ textAlign: 'center', py: 4 }}><CircularProgress /></Box> : (
        <Grid container spacing={3}>
          {metrics.length === 0
            ? <Grid item xs={12}><Typography color="text.secondary" textAlign="center">No diversity metrics recorded.</Typography></Grid>
            : metrics.map(m => (
              <Grid item xs={12} md={6} lg={4} key={m.id}>
                <Card>
                  <CardContent>
                    <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, mb: 1 }}>
                      <Diversity3 color="secondary" />
                      <Typography variant="h6" fontWeight={700}>
                        {m.departmentName || 'Company-wide'} – {m.periodYear}{m.periodQuarter ? ` Q${m.periodQuarter}` : ''}
                      </Typography>
                    </Box>
                    <Typography variant="body2" color="text.secondary" mb={2}>Total: {m.totalEmployees} employees</Typography>
                    <ResponsiveContainer width="100%" height={180}>
                      <PieChart>
                        <Pie data={[
                          { name: 'Male', value: m.maleCount },
                          { name: 'Female', value: m.femaleCount },
                          { name: 'Other', value: m.otherCount },
                        ]} cx="50%" cy="50%" outerRadius={65} dataKey="value">
                          {COLORS.map((c, i) => <Cell key={i} fill={c} />)}
                        </Pie>
                        <Tooltip />
                        <Legend />
                      </PieChart>
                    </ResponsiveContainer>
                    {m.genderDiversityPercent != null && (
                      <Typography variant="caption" color="success.main" fontWeight={700}>
                        Gender Diversity: {m.genderDiversityPercent.toFixed(1)}%
                      </Typography>
                    )}
                  </CardContent>
                </Card>
              </Grid>
            ))
          }
        </Grid>
      )}
    </Box>
  )
}
