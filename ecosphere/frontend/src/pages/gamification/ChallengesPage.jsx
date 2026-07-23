import React, { useEffect, useState } from 'react'
import {
  Box, Button, Grid, Card, CardContent, CardActions, Typography,
  Chip, CircularProgress, LinearProgress,
} from '@mui/material'
import { Add, Star } from '@mui/icons-material'
import { gamificationApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

const DIFF_COLOR = { EASY: 'success', MEDIUM: 'warning', HARD: 'error', EXPERT: 'secondary' }

export default function ChallengesPage() {
  const [challenges, setChallenges] = useState([])
  const [loading, setLoading] = useState(true)

  const load = async () => {
    setLoading(true)
    try {
      const res = await gamificationApi.listChallenges({ page: 0, size: 20 })
      setChallenges(res.data.data.content || [])
    } finally { setLoading(false) }
  }

  useEffect(() => { load() }, [])

  const handleJoin = async (id) => {
    try {
      await gamificationApi.joinChallenge(id, null)
      alert('Joined challenge!')
      load()
    } catch (err) {
      alert(err.response?.data?.message || 'Could not join.')
    }
  }

  return (
    <Box>
      <PageHeader title="Challenges" subtitle="Sustainability challenges with XP rewards"
        breadcrumbs={[{ label: 'Gamification', path: '/gamification/challenges' }, { label: 'Challenges', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Create Challenge</Button>} />
      {loading ? <Box sx={{ textAlign: 'center', py: 4 }}><CircularProgress /></Box> : (
        <Grid container spacing={3}>
          {challenges.length === 0
            ? <Grid item xs={12}><Typography color="text.secondary" textAlign="center">No challenges yet.</Typography></Grid>
            : challenges.map(c => (
              <Grid item xs={12} sm={6} md={4} key={c.id}>
                <Card sx={{ height: '100%', display: 'flex', flexDirection: 'column' }}>
                  <CardContent sx={{ flex: 1 }}>
                    <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 1 }}>
                      <Chip label={c.difficulty} size="small" color={DIFF_COLOR[c.difficulty] || 'default'} />
                      <StatusChip status={c.status} />
                    </Box>
                    <Typography variant="h6" fontWeight={700} mb={1}>{c.title}</Typography>
                    <Typography variant="body2" color="text.secondary" mb={2} sx={{
                      overflow: 'hidden', textOverflow: 'ellipsis',
                      display: '-webkit-box', WebkitLineClamp: 2, WebkitBoxOrient: 'vertical',
                    }}>{c.description}</Typography>
                    <Box sx={{ display: 'flex', alignItems: 'center', gap: 0.5 }}>
                      <Star sx={{ color: '#fb8c00', fontSize: 18 }} />
                      <Typography variant="body2" fontWeight={700} color="warning.dark">{c.xpReward} XP</Typography>
                    </Box>
                    {c.deadline && (
                      <Typography variant="caption" color="text.secondary" mt={1} display="block">
                        Deadline: {c.deadline}
                      </Typography>
                    )}
                    {c.categoryName && <Chip label={c.categoryName} size="small" sx={{ mt: 1 }} />}
                  </CardContent>
                  <CardActions sx={{ px: 2, pb: 2 }}>
                    {c.status === 'ACTIVE' && (
                      <Button variant="contained" fullWidth onClick={() => handleJoin(c.id)}>
                        Join Challenge
                      </Button>
                    )}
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
