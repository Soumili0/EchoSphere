import React, { useEffect, useState } from 'react'
import { Grid, Box, Card, CardContent, Typography, Avatar, Chip, CircularProgress } from '@mui/material'
import {
  BarChart as RechartsBar, Bar, XAxis, YAxis, Tooltip, ResponsiveContainer,
  CartesianGrid, PieChart, Pie, Cell,
} from 'recharts'
import { Co2, People, BugReport, EmojiEvents, Star } from '@mui/icons-material'
import { dashboardApi } from '../../services/api'
import { useAuth } from '../../context/AuthContext'
import StatCard from '../../components/common/StatCard'
import PageHeader from '../../components/common/PageHeader'

const COLORS = ['#2e7d32', '#1565c0', '#6a1b9a', '#e65100', '#00838f']

export default function DashboardPage() {
  const { user } = useAuth()
  const [stats, setStats] = useState(null)
  const [deptScores, setDeptScores] = useState([])
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    Promise.all([dashboardApi.overview(), dashboardApi.deptScores({})]).then(([ov, ds]) => {
      setStats(ov.data.data)
      setDeptScores(ds.data.data || [])
    }).catch(console.error).finally(() => setLoading(false))
  }, [])

  const pieData = [
    { name: 'Environmental', value: 40 },
    { name: 'Social', value: 30 },
    { name: 'Governance', value: 30 },
  ]

  return (
    <Box>
      <PageHeader
        title={`Welcome back, ${user?.fullName?.split(' ')[0] ?? 'User'} 👋`}
        subtitle="Here's your ESG platform overview"
      />
      <Grid container spacing={3} mb={3}>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard loading={loading} title="Total Emissions YTD"
            value={stats ? `${((Number(stats.totalEmissionsYTD) || 0) / 1000).toFixed(1)}t` : '-'}
            subtitle="kgCO2e this year" icon={<Co2 />} color="#2e7d32" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard loading={loading} title="Active Challenges"
            value={stats?.activeChallenges ?? '-'} subtitle="Ongoing" icon={<EmojiEvents />} color="#e65100" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard loading={loading} title="Open Compliance Issues"
            value={stats?.openComplianceIssues ?? '-'} subtitle="Require attention" icon={<BugReport />} color="#c62828" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard loading={loading} title="My XP Points"
            value={user?.xpPoints ?? 0} subtitle="Total earned" icon={<Star />} color="#e65100" />
        </Grid>
      </Grid>

      <Grid container spacing={3}>
        <Grid item xs={12} md={4}>
          <Card sx={{ height: 320 }}>
            <CardContent>
              <Typography variant="h6" fontWeight={700} mb={2}>ESG Score Weights</Typography>
              <ResponsiveContainer width="100%" height={220}>
                <PieChart>
                  <Pie data={pieData} cx="50%" cy="50%" outerRadius={85} dataKey="value"
                    label={({ name, value }) => `${name}: ${value}%`}>
                    {pieData.map((_, i) => <Cell key={i} fill={COLORS[i]} />)}
                  </Pie>
                  <Tooltip formatter={v => `${v}%`} />
                </PieChart>
              </ResponsiveContainer>
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} md={8}>
          <Card sx={{ height: 320 }}>
            <CardContent>
              <Typography variant="h6" fontWeight={700} mb={2}>Department ESG Rankings</Typography>
              {loading ? <CircularProgress size={28} /> : deptScores.length === 0
                ? <Typography color="text.secondary">No scores yet</Typography>
                : (
                  <ResponsiveContainer width="100%" height={230}>
                    <RechartsBar data={deptScores.slice(0, 6)}>
                      <CartesianGrid strokeDasharray="3 3" />
                      <XAxis dataKey="departmentName" tick={{ fontSize: 11 }} />
                      <YAxis domain={[0, 100]} />
                      <Tooltip />
                      <Bar dataKey="environmentalScore" fill="#2e7d32" name="Env" stackId="a" />
                      <Bar dataKey="socialScore" fill="#1565c0" name="Social" stackId="a" />
                      <Bar dataKey="governanceScore" fill="#6a1b9a" name="Gov" stackId="a" radius={[4, 4, 0, 0]} />
                    </RechartsBar>
                  </ResponsiveContainer>
                )}
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} md={6}>
          <Card>
            <CardContent>
              <Typography variant="h6" fontWeight={700} mb={2}>🏆 XP Leaderboard</Typography>
              {loading ? <CircularProgress size={28} /> :
                (stats?.xpLeaderboard || []).map((emp, i) => (
                  <Box key={emp.id} sx={{ display: 'flex', alignItems: 'center', mb: 1.5, gap: 2 }}>
                    <Typography variant="h6" fontWeight={800} color="text.secondary" sx={{ width: 24 }}>
                      {i + 1}
                    </Typography>
                    <Avatar sx={{ width: 36, height: 36, bgcolor: COLORS[i % COLORS.length], fontSize: 14 }}>
                      {String(emp.name ?? '?')[0]}
                    </Avatar>
                    <Box sx={{ flex: 1, minWidth: 0 }}>
                      <Typography variant="body2" fontWeight={600} noWrap>{emp.name}</Typography>
                      <Typography variant="caption" color="text.secondary">{emp.dept}</Typography>
                    </Box>
                    <Chip label={`${emp.xp} XP`} color="warning" size="small" />
                  </Box>
                ))
              }
            </CardContent>
          </Card>
        </Grid>

        <Grid item xs={12} md={6}>
          <Card>
            <CardContent>
              <Typography variant="h6" fontWeight={700} mb={2}>Top Departments</Typography>
              {loading ? <CircularProgress size={28} /> :
                (stats?.departmentLeaderboard || []).slice(0, 5).map((ds, i) => (
                  <Box key={i} sx={{ display: 'flex', alignItems: 'center', mb: 1.5, gap: 2 }}>
                    <Typography fontWeight={800} color="text.secondary" sx={{ width: 20 }}>{i + 1}</Typography>
                    <Box sx={{ flex: 1 }}>
                      <Typography variant="body2" fontWeight={600}>{ds.department?.name ?? 'N/A'}</Typography>
                    </Box>
                    <Chip label={`${Number(ds.totalScore ?? 0).toFixed(1)}`} color="primary" size="small" />
                  </Box>
                ))
              }
            </CardContent>
          </Card>
        </Grid>
      </Grid>
    </Box>
  )
}
