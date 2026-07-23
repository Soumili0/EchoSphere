import React, { useEffect, useState } from 'react'
import {
  Box, Button, Grid, Card, CardContent, Typography,
  Chip, CircularProgress, Avatar,
} from '@mui/material'
import { Add, EmojiEvents } from '@mui/icons-material'
import { gamificationApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'
import StatusChip from '../../components/common/StatusChip'

export default function BadgesPage() {
  const [badges, setBadges] = useState([])
  const [myBadges, setMyBadges] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    Promise.all([gamificationApi.listBadges(), gamificationApi.myBadges()])
      .then(([all, mine]) => {
        setBadges(all.data.data || [])
        setMyBadges((mine.data.data || []).map(b => b.badgeId))
      })
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [])

  return (
    <Box>
      <PageHeader title="Badges" subtitle="Achievement badges for sustainability contributions"
        breadcrumbs={[{ label: 'Gamification', path: '/gamification/challenges' }, { label: 'Badges', path: '#' }]}
        action={<Button variant="contained" startIcon={<Add />}>Create Badge</Button>} />
      {loading ? <Box sx={{ textAlign: 'center', py: 4 }}><CircularProgress /></Box> : (
        <Grid container spacing={3}>
          {badges.length === 0
            ? <Grid item xs={12}><Typography color="text.secondary" textAlign="center">No badges yet.</Typography></Grid>
            : badges.map(badge => {
              const earned = myBadges.includes(badge.id)
              return (
                <Grid item xs={6} sm={4} md={3} key={badge.id}>
                  <Card sx={{ textAlign: 'center', p: 2, opacity: earned ? 1 : 0.6,
                    border: earned ? '2px solid #fb8c00' : undefined }}>
                    <CardContent>
                      <Avatar sx={{ width: 64, height: 64, bgcolor: earned ? 'warning.main' : 'grey.300',
                        mx: 'auto', mb: 1, fontSize: 30 }}>
                        {badge.iconUrl ? <img src={badge.iconUrl} alt="" width={40} /> : <EmojiEvents />}
                      </Avatar>
                      <Typography variant="body1" fontWeight={700}>{badge.name}</Typography>
                      <Typography variant="caption" color="text.secondary" display="block" mb={1}>
                        {badge.unlockRule?.replace('_', ' ')}: {badge.ruleValue}
                      </Typography>
                      {earned
                        ? <Chip label="Earned ✓" color="warning" size="small" />
                        : <Chip label="Locked" size="small" />}
                    </CardContent>
                  </Card>
                </Grid>
              )
            })
          }
        </Grid>
      )}
    </Box>
  )
}
