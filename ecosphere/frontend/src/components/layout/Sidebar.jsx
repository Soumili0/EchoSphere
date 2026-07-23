import React from 'react'
import { useLocation, useNavigate } from 'react-router-dom'
import {
  Drawer, Box, List, ListItem, ListItemButton, ListItemIcon,
  ListItemText, Typography, Divider, Collapse,
} from '@mui/material'
import {
  Dashboard, Nature, People, Policy, EmojiEvents, Assessment, Tune,
  ExpandLess, ExpandMore, Co2, TrackChanges, Flag, Diversity3,
  VolunteerActivism, GavelRounded, BugReport, Stars, CardGiftcard, Leaderboard, BarChart,
} from '@mui/icons-material'
import { useAuth } from '../../context/AuthContext'

const NAV = [
  { label: 'Dashboard',    icon: <Dashboard />,    path: '/dashboard' },
  { label: 'Environmental', icon: <Nature />,          color: '#2e7d32', children: [
    { label: 'Overview',            icon: <BarChart />,     path: '/environmental' },
    { label: 'Emission Factors',    icon: <Co2 />,          path: '/environmental/emission-factors' },
    { label: 'Carbon Transactions', icon: <TrackChanges />, path: '/environmental/carbon-transactions' },
    { label: 'Goals',               icon: <Flag />,         path: '/environmental/goals' },
  ]},
  { label: 'Social', icon: <People />, color: '#1565c0', children: [
    { label: 'CSR Activities', icon: <VolunteerActivism />, path: '/social/csr-activities' },
    { label: 'Participations', icon: <People />,            path: '/social/participations' },
    { label: 'Diversity',      icon: <Diversity3 />,        path: '/social/diversity' },
  ]},
  { label: 'Governance', icon: <Policy />, color: '#6a1b9a', children: [
    { label: 'Policies',          icon: <Policy />,       path: '/governance/policies' },
    { label: 'Audits',            icon: <GavelRounded />, path: '/governance/audits' },
    { label: 'Compliance Issues', icon: <BugReport />,    path: '/governance/compliance' },
  ]},
  { label: 'Gamification', icon: <EmojiEvents />, color: '#e65100', children: [
    { label: 'Challenges',  icon: <TrackChanges />, path: '/gamification/challenges' },
    { label: 'Badges',      icon: <Stars />,        path: '/gamification/badges' },
    { label: 'Rewards',     icon: <CardGiftcard />, path: '/gamification/rewards' },
    { label: 'Leaderboard', icon: <Leaderboard />,  path: '/gamification/leaderboard' },
  ]},
  { label: 'Reports',  icon: <Assessment />, path: '/reports' },
  { label: 'Settings', icon: <Tune />,       path: '/settings' },
]

function NavItem({ item, depth = 0 }) {
  const navigate = useNavigate()
  const location = useLocation()
  const [open, setOpen] = React.useState(
    item.children?.some(c => location.pathname.startsWith(c.path)) ?? false
  )
  const isActive = item.path && location.pathname === item.path

  if (item.children) return (
    <>
      <ListItem disablePadding>
        <ListItemButton onClick={() => setOpen(o => !o)} sx={{ pl: 2 + depth * 2, borderRadius: 2, mx: 1 }}>
          <ListItemIcon sx={{ color: item.color || 'primary.main', minWidth: 36 }}>{item.icon}</ListItemIcon>
          <ListItemText primary={item.label} primaryTypographyProps={{ fontWeight: 600, fontSize: 14 }} />
          {open ? <ExpandLess /> : <ExpandMore />}
        </ListItemButton>
      </ListItem>
      <Collapse in={open} unmountOnExit>
        <List disablePadding>
          {item.children.map(child => <NavItem key={child.path} item={child} depth={depth + 1} />)}
        </List>
      </Collapse>
    </>
  )

  return (
    <ListItem disablePadding>
      <ListItemButton selected={isActive} onClick={() => navigate(item.path)}
        sx={{
          pl: 2 + depth * 2, borderRadius: 2, mx: 1, mb: 0.25,
          '&.Mui-selected': {
            bgcolor: 'primary.main', color: 'white',
            '& .MuiListItemIcon-root': { color: 'white' },
            '&:hover': { bgcolor: 'primary.dark' },
          },
        }}>
        <ListItemIcon sx={{ minWidth: 36 }}>{item.icon}</ListItemIcon>
        <ListItemText primary={item.label} primaryTypographyProps={{ fontSize: 14 }} />
      </ListItemButton>
    </ListItem>
  )
}

export default function Sidebar({ open, drawerWidth }) {
  const { user } = useAuth()

  const drawer = (
    <Box sx={{ display: 'flex', flexDirection: 'column', height: '100%' }}>
      <Box sx={{ p: 2.5, display: 'flex', alignItems: 'center', gap: 1.5, bgcolor: 'primary.main', color: 'white' }}>
        <Nature sx={{ fontSize: 32 }} />
        <Box>
          <Typography variant="h6" fontWeight={800} lineHeight={1}>EcoSphere</Typography>
          <Typography variant="caption" sx={{ opacity: 0.85 }}>ESG Platform</Typography>
        </Box>
      </Box>
      <Box sx={{ px: 2, py: 1.5, bgcolor: 'primary.dark', color: 'white' }}>
        <Typography variant="body2" fontWeight={600} noWrap>{user?.fullName}</Typography>
        <Typography variant="caption" sx={{ opacity: 0.8 }}>{user?.role?.replace('_', ' ')}</Typography>
      </Box>
      <Divider />
      <Box sx={{ flex: 1, overflowY: 'auto', py: 1 }}>
        <List disablePadding>
          {NAV.map(item => <NavItem key={item.label} item={item} />)}
        </List>
      </Box>
    </Box>
  )

  return (
    <Drawer variant="persistent" open={open}
      sx={{ '& .MuiDrawer-paper': { width: drawerWidth, boxSizing: 'border-box', borderRight: '1px solid rgba(0,0,0,0.08)' } }}>
      {drawer}
    </Drawer>
  )
}
