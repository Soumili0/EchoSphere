import React, { useEffect, useState } from 'react'
import {
  Box, Button, Grid, Card, CardContent, Typography, LinearProgress,
  Chip, CircularProgress,
} from '@mui/material'
import { Add, Flag } from '@mui/icons-material'
import { environmentalApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

export default function EnvironmentalGoalsPage() {
  const [goals, setGoals] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    environmentalApi.listGoals({ page: 0, size: 20 })
      .then(res => setGoals(res.data.data.content || []))
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [])

  return (
    <Box>
      <PageHeader title="Environmental Goals" subtitle="Set and track sustainability targets"
        breadcrumbs={[{ label: 'Environmental', path: '/environmental' }, { label: 'Goals', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Add Goal</Button>} />
      {loading ? <Box sx={{ textAlign: 'center', py: 4 }}><CircularProgress /></Box> : (
        <Grid container spacing={3}>
          {goals.length === 0 ? (
            <Grid item xs={12}><Typography color="text.secondary" textAlign="center">No goals defined yet.</Typography></Grid>
          ) : goals.map(goal => (
            <Grid item xs={12} md={6} lg={4} key={goal.id}>
              <Card>
                <CardContent>
                  <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 1 }}>
                    <Flag color="primary" />
                    <StatusChip status={goal.status} />
                  </Box>
                  <Typography variant="h6" fontWeight={700} mb={0.5}>{goal.title}</Typography>
                  <Typography variant="caption" color="text.secondary" mb={2} display="block">
                    {goal.metricType?.replace('_', ' ')} · {goal.unit}
                  </Typography>
                  <Box sx={{ mb: 1 }}>
                    <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 0.5 }}>
                      <Typography variant="body2">Progress</Typography>
                      <Typography variant="body2" fontWeight={700} color="primary">
                        {(goal.progressPercent ?? 0).toFixed(1)}%
                      </Typography>
                    </Box>
                    <LinearProgress variant="determinate" value={Math.min(goal.progressPercent ?? 0, 100)}
                      sx={{ height: 8, borderRadius: 4 }} />
                  </Box>
                  <Typography variant="caption" color="text.secondary">
                    {Number(goal.currentValue).toFixed(2)} / {Number(goal.targetValue).toFixed(2)} {goal.unit}
                  </Typography>
                  {goal.departmentName && (
                    <Chip label={goal.departmentName} size="small" sx={{ mt: 1 }} />
                  )}
                </CardContent>
              </Card>
            </Grid>
          ))}
        </Grid>
      )}
    </Box>
  )
}
