import React, { useEffect, useState } from 'react'
import {
  Box, Button, Grid, Card, CardContent, CardActions, Typography,
  Chip, CircularProgress,
} from '@mui/material'
import { Add, CardGiftcard } from '@mui/icons-material'
import { gamificationApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'
import { useAuth } from '../../context/AuthContext'

export default function RewardsPage() {
  const { user } = useAuth()
  const [rewards, setRewards] = useState([])
  const [loading, setLoading] = useState(true)

  const load = async () => {
    setLoading(true)
    try {
      const res = await gamificationApi.listRewards({ status: 'ACTIVE', page: 0, size: 20 })
      setRewards(res.data.data.content || [])
    } finally { setLoading(false) }
  }

  useEffect(() => { load() }, [])

  const handleRedeem = async (id, pointsRequired) => {
    if ((user?.xpPoints ?? 0) < pointsRequired) {
      alert(`Insufficient points. You have ${user?.xpPoints ?? 0} but need ${pointsRequired}.`)
      return
    }
    if (!window.confirm(`Redeem for ${pointsRequired} points?`)) return
    try {
      await gamificationApi.redeemReward(id)
      alert('Reward redeemed!')
      load()
    } catch (err) {
      alert(err.response?.data?.message || 'Redemption failed.')
    }
  }

  return (
    <Box>
      <PageHeader title="Rewards" subtitle={`Redeem your points for rewards · You have ${user?.xpPoints ?? 0} pts`}
        breadcrumbs={[{ label: 'Gamification', path: '/gamification/challenges' }, { label: 'Rewards', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Add Reward</Button>} />
      {loading ? <Box sx={{ textAlign: 'center', py: 4 }}><CircularProgress /></Box> : (
        <Grid container spacing={3}>
          {rewards.length === 0
            ? <Grid item xs={12}><Typography color="text.secondary" textAlign="center">No rewards available.</Typography></Grid>
            : rewards.map(r => (
              <Grid item xs={12} sm={6} md={4} key={r.id}>
                <Card sx={{ height: '100%', display: 'flex', flexDirection: 'column' }}>
                  <CardContent sx={{ flex: 1 }}>
                    <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 1 }}>
                      <CardGiftcard color="secondary" />
                      <StatusChip status={r.status} />
                    </Box>
                    <Typography variant="h6" fontWeight={700} mb={1}>{r.name}</Typography>
                    <Typography variant="body2" color="text.secondary" mb={2}>{r.description}</Typography>
                    <Chip label={`${r.pointsRequired} Points Required`} color="warning" />
                    <Typography variant="caption" color="text.secondary" display="block" mt={1}>
                      Stock: {r.stock} remaining
                    </Typography>
                    {r.expiryDate && (
                      <Typography variant="caption" color="text.secondary">Expires: {r.expiryDate}</Typography>
                    )}
                  </CardContent>
                  <CardActions sx={{ px: 2, pb: 2 }}>
                    <Button variant="contained" fullWidth color="secondary"
                      disabled={r.stock === 0 || (user?.xpPoints ?? 0) < r.pointsRequired}
                      onClick={() => handleRedeem(r.id, r.pointsRequired)}>
                      Redeem
                    </Button>
                  </CardActions>
                </Card>
              </Grid>
            ))
          }
        </Grid>
      )}
    </Box>
  )
}
