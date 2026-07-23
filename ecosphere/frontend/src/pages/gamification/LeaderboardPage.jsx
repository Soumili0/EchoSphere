import React, { useEffect, useState } from 'react'
import { Box, Card, CardContent, Typography, Avatar, Chip, CircularProgress, Table, TableBody, TableCell, TableHead, TableRow } from '@mui/material'
import { EmojiEvents } from '@mui/icons-material'
import { userApi } from '../../services/api'
import PageHeader from '../../components/common/PageHeader'

const MEDAL = ['🥇', '🥈', '🥉']
const COLORS = ['#fb8c00', '#9e9e9e', '#795548']

export default function LeaderboardPage() {
  const [leaders, setLeaders] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    userApi.leaderboard({ limit: 20 })
      .then(res => setLeaders(res.data.data || []))
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [])

  return (
    <Box>
      <PageHeader title="XP Leaderboard" subtitle="Top contributors ranked by XP points"
        breadcrumbs={[{ label: 'Gamification', path: '/gamification/challenges' }, { label: 'Leaderboard', path: '#' }]} />
      <Card>
        <CardContent>
          {loading ? <Box sx={{ textAlign: 'center', py: 4 }}><CircularProgress /></Box> : (
            <>
              {leaders.slice(0, 3).length > 0 && (
                <Box sx={{ display: 'flex', justifyContent: 'center', gap: 4, mb: 4, flexWrap: 'wrap' }}>
                  {leaders.slice(0, 3).map((u, i) => (
                    <Box key={u.id} sx={{ textAlign: 'center' }}>
                      <Typography fontSize={32}>{MEDAL[i]}</Typography>
                      <Avatar src={u.avatarUrl} sx={{ width: 64, height: 64, mx: 'auto', mb: 1,
                        bgcolor: COLORS[i], border: `3px solid ${COLORS[i]}` }}>
                        {u.firstName?.[0]}
                      </Avatar>
                      <Typography variant="body1" fontWeight={700}>{u.firstName} {u.lastName}</Typography>
                      <Chip label={`${u.xpPoints} XP`} color="warning" size="small" />
                    </Box>
                  ))}
                </Box>
              )}
              <Table>
                <TableHead>
                  <TableRow>
                    <TableCell>Rank</TableCell>
                    <TableCell>Employee</TableCell>
                    <TableCell>Department</TableCell>
                    <TableCell>XP Points</TableCell>
                    <TableCell>Redeemable Points</TableCell>
                  </TableRow>
                </TableHead>
                <TableBody>
                  {leaders.map((u, i) => (
                    <TableRow key={u.id} hover>
                      <TableCell>
                        <Typography fontWeight={800} color={i < 3 ? 'warning.dark' : 'text.secondary'}>
                          {i < 3 ? MEDAL[i] : i + 1}
                        </Typography>
                      </TableCell>
                      <TableCell>
                        <Box sx={{ display: 'flex', alignItems: 'center', gap: 1.5 }}>
                          <Avatar src={u.avatarUrl} sx={{ width: 36, height: 36, bgcolor: 'primary.main', fontSize: 14 }}>
                            {u.firstName?.[0]}
                          </Avatar>
                          <Box>
                            <Typography variant="body2" fontWeight={600}>{u.firstName} {u.lastName}</Typography>
                            <Typography variant="caption" color="text.secondary">{u.employeeId}</Typography>
                          </Box>
                        </Box>
                      </TableCell>
                      <TableCell>{u.department?.name || '—'}</TableCell>
                      <TableCell><Chip label={`${u.xpPoints} XP`} color="warning" size="small" icon={<EmojiEvents sx={{ fontSize: '14px !important' }} />} /></TableCell>
                      <TableCell>{u.redeemablePoints ?? 0}</TableCell>
                    </TableRow>
                  ))}
                </TableBody>
              </Table>
            </>
          )}
        </CardContent>
      </Card>
    </Box>
  )
}
