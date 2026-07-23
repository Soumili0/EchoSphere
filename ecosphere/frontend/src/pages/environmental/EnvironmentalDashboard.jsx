import React, { useEffect, useState } from 'react'
import { Grid, Box, Card, CardContent, Typography, CircularProgress } from '@mui/material'
import { BarChart, Bar, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer, LineChart, Line } from 'recharts'
import { dashboardApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'

export default function EnvironmentalDashboard() {
  const [data, setData] = useState(null)
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    dashboardApi.environmental({}).then(res => setData(res.data.data))
      .catch(console.error).finally(() => setLoading(false))
  }, [])

  return (
    <Box>
      <PageHeader title="Environmental Dashboard" subtitle="Carbon emissions and sustainability goals overview"
        breadcrumbs={[{ label: 'Environmental', path: '/environmental' }]} />
      <Grid container spacing={3}>
        <Grid item xs={12} md={6}>
          <Card>
            <CardContent>
              <Typography variant="h6" fontWeight={700} mb={2}>Monthly Emissions Trend</Typography>
              {loading ? <CircularProgress size={28} /> : !data?.monthlyEmissions?.length
                ? <Typography color="text.secondary">No data available yet</Typography>
                : (
                  <ResponsiveContainer width="100%" height={240}>
                    <LineChart data={(data.monthlyEmissions || []).map(([yr, mo, total]) =>
                      ({ period: `${yr}-${mo}`, emissions: Number(total).toFixed(2) }))}>
                      <CartesianGrid strokeDasharray="3 3" />
                      <XAxis dataKey="period" tick={{ fontSize: 11 }} />
                      <YAxis />
                      <Tooltip />
                      <Line type="monotone" dataKey="emissions" stroke="#2e7d32" strokeWidth={2} dot={false} />
                    </LineChart>
                  </ResponsiveContainer>
                )}
            </CardContent>
          </Card>
        </Grid>
        <Grid item xs={12} md={6}>
          <Card>
            <CardContent>
              <Typography variant="h6" fontWeight={700} mb={2}>Total Emissions This Year</Typography>
              {loading ? <CircularProgress size={28} /> : (
                <Box sx={{ textAlign: 'center', py: 4 }}>
                  <Typography variant="h3" fontWeight={800} color="primary">
                    {data?.totalYearEmissions ? `${(Number(data.totalYearEmissions) / 1000).toFixed(2)}t` : '—'}
                  </Typography>
                  <Typography variant="body2" color="text.secondary" mt={1}>kgCO2e total</Typography>
                </Box>
              )}
            </CardContent>
          </Card>
        </Grid>
      </Grid>
    </Box>
  )
}
